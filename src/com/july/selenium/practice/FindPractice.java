package com.july.selenium.practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindPractice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
	WebElement links= driver.findElement(By.xpath("//div[text()='Make Money with Us']/parent::div"));
	List<WebElement> allLinks = links.findElements(By.tagName("a"));
	for (int i=0; i<allLinks.size(); i++) {
		System.out.println(allLinks.get(i).getText());
	}

	

	}

}
