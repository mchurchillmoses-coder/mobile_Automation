package mobileAutomation;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class CalculatorTest {

    public static void main(String[] args) throws MalformedURLException {

        URL url = new URL("http://127.0.0.1:4723");

        AndroidDriver driver = new AndroidDriver(url, new UiAutomator2Options()
                .setPlatformName("Android")
                .setDeviceName("Vivo S2 FE")
                .setAutomationName("UiAutomator2")
                .setAppPackage("com.vivo.calculator")
                .setAppActivity("com.android.bbkcalculator.Calculator")
                .setNoReset(true));

        System.out.println("Calc App launched successfully");

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        driver.findElement(AppiumBy.xpath("//android.view.View[@resource-id='com.vivo.calculator:id/digit_2']")).click();
        driver.findElement(AppiumBy.accessibilityId("Add")).click();
        driver.findElement(AppiumBy.xpath("//android.view.View[@resource-id='com.vivo.calculator:id/digit_2']")).click();
        driver.findElement(AppiumBy.accessibilityId("Equals")).click();

        // Replace this locator with the real result id from Appium Inspector
        String text = driver.findElement(
                AppiumBy.xpath("//android.widget.TextView[@resource-id='com.vivo.calculator:id/result']")).getText();
        System.out.println("Result shown: " + text);

        if (text.trim().equals("4")) {
            System.out.println("Calc Correct");
        } else {
            System.out.println("Calc Not Correct");
        }

        driver.quit();//ds
    }//fjj
}