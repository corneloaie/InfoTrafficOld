package core.permissions.location

import android.content.Context
import android.location.LocationManager
import android.provider.Settings
import core.permissions.data.model.Permission
import core.permissions.data.model.PermissionState
import core.permissions.domain.PermissionsService
import core.permissions.util.openPage

internal class LocationServicePermissionService(
    private val context: Context,
    private val locationManager: LocationManager,
) : PermissionsService {
    override fun getPermissionState(): PermissionState {
        val granted = locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER) ||
                locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER)
        return if (granted)
            PermissionState.GRANTED else PermissionState.DENIED
    }

    override suspend fun providePermission() {
        openSettingPage()
    }

    override fun openSettingPage() {
        context.openPage(
            action = Settings.ACTION_LOCATION_SOURCE_SETTINGS,
            onError = { throw Exception(Permission.LOCATION_SERVICE_ON.name) }
        )
    }
}
