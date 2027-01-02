package locatorspackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class FetchingDynamicTableDataUsingCssSelector
{
    public static void main(String[] args) {

        try
        {
            WebDriver driver = new ChromeDriver();

            driver.manage().window().maximize();

            driver.get("https://vinothqaacademy.com/webtable/");

            Thread.sleep(6000);

            List <WebElement> allHeaders = driver.findElements(By.cssSelector("table#myTable>thead th"));

            int nameCount=1;
            int deptCount=1;

            for(int i=0;i<allHeaders.size();i++)
            {
                String value = allHeaders.get(i).getText();

                if (value.equals("Name"))
                {
                    nameCount += i;
                }
                else if (value.equals("Department"))
                {
                    deptCount +=i;
                }
            }


            int rowNum=1;

            List<WebElement> allNames = driver.findElements(By.cssSelector("table#myTable>tbody>tr>td:nth-child("+nameCount+")"));

            for(int i=0;i<allNames.size();i++)
            {
                if (allNames.get(i).getText().equals("Chris Evans"))
                {
                    rowNum+=i;
                }
            }

           String deptName = driver.findElement(By.cssSelector("table#myTable>tbody>tr:nth-child("+rowNum+")>td:nth-child("+deptCount+")")).getText();

            System.out.println(deptName);
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

    }
}
