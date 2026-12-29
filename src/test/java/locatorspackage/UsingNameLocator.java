package locatorspackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingNameLocator
{
    public static void main(String[] args) {

        try
        {
            WebDriver driver = new ChromeDriver();

            driver.manage().window().maximize();

            driver.get("https://www.facebook.com/");

            Thread.sleep(2000);

            driver.findElement(By.name("email")).sendKeys("dummyMail@gmail.com");

            Thread.sleep(2000);

            driver.findElement(By.name("pass")).sendKeys("Password@1234");
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

    }
}
