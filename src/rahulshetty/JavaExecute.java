package rahulshetty;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaExecute {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		try {

			WebDriver driver	=new ChromeDriver();
			driver.get("https://www.browserstack.com/guide/selenium-scroll-tutorial");
			driver.manage().window().maximize();
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("window.scrollBy(0,500)");
			Thread.sleep(3000);
			js.executeScript("document.querySelector(\"div[role='region']\").scrollTop=500");

		}
		
		catch(Exception e) {
			System.out.println("Jai thush");
			
		}

	}

}
