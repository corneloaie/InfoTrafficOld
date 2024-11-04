package core.camera

import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.refTo
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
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
import platform.posix.memcpy
import pro.respawn.apiresult.ApiResult

class CameraServiceImpl : CameraService {
    private val imagePicker = UIImagePickerController()
    private val cameraDelegate = CameraDelegate()
    override suspend fun takePhoto(): Flow<ApiResult<ByteArray>> = callbackFlow {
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

    var onPictureTaken: ((ApiResult<ByteArray>) -> Unit)? = null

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
                onPictureTaken?.invoke(ApiResult.Success(bytes))
            } ?: {
                onPictureTaken?.invoke(ApiResult.Error(Exception()))
            }
            picker.dismissViewControllerAnimated(true, null)
        } ?: {
            onPictureTaken?.invoke(ApiResult.Error(Exception()))
        }
    }

    override fun imagePickerControllerDidCancel(picker: UIImagePickerController) {
        onPictureTaken?.invoke(ApiResult.Error(Exception()))
        picker.dismissViewControllerAnimated(true, null)
    }
}
