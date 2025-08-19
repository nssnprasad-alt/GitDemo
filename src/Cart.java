import java.util.List;
import java.util.concurrent.TimeUnit;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


public class Cart {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver  driver  =new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(3, TimeUnit.SECONDS);
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		driver.manage().window().maximize();
		List<WebElement> options	=driver.findElements(By.xpath("//h4[@class='product-name']"));

		for(int i=0; i<options.size(); i++ ) {
			String Name   =	options.get(i).getText();

			if(Name.contains("Cucumber ")) {

				driver.findElements(By.xpath("//button[text()='ADD TO CART']")).get(i).click();
			}

		}
		driver.findElement(By.xpath("//img[@src='https://rahulshettyacademy.com/seleniumPractise/images/bag.png']")).click();
		driver.findElement(By.xpath("//button[text()='PROCEED TO CHECKOUT']")).click();
		driver.findElement(By.xpath("//input[@class='promoCode']")).sendKeys("rahulshettyacademy");
		driver.findElement(By.xpath("//button[text()='Apply']")).click();
		driver.findElement(By.xpath("//button[text()='Place Order']")).click();
		
        WebElement dropdownElement = driver.findElement(By.xpath("//select"));

		
		Select sel    =new Select(dropdownElement);
		sel.selectByVisibleText("India");
		driver.findElement(By.xpath("//input[@type='checkbox']")).click();
		driver.findElement(By.xpath("//button[text()='Proceed']")).click();
		
		
		
		System.out.println(driver.getTitle());
		
		

	}

}
