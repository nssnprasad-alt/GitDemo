package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

//import io.github.bonigarcia.wdm.webdriver.WebDriverBrowser;

public class Adactin {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getWindowHandle());
//		driver.findElement(By.xpath("//img[contains(@src,\"img/ios\")]")).click();
		driver.findElement(By.linkText("Forgot Password?")).click();
		System.out.println(driver.getTitle());
		driver.navigate().back();
		driver.navigate().to("https://www.facebook.com/");
		System.out.println(driver.getTitle());
		
		System.out.println(driver.getTitle());
		driver.
		
		
		
//		System.out.println(driver.getWindowHandles());
//		System.out.println(driver.getTitle());
//		System.out.println(driver.getCurrentUrl());
////		Thread.sleep(3000);
//		driver.quit();
	

	}

}
