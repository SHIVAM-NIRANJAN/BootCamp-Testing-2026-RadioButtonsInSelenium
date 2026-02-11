package com.coforge.radioButton;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import com.coforge.utility.Helper;

public class RadioButtonDemo {
	public WebDriver driver;
	@Test
	
	public void TestDemoRadioButton() throws Exception {
		driver = Helper.startBrowser("Edge");
		driver.navigate().to("https://testautomationpractice.blogspot.com/");
		driver.findElement(By.xpath("//input[@id='male']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='female']")).click();
		Thread.sleep(2000);
		driver.quit();
		
	}

}
