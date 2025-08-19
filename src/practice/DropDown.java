package practice;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class DropDown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver	 =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		WebElement drop    =driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));

		Select   dropDw   =new Select(drop);
		dropDw.selectByVisibleText("USD");
		System.out.println(dropDw.getFirstSelectedOption().getText());
		
		dropDw.selectByValue("AED");
		System.out.println(dropDw.getFirstSelectedOption().getText());
		
		dropDw.selectByIndex(1);
		System.out.println(dropDw.getFirstSelectedOption().getText());


		
		

	}

}
