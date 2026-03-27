package POPUP;
import org.openqa.selenium.By;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Simple_ALert {
     public static void main(String[] args) throws InterruptedException {

         WebDriver driver = new ChromeDriver();
         driver.manage().window().maximize();
         driver.get("https://demo.automationtesting.in/Alerts.html");

        
         driver.findElement(By.xpath("//button[contains(text(),'click the button to display an  alert box:')]")).click();
         Alert alert1 = driver.switchTo().alert();
         System.out.println("Alert1 Text: " + alert1.getText());
         alert1.accept();  
         Thread.sleep(2000);

        
         driver.findElement(By.xpath("//a[text()='Alert with OK & Cancel ']")).click();
         driver.findElement(By.xpath("//button[contains(text(),'click the button to display a confirm box')]")).click();
         Alert alert2 = driver.switchTo().alert();
         System.out.println("Alert2 Text: " + alert2.getText());
         alert2.accept();  
         Thread.sleep(2000);

         
         driver.findElement(By.xpath("//a[text()='Alert with Textbox ']")).click();
         driver.findElement(By.xpath("//button[contains(text(),'click the button to demonstrate the prompt box')]")).click();
         Alert alert3 = driver.switchTo().alert();
         alert3.sendKeys("piyu");
         System.out.println("Alert3 Text: " + alert3.getText());
         alert3.accept();  
         Thread.sleep(2000);

         driver.close();
     }
 }