package assignemnets;

import java.util.Scanner;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class SwitchBrowser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("Please Enter Broswer Name");
		Scanner scan	=new Scanner(System.in);
		String browser =scan.nextLine();

		switch(browser) {

		case "chrome":
			new ChromeDriver();
			break;
		case "firefox":
			new FirefoxDriver();
			break;
		case "edge":
			new EdgeDriver();
			break;
			
		default:
			System.out.println("Invalid browser");

		}




	}

}
