package practice;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.Instant;

import org.openqa.selenium.*;

public class PageLoad {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5));
		Instant start  =Instant.now();
		System.out.println(start.toString());

		driver.get("https://www.youtube.com/");
		Instant end =Instant.now();
		System.out.println(end.toString());
		wait.until(ExpectedConditions.e)

		Duration duration=Duration.between(start, end);
		System.out.println(duration.getSeconds());

	}

}
