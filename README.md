## MWB EasyPagar - Mobile Automation (Appium + TestNG)

Java + Maven project to automate the EasyPagar Android app using Appium (UiAutomator2), Selenium, and TestNG. This README summarizes the setup, how to run, tools used, and how to push to GitHub.

### Project structure
```
mobile-automation/
  apps/
    EP117_02-09-25.apk
  src/
    main/java/mwb/easypagar/
      pages/            # Page Objects: AppSelectPage, LanguagePage, LoginPage
      utils/            # Common helpers: TestUtils
    test/java/mwb/easypagar/
      base/             # BaseTest: driver lifecycle & capabilities
      tests/            # Test classes: LoginTest
  pom.xml               # Dependencies + TestNG via surefire
  testng.xml            # TestNG suite
```

### What’s implemented so far
- Clean Maven layout and consistent packages.
- `BaseTest` sets up `AndroidDriver` with UiAutomator2, installs APK, and quits after tests.
- Page Objects for app selection, language selection, and login actions.
- `TestUtils` wraps explicit waits (visibility, clickable) and simple element ops.
- `LoginTest` runs end-to-end; element locators may need tuning on your device/build.

### Prerequisites
- Java 17+ (tested with Java 21)
- Maven 3.8+
- Android SDK + emulator or real device (ADB working: `adb devices`)
- Appium Server 2.x and `uiautomator2` driver

Quick install (PowerShell):
```powershell
npm i -g appium
appium driver install uiautomator2
appium  # start the server in another terminal
```

### Configure device and app
- APK path in `BaseTest`: `apps/EP117_02-09-25.apk`
- Default deviceName: `emulator-5554` (change if your ADB id differs)
- Optionally add `appPackage/appActivity` if you need a specific entry screen

### Build and run
```powershell
# Compile
mvn -q -DskipTests compile

# Run entire TestNG suite
mvn test

# Run a single test class
mvn -q -Dtest=mwb.easypagar.tests.LoginTest test

# Run a single test method
mvn -q -Dtest="mwb.easypagar.tests.LoginTest#testValidLogin" test
```

### Troubleshooting tips
- NoSuchElement/Timeout: verify selectors with Appium Inspector; increase timeouts in calls to `TestUtils`.
- Device not found: check `adb devices`; update `deviceName` in `BaseTest`.
- Appium Java Client 9+: use Selenium `WebElement` (not `MobileElement`).
- Logs: see `target/surefire-reports` and the console output.

### Tools used
- Appium Server 2.x + `uiautomator2`
- Selenium 4
- TestNG 7
- Maven Surefire Plugin
- Appium Inspector (to capture real-time selectors)

### Nice-to-have next
- `src/test/resources` for test data and capability JSONs
- Assertions after login; screenshots on failure; simple HTML/Allure reports
- Property-based configuration for device/app settings

### Push this project to GitHub (from scratch)
```powershell
# From project root
git init

# Recommended .gitignore
@"
target/
.idea/
*.iml
*.log
apps/*.apk
"@ | Out-File -Encoding utf8 .gitignore

git add .
git commit -m "Initial commit: Appium + TestNG automation setup"

# Create a new GitHub repo in the UI, then set the remote URL below
git branch -M main
git remote add origin https://github.com/<your-username>/easypagar-automation.git
git push -u origin main
```

---
If you need CI setup (GitHub Actions) or to parameterize environments/devices, open an issue or extend from here.


