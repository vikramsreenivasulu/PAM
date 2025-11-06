package Utility;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;


public class BaseClass 
{
	public static String url = "http://10.106.100.239:9091/MES/PM_Elog/";
	public static WebDriver driver;
	
	public static void startdriver() 
	{
		driver = new ChromeDriver(getChromeOptions());
		
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
		
	}
	
	//side bar
	public static void movetoMenu(String Menu,String SubMenu) throws InterruptedException 
	{

		WebElement element = driver.findElement(By.xpath("//ul[starts-with(@class, 'sidebar-menu')]"));

		int headrVerticalSize = 200;

		Actions action = new Actions(driver);

		action.moveToElement(element, 0, -1 * headrVerticalSize).perform();

		Thread.sleep(2000);
		WebElement menu = driver
				.findElement(By.xpath("//span[@class='title' and contains(text(),'" + Menu + "')]"));

		menu.click();
		
		Thread.sleep(2000);

		WebElement subMenu = driver
				.findElement(By.xpath("//span[@class='title' and contains(text(),'" + SubMenu + "')]"));
		

		subMenu.click();
		
		
	}
	
	//li[@aria-label='WH']

	public static void selectDropdown(WebElement dropdown, String value) {
	    dropdown.click();
	    sleep();
	    sleep();
	    WebElement element = driver.findElement(By.xpath("//li[@aria-label='" + value + "']"));
	    element.click();
	}


	public static ChromeOptions getChromeOptions() 
	{
		
		//chrome browser automated by pop
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.setExperimentalOption("useAutomationExtension", false);
        
        //dress pop
    	options.addArguments("--disable-autofill");
		options.addArguments("--disable-popup-blocking");
		options.addArguments("--disable-notifications");
		options.addArguments("--ignore-ssl-errors=yes");
		options.addArguments("--ignore-certificate-errors");
		options.addArguments("disable-infobars");
		options.addArguments("--disable-translate");
        
        //
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", prefs);
        return options; 
        
        
        
    }
	
	//scrolldown
	public static void scrolldown() throws InterruptedException {
		 
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,500)");
        Thread.sleep(2000);
        
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
        Thread.sleep(2000);
	}
		public static void  sleep() {
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	
		public static String enterRandomNumbers(int numStrLen) {
			
			Random random = new Random();
			StringBuilder sb = new StringBuilder(numStrLen);

			// First digit (avoid 0)
			sb.append(random.nextInt(9) + 1); // 1 to 9

			// Remaining digits can include 0
			for (int i = 1; i < numStrLen; i++) {
				sb.append(random.nextInt(10)); // 0 to 9
			}

			return sb.toString();
		}

		public static void closeToastMsg() {
			try {
				driver.findElement(By.xpath("//button[@aria-label='Close']")).click();
			
			} catch (Exception e) {
				System.out.println("Toast msg not closed");
			}
		}
		
		public static WebElement getRowByText(WebElement table, String text) {
		    String xpath = ".//tbody/tr[td[contains(.,'" + text + "')]]";
		    return table.findElement(By.xpath(xpath));
		}

		public static WebElement getRowByTexForMatRow(WebElement table, String text) {
		    String xpath = ".//tbody/mat-row[td[contains(.,'" + text + "')]]";
		    return table.findElement(By.xpath(xpath));
		}

		
	//public static void stopDriver() {
	//	driver.quit();
	//}

}
