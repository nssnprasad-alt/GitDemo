package com.july.selenium.practice;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ActioPrac {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver  = new ChromeDriver();

		driver.get("https://vinothqaacademy.com/mouse-event/");
		driver.manage().window().maximize();
		Actions  action =new Actions(driver);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//		driver.manage().timeouts().implicitlyWait(, TimeUnit.SECONDS);


		//		action
		//		moveToElement(driver.findElement(By.xpath("//a[text()='Free YouTube Courses'][1]"))).perform();
		driver.findElement(By.xpath("//input[@id='textbox']")).sendKeys("Nallam");
		driver.getTitle();
//		action
//		.doubleClick(driver.findElement(By.xpath("//input[@id='textbox']"))).perform();
		action
		.contextClick(driver.findElement(By.xpath("//button[@id='rightclick']"))).perform();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Alert Popup']")));
		driver.findElement(By.xpath("//a[text()='Alert Popup']")).click();
		
		driver.getTitle();

		


	}

}
