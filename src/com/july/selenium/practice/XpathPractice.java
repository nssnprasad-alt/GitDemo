package com.july.selenium.practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


import io.github.bonigarcia.wdm.WebDriverManager;

public class XpathPractice {


	public static void main(String[] args)throws Exception {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();

		//System.setProperty("webdriver.chromne.driver","./supporter/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		//		driver.get("https://www.facebook.com/");
		//		driver.findElement(By.xpath("//input[@name='email']")).sendKeys("Nallam");
		//		driver.findElement(By.xpath("//input[@placeholder=\"Password\"]")).sendKeys("Nallam096");
		//		driver.findElement(By.xpath("//button[@type='submit']")).click();

		//		driver.get("https://www.instagram.com/");
		//		driver.findElement(By.xpath("//input[@maxlength >=\"75\"]")).sendKeys("N@vya096");
		//		driver.findElement(By.xpath("//input[@type=\"password\"]")).sendKeys("Navya096");
		//		driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
		//		Thread.sleep(3000);
		//		String practice = driver.findElement(By.xpath("//div[@class=\"xkmlbd1 xvs91rp xd4r4e8 x1anpbxc x11gldyt xyorhqc x11hdunq x2b8uid\"]")).getText();
		//		
		//		System.out.println(practice);

		//		Conditional Staments
		driver.get("https://www.hyrtutorials.com/p/add-padding-to-containers.html");
		//
		//		List<WebElement> element = driver.findElements(By.xpath("//input[@maxlength>=15 or @name = \"name\"]"));
		//		System.out.println(element.size());
		//
		//		List<WebElement>  element1 = driver.findElements(By.xpath("//input[@maxlength>=15 and @name = \"name\"]"));
		//		System.out.println(element1.size());

		//		List<WebElement>  element2 = driver.findElements(By.xpath("//input[not(@maxlength=10)]"));
		//		System.out.println(element2.size());

		// Indexes- Xpath

		 WebElement element3 = driver.findElement(By.xpath("(//table[@id=\"contactList\"]/tbody/tr/td)[2]"));
		 highlightElement(driver,element3);
		 
		 





		

	} 

		public  static void  highlightElement(WebDriver driver, WebElement element) {
			JavascriptExecutor js =(JavascriptExecutor) driver;
			js.executeScript("arguments[0].style.border='3px solid red'",element);
			
		}



}
