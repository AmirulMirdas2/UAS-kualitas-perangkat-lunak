package com.automation;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class LoginTest {

    AndroidDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setUp() throws MalformedURLException, InterruptedException {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName("emulator-5554");
        options.setApp("C:\\Users\\ASUS\\Documents\\semester 6\\kpl\\aplikasi_login\\build\\app\\outputs\\flutter-apk\\app-debug.apk");
        options.setAppPackage("com.example.aplikasi_login");
        options.setAppActivity("com.example.aplikasi_login.MainActivity");
        options.setNoReset(false);
        options.setAutomationName("UiAutomator2");
        options.setCapability("appWaitActivity", "*");
        options.setCapability("appWaitDuration", 60000);

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        // Tunggu Flutter app selesai render
        Thread.sleep(5000);
    }

    @Test(priority = 1)
    public void testLoginBerhasil() throws Exception {
        WebElement emailField = wait.until(
            ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("emailField")));
        WebElement passwordField = driver.findElement(AppiumBy.accessibilityId("passwordField"));
        WebElement loginButton = driver.findElement(AppiumBy.accessibilityId("loginButton"));

        emailField.click();
        emailField.sendKeys("user@test.com");

        passwordField.click();
        passwordField.sendKeys("123456");

        loginButton.click();

        WebElement successText = wait.until(
            ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("successText")));
        Assert.assertTrue(successText.isDisplayed(), "Halaman beranda tidak muncul!");
    }

    @Test(priority = 2, dependsOnMethods = "testLoginBerhasil")
    public void testLogout() throws Exception {
        WebElement logoutButton = wait.until(
            ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("logoutButton")));
        logoutButton.click();

        WebElement loginButton = wait.until(
            ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("loginButton")));
        Assert.assertTrue(loginButton.isDisplayed(), "Tombol login tidak muncul setelah logout!");
    }

    @Test(priority = 3)
    public void testLoginGagal() throws Exception {
        WebElement emailField = wait.until(
            ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("emailField")));
        WebElement passwordField = driver.findElement(AppiumBy.accessibilityId("passwordField"));
        WebElement loginButton = driver.findElement(AppiumBy.accessibilityId("loginButton"));

        emailField.click();
        emailField.sendKeys("user@test.com");

        passwordField.click();
        passwordField.sendKeys("salah123");

        loginButton.click();

        WebElement errorMsg = wait.until(
            ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("errorMsg")));
        Assert.assertTrue(errorMsg.isDisplayed(), "Pesan error tidak muncul!");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}