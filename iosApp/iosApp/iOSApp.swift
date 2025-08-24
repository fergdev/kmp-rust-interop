import SwiftUI
import r_print
import ComposeApp

class AppDelegate: NSObject, UIApplicationDelegate {
    func application(_ application: UIApplication,
                     didFinishLaunchingWithOptions launchOptions: [UIApplication.LaunchOptionsKey : Any]? = nil) -> Bool {
        
        Platform_iosKt.rustCallback(callback: LRustCallback())
        return true
    }
}
class LRustCallback : RustCallback {
    func getRustString() -> String {
        if let raw = print_from_rust() {
            let str = String(cString: raw)
            return str
        } else {
            return "broken iosland"
        }
    }
}
@main
struct iOSApp: App {
    @UIApplicationDelegateAdaptor(AppDelegate.self) var delegate

    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}
