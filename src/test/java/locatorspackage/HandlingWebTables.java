package locatorspackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingWebTables
{
    public static void main(String[] args) {


        try
        {
            WebDriver driver = new ChromeDriver();

            driver.manage().window().maximize();

            driver.get("https://demoqa.com/webtables");

            Thread.sleep(4000);

            driver.findElement(By.cssSelector("button#addNewRecordButton"))
                    .click();

            Thread.sleep(1000);

            driver.findElement(By.cssSelector("input[placeholder='First Name']"))
                    .sendKeys("John");

            Thread.sleep(1000);

            driver.findElement(By.cssSelector("input[placeholder='Last Name']"))
                    .sendKeys("Wick");

            Thread.sleep(1000);

            driver.findElement(By.cssSelector("input#userEmail"))
                    .sendKeys("babayaga@gmail.com");

            Thread.sleep(1000);

            driver.findElement(By.cssSelector("input#age"))
                    .sendKeys("50");

            Thread.sleep(1000);

            driver.findElement(By.cssSelector("input#salary"))
                    .sendKeys("100000");

            Thread.sleep(1000);

            driver.findElement(By.cssSelector("input#department"))
                    .sendKeys("SDET");

            Thread.sleep(1000);

            driver.findElement(By.cssSelector("button#submit"))
                    .click();

            Thread.sleep(4000);

            driver.findElement(By.cssSelector("table[class$='table-bordered table-hover']>tbody>tr:last-child>td:last-child span[id*='delete-record']"))
                    .click();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

    }
}
