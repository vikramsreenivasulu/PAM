package TestCases;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utility.BaseClass;

public class PlantInformationLogIn {
	public PlantLoginLocator plantloginlocator;

	public PlantInformationLogIn() {
		plantloginlocator = new PlantLoginLocator();
	}

	public class PlantLoginLocator {

		public PlantLoginLocator() {
			PageFactory.initElements(BaseClass.driver, this);
		}

		@FindBy(xpath = "//div[@class='panelTitle']//mat-icon[1]")
		public WebElement ClickHere;

		@FindBy(xpath = "(//span[@class='mdc-button__label'])[1]")
		public WebElement Save;

		@FindBy(xpath = "//mat-icon[normalize-space(text())='add_circle']")
		public WebElement PlantDetailsAdd;

		@FindBy(xpath = "(//input[contains(@class,'p-inputtext p-component')])[1]")
		public WebElement PlantDetalsAddplantname;

		@FindBy(xpath = "(//input[contains(@class,'p-inputtext p-component')])[2]")
		public WebElement PlantDetalsAddplantcode;

		@FindBy(xpath = "//input[@name='approxArea' or @formcontrolname='approxArea']")
		public WebElement PlantDetalsAddapproxarea;

		@FindBy(xpath = "//input[@name='startDate' or @formcontrolname='startDate']")
		public WebElement PlantDetailsAddstartdate;

		@FindBy(xpath = "//td[contains(@class,'p-datepicker-today')]")     //td[contains(@class,'ng-tns-c133394098-41 p-datepicker p-component p-inputwrapper')]"
		public WebElement PlantDetalsAddselectdate;

		@FindBy(xpath = "(//strong[normalize-space(text())='Address Line1']/following::input)[1]")
		public WebElement PlantDetalsAddaddressline1;

		@FindBy(xpath = "(//strong[normalize-space(text())='Address Line2']/following::input)[1]")
		public WebElement PlantDetalsAddaddressline2;

		@FindBy(xpath = "(//strong[normalize-space(text())='City']/following::input)[1]")
		public WebElement PlantDetalsAddcity;

		@FindBy(xpath = "(//strong[normalize-space(text())='City']/following::input)[2]")
		public WebElement PlantDetalsAddstate;

		@FindBy(xpath = "(//strong[normalize-space(text())='City']/following::input)[3]")
		public WebElement PlantDetalsAddcountry;

		@FindBy(xpath = "(//strong[normalize-space(text())='Pincode']/following::input)[1]")
		public WebElement PlantDetalsAddpincode;

		@FindBy(xpath = "(//strong[normalize-space(text())='Pincode']/following::input)[2]")
		public WebElement PlantDetalsAddphone;

		@FindBy(xpath = "(//strong[normalize-space(text())='Pincode']/following::input)[3]")
		public WebElement PlantDetalsAddfax;

		@FindBy(xpath = "//strong[normalize-space(text())='Email']/following::input[1]")
		public WebElement PlantDetalsAddemail;

		@FindBy(css = "button#save>span:nth-of-type(2)")
		public WebElement PlantDetailsAddsave;

		@FindBy(css = "mat-icon#add")
		public WebElement ABCAdd;
		
		@FindBy(xpath = "//mat-icon[normalize-space(text())='add_circle']")
		public WebElement BlockDetailsAdd;
		
		@FindBy(xpath = "(//span[contains(@class,'p-select-label p-select-label-empty')])[1]")
		public WebElement PlantCodeClick;
		
		@FindBy(xpath = "//li[contains(@class,'p-ripple p-select-option')]")
		public WebElement PlantCodeCpl4;
		
		@FindBy(xpath = "//input[@formcontrolname='blockCode']")
		public WebElement BlockDetailsBlockCodeClick;
		
		@FindBy(xpath = "//input[@formcontrolname='blockName']") 
		public WebElement BlockDetailsBlockName;
		
		@FindBy(xpath = "//p-select[@formcontrolname='blockStatus']//div")
		public WebElement BlockDetailsBlockStatus;
		
		@FindBy(xpath = "(//li[@class='p-ripple p-select-option'])[1]")
		public WebElement BlockDetailsBlockStatusActive;
		
		@FindBy(xpath = "//p-datepicker[@formcontrolname='commissionDate']")
		public WebElement CommissioningDate;
		
		@FindBy(xpath = "//td[contains(@class,'p-datepicker-today')]")
		public WebElement BlockDetailsCommissioningDate;
		
		@FindBy(xpath = "//textarea[@formcontrolname='blockDesc']")
		public WebElement BlockDetailsDescription;
		
		@FindBy(xpath = "(//span[@class='mdc-button__label'])[1]")
		public WebElement BlockDetailsSave;
		
		@FindBy(xpath = "//span[normalize-space(text())='Cancel']")
		public WebElement BlockDetailsCancel;
		
		@FindBy(xpath = "//span[normalize-space(text())='Audit Trail']/following::input")
		public WebElement BlockDetailsSearch;
		
		@FindBy(xpath = " (//mat-icon[contains(@class,'mat-icon notranslate')]//span)[1]")
		public WebElement BlockDetailsEdit;
		
		@FindBy(xpath = "//mat-icon[normalize-space(text())='add_circle']")
		public WebElement RoomDetailsAdd;
		
		@FindBy(xpath = "(//span[contains(@class,'p-select-label p-select-label-empty')])[1]")
		public WebElement RoomDetailsBlockCode;
		
		@FindBy(xpath = "//span[normalize-space(text())='qwer']")
		public WebElement RoomDetailsBlockCodeClick;
		
		@FindBy(xpath = "(//strong[normalize-space(text())='Room Code']/following::input)[1]")
		public WebElement RoomDetailsRoomCode;
		
		@FindBy(xpath = "(//strong[normalize-space(text())='Room Code']/following::input)[2]")
		public WebElement RoomDeatilsRoomName;
		
//		@FindBy(xpath = "//input[@class='p-select-label ng-star-inserted']")
//		public WebElement RoomDeatailsUsageTypeClick;
		
		@FindBy(xpath="//input[@class='p-select-label ng-star-inserted']")
		public WebElement UsageTypeClickWH;
		
		@FindBy(xpath = "//input[@formcontrolname='roomArea']")
		public WebElement RoomDetailsRoomArea;
		
		@FindBy(xpath = "(//chevrondownicon[contains(@class,'p-component p-iconwrapper')])[3]")
		public WebElement RoomAreaSqaure;
		@FindBy(xpath="(//li[@data-p-disabled='false']//span)[1]")
		public WebElement RoomAreaSqft;
		
		@FindBy(xpath = "(//textarea[@formcontrolname='roomDesc'])[1]")
		public WebElement RoomDetailsDescription;
		
		@FindBy(xpath = "//span[normalize-space(text())='Save']")
		public WebElement RoomDetailsSave;
		
		@FindBy(xpath = "//span[normalize-space(text())='Cancel']")
		public WebElement RoomDetailsCancel;
		
		@FindBy(xpath = "//span[normalize-space(text())='Choose']/following::input")
		public WebElement RoomDetailsSearch;
		
		@FindBy(xpath = "(//span[@class='material-symbols-sharp'])[1] ")
		public WebElement RoomDetailsEdit;
		
		
	}
}
