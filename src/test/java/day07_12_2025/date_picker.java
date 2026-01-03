package day07_12_2025;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class date_picker {

	public static void main(String[] args) {
		
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//input 
		 
		String date ="5";
		String month ="March";
		String year ="1997";
		
		//user defined method to convert month from string
		
		static month covertmonth(String month)
		
		
		
		

	}

}
