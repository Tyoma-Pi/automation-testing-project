# UI Autotests (Web + Mobile)

## Stack

- Java 11
- Maven
- TestNG
- Selenium WebDriver + WebDriverManager
- Appium Java Client (Android, UiAutomator2)

## Web tests

Site: https://the-internet.herokuapp.com/

### Run web tests (default)

```bash
mvn test

Run web tests explicitly
Bash

mvn test -Dtestng.groups=web
Mobile tests (Wikipedia Android)
Prerequisites:

Android Studio + Emulator (или реальное устройство)
Appium Server running on http://127.0.0.1:4723
Wikipedia app installed (или укажите путь к APK в config.properties)
Run mobile tests
Bash

mvn test -Dtestng.groups=mobile
Config
src/test/resources/config.properties
Можно переопределять любой параметр через -D, например:

Bash

mvn test -Dtestng.groups=web -Dweb.headless=true
text
