package naukri;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Register {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(
				"https://www.naukri.com/registration/createAccount?othersrcp=19717&gclsrc=aw.ds&&utm_source=google&utm_medium=cpc&utm_campaign=Brand_Adj_Exact_India&gad_source=1&gad_campaignid=23417087918&gbraid=0AAAAADLp3cHGm1adCVMPcaB45UUoelQBN&gclid=Cj0KCQiA4eHLBhCzARIsAJ2NZoLNNt-T8oty6nvX0C2XdSA9oYoDw4D_WRjpot8J13eez5L9aVkaXGUaAig8EALw_wcB");

		driver.findElement(By.id("name")).sendKeys("Bhakti Jagtap");
		driver.findElement(By.id("email")).sendKeys("bhaktijagtap@gmail.com");
		driver.findElement(By.id("password")).sendKeys("Bhakti@1123");
		driver.findElement(By.id("mobile")).sendKeys("9999992222");
		driver.findElement(By.className("main-3")).click();
		driver.findElement(By.xpath("//input[@type='button']"));
		
		WebElement sendWordFile = driver.findElement(By.xpath("//input[@type='file']"));
		sendWordFile.sendKeys("C:\\Users\\ACER\\OneDrive\\Desktop\\EY-GDS\\Bhakti Jagtap Resume.pdf");
		
		
		
	}
}
