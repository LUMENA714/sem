package com.example.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class FlipkartTest {

    WebDriver driver;

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.flipkart.com");

        // Close popup if present
        try {
            driver.findElement(By.xpath("//button[text()='✕']")).click();
        } catch (Exception e) {
            System.out.println("Popup not present");
        }
    }

    // ✅ TC01 - Verify page title
    @Test(priority = 1)
    public void TC01_verifyTitle() {
        String title = driver.getTitle();
        System.out.println("Title: " + title);
        Assert.assertTrue(title.length() > 0);
    }

    // ✅ TC02 - Verify URL
    @Test(priority = 2)
    public void TC02_verifyURL() {
        String url = driver.getCurrentUrl();
        System.out.println("URL: " + url);
        Assert.assertTrue(url.contains("flipkart"));
    }

    // ✅ TC03 - Verify search box
    @Test(priority = 3)
    public void TC03_verifySearchBox() {
        boolean isDisplayed = driver.findElement(By.name("q")).isDisplayed();
        Assert.assertTrue(isDisplayed);
    }

    // ✅ TC04 - Verify page source contains keyword
    @Test(priority = 4)
    public void TC04_verifyPageSource() {
        String pageSource = driver.getPageSource();
        Assert.assertTrue(pageSource.toLowerCase().contains("flipkart"));
    }

    // ✅ TC05 - Verify logo presence (safe locator)
    @Test(priority = 5)
    public void TC05_verifyLogo() {
        boolean logoPresent = driver.findElements(By.xpath("//img[contains(@alt,'Flipkart')]")).size() > 0;
        Assert.assertTrue(logoPresent);
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}