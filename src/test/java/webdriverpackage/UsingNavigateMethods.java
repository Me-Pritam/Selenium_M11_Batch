package webdriverpackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.net.URL;

public class UsingNavigateMethods
{
    public static void main(String[] args) {

        try
        {
            WebDriver driver = new ChromeDriver();

            driver.manage().window().maximize();

            driver.get("https://tgsrtc.telangana.gov.in/");

            Thread.sleep(2000);

            driver.navigate().back();

            Thread.sleep(2000);

            driver.navigate().forward();

            Thread.sleep(2000);

            driver.navigate().refresh();

            Thread.sleep(2000);

            driver.navigate().to("https://pminternship.mca.gov.in/login/");

            Thread.sleep(2000);

            driver.navigate().to(new URL("https://www.irctc.co.in/nget/train-search"));
        }
        catch (Exception e)
        {
            e.printStackTrace();

        }

    }
}
