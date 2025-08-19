package com.july.selenium.practice;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.*;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestWindowsHandle {

	public static void main(String[] args) throws Exception {

		WebDriverManager.chromedriver().setup();

		//		System.setProperty("webdriver.chromne.driver","./supporter/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.hyrtutorials.com/p/window-handles-practice.html");
		String parentWindow = driver.getWindowHandle();
		System.out.print("ParentWindows:" + parentWindow + driver.getTitle());
		driver.findElement(By.id("newWindowBtn")).click();
		Set<String> windowHandles = driver.getWindowHandles();

		for(String windows : windowHandles) {
			if(!windows.equals(parentWindow)) {
				driver.switchTo().window(windows);
				driver.manage().window().maximize();
				driver.findElement(By.id("firstName")).sendKeys("Nallam");
				Thread.sleep(3000);
				driver.close();
				Thread.sleep(3000);


			}
			//System.out.println(windows + driver.getTitle());

		}
		driver.switchTo().window(parentWindow);
		driver.findElement(By.id("name")).sendKeys("Hyr tutorial");





	}

}
