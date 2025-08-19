package com.july.selenium.practice;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class XpathPrac2 {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		WebDriverManager.chromedriver().setup();

		//System.setProperty("webdriver.chromne.driver","./supporter/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.hyrtutorials.com/p/add-padding-to-containers.html");
		Thread.sleep(3000);
		WebElement element1 =driver.findElement(By.xpa
				th("//a[text()='Sign in']"));
		
		highlights(driver,element1);
//		//a[contains(text(),"Sign in")]
//		//div[contains(@class ,'signin')]
//		//a[starts-with(text(),'Sign')]
//		(//table[@id="contactList"]/tbody/tr)[last()]
//		(//table[@id="contactList"]/tbody/tr)[position()=2]
		
		
//		(//label[text()="Email"]/following-sibling::input[@type="text"]) -
//		(//td[text()="Maria Anders"]/preceding-sibling::td/child::input)


	}
	public  static void  highlights(WebDriver driver, WebElement element) {
		JavascriptExecutor js =(JavascriptExecutor) driver;
		js.executeScript("arguments[0].style.border='3px solid red'",element);
		
	}


}
