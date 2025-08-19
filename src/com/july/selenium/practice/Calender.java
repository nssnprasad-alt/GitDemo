package com.july.selenium.practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Calender {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int day =15;

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.hyrtutorials.com/p/calendar-practice.html");

		//		driver.findElement(By.id("first_date_picker")).click();
		//		driver.findElement(By.xpath("//div[@id='ui-datepicker-div']//a[text()="+day+"]")).click();

		//		second_date_picker
		driver.findElement(By.id("second_date_picker")).click();
		driver.findElement(By.xpath("//div[@id='ui-datepicker-div']//td[not(contains(@class,' ui-datepicker-other-month '))]/a[text()=31]")).click();
	}

}
