//write a program using selelnium web driver to count no of radio buttons
//in easemytrip and also print text of raio button


package com.coforge.radioButton;


import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import com.coforge.utility.Helper;


public class radioButtonsDemo {
	public WebDriver driver;
	@Test
	
	public void TestDemoRadioButton() throws Exception {
		driver = Helper.startBrowser("Chrome");
		driver.navigate().to("https://www.easemytrip.com/flights.html?utm_campaign=788997081&utm_source=g_c&utm_medium=cpc&utm_term=e_easemytrip&adgroupid=39319940377&gad_source=1&gad_campaignid=788997081&gbraid=0AAAAADo_0-imWLXt50Lq7S2KTDwlmn8AE&gclid=EAIaIQobChMI9t3rjKW_kgMVx6NmAh1f9SNAEAAYASAAEgJgy_D_BwE");
		driver.findElement(By.xpath("//label[normalize-space()='Defence Forces']//span[@class='checkmark_df']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//label[normalize-space()='Students']//span[contains(@class,'checkmark_df')]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//label[normalize-space()='Senior Citizens']//span[contains(@class,'checkmark_df')]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//label[normalize-space()='Doctors Nurses']//span[contains(@class,'checkmark_df')]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[contains(@class,'_htsrch')]//span[contains(@class,'checkmark_df')]")).click();
		
		
		List<WebElement> radioButtons = driver.findElements(By.xpath("//input[@type='radio']"));
		System.out.println("Toatl radio buttons = " + radioButtons.size());
		
		List<WebElement> radioLabels = driver.findElements(By.xpath("//label[contains(@class,'custom-radio')]"));
		for(WebElement label : radioLabels) {
			System.out.println(label.getText());
		}
		 
		
		driver.quit();
	}
}
