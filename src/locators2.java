import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;

public class locators2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		String name="rahul";
		//System.setProperty("webdriver.chrome.driver","C:\\Users\\navya\\OneDrive\\Documents\\chromedriver.exe");
		//WebDriver driver = new ChromeDriver();
		System.setProperty("webdriver.gecho.driver","C:\\Users\\navya\\OneDrive\\Documents\\FirefoxDriver.exe");
		WebDriver driver = new FirefoxDriver();
		String password = getPassword(driver);
		
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		driver.findElement(By.id("inputUsername")).sendKeys(name);
		driver.findElement(By.name("inputPassword")).sendKeys(password);
		driver.findElement(By.xpath("//label[@for='chkboxTwo']")).click();
		driver.findElement(By.className("signInBtn")).click();
		Thread.sleep(2000);
		driver.findElement(By.tagName("p")).getText();
		System.out.println(driver.findElement(By.tagName("p")).getText());
		Assert.assertEquals(driver.findElement(By.tagName("p")).getText(), "You are successfully logged in.");
		driver.findElement(By.xpath("//div/h2")).getText();
		System.out.println(driver.findElement(By.xpath("//div/h2")).getText());
		Assert.assertEquals(driver.findElement(By.xpath("//div/h2")).getText(), "Hello " + name +",");
		driver.findElement(By.xpath("//button[text()='Log Out']")).click();
		

	}
	
	public static String getPassword(WebDriver driver) throws InterruptedException
	// public void getpasword(class object)
	{
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.linkText("Forgot your password?")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
		//driver.findElement(By.className("reset-pwd-btn")).click();
		//driver.findElement(By.cssSelector("form p")).getText();
		String passwordText =(driver.findElement(By.cssSelector("form p")).getText());
		//Please use temporary password 'rahulshettyacademy' to Login.
		String[] pwdArray1 = passwordText.split("'");
		//String[] pwdArray2 = pwdArray1[1].split("'");
		//System.out.println(pwdArray2[1]);
		String password = pwdArray1[1].split("'")[0];
		return password;
		
		
		
		
		
		
	}
	
	

}
