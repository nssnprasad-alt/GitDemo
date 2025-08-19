package assignemnets;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignement2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver =new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		driver.findElement(By.linkText("Create new account")).click();

		WebElement select  = driver.findElement(By.xpath("//select[@id='day']"));
		Select dropdwd =new Select(select);
		dropdwd.selectByVisibleText("29");

		WebElement selec  = driver.findElement(By.xpath("//select[@id='month']"));
		Select dropdnm =new Select(selec);
		dropdnm.selectByVisibleText("Sep");
		
		WebElement sele  = driver.findElement(By.xpath("//select[@id='year']"));
		Select dropdny =new Select(sele);
		dropdny.selectByVisibleText("1999");





	}

}
