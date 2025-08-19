package com.july.selenium.practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MouseActions {

	public static void main(String[] args)throws Exception {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.drive","./supporters/chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/admin/viewJobTitleList");
		


	}

}
