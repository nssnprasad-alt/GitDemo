package practice;

import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.*;

public class DynamicSearch {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
//		String name = "India";//

		WebDriver driver =new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.manage().window().maximize();
		//	     driver.manage().timeouts().implicitlyWait(3, TimeUnit.SECONDS);
		driver.findElement(By.xpath("//input[@id='autosuggest']")).sendKeys("ind");
		Thread.sleep(3000);
		List<WebElement> options = driver.findElements(By.xpath("//ul[@id='ui-id-1']/li/a"));

		for(WebElement option:options) {

			if(option.getText().equalsIgnoreCase("india"))
			{

				option.click();
				break;+
			}

		}
		// Optional: Retrieve and print the selected country from the input field
        String selectedCountry = driver.findElement(By.id("autosuggest")).getAttribute("value");
        
        // This will print 'India' if it's selected
        System.out.println("Selected country: " + selectedCountry);

        // Close the browser
//        driver.quit();

	}

}
