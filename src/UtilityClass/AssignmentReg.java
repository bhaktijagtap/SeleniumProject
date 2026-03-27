package UtilityClass;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class AssignmentReg {
		 

		 public static void main(String[] args) throws InterruptedException {
		  ChromeDriver driver = new ChromeDriver();
		  driver.manage().window().maximize();
		  driver.get("https://demowebshop.tricentis.com/");
		  Actions act = new Actions(driver);
		  act.keyDown(Keys.TAB).perform();
		  Thread.sleep(2000);
		  act.keyDown(Keys.TAB).perform();
		  Thread.sleep(2000);
		  act.keyDown(Keys.ENTER).perform();
		  Thread.sleep(2000);
		  WebElement gender = driver.findElement(By.id("gender-female"));
		  act.sendKeys(gender).perform();
		  WebElement firstname = driver.findElement(By.id("FirstName"));
		  act.sendKeys(firstname, "Bhakti").perform();
		  WebElement lastname = driver.findElement(By.id("LastName"));
		  act.sendKeys(lastname, "Jagtap").perform();
		  WebElement email = driver.findElement(By.id("Email"));
		  act.sendKeys(email, "itsbhaktij@gmail.com").perform();
		  Thread.sleep(2000);
		  WebElement password = driver.findElement(By.id("Password"));
		  act.sendKeys(password,"Bhakti@123" ).perform();
		  WebElement cp = driver.findElement(By.id("ConfirmPassword"));
		  act.sendKeys(cp, "Bhakti@123").perform();
		  WebElement register = driver.findElement(By.id("register-button"));
		  act.click(register).perform();
		  Thread.sleep(2000);
		  driver.close();
		  		  
		 }

}

/*1. write a script for dws website
open the browser
maximize
enter into dws page
 click register link
fill all the details of register form
click reggister button
close the browser [ don't use any webelement & its methods]*/
