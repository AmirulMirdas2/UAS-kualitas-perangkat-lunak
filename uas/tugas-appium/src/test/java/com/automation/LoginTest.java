package com.automation;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class LoginTest {

    private AndroidDriver driver;
    private WebDriverWait wait;

    @BeforeClass
    public void setUp() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName("emulator-5554");
        options.setApp("C:\\Users\\ASUS\\Documents\\semester 6\\kpl\\uas\\tugas_login\\build\\app\\outputs\\flutter-apk\\app-debug.apk");
        options.setAppPackage("com.example.tugas_login");
        options.setAppActivity("com.example.tugas_login.MainActivity");
        options.setAutomationName("UiAutomator2");
        options.setNoReset(false);
        options.setCapability("appWaitActivity", "*");
        options.setCapability("appWaitDuration", 30000);

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    }

    @Test(priority = 1)
    public void testLoginBerhasil() throws InterruptedException {
        // Tunggu app loading
        Thread.sleep(5000);

        // Temukan dan klik email field dulu untuk fokus, lalu isi
        WebElement emailField = driver.findElement(By.xpath("//*[@resource-id='email_field']"));
        emailField.click();
        Thread.sleep(500);
        emailField.sendKeys("user@test.com");
        Thread.sleep(500);

        // Sembunyikan keyboard sebelum pindah ke field berikutnya
        try { driver.hideKeyboard(); } catch (Exception e) { /* abaikan jika keyboard sudah tersembunyi */ }
        Thread.sleep(500);

        // Temukan dan klik password field dulu untuk fokus, lalu isi
        WebElement passwordField = driver.findElement(By.xpath("//*[@resource-id='password_field']"));
        passwordField.click();
        Thread.sleep(500);
        passwordField.sendKeys("123456");
        Thread.sleep(500);

        // Sembunyikan keyboard sebelum klik tombol
        try { driver.hideKeyboard(); } catch (Exception e) { /* abaikan jika keyboard sudah tersembunyi */ }
        Thread.sleep(1000);

        // Klik tombol login
        WebElement loginButton = driver.findElement(By.xpath("//*[@resource-id='login_button']//android.widget.Button"));
        loginButton.click();

        Thread.sleep(3000);

        // Tunggu success_text muncul maksimal 15 detik
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement successText = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@resource-id='success_text']"))
        );

        // Assert success_text ditampilkan
        Assert.assertTrue(successText.isDisplayed(), "Text 'Login Berhasil!' harus ditampilkan");
        System.out.println("TC01 - testLoginBerhasil: PASSED");
    }

    @Test(priority = 2, dependsOnMethods = "testLoginBerhasil")
    public void testLogout() throws InterruptedException {
        Thread.sleep(2000);

        // Klik tombol logout
        WebElement logoutButton = driver.findElement(By.xpath("//*[@resource-id='logout_button']//android.widget.Button"));
        logoutButton.click();

        Thread.sleep(2000);

        // Tunggu login_button muncul kembali maksimal 10 detik
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement loginButton = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@resource-id='login_button']"))
        );

        // Assert login_button ditampilkan (artinya sudah kembali ke halaman login)
        Assert.assertTrue(loginButton.isDisplayed(), "Tombol Login harus ditampilkan setelah logout");
        System.out.println("TC02 - testLogout: PASSED");
    }

    @Test(priority = 3)
    public void testLoginGagal() throws InterruptedException {
        Thread.sleep(2000);

        // Temukan email field, klik untuk fokus, clear, lalu isi
        WebElement emailField = driver.findElement(By.xpath("//*[@resource-id='email_field']"));
        emailField.click();
        Thread.sleep(500);
        emailField.clear();
        Thread.sleep(500);
        emailField.sendKeys("user@test.com");
        Thread.sleep(500);

        // Sembunyikan keyboard sebelum pindah ke field berikutnya
        try { driver.hideKeyboard(); } catch (Exception e) { /* abaikan */ }
        Thread.sleep(500);

        // Temukan password field, klik untuk fokus, clear, lalu isi password salah
        WebElement passwordField = driver.findElement(By.xpath("//*[@resource-id='password_field']"));
        passwordField.click();
        Thread.sleep(500);
        passwordField.clear();
        Thread.sleep(500);
        passwordField.sendKeys("passwordsalah");
        Thread.sleep(500);

        // Sembunyikan keyboard sebelum klik tombol
        try { driver.hideKeyboard(); } catch (Exception e) { /* abaikan */ }
        Thread.sleep(1000);

        // Klik tombol login
        WebElement loginButton = driver.findElement(By.xpath("//*[@resource-id='login_button']//android.widget.Button"));
        loginButton.click();

        Thread.sleep(2000);

        // Tunggu error_text muncul maksimal 10 detik
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement errorText = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@resource-id='error_text']"))
        );

        // Assert error_text ditampilkan
        Assert.assertTrue(errorText.isDisplayed(), "Text error harus ditampilkan saat login gagal");
        System.out.println("TC03 - testLoginGagal: PASSED");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
