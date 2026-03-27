package Child_Popup;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SwitchNewTabComplete {

    public static void main(String[] args) throws InterruptedException, IOException {

        // Dynamic screenshot name
        String date = LocalDateTime.now().toString().replaceAll(":", "-");
        String dynamicName = "DWS_" + date;

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // Open DWS
        driver.get("https://demowebshop.tricentis.com/");

        String parentWindow = driver.getWindowHandle();

        // Scroll Down
        driver.findElement(By.tagName("body")).sendKeys(Keys.END);

        // Click Social Media Links
        driver.findElement(By.xpath("//a[text()='Facebook']")).click();
        driver.findElement(By.xpath("//a[text()='Twitter']")).click();
        driver.findElement(By.xpath("//a[text()='YouTube']")).click();
        driver.findElement(By.xpath("//a[text()='Google+']")).click();

        // Get all window handles
        Set<String> allWindows = driver.getWindowHandles();

        for (String window : allWindows) {

            driver.switchTo().window(window);
            String url = driver.getCurrentUrl();

            // FACEBOOK
            if (url.contains("facebook")) {

                wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("email")));
                driver.findElement(By.name("email")).sendKeys("test@gmail.com");
                driver.findElement(By.name("pass")).sendKeys("123456");
            }

            // TWITTER
            else if (url.contains("twitter")) {

                try {
                    wait.until(ExpectedConditions.elementToBeClickable(
                            By.xpath("//span[text()='Create account']"))).click();
                } catch (Exception e) {
                    System.out.println("Twitter blocked automation.");
                }
            }

            // YOUTUBE
            else if (url.contains("youtube")) {

                wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("search_query")));
                driver.findElement(By.name("search_query")).sendKeys("CarryMinati");
                driver.findElement(By.name("search_query")).submit();
            }

            // GOOGLE
            else if (url.contains("google")) {

                wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("q")));
                driver.findElement(By.name("q")).sendKeys("Technical Suneja");
                driver.findElement(By.name("q")).submit();
            }
        }

        // Switch back to parent DWS page
        driver.switchTo().window(parentWindow);

        // Wait for Demo Web Shop Logo
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@class='header-logo']/a/img")));

        // Take screenshot of ONLY Demo Web Shop Logo
        WebElement logo = driver.findElement(
                By.xpath("//div[@class='header-logo']/a/img"));

        File src = logo.getScreenshotAs(OutputType.FILE);
        File dest = new File("C:\\Automation\\" + dynamicName + ".png");

        FileHandler.copy(src, dest);

        System.out.println("Logo Screenshot Saved Successfully!");

        // Close all browsers
        driver.quit();
    }
}
