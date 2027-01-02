package locatorspackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class HandlingDynamicTableUsingCss
{
    public static void main(String[] args) {

        try
        {
            WebDriver driver = new ChromeDriver();

            driver.manage().window().maximize();

            driver.get("https://vinothqaacademy.com/webtable/");

            Thread.sleep(4000);

            List<WebElement> allNames = driver.findElements(By.cssSelector("table#myTable>tbody>tr>td:nth-child(2)"));

            int count=1;

            for(WebElement name : allNames)
            {
                if (!name.getText().equals("Chris Evans"))
                {
                    count+=1;
                }else
                {
                  String dept= driver.findElement(By.cssSelector("table#myTable>tbody>tr:nth-child("+count+")>td:nth-child(6)")).getText();

                    System.out.println("The Department is ===> "+dept);

                    break;

                }
            }


        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

    }
}
