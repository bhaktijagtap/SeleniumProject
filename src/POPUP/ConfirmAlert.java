package POPUP;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConfirmAlert {

	   public static void main(String[] args) throws InterruptedException {

	         WebDriver driver = new ChromeDriver();
	         driver.manage().window().maximize();
	         driver.get("https://demo.automationtesting.in/Alerts.html");

	        
	         driver.findElement(By.xpath("//a[text()='Alert with OK & Cancel ']")).click();
	         driver.findElement(By.xpath("//button[contains(text(),'click the button to display a confirm box')]")).click();
	         Alert alert2 = driver.switchTo().alert();
	         System.out.println("Alert2 Text: " + alert2.getText());
	         alert2.accept();  
	         Thread.sleep(2000);
	   }
}
