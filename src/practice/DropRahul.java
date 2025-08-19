package practice;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DropRahul {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver	 =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.manage().timeouts().implicitlyWait(2, TimeUnit.SECONDS);
		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
		driver.findElement(By.xpath("//td[@class='mapbg'] // a[@value='BHO']")).click();
		driver.findElement(By.xpath("//td[@class='mapbg'] // a[@value='GOI']")).click();
		driver.findElement(By.xpath("//div[@id='ui-datepicker-div'] //td[(contains(@data-month, '5'))]/a[text()='13']")).click();

	}

}
