package core.gallery

import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.refTo
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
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
import platform.posix.memcpy
import pro.respawn.apiresult.ApiResult

class GalleryServiceImpl : GalleryService {
    private val imagePicker = UIImagePickerController()
    private val galleryDelegate = GalleryDelegate()
    override suspend fun selectImage(): Flow<ApiResult<ByteArray>> = callbackFlow {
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

    var onResourceSelected: ((ApiResult<ByteArray>) -> Unit)? = null

    @OptIn(ExperimentalForeignApi::class)
    override fun imagePickerController(
        picker: UIImagePickerController,
        didFinishPickingMediaWithInfo: Map<Any?, *>,
    ) {
        val image = didFinishPickingMediaWithInfo.getValue(
            UIImagePickerControllerEditedImage
        ) as? UIImage ?: didFinishPickingMediaWithInfo.getValue(
            UIImagePickerControllerOriginalImage
        ) as? UIImage

        image?.let {
            val uiImagePNGRepresentation = UIImageJPEGRepresentation(image, 1.0)
            uiImagePNGRepresentation?.let {
                val bytes = ByteArray(uiImagePNGRepresentation.length.toInt())
                memcpy(
                    bytes.refTo(0),
                    uiImagePNGRepresentation.bytes,
                    uiImagePNGRepresentation.length
                )
                onResourceSelected?.invoke(ApiResult.Success(bytes))
            } ?: {
                onResourceSelected?.invoke(ApiResult.Error(Exception()))
            }
            picker.dismissViewControllerAnimated(true, null)
        } ?: {
            onResourceSelected?.invoke(ApiResult.Error(Exception()))
        }
    }

    override fun imagePickerControllerDidCancel(picker: UIImagePickerController) {
        onResourceSelected?.invoke(ApiResult.Error(Exception()))
        picker.dismissViewControllerAnimated(true, null)
    }
}
