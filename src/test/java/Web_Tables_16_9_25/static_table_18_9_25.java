package Web_Tables_16_9_25;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class static_table_18_9_25 {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		driver.manage().window().maximize();
		
		//find total number of rows
		
		  int rows = driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
		  System.out.println("this is the total:"+ rows);
				
		  
		//find number of columns
		  int columns = driver.findElements(By.xpath("//table[@name='BookTable']//th")).size();
		  System.out.println("this is the total:"+ columns);
		  
		 
		  
		  
		  
		  //driver.quit();
		  
		  //Read data from specific rows/coulmns
		  
		  String rows1 = driver.findElement(By.xpath("//table[@name='BookTable']//tr[6]//td[1]")).getText();
		  System.out.println(rows1);
				
		  //read from all rows and columns
		  
		  for (int r=2;r<=rows;r++);
		  {
			  for (int i=1;i<=columns;i++);
			  {
				  String rows1 = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td["+i+"]")).gettext
			  }
		  }
				
		
		
		;

	}

}
