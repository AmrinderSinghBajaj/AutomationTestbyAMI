package date_picker_14_10_25;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class yumyum {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://yumway.admin.quick-works.com/auth/login");

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("info.yumway@gmail.com");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("productteam");
		
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
		
		driver.findElement(By.xpath("//span[normalize-space()='User']")).click();
		driver.findElement(By.xpath("//button[normalize-space()='Add']")).click();
		
		Thread.sleep(2);
		
		driver.findElement(By.xpath("//input[@placeholder='Enter First Name']")).sendKeys("rajdev");
		driver.findElement(By.xpath("//input[@placeholder='Enter Last Name']")).sendKeys("kumar");
		
		Thread.sleep(1);
		
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("rajdev@yopmail.com");
		driver.findElement(By.xpath("//input[@id='pwd']")).sendKeys("Test@1234");
		
		Thread.sleep(1);
		
		driver.findElement(By.xpath("//ngx-intl-tel-input[@id='phone']//div[@class='iti__selected-flag dropdown-toggle']")).click();
		driver.findElement(By.xpath("//input[@id='country-search-box']")).sendKeys("India");
		driver.findElement(By.xpath("//div[@class='iti__flag-box']//div[@class='iti__flag iti__in']")).click();
		
		Thread.sleep(2);
		
		driver.findElement(By.xpath("//input[@id='phone']")).sendKeys("9780871564");
		driver.findElement(By.xpath("//input[@type='file']")).sendKeys("D:\\amii\\PICS\\Camera Roll\\1.jpg");
		
		Thread.sleep(1);
		
		driver.findElement(By.xpath("//button[normalize-space()='Add']")).click();
		System.out.println("User added successfully");
		
		
		
	}

}
