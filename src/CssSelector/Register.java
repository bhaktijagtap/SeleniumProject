package CssSelector;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Register {
  public static void main(String[] args) throws InterruptedException {

	
	ChromeDriver driver = new ChromeDriver();
	
	driver.manage().window().maximize();
	
	driver.get("https://demowebshop.tricentis.com/");
	
	driver.findElement(By.cssSelector("a[href='/register']")).click();
	
	driver.findElement(By.cssSelector("input#gender-female")).click();
	
	driver.findElement(By.cssSelector("input#FirstName"))
     .sendKeys("Bhakti");
	
	driver.findElement(By.cssSelector("input#LastName"))
    .sendKeys("Jagtap");
	
	driver.findElement(By.cssSelector("input#Email"))
    .sendKeys("itsbhaktij@gmail.com");
	
	driver.findElement(By.cssSelector("input#Password"))
    .sendKeys("Bhakti@123");
	
	driver.findElement(By.cssSelector("input#ConfirmPassword"))
    .sendKeys("Bhakti@123");
	
	driver.findElement(By.cssSelector("input#register-button"))
    .sendKeys("Bhakti@123");
	
	Thread.sleep(5000);
	
	driver.quit();
		
	
 } 
	
}

