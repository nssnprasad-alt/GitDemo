package com.july.selenium.practice;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.*;

public class Frames {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.hyrtutorials.com/p/frames-practice.html");
		driver.findElement(By.id("name")).sendKeys("Nallam");
		driver.switchTo().frame("frm1");
		Select cFrame = new Select(driver.findElement(By.id("course")));
		cFrame.selectByVisibleText("Python");
		driver.switchTo().defaultContent();
		driver.findElement(By.id("name")).clear();
		driver.findElement(By.id("name")).sendKeys("OG");
		driver.switchTo().frame("frm2");

		Select cFrm2 = new Select(driver.findElement(By.id("selectnav2")));
		cFrm2.selectByVisibleText("Home");
		driver.switchTo().defaultContent();
		driver.findElement(By.id("name")).clear();
		driver.findElement(By.id("name")).sendKeys("Navya Nallam");
		
		




	}

}
