package locatorspackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingIdLocators
{
    public static void main(String[] args) {

        try
        {
            WebDriver driver = new ChromeDriver();

            driver.manage().window().maximize();

            driver.get("https://www.amazon.in/");

            Thread.sleep(2000);

            driver.findElement(By.id("twotabsearchtextbox")).sendKeys("HotWheels BMW");

            Thread.sleep(2000);

            driver.findElement(By.id("nav-search-submit-button")).click();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

    }
}
