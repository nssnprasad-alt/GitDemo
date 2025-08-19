package com.july.selenium.practice;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.*;

public class ExceSwitch {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver =new ChromeDriver();
		driver.get("https://www.hyrtutorials.com/p/window-handles-practice.html");
		driver.manage().window().maximize();

		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));

		String parentWind = driver.getWindowHandle();
		System.out.println(driver.getWindowHandle());
		System.out.println(driver.getTitle());
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.id("newWindowBtn")));
		driver.findElement(By.id("newWindowBtn")).click();
		Set<String> windows = driver.getWindowHandles();

		for(String window:windows) {

			if(!window.equals(parentWind)) {

				driver.switchTo().window(window);
				driver.manage().window().maximize();

				wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.id("firstName")));

			}

		}

		driver.findElement(By.id("firstName")).sendKeys("Nallam");
		driver.findElement(By.id("lastName")).sendKeys("Nallam");
		driver.findElement(By.id("femalerb")).click();
		driver.findElement(By.id("registerbtn")).click();
		driver.findElement(By.xpath("//label[text()='Registration is Successful']")).getText();
		driver.findElement(By.linkText("Click here to navigate to the home page")).click();

		Thread.sleep(3000);


		driver.quit();//
	}

}
