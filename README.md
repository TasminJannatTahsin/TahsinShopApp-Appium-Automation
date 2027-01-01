# TahsinShopApp Mobile Test Automation

Automated tests for [TahsinShopApp](https://github.com/TasminJannatTahsin/ecommerce-demo-android-TahsinShopApp), a demo Android e-commerce app, written with Appium, Java and TestNG.

## End-to-End Test Scenario

1. Register a new user
2. Check the success message and that the home page opens
3. Add a product to the cart
4. Increase the quantity and check the total price
5. Check out with a delivery address
6. Check that the order appears in **My orders**

## Feature Tests

| Test | What it checks |
|---|---|
| About us | The About us page |
| Search | Searching for a product |
| Search with no result | A search that finds no product |
| Sorting | Sorting the products |
| Stock out | The stock out message |
| Account page | The Account page |

The full shopping flow is covered by the end-to-end test above.

## Tools

- Java (JavaSE 1.8)
- Appium
- TestNG
- Maven
- Extent Reports
- Eclipse IDE

## Project Structure

```
Mobile_App_Automation_with_Appium
├── src
│   ├── main/java
│   │   ├── Base/base.java
│   │   ├── listeners/TestListener.java
│   │   └── Pages
│   │       ├── RegistrationPage.java
│   │       └── ShopPage.java
│   └── test/java
│       └── Test
│           ├── EndToEndTest.java
│           └── FeatureTest.java
├── Report/ExtentReport.html
├── Screenshots/
├── pom.xml
└── testng.xml
```

The project follows the **Page Object Model**: screen actions are kept in page classes, separate from the tests.

## Test Report

An Extent Report is saved at `Report/ExtentReport.html`. Download it and open it in a browser. Test screenshots are in the `Screenshots` folder.

## Prerequisites

- JDK and Maven support in your IDE
- Android Studio with an emulator
- Appium server with the UiAutomator2 driver
- TestNG plugin for Eclipse

## How to Run

1. Clone this repository.
2. In Eclipse, choose **File > Import > Maven > Existing Maven Projects**.
3. Start the Android emulator.
4. Start the Appium server.
5. Check the device and app settings in `base.java`.
6. Right-click `testng.xml` and choose **Run As > TestNG Suite**.

## Apk of TahsinShopApp
https://github.com/TasminJannatTahsin/TahsinShopApp-Appium-Automation/releases/tag/v1.0

## Author

Tasmin Jannat Tahsin
Aspiring SQA Engineer
