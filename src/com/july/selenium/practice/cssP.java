package com.july.selenium.practice;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class cssP {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(3,TimeUnit.MILLISECONDS);//
		driver.get("https://www.instagram.com/");
		
		driver.findElement(By.xpath("//input[@aria-label='Phone number, username, or email']")).sendKeys("sai_nallam096");
		driver.findElement(By.cssSelector("input[aria-label='Password']")).sendKeys("N@vya09618");
		driver.findElement(By.cssSelector("button[type='submit']")).click();
		
//		Thread.sleep(3000);//
		
		//driver.findElement(By.xpath("//button[text()='Save info']")).click();
		
		driver.findElement(By.xpath("//span[text()='Home']")).click();
	}

}

