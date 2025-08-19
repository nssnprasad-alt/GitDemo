package rahulshetty;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Overall {

	public static void main(String[] args) {
		// TODO Auto-generated method stub



		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(3, TimeUnit.SECONDS);

		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.getTitle();
		driver.manage().window().maximize();
		driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1")).click();
		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
		driver.findElement(By.xpath("//div[@id='glsctl00_mainContent_ddl_originStation1_CTNR']//a[@value='GOI']")).click();
		driver.findElement(By.xpath("//div[@id='glsctl00_mainContent_ddl_destinationStation1_CTNR']//a[@value='DEL']")).click();
		driver.findElement(By.xpath("//div[@id='ui-datepicker-div']//td[not(@data-month=\"4\")]/a[text()='14']")).click();
		driver.findElement(By.id("ctl00_mainContent_view_date2")).click();
		driver.findElement(By.xpath("//div[@id='ui-datepicker-div']//td[not(@data-month=\"4\")]/a[text()='17']")).click();
		driver.findElement(By.id("divpaxinfo")).click();

		for(int i=0; i<4; i++) {

			driver.findElement(By.id("hrefIncAdt")).click();
		}
		for(int j=0; j<=2; j++) {
			driver.findElement(By.id("hrefIncInf")).click();
		}

		driver.findElement(By.id("btnclosepaxoption")).click();

		WebElement   element  =driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));

		Select select	=new Select(element);
		select.selectByValue("AED");

		driver.findElement(By.id("ctl00_mainContent_chk_friendsandfamily")).click();
		driver.findElement(By.xpath("//input[@value='Search']")).click();
//		driver.switchTo().alert().getText();
//		driver.switchTo().alert().accept();
//		driver.quit();
		
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		







	}

}
