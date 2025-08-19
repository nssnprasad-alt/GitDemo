import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
public class Funday {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		String name="rahul";
		System.setProperty("webdriver.chrome.driver","C:\\Users\\navya\\OneDrive\\Documents\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		String password = getPassword(driver);
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		//driver.manage().window().fullscreen();
		driver.findElement(By.id("inputUsername")).sendKeys(name);
		driver.findElement(By.cssSelector("input[name='inputPassword']")).sendKeys(password);
		driver.findElement(By.id("chkboxTwo")).click();
		driver.findElement(By.cssSelector("button[class='submit signInBtn']")).click();
	    //System.out.println(driver.findElement(By.cssSelector("p.error")).getText());
	    //driver.findElement(By.xpath("//div/a")).click();
	    //Thread.sleep(3000);
	    //driver.findElement(By.cssSelector("button[class='reset-pwd-btn']")).click();
	    //System.out.println(driver.findElement(By.className("infoMsg")).getText());
	    //driver.findElement(By.className("go-to-login-btn")).click();
	    //Thread.sleep(3000);
	    //driver.findElement(By.id("inputUsername")).sendKeys(name);
		//driver.findElement(By.cssSelector("input[name='inputPassword']")).sendKeys(password);
		//driver.findElement(By.cssSelector("button[class='submit signInBtn']")).click();
		
		
	}
	
	public static String getPassword(WebDriver driver) throws InterruptedException
	{
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.xpath("//div/a")).click();
		Thread.sleep(3000);
		driver.findElement(By.cssSelector("button[class='reset-pwd-btn']")).click();
		String passwordText=(driver.findElement(By.className("infoMsg")).getText());
		String[] array1= passwordText.split("'");
		String password= array1[1].split("'")[0];
		return password;
		
		
	}
}
