package com.july.selenium.practice;

import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.*;

import io.github.bonigarcia.wdm.WebDriverManager;
import net.bytebuddy.utility.dispatcher.JavaDispatcher.Instance;

public class PageLoadTimeOut {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		//driver.manage().timeouts().pageLoadTimeout(5,TimeUnit.SECONDS);
		//driver.manage().timeouts().pageLoadTimeout(5, TimeUnit.SECONDS);
		//driver.manage().timeouts().pageLoadTimeout(-5,TimeUnit.SECONDS);
		driver.manage().window().maximize();

		Instant startNow = Instant.now();

		System.out.println(startNow.toString());

		driver.get("https://www.google.com/");

		Instant endNow = Instant.now();
		System.out.println(endNow.toString());

		Duration duration= Duration.between(startNow, endNow);

		System.out.println(duration.toMillis());











	}

}
