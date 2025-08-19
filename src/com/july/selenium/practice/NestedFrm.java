package com.july.selenium.practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class NestedFrm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.hyrtutorials.com/p/frames-practice.html");
		driver.findElement(By.id("name")).sendKeys("Nallam");
		driver.switchTo().frame("frm3");
		driver.switchTo().frame("frm1");
		Select cFrm2 = new Select(driver.findElement(By.id("selectnav2")));
		cFrm2.selectByVisibleText("Contact");
		driver.switchTo().parentFrame();
		driver.switchTo().frame("frm2");
		driver.findElement(By.id("firstName")).sendKeys("Nallam");
		
		

	}

}
