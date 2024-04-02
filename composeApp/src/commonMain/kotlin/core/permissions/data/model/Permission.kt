package core.permissions.data.model

/**
 * This enum represents the permissions used in the application.
 * It provides constant values for various permissions related to system services and features.
 */
enum class Permission {
    /**
     * Indicates that the system setting location service is on.
     */
    LOCATION_SERVICE_ON,

    /**
     * App location fine permission.
     */
    LOCATION_FOREGROUND,

    /**
     * App location background permission.
     */
    LOCATION_BACKGROUND,


    /**
     * Push notifications permission.
     * This permission is required for the application to receive and display push notifications.
     */
    PUSH_NOTIFICATIONS,


    /**
     * Permission required for the application to use the device camera.
     */
    CAMERA,

    /**
     * Permission required for the application to access and operate on the device's picture gallery.
     */
    GALLERY
}