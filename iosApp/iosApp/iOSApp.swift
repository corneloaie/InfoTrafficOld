import SwiftUI
import shared

@main
struct iOSApp: App {

    init() {
        HelperKt.doInitKoin()
        HelperKt.debugBuild()
    }

	var body: some Scene {
		WindowGroup {
			ContentView()
		}
	}
}
