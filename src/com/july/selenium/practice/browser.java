package com.july.selenium.practice;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class browser {
	

	public static void main(String[] args)throws Exception {
		// TODO Auto-generated method stubS
		System.setProperty("webdriver.chrome.driver", "./supporter/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://github.com/login");
		WebElement userNameText=driver.findElement(By.id("login_field"));
		if(userNameText.isDisplayed()) {
			if(userNameText.isEnabled()) {
				userNameText.sendKeys("HYR");
				Thread.sleep(3000);
				String enteredText = userNameText.getAttribute("value");
				System.out.println(enteredText);
				Thread.sleep(3000);
				userNameText.clear();
				

			}
			else
				System.out.println("Username textbox is not enabled");

		}
		else
			System.out.println("Username textbox is not display");



	}
}

