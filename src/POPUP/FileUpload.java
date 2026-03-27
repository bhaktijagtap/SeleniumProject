package POPUP;
 
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.ilovepdf.com/word_to_pdf");
		//Thread.sleep(3000);
		WebElement sendWordFile = driver.findElement(By.xpath("//input[@type='file']"));
		sendWordFile.sendKeys("C:\\Bhakti Jagtap Resume.docx");
		
		
		

	}

}
