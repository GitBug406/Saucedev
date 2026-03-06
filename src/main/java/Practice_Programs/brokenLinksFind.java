package Practice_Programs;

import io.github.bonigarcia.wdm.*;

import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;

public class brokenLinksFind{
	
	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("http://www.saucedemo.com");
		
		
		//select userfield & clear
		driver.findElement(By.xpath("//input[@placeholder=\"Username\"]")).clear();
		// fill username
		driver.findElement(By.xpath("//input[@placeholder=\"Username\"]")).sendKeys("standard_user");
		
		//select password & clear
		 driver.findElement(By.xpath("//input[@placeholder=\"Password\"]")).clear();
		 // fill password
		 driver.findElement(By.xpath("//input[@placeholder=\"Password\"]")).sendKeys("secret_sauce");
				
								
		 // Click login button
		 driver.findElement(By.xpath("//input[@type=\"submit\"]")).click();
			
		System.out.println("Title of Page after Login is : " + driver.getTitle());
		
		//capture/store all linkson page 
		 List<WebElement> Stored_Links = driver.findElements(By.xpath("//a[@href]"));
		 
		 int Count = 1;
		 for(WebElement X : Stored_Links) {
			 System.out.println(Count + " Link is  : "  + X.getAttribute("href"));
				Count++;
			 }
		 
	System.out.println((Count-1) + "  :  is the number of total Link found on the page ");

	
		
			
			//Sleep
			SleepingForFewSeconds(10);
			
			//closes webdriver
			driver.quit();
		
		
	}
	
	
	 //halt execution for 10 sec
	public static void SleepingForFewSeconds(int InSeconds) {
		int MilliSeconds = InSeconds*1000;
			try {Thread.sleep(MilliSeconds);}
		    catch (InterruptedException e) {e.printStackTrace();}
			 	}
	
	
	
}