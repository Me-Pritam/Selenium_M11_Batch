package locatorspackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingCssSelectorInYouTube
{
    public static void main(String[] args) {

        try
        {
            WebDriver driver = new ChromeDriver();

            driver.manage().window().maximize();

            driver.get("https://www.youtube.com/");

            Thread.sleep(2000);

            driver.findElement(By.cssSelector("input[name='search_query']"))
                    .sendKeys("The wild theme");

            Thread.sleep(2000);

            driver.findElement(By.cssSelector("button[aria-label='Search'][title='Search']"))
                    .click();

            Thread.sleep(2000);

            driver.findElement(By.cssSelector("a[title='The Wild Theme']"))
                    .click();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

    }
}
