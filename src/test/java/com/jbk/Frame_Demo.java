package com.jbk;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Frame_Demo {
	WebDriver driver;

	@BeforeClass
	void setup() {
		driver = new ChromeDriver();
		// driver.get("https://demo.automationtesting.in/Frames.html");
		driver.navigate().to("https://demo.automationtesting.in/Frames.html");

	}

	@AfterClass
	void tearDown() {
		// driver.quit();
	}

	@Test
	void testframe() {

		// driver.switchTo().frame(0);
		driver.switchTo().frame("singleframe");
		driver.findElement(By.xpath("/html/body/section/div/div/div/input")).sendKeys("Welcome");

		// System.out.println(driver.getTitle());
		driver.switchTo().defaultContent();
		driver.switchTo().parentFrame();
		System.out.println(driver.findElement(By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/h1")).getText());

	}
}
