package core.gallery

import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import platform.Foundation.NSDocumentDirectory
import platform.Foundation.NSFileManager
import platform.Foundation.NSURL
import platform.Foundation.NSUserDomainMask
import platform.Foundation.writeToURL
import platform.UIKit.UIApplication
import platform.UIKit.UIImage
import platform.UIKit.UIImageJPEGRepresentation
import platform.UIKit.UIImagePickerController
import platform.UIKit.UIImagePickerControllerDelegateProtocol
import platform.UIKit.UIImagePickerControllerEditedImage
import platform.UIKit.UIImagePickerControllerOriginalImage
import platform.UIKit.UIImagePickerControllerSourceType
import platform.UIKit.UINavigationControllerDelegateProtocol
import platform.darwin.NSObject
import pro.respawn.apiresult.ApiResult
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

class GalleryServiceImpl : GalleryService {
    private val imagePicker = UIImagePickerController()
    private val galleryDelegate = GalleryDelegate()
    override suspend fun selectImage(): Flow<ApiResult<String>> = callbackFlow {
        send(ApiResult.Loading())

        imagePicker.setSourceType(UIImagePickerControllerSourceType.UIImagePickerControllerSourceTypePhotoLibrary)
        imagePicker.setAllowsEditing(true)
        galleryDelegate.onResourceSelected = { result ->
            trySend(result)
        }
        imagePicker.setDelegate(galleryDelegate)
        UIApplication.sharedApplication.keyWindow?.rootViewController?.presentViewController(
            imagePicker, true, null
        )

        awaitClose { imagePicker.delegate = null }
    }
}

private class GalleryDelegate : NSObject(), UIImagePickerControllerDelegateProtocol,
    UINavigationControllerDelegateProtocol {

    var onResourceSelected: ((ApiResult<String>) -> Unit)? = null

    @OptIn(ExperimentalForeignApi::class, ExperimentalTime::class)
    override fun imagePickerController(
        picker: UIImagePickerController,
        didFinishPickingMediaWithInfo: Map<Any?, *>,
    ) {
        val image = didFinishPickingMediaWithInfo.getValue(
            UIImagePickerControllerEditedImage
        ) as? UIImage ?: didFinishPickingMediaWithInfo.getValue(
            UIImagePickerControllerOriginalImage
        ) as? UIImage

        image?.let { safeImage ->
            val imageData = UIImageJPEGRepresentation(safeImage, 0.8) // Slightly compressed
            imageData?.let { data ->
                // Create temporary file URL
                val documentsPath = NSFileManager.defaultManager.URLsForDirectory(
                    NSDocumentDirectory,
                    NSUserDomainMask
                ).firstOrNull() as? NSURL

                val fileName = "tmp_image_${Clock.System.now().toEpochMilliseconds()}.jpg"
                val fileURL = documentsPath?.URLByAppendingPathComponent(fileName)

                fileURL?.let { url ->
                    // Write image data to file
                    val success = data.writeToURL(url, atomically = true)
                    if (success) {
                        onResourceSelected?.invoke(ApiResult.Success(url.absoluteString ?: ""))
                    } else {
                        onResourceSelected?.invoke(ApiResult.Error(Exception("Failed to save image")))
                    }
                } ?: onResourceSelected?.invoke(ApiResult.Error(Exception("Failed to create file URL")))
            } ?: onResourceSelected?.invoke(ApiResult.Error(Exception("Failed to get image data")))

            picker.dismissViewControllerAnimated(true, null)
        } ?: onResourceSelected?.invoke(ApiResult.Error(Exception("No image selected")))
    }


    override fun imagePickerControllerDidCancel(picker: UIImagePickerController) {
        onResourceSelected?.invoke(ApiResult.Error(Exception("Selection cancelled")))
        picker.dismissViewControllerAnimated(true, null)
    }
}
