package core.camera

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
import platform.UIKit.UIImagePickerControllerCameraCaptureMode
import platform.UIKit.UIImagePickerControllerDelegateProtocol
import platform.UIKit.UIImagePickerControllerEditedImage
import platform.UIKit.UIImagePickerControllerOriginalImage
import platform.UIKit.UIImagePickerControllerSourceType
import platform.UIKit.UINavigationControllerDelegateProtocol
import platform.darwin.NSObject
import pro.respawn.apiresult.ApiResult
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

class CameraServiceImpl : CameraService {
    private val imagePicker = UIImagePickerController()
    private val cameraDelegate = CameraDelegate()
    override suspend fun takePhoto(): Flow<ApiResult<String>> = callbackFlow {
        send(ApiResult.Loading())

        imagePicker.setSourceType(UIImagePickerControllerSourceType.UIImagePickerControllerSourceTypeCamera)
        imagePicker.setAllowsEditing(true)
        imagePicker.setCameraCaptureMode(UIImagePickerControllerCameraCaptureMode.UIImagePickerControllerCameraCaptureModePhoto)
        cameraDelegate.onPictureTaken = { result ->
            trySend(result)
        }
        imagePicker.setDelegate(cameraDelegate)
        UIApplication.sharedApplication.keyWindow?.rootViewController?.presentViewController(
            imagePicker, true, null
        )

        awaitClose { imagePicker.delegate = null }
    }
}

private class CameraDelegate : NSObject(), UIImagePickerControllerDelegateProtocol,
    UINavigationControllerDelegateProtocol {

    var onPictureTaken: ((ApiResult<String>) -> Unit)? = null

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
                        onPictureTaken?.invoke(ApiResult.Success(url.absoluteString ?: ""))
                    } else {
                        onPictureTaken?.invoke(ApiResult.Error(Exception("Failed to save image")))
                    }
                } ?: onPictureTaken?.invoke(ApiResult.Error(Exception("Failed to create file URL")))
            } ?: onPictureTaken?.invoke(ApiResult.Error(Exception("Failed to get image data")))

            picker.dismissViewControllerAnimated(true, null)
        } ?: onPictureTaken?.invoke(ApiResult.Error(Exception("No picture taken")))
    }

    override fun imagePickerControllerDidCancel(picker: UIImagePickerController) {
        onPictureTaken?.invoke(ApiResult.Error(Exception()))
        picker.dismissViewControllerAnimated(true, null)
    }
}
