package locator;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utility.BaseClass;

public class LogInPage {

	public LoginLocator loginLocator;
	public Logout logout;
	public LogInPam logInPam;
	

	public LogInPage() {
		loginLocator = new LoginLocator();
		//logout = new Logout();
		logInPam = new LogInPam();
	}

	public class LoginLocator {

		public LoginLocator() {
			PageFactory.initElements(BaseClass.driver, this);
		}

		//@FindBy(xpath = "//a[normalize-space(text())='Click Here']")
		//public WebElement ClickHere;

		//@FindBy(xpath = "//span[contains(text(),' Back to Login')]")
		//public WebElement BackToLogIn;

		@FindBy(id = "form2Example17")
		public WebElement neulandID;

		@FindBy(id = "form2Example27")
		public WebElement neulandPassword;

		@FindBy(css = "button[type='submit']")
		public WebElement ClickHere1;

		//@FindBy(xpath = "//h5[normalize-space(text())='Plant Maintenance']")       
		//public WebElement ClickHere2;
	}

	public class LogInPam {
		public LogInPam() {
			PageFactory.initElements(BaseClass.driver, this);
		}

		@FindBy(css = "//h5[normalize-space(text())='Plant Maintenance']")   
		public WebElement ClikHere3;

		@FindBy(xpath = "(//div[@class='label-section'])[1]")
		public WebElement MaintDue;
		
		@FindBy(xpath = "(//span[@class='mdc-tab__content'])[1]")
		public WebElement CalendarView;
		
		@FindBy(xpath = "//calendaricon[contains(@class,'p-component p-iconwrapper')]")
		public WebElement SelectMonth;
		
		@FindBy(xpath = "//span[normalize-space(text())='Nov']")
		public WebElement SelectNov;
		
		@FindBy(xpath = "//mat-icon[normalize-space(text())='east']")
		public WebElement MonthNovEnter;
		
	}
		
	public class Logout {

	}
}

