package date_picker_14_10_25;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class date_picker_14_10_25 {

	
	static void selectyear(WebDriver driver1, String month, String year)
	
	{
	
	 while(true)
		 
	 {
		String mon = driver1.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText(); //this will return actual month
		String yea = driver1.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
		
		if (mon.equals(month)  && yea.equals(year))
			
		{
			break;
		}
		
		driver1.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
		
	 }
	
	}
	
	
	static void selectdate(WebDriver driver1, String date)
	{
	//logic to select the "Date"
	  List<WebElement> dates = driver1.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));
      
	  for (WebElement dt:dates)
	  {
		  if (dt.getText().equals(date));
		  
		  {
			  dt.click();
			  break;
		  }
	  }
	  
	}
	
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://jqueryui.com/datepicker/");
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		//switch frame
		driver.switchTo().frame(0);
		
		
		
		String year = "2026";
		String month = "April";
		String date = "20";
		
		WebElement cal2 = driver.findElement(By.xpath("//input[@id='datepicker']")); 
		cal2.click();
		
		selectyear(driver1,month,year);
		selectdate(driver1,date);
		
		
		
		
		//we need to breakdown, first we have to check the month and year and we have to create a while loop
		

	 
	
	  
	  
	}

}
