import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class login {
  public static void main(String[] args) {
	  WebDriver driver = new ChromeDriver();
	  driver.manage().timeouts().implicitlyWait(Duration.ofMillis(5));
	  
	  driver.get("https://practicetestautomation.com/practice-test-login/");
	  
	  String title = driver.getTitle();
	  System.out.println("The Title is :" + title);
	 
	  WebElement textBox = driver.findElement(By.id("username"));
	  textBox.sendKeys("student");
	  
	  //WebElement PasswordField = driver.findElement(By.id("#password"));
	  //PasswordField.sendKeys("Password123");
	  
	  driver.findElement(By.id("password")).sendKeys("Password123");
	  
	  driver.findElement(By.xpath("//*[@id=\"submit\"]")).click();
	  
	  String currentUrl = driver.getCurrentUrl();
	  if(currentUrl.contains("practicetestautomation.com/logged-in-successfully/")) {
		  System.out.println("\"✅ URL verification passed!\"");
	  }
	  else {
		  System.out.println("\"❌ URL verification Failed!\"");
	  }
	  
	  String BodyText = driver.findElement(By.xpath("//*[@id=\"loop-container\"]/div/article/div[2]/p[1]")).getText();
	  System.out.println(BodyText);
	  
	  String ButtonFieldText = driver.findElement(By.xpath("//*[@id=\"loop-container\"]/div/article/div[2]/div/div/div/a")).getText();
	  System.out.println(ButtonFieldText);
	  
	  String ButtonText = ButtonFieldText.toLowerCase();
	  if (ButtonText.equals("log out") || ButtonText.equals("logout"))  {
		  System.out.println("Logout Button Shows Sucessfully");
	  }
	  else {
		  System.out.println("You are trap There is No Logout Button");
	  }
	  
	  
driver.quit();	  
}
}
