package UtilityClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class ReadEmailDetails extends Base {
 public static void main(String[] args) throws InterruptedException {
  preCondition();
  preCondition();
  login();
  WebElement gender = driver.findElement(By.className("[name = 'Gender']"));
  System.out.println(gender.getText());
  WebElement firstname = driver.findElement(By.cssSelector("#FirstName"));
  System.out.println(firstname.getText());
  WebElement lastname = driver.findElement(By.cssSelector("#LastName"));
  System.out.println(lastname.getText());
  WebElement email = driver.findElement(By.cssSelector("#Email"));
  System.out.println(email.getText());
  logout();
  postCondition();
  
 }

}