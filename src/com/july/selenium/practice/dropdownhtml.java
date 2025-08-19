package com.july.selenium.practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class dropdownhtml {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.drive","./supporters/chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html");
		Thread.sleep(3000);
		WebElement coursesel = driver.findElement(By.id("course"));
		Select coursedropdown = new Select(coursesel);
		List<WebElement> coursedropoptions =coursedropdown.getOptions();
		for (WebElement options:coursedropoptions) {
			System.out.println(options.getText());
		}
		
		coursedropdown.selectByIndex(0);
		Thread.sleep(3000);
		coursedropdown.selectByValue("net");
		Thread.sleep(3000);
		coursedropdown.selectByVisibleText("Javascr");
		Thread.sleep(3000);

	}

}
