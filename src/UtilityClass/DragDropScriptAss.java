package UtilityClass;


 
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragDropScriptAss {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demoapps.qspiders.com/dragDrop");

        Actions act = new Actions(driver);

        /*--------------------------------------------------
         1) Default drag the element to TOP LEFT CORNER
        --------------------------------------------------*/
        WebElement dragElement = driver.findElement(By.id("dragElement"));
        act.dragAndDropBy(dragElement, -200, -200).perform();
        Thread.sleep(2000);

        /*--------------------------------------------------
         2) Drag position – Mobile Accessories & Laptop Accessories
        --------------------------------------------------*/
        driver.findElement(By.xpath("//a[text()='Drag Position']")).click();
        Thread.sleep(2000);

        WebElement mobile = driver.findElement(By.xpath("//div[text()='Mobile Accessories']"));
        WebElement laptop = driver.findElement(By.xpath("//div[text()='Laptop Accessories']"));

        WebElement mobileDrop = driver.findElement(By.id("mobileDrop"));
        WebElement laptopDrop = driver.findElement(By.id("laptopDrop"));

        act.dragAndDrop(mobile, mobileDrop).perform();
        Thread.sleep(1500);

        act.dragAndDrop(laptop, laptopDrop).perform();
        Thread.sleep(2000);

        /*--------------------------------------------------
         3) Drag MULTIPLE elements one by one
        --------------------------------------------------*/
        driver.findElement(By.xpath("//a[text()='Drag Multiple']")).click();
        Thread.sleep(2000);

        WebElement item1 = driver.findElement(By.xpath("//div[text()='Mobile Charger']"));
        WebElement item2 = driver.findElement(By.xpath("//div[text()='Laptop Charger']"));
        WebElement item3 = driver.findElement(By.xpath("//div[text()='USB Cable']"));

        WebElement dropArea = driver.findElement(By.id("dropArea"));

        act.dragAndDrop(item1, dropArea).perform();
        Thread.sleep(1000);

        act.dragAndDrop(item2, dropArea).perform();
        Thread.sleep(1000);

        act.dragAndDrop(item3, dropArea).perform();
        Thread.sleep(2000);

        driver.quit();
    }
}

