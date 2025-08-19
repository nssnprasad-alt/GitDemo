package practice;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoSuggest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver 		=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(3, TimeUnit.SECONDS);
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.findElement(By.id("autosuggest")).sendKeys("rus");
		  List<WebElement> options   =driver.findElements(By.xpath("//li[@class='ui-menu-item']"));
		  
		  for(WebElement option:options) {
			  if(option.getText().equalsIgnoreCase("Russian Federation")) {
				  option.click();
				  break;
			  }
		  }

	}

}
