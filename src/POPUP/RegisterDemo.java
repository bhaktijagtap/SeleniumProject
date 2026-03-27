package POPUP;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RegisterDemo {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Register.html");

		Thread.sleep(2000);

		driver.findElement(By.cssSelector("input[placeholder='First Name']")).sendKeys("Bhakti");

		driver.findElement(By.cssSelector("input[placeholder='Last Name']")).sendKeys("Jagtap");

		driver.findElement(By.cssSelector("textarea[ng-model='Adress")).sendKeys("Pune");

		driver.findElement(By.cssSelector("input[ng-model='EmailAdress']")).sendKeys("bhaktij@gmail.com");

		driver.findElement(By.cssSelector("input[ng-model='Phone']")).sendKeys("9090902121");

		//gender
		driver.findElement(By.cssSelector("input[value='FeMale'")).click();

		//hobbies
		driver.findElement(By.id("checkbox1")).click();

		driver.findElement(By.id("checkbox2")).click();

		driver.findElement(By.cssSelector("select[ng-model='Skill']"));

		//skill
	    driver.findElement(By.id("Skills"));//selectByVisibleText("Java");
	    
	    driver.findElement(By.cssSelector("option[value='Java']")).click();
	     //select country
	   driver.findElement(By.cssSelector("select[ng-model='country']"));//countries
	    
	   driver.findElement(By.cssSelector("span[title='India']")).click();
	    
	    // select year
	    driver.findElement(By.id("yearbox")); //
	    
	    driver.findElement(By.cssSelector("option[value='2002']")).click();
	    
	    //month
	    driver.findElement(By.cssSelector("select[placeholder='Month']"));
	    
	    driver.findElement(By.cssSelector("option[value='August']")).click();
	    
	    //day
	    driver.findElement(By.id("daybox"));
	    
	    driver.findElement(By.cssSelector("option[value='22']")).click();
	    
	    
	    
	    
	    driver.findElement(By.id("firstpassword")).sendKeys("Bhakti@123");
	    
	    driver.findElement(By.id("secondpassword")).sendKeys("Bhakti@123");
	    
	    driver.findElement(By.id("imagesrc")).click(); //C:\Users\ACER\Downloads)
		
		 	}

}
