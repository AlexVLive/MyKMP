import SwiftUI

@main
struct iOSApp: App {

    init {
        initNetworkProvider()
    }

	var body: some Scene {
		WindowGroup {
			ContentView()
		}
	}
}