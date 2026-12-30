package locatorspackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingCssWithContainsInYouTube
{
    public static void main(String[] args) {

        try
        {
            WebDriver driver = new ChromeDriver();

            driver.manage().window().maximize();

            driver.get("https://www.youtube.com/");

            Thread.sleep(2000);

            driver.findElement(By.cssSelector("input[class$='title']"))
                    .sendKeys("dude orchestral suite");

            Thread.sleep(2000);

            driver.findElement(By.cssSelector("button[class*='SearchButton']"))
                    .click();

            Thread.sleep(2000);

            driver.findElement(By.cssSelector("a[href^='/watch?v=CdwNrYUVs9Q&list=RDCdwNrYUVs9Q&start_radio=1'][aria-label*='Dude – Orchestral Suite']"))
                    .click();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

    }
}
