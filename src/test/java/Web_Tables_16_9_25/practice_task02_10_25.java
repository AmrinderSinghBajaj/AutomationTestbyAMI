package Web_Tables_16_9_25;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class practice_task02_10_25 
{
public static void main(String[] args) throws InterruptedException {
    
    WebDriver driver =new ChromeDriver();
    driver.get("https://blazedemo.com/");
    


    driver.manage().window().maximize();

     WebElement drop = driver.findElement(By.xpath("//select[@name='fromPort']"));
        drop.click();

    Thread.sleep(4000);


    driver.findElement(By.xpath("//option[@value='Boston']")).click();
    drop.click();

    driver.findElement(By.xpath("//input[@value='Find Flights']")).click();

//this captures the rows and print the total
    int rows= driver.findElements(By.xpath("//table[@class='table']//tbody//tr")).size();

    System.out.println("number of rows in table:"+rows); 

//now sort the rows into ascendering order
     String pricesARR = new String[rows];
driver.findElement(By.xpath("//"))


}
}
