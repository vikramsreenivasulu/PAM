package TestCases;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utility.BaseClass;

public class CatalogueLogin {
	
	
	
	public CatalogueLoginLocators catalogueloginlocators;

	public  CatalogueLogin()
	{
		catalogueloginlocators = new CatalogueLoginLocators();
	}
		public class CatalogueLoginLocators{
			
			public Specification specification;
			public EquipmentParts	 equipmentparts;
											public  CatalogueLoginLocators() {
												specification= new Specification();
												equipmentparts =  new EquipmentParts();
												PageFactory.initElements(BaseClass.driver, this);
											}
											
											@FindBy(xpath = "//mat-icon[normalize-space(text())='add_circle']")
											public WebElement EquipmentCatalogueAdd;
											
											@FindBy(xpath = "//input[@formcontrolname='equipmentCode']")
											public WebElement EquipmentCode;
											
											@FindBy(xpath = "//p-select[@formcontrolname='blockId']/div")
											public WebElement EquipmentCatalogueBlockCode;
											
											@FindBy(xpath = "(//input[@class='mdc-radio__native-control'])[1]")
											public WebElement ContainsInstrument;
											
											@FindBy(xpath="//p-select[@formcontrolname='equipmentType']/div")
											public WebElement 	EquipmentType;
											
											@FindBy(xpath="//mat-radio-group[@formcontrolname='isMovable']//mat-radio-button[1]") 
											public WebElement Movable ;
											
											@FindBy(xpath="//input[@formcontrolname='make']")
											public WebElement 	Make;
											
											@FindBy(xpath="//input[@formcontrolname='model']")
											public WebElement Model;
											
											@FindBy(xpath="//input[@formcontrolname='grossCapacity']")
											public WebElement GrossCapacity;
											
											@FindBy(xpath="//p-select[@formcontrolname='capacityUnits']/div")
											public WebElement 	CapacityUnit;
											
											@FindBy(xpath="//input[@formcontrolname='serialNo']")
											public WebElement 	SerialNumber;
											
											@FindBy(xpath="//p-select[@formcontrolname='usageType']/div")
											public WebElement 	UsageType;
											
											@FindBy(xpath="//input[@formcontrolname='cleaningSop']")
											public WebElement CleaningSOPNo;
											
											@FindBy(xpath="//input[@formcontrolname='operationsSop']")
											public WebElement OperationSOPNo;
											
											@FindBy(xpath="//input[@formcontrolname='maintainanceSop']")
											public WebElement 	MaintenanceSOPNo;
											
											@FindBy(id = "addDesc")    
											public WebElement 	Description;
											
											@FindBy(xpath = "//span[normalize-space(text())='Save']")       
											public WebElement EquipmentCatalogueSave;
											
											@FindBy(xpath = " //span[normalize-space(text())='Cancel']")       
											public WebElement EquipmentCatalogueCancel;
											
											@FindBy(xpath = "//p-select[@id='pn_id_32']/div")       
											public WebElement EquipmentCatalogueBlockCodeSearch;   
											
											@FindBy(xpath = "(//span[@class='material-symbols-sharp'])[1]")       
											public WebElement EquipmentCatalogueEdit;
											
											@FindBy(xpath = "//mat-icon[@onkeydown='saveEquipSummary()']")       
											public WebElement InsideSummarySave	;
											
											
											
											@FindBy(xpath = "(//span[@class='mdc-tab__text-label'])[2]")       
											public WebElement  EquipmentCatalogueSpecification	;
											
											@FindBy(xpath = "//table[contains(.,'Equipment Code')]")       
											public WebElement  EquipmentCatalogueTable;
											
											@FindBy(xpath = "//input[@placeholder='Search']")       
											public WebElement  EquipmentCatalogueSearch;
											
											public class Specification  {
												public  Specification() {
													PageFactory.initElements(BaseClass.driver, this);  
												}
												
												@FindBy(xpath = "(//div[@class='panelTitle']//mat-icon)[1]")       
												public WebElement  SpecificationAdd	;
												
