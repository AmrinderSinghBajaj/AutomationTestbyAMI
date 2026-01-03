package date_picker_14_10_25;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Apptunix_ERP {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://erp.appdukaan.com/login");

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));

		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("amrinder@apptunix.com");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Test@1234");

		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();

		driver.findElement(
				By.xpath("//img[@src='https://erp.appdukaan.com/assets/images/sidebar_icons/dsr_icon.svg ']")).click();

		driver.findElement(By.xpath("//a[normalize-space()='My DSR']")).click();

		driver.findElement(By.xpath("//a[@id='addBreakTime']")).click();

	}

}
