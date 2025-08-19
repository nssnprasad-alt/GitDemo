import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.WebDriver;

public class SeliniumSunday {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//ChromeDriver driver = new ChromeDriver();
		//Chrome driver.exe--> Chrome browser
		
		//System.setProperty("webdriver.chrome.driver","C:\\Users\\navya\\OneDrive\\Documents\\chromedriver.exe");
		//WebDriver driver = new ChromeDriver();
		
		//Firefox launch
		//gecho driver 
		//System.setProperty("webdriver.gecho.driver","C:\\Users\\navya\\OneDrive\\Documents\\FirefoxDriver.exe");
		//WebDriver driver = new FirefoxDriver();
		//Edge
		System.setProperty("webdriver.edge.driver", "C:\\Users\\navya\\OneDrive\\Documents\\msedgedriver.exe");
		WebDriver driver = new EdgeDriver();
		
		
		driver.get("https://www.facebook.com");
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		driver.close();
		driver.quit();

	}

}