												@FindBy(xpath = "//input[@formcontrolname='specName' or @formcontrolname='paramName']")       
												public WebElement  SpecificationName;
												
												@FindBy(xpath = "//input[@formcontrolname='specVal' or @formcontrolname='paramVal']")       
												public WebElement  SpecificationValue;
												
												@FindBy(xpath = "//input[@formcontrolname='specUnit' or @formcontrolname='paramUnit']")       
												public WebElement  SpecificationsUnit;
												
												@FindBy(xpath = "//button[contains(.,'Save')]")       
												public WebElement  SpecificationsSave;
												
//												@FindBy(xpath = "//span[normalize-space(text())='Cancel']")       
//												public WebElement  SpecificationsCancel;
												
												//edit Specification
												
												@FindBy(xpath = "//table[contains(.,'Name')]")       
												public WebElement  SpecificatioTable;
												
												
												
												
												
												
												//EquipmentConfigurationAdd
												@FindBy(xpath = "(//div[@class='panelTitle']//mat-icon)[2]")       
												public WebElement  EquipmentConfiguration;
												
												@FindBy(xpath = "//input[@formcontrolname='ipAddress']")       
												public WebElement  IPAddress;
												
												@FindBy(xpath = "//input[@formcontrolname='portNo'or @formcontrolname='portNumber']")       
												public WebElement  PortNo;
												
												@FindBy(xpath = "//p-select[@formcontrolname='connectionTypes']/div")       
												public WebElement  ConnectionType;
												
												@FindBy(xpath = "//input[@formcontrolname='location']")       
												public WebElement  Location;
										
												@FindBy(xpath = "(//span[@class='mdc-button__label'])[1]")       
												public WebElement  ConfigurationSave;
												
												@FindBy(xpath = "//table[contains(.,'Ip Address')]")       
												public WebElement  ConfigurationTable;
											     
												//Spare Parts
												@FindBy(xpath = "//div[@aria-controls='mat-tab-group-1-content-3']")       
												public WebElement  SpareParts;
												
												//Log Mapping
												@FindBy(xpath = "//span[normalize-space(text())='Log Mapping']")       
												public WebElement  LogMapping;
												
												//Maintenance Log
												@FindBy(xpath = "(//p-radiobutton[@formcontrolname='selectedCategory']//div)[1]")       
												public WebElement  MaintenanceLog;
												
												@FindBy(xpath = "//table[contains(.,'Equipment Code')]")       
												public WebElement  MaintenanceLogTable; 
												
												@FindBy(xpath = "//span[normalize-space(text())='Schedule Mapping']")       
												public WebElement   ScheduleMapping;
												
												@FindBy(xpath = "//mat-icon[normalize-space(text())='add_circle']")       
												public WebElement   ScheduleMappingAdd;
												
												@FindBy(xpath = "//p-select[@formcontrolname='scheduleType']//div")       
												public WebElement   ScheduleMappingScheduleType;
												
												@FindBy(xpath = "//p-select[@formcontrolname='scheduleChklistId']//div")       
												public WebElement   ScheduleMappingScheduleChecklist;
												
												@FindBy(xpath = "(//p-select[@appendto='body']//div)[3]")       
												public WebElement   ScheduleMappingFrequency1;  
												
												@FindBy(xpath = "(//p-select[@appendto='body']//div)[4]")       
												public WebElement   ScheduleMappingFrequency2;  	 
												
												@FindBy(xpath = "(//input[@class='form-control ng-touched ng-dirty ng-valid'])[1]")       
												public WebElement   ScheduleMappingDate1;
												
												@FindBy(xpath = "(//input[@class='form-control ng-touched ng-dirty ng-valid'])[2]")       
												public WebElement   ScheduleMappingDate2;
												
												@FindBy(xpath = "//span[normalize-space(text())='Save']")       
												public WebElement   ScheduleMappingSave;
										}
											
											public class EquipmentParts{
												
												public  EquipmentParts(){
													PageFactory.initElements(BaseClass.driver, this); 
												}
												
												@FindBy(xpath = "")
												public WebElement  InstrumentAdd;
											}
						
		}
		
	
	
}
