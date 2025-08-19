package com.july.selenium.practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AlertConfirm {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		//		WebDriverManager.chromedriver().setup();
		//System.setProperty("webdriver.chrome.driver", "./supporter/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.hyrtutorials.com/p/alertsdemo.html");

		//		System.out.println(driver.findElement(By.id("output")).getText()); // Alert Box
		//		driver.findElement(By.id("alertBox")).click();
		//		System.out.println(driver.switchTo().alert().getText());
		//		driver.switchTo().alert().accept();
		//		System.out.println(driver.findElement(By.id("output")).getText());




//		System.out.println(driver.getTitle());
//		driver.findElement(By.xpath("//button[text() ='Click me']")).click();
//		System.out.println(driver.switchTo().alert().getText());
//		driver.switchTo().alert().accept();
//		System.out.println(driver.findElement(By.xpath("//div[text()='You selected alert popup']")).getText());
//		
//		driver.quit();
		
		System.out.println(driver.getTitle());
		
		driver.findElement(By.id("confirmBox")).click();
		(driver.switchTo().alert().getText());
		
		
		



		//		

		/*
		System.out.println(driver.findElement(By.id("output")).getText());   //confirm Box
		driver.findElement(By.id("confirmBox")).click();
		System.out.println(driver.switchTo().alert().getText());
		driver.switchTo().alert().accept();
		System.out.println(driver.findElement(By.id("output")).getText());
		driver.findElement(By.id("confirmBox")).click();
		driver.switchTo().alert().dismiss();
		System.out.println(driver.findElement(By.id("output")).getText());
		 */

		//		System.out.println(driver.findElement(By.id("output")).getText());
		//		driver.findElement(By.id("promptBox")).click();
		//		System.out.println(driver.switchTo().alert().getText());
		//		driver.switchTo().alert().sendKeys("HYR");
		//		driver.switchTo().alert().accept();
		//		Thread.sleep(3000);
		//		System.out.println(driver.findElement(By.id("output")).getText());
		//		driver.findElement(By.id("promptBox")).click();
		//		driver.switchTo().alert().dismiss();
		//		System.out.println(driver.findElement(By.id("output")).getText());



	}
}