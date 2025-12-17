package com.jbk;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Asert_Demo {

	WebDriver driver;

	@BeforeClass
	void setup() {
		driver = new ChromeDriver();
		driver.navigate().to("https://demo.automationtesting.in/Alerts.html");
	}

	@AfterClass
	void tearDown() {
		// driver.quit();
	}

	@Test
	void testAlert() throws InterruptedException {
		driver.findElement(By.xpath("//*[@id=\"OKTab\"]/button")).click();
		Alert al = driver.switchTo().alert();
		Thread.sleep(5000);
		//to press ok button
		al.accept();
		//to press cancel button
	   // al.dismiss();
	    
	    //to pass the value in a text which is available in alert popus
	    //al.sendKeys("JBK");
	    
	    //to get the text form alert popups
	    //al.getText();

	}
}