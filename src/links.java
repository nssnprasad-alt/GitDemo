import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class links {
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		//1. Give me the count links on the page.
		//a
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\navya\\OneDrive\\Documents\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.get("http://qaclickacademy.com/practice.php");
		System.out.println(driver.findElements(By.tagName("a")).size());
		//WebElement footer = driver.findElements(By.tagName("a")).size();
		
		WebElement footerdriver= driver.findElement(By.id("gf-BIG"));
		
		System.out.println(footerdriver.findElements(By.tagName("a")).size());
		
		
		WebElement coloumdriver=footerdriver.findElement(By.xpath("//table/tbody/tr/td[1]/ul"));
		System.out.println(coloumdriver.findElements(By.tagName("a")).size());
		
		for(int i=1;i<coloumdriver.findElements(By.tagName("a")).size();i++)
			
		{
			String keyp=Keys.chord(Keys.CONTROL,Keys.ENTER);
			coloumdriver.findElements(By.tagName("a")).get(i).sendKeys(keyp);
			
			Thread.sleep(5000);
			
		} // opens all the tabs
		Set<String> abc= driver.getWindowHandles();
		Iterator<String> it=abc.iterator();
		
		while(it.hasNext())
		{
			driver.switchTo().window(it.next());
			System.out.println(driver.getTitle());
  



}
		
		
		
		

	}

}
