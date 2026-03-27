package JavaScript_Executor;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickOnDiasableElement {                        //ORACLE - performing downloading
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.oracle.com/in/java/technologies/downloads/");
		Thread.sleep(2000);
		WebElement web = driver.findElement(By.linkText("jdk-17.0.18_linux-aarch64_bin.tar.gz"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		js.executeScript("arguments[0].scrollToView(false)",web);
		Thread.sleep(2000);
		web.click();
		Thread.sleep(2000);
		WebElement disableElement = driver.findElement(By.linkText("Download jdk-17.0.18_linux-aarch64_bin.tar.gz"));
		js.executeScript("arguments[0].click()", disableElement);
		
		
	}

}
