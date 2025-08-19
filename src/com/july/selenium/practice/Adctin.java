package com.july.selenium.practice;

import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Adctin {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
       WebDriver driver  = new ChromeDriver();

       driver.get("https://adactinhotelapp.com/");
       driver.manage().window().maximize();
       System.out.println(driver.getTitle());
       System.out.println(driver.getCurrentUrl());
       driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
       String Window =driver.getWindowHandle();
       driver.findElement(By.xpath("//img[@src='img/google-play.png']")).click();
       Set<String> Windows  = driver.getWindowHandles();
       for(String Winds: Windows){
    	   if(!Winds.equals(Window)) {
    		   driver.switchTo().window(Winds);
    	   }
       }
       System.out.println(driver.getTitle());
       System.out.println(driver.getCurrentUrl());
       driver.findElement(By.xpath("//input[@name='q']")).sendKeys("Nallam");
       driver.findElement(By.xpath("//input[@type='submit']")).click();
       

	}

}
