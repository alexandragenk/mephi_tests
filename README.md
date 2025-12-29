# Automated Tests for Web and Android App

## Web

### Requirements
- Selenium WebDriver

### Running Tests
```bash
./gradlew test --tests "WikipediaTests"
```

## Android

### Requirements
- Appium
- Android SDK
- Android device with USB Debugging enabled

Start Appium:
```bash
appium
```
and run
```bash
./gradlew test --tests "WikipediaAndroidTests"
```
Gradle will automatically download the Wikipedia APK from [F-Droid](https://f-droid.org/en/packages/org.wikipedia/), and the AndroidDriver will install it on the device/emulator before executing the tests.