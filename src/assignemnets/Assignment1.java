package assignemnets;

import org.openqa.selenium.chrome.ChromeDriver;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.*;

public class Assignment1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver =new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/login");
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		driver.getTitle();
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys("tomsmith");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("SuperSecretPassword!");

		// Using click WebElement method
		driver.findElement(By.xpath("//i")).click(); 
		// Using Submit WebElement method
		//		driver.findElement(By.xpath("//input[@id='password']")).submit();

		//		driver.switchTo().alert().dismiss();
		//		Thread.sleep(3000);

		System.out.println(driver.findElement(By.xpath("//div[@class='flash success']")).getText());
		System.out.println(driver.findElement(By.xpath("//div[@class='flash success']")).getCssValue("border-color"));

		driver.findElement(By.xpath("//i[text()=' Logout']")).click();
		System.out.println(driver.findElement(By.xpath("//div[@id='flash']")).getText());





















































































	}

}
