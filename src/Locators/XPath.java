package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class XPath {
	
    public static void main(String[] args) {
		
        ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		//driver.findElement(By.xpath("/html/body/div[4]/div/div/div[2]/div/ul/li[1]/a"));
		
		driver.findElement(By.xpath("/html/body/div[5]/div/div/div/div/ul/li[1]/a"));
    }
 
}
