package POPUP;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Calender_Popup {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Datepicker.html");
	    
		driver.findElement(By.id("datepicker2")).sendKeys("01/28/2026");
		driver.findElement(By.className("col-xs-1")).click();
		driver.findElement(By.cssSelector(".ul-state-default.ul-stage-hightlight")).click();
	}

}
