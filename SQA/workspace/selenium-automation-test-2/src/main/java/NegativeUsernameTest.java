
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NegativeUsernameTest {
  public static void main(String[] args) {
	  WebDriver driver = new ChromeDriver();
	  driver.manage().timeouts().implicitlyWait(Duration.ofMillis(5));
	  
	  driver.get("https://practicetestautomation.com/practice-test-login/");
	  
	  String title = driver.getTitle();
	  System.out.println("The Title is :" + title);
	 
	  WebElement textBox = driver.findElement(By.id("username"));
	  textBox.sendKeys("incorrectUser");
	  
	    //	  WebElement PasswordField = driver.findElement(By.id("#password"));
	    //	  PasswordField.sendKeys("Password123");
	  
	  driver.findElement(By.id("password")).sendKeys("Password1234");
	  
	  driver.findElement(By.xpath("//*[@id=\"submit\"]")).click();
	  
		//	  String currentUrl = driver.getCurrentUrl();
		//	  if(currentUrl.contains("practicetestautomation.com/logged-in-successfully/")) {
		//		  System.out.println("\"✅ URL verification passed!\"");
		//	  }
		//	  else {
		//		  System.out.println("\"❌ URL verification Failed!\"");
		//	  }
	  
	  String BodyText = driver.findElement(By.tagName("body")).getText();
	  	//	  System.out.println(BodyText);
	  
	  if (BodyText.contains("Your username is invalid!") ) {
		    System.out.println("Invalid login Your username is invalid!");
		} 
	  else if(BodyText.contains("Your password is invalid!")) {
		  System.out.println("Invalid login Your Your password is invalid!");
	  }
	  else if(BodyText.contains("Your username is invalid!") || BodyText.contains("Your password is invalid!")) {
		  System.out.println("Invalid login Your username & password Both invalid!");
	  }
	  else {
			
		    System.out.println("❌ No invalid login message found!");
		}
	  
driver.quit();	  
}
}
