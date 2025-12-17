package com.jbk;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Window_Demo {

    WebDriver driver;

    @BeforeClass
    void setup() {
        driver = new ChromeDriver();
        driver.get("https://www.flipkart.com/");
    }

    @AfterClass
    void tearDown() {
        // driver.quit();
    }

    @Test
    void testWidow() {

        String parentWindowId = driver.getWindowHandle();
        System.out.println("Parent Window ID: " + parentWindowId);

        // Click link (opens new window/tab)
        driver.findElement(By.linkText("Myntra")).click();

        // Get all window ids
        Set<String> allWindowIds = driver.getWindowHandles();

        // Convert Set to List
        List<String> windowIds = new ArrayList<>(allWindowIds);

        // Switch to child window
        driver.switchTo().window(windowIds.get(1));

        driver.findElement(
            By.xpath("//input[@class='desktop-searchBar']")
        ).sendKeys("shoes for men");

        // Switch back to parent window
        driver.switchTo().window(windowIds.get(0));

        System.out.println("Parent Window Title: " + driver.getTitle());
    }
}
