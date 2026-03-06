package Practice_Programs;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.*;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ActionsClassUseCases extends brokenLinksFind{
			
		public static void main(String[] args) {
			
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.rapidtables.com/tools/notepad.html");
		
		
	
		
		//click tab
		Actions act = new Actions(driver);
		act.sendKeys("halabaleya").perform();

		act.sendKeys(Keys.TAB).perform();
		act.sendKeys("halabaleya").perform();
		act.sendKeys(Keys.ENTER).perform();
				
		

		//Sleep called from parent clas
		brokenLinksFind.SleepingForFewSeconds(10);
		
		//closes webdriver
		driver.quit();
	
		
		
		
		
		
		
}

}
