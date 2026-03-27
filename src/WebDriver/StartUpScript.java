package WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;

public class StartUpScript {
	
	public static void main(String[] args) {
		
		// open the browser
		ChromeDriver driver = new ChromeDriver();
		// MAXIMIZE THE BROWSER
		driver.manage().window().maximize();
		// enter  into demo web shop page
		driver.get("https://demowebshop.tricentis.com/");
		// close the browser
		driver.close();
		
	}

}
