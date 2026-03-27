package UtilityClass;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropAssign1 {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demoapps.qspiders.com/ui/dragDrop?sublist=0");

        Thread.sleep(1000);

        Actions actions = new Actions(driver);
        
        WebElement dragMe = driver.findElement(
                By.xpath("//div[text()='Drag Me']")
        );

       
        actions.clickAndHold(dragMe)
               .moveByOffset(-321, -117) 
               .release()
               .perform();

    }
}