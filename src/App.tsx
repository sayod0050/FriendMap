import { FolderTree, ShieldCheck, Smartphone, Terminal, AlertTriangle } from 'lucide-react';

const PHASE_1_FILES = [
  'friendmap-android/settings.gradle.kts',
  'friendmap-android/build.gradle.kts',
  'friendmap-android/app/build.gradle.kts',
  'friendmap-android/app/src/main/AndroidManifest.xml',
  'friendmap-android/app/src/main/java/com/ss/friendmap/app/MainActivity.kt',
  'friendmap-android/app/src/main/java/com/ss/friendmap/app/AppInfo.kt',
  'friendmap-android/app/src/main/java/com/ss/friendmap/navigation/FriendMapNavGraph.kt',
  'friendmap-android/app/src/main/java/com/ss/friendmap/navigation/FriendMapBottomBar.kt',
  'friendmap-android/app/src/main/java/com/ss/friendmap/ui/theme/Theme.kt',
  'friendmap-android/app/src/main/java/com/ss/friendmap/ui/components/FriendMapLogo.kt',
  'friendmap-android/app/src/main/java/com/ss/friendmap/ui/screens/splash/SplashScreen.kt',
  'friendmap-android/app/src/main/java/com/ss/friendmap/ui/screens/welcome/WelcomeScreen.kt',
  'friendmap-android/app/src/main/java/com/ss/friendmap/ui/screens/map/MapScreen.kt',
  'friendmap-android/app/src/main/java/com/ss/friendmap/ui/screens/friends/FriendsScreen.kt',
  'friendmap-android/app/src/main/java/com/ss/friendmap/ui/screens/groups/GroupsScreen.kt',
  'friendmap-android/app/src/main/java/com/ss/friendmap/ui/screens/meetups/MeetupsScreen.kt',
  'friendmap-android/app/src/main/java/com/ss/friendmap/ui/screens/profile/ProfileScreen.kt',
  'friendmap-android/app/src/main/java/com/ss/friendmap/localization/AppStrings.kt',
  'friendmap-android/app/src/test/java/com/ss/friendmap/Phase1FoundationTest.kt',
  'friendmap-android/.github/workflows/android-auto-release.yml',
  'friendmap-android/scripts/auto-release.sh',
];

export default function App() {
  return (
    <div className="min-h-screen bg-[#070B19] text-slate-100 p-6 md:p-10 font-sans">
      <div className="max-w-4xl mx-auto space-y-6">
        <header className="rounded-2xl bg-[#111A33] border border-[#283A6E] p-6 flex flex-col gap-3">
          <div className="flex items-center justify-between flex-wrap gap-3">
            <div className="flex items-center gap-3">
              <div className="w-11 h-11 rounded-xl bg-gradient-to-br from-blue-500 to-purple-500 flex items-center justify-center font-bold text-white">
                S&amp;S
              </div>
              <div>
                <h1 className="text-2xl font-bold tracking-tight text-white">
                  FriendMap — Native Android Project
                </h1>
                <p className="text-sm text-slate-400">
                  Developed by S&amp;S — SAYOD AND SUBHON • Package: com.ss.friendmap
                </p>
              </div>
            </div>
            <span className="text-xs font-semibold px-3 py-1.5 rounded-lg bg-blue-500/15 text-blue-300 border border-blue-500/30">
              Phase 1 — Foundation &amp; Compose UI
            </span>
          </div>
          <p className="text-sm text-slate-300">
            This web preview is a workspace status view for the native Kotlin &amp; Jetpack Compose Android project stored under{' '}
            <code className="px-1.5 py-0.5 rounded bg-[#070B19] text-blue-300">/friendmap-android</code>.
          </p>
        </header>

        <section className="rounded-2xl bg-amber-500/10 border border-amber-500/30 p-5 flex items-start gap-3">
          <AlertTriangle className="w-5 h-5 text-amber-400 shrink-0 mt-0.5" />
          <div className="space-y-1 text-sm">
            <h2 className="font-semibold text-amber-300">Environment Limitation Notice</h2>
            <p className="text-slate-300">
              This AI Studio runtime runs in a Node.js web container without JDK, Gradle, Kotlin compiler, or Android SDK installed.
              Source files are generated for export, while Gradle sync and APK compilation (<code className="text-amber-200">app-debug.apk</code>) must be executed locally in Android Studio.
            </p>
          </div>
        </section>

        <div className="grid md:grid-cols-2 gap-6">
          <section className="rounded-2xl bg-[#111A33] border border-[#283A6E] p-5 space-y-3">
            <div className="flex items-center gap-2 text-blue-300 font-semibold">
              <Smartphone className="w-5 h-5" />
              <h2>Phase 1 Completed Scope</h2>
            </div>
            <ul className="text-sm text-slate-300 space-y-2 list-disc pl-5">
              <li>Native Kotlin + Jetpack Compose + Material 3 setup</li>
              <li>Adaptive launcher icon &amp; animated FriendMap vector logo</li>
              <li>Splash, Welcome, Map, Friends, Groups, Meetups &amp; Profile screens</li>
              <li>Bottom navigation preserving tab ViewModel state</li>
              <li>English, Russian &amp; Tajik resource + in-app strings</li>
              <li>Explicit DEMO labels; no GPS permission or Firebase in Phase 1</li>
            </ul>
          </section>

          <section className="rounded-2xl bg-[#111A33] border border-[#283A6E] p-5 space-y-3">
            <div className="flex items-center gap-2 text-emerald-300 font-semibold">
              <Terminal className="w-5 h-5" />
              <h2>Build Instructions (Android Studio)</h2>
            </div>
            <ol className="text-sm text-slate-300 space-y-2 list-decimal pl-5">
              <li>Export or download the <code className="text-blue-300">friendmap-android</code> directory.</li>
              <li>Open it in Android Studio (JDK 17, Android SDK 35).</li>
              <li>Sync Gradle and run <code className="text-blue-300">./gradlew assembleDebug</code>.</li>
              <li>Verify unit tests with <code className="text-blue-300">./gradlew testDebugUnitTest</code>.</li>
            </ol>
            <div className="pt-2 flex items-center gap-2 text-xs text-slate-400">
              <ShieldCheck className="w-4 h-4 text-emerald-400" />
              <span>Location sharing defaults to OFF; no APK is claimed built here.</span>
            </div>
          </section>
        </div>

        <section className="rounded-2xl bg-[#111A33] border border-[#283A6E] p-5 space-y-3">
          <div className="flex items-center gap-2 text-purple-300 font-semibold">
            <FolderTree className="w-5 h-5" />
            <h2>Generated Native Android Source Tree</h2>
          </div>
          <div className="grid sm:grid-cols-2 gap-2 text-xs font-mono text-slate-300">
            {PHASE_1_FILES.map((file) => (
              <div key={file} className="px-3 py-2 rounded-lg bg-[#070B19] border border-[#1E2C54] truncate">
                {file}
              </div>
            ))}
          </div>
        </section>
      </div>
    </div>
  );
}
