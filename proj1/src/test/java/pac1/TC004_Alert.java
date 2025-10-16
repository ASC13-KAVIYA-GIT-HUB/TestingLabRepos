package pac1;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC004_Alert {
	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		
		driver.findElement(By.name("proceed")).click();
		
		Alert simplealert= driver.switchTo().alert();
		
		System.out.println("message is :"+simplealert.getText());
		simplealert.accept();
		
		driver.get("https://letcode.in/alert");
		driver.findElement(By.id("confirm")).click();
		Alert promptalert=driver.switchTo().alert();
		
		System.out.println("message is: "+promptalert.getText());
		promptalert.sendKeys("Pooja");
		promptalert.accept();
		
	}

}