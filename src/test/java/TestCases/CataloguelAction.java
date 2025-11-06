package TestCases;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import Utility.BaseClass;

public class CataloguelAction {

		
													public EquipmentCatalogue equipmentcatalogue;
												
												public CatalogueLogin catalogueLogin = new CatalogueLogin();
	
	
													public  CataloguelAction() 
													{
														equipmentcatalogue	= new EquipmentCatalogue();
													}
	
													public class  EquipmentCatalogue
													
											
													{
														
														public Specification specification ;
														
														
														public  EquipmentCatalogue() 
														{
															specification	= new Specification();
														}
		
																	public void EquipmentCatalogueAdd() {
																			catalogueLogin.catalogueloginlocators.EquipmentCatalogueAdd.click();
																	}
																				
																	public void EquipmentCode(String Code) {
																			catalogueLogin.catalogueloginlocators.EquipmentCode.sendKeys(Code);
																	}
																	
																	public void EquipmentCatalogueBlockCode(String BlockCode) {
																		BaseClass.selectDropdown(catalogueLogin.catalogueloginlocators.EquipmentCatalogueBlockCode, BlockCode);
																	}
													
																	public void ContainsInstrument() {
																		catalogueLogin.catalogueloginlocators.ContainsInstrument.click();
																	}
													
																	public void EquipmentType(String Type){
																		BaseClass.selectDropdown(catalogueLogin.catalogueloginlocators.EquipmentType, Type);
																	}
													
																	public void Movable(){
																		catalogueLogin.catalogueloginlocators.Movable.click();
																	}
													
																	
																	public void Make(String Make){
																		catalogueLogin.catalogueloginlocators.Make.sendKeys(Make);
																	}
																	
																	public void Model(String Model){
																		catalogueLogin.catalogueloginlocators.Model.sendKeys(Keys.CONTROL + "a", Keys.DELETE);
																		catalogueLogin.catalogueloginlocators.Model.sendKeys(Model);
																	}
																	
																	public void GrossCapacity(String GrossCapacity){
																		catalogueLogin.catalogueloginlocators.GrossCapacity.sendKeys(Keys.CONTROL + "a", Keys.DELETE);
																		catalogueLogin.catalogueloginlocators.GrossCapacity.sendKeys(GrossCapacity);
																	}
																	
																	public void CapacityUnit(String unit){
																		BaseClass.selectDropdown(catalogueLogin.catalogueloginlocators.CapacityUnit, unit);
																	}
																	
																	public void SerialNumber(String SerialNo){
																		
																		catalogueLogin.catalogueloginlocators.SerialNumber.sendKeys(SerialNo);
																	}
																	
																	public void UsageType(String value){
																		//catalogueLogin.catalogueloginlocators.UsageType.sendKeys(value);
																		BaseClass.selectDropdown(catalogueLogin.catalogueloginlocators.UsageType, value);
																	}
																	
																	public void OperationSOPNo(String OperationSOPNo){
																		catalogueLogin.catalogueloginlocators.OperationSOPNo.sendKeys(Keys.CONTROL + "a", Keys.DELETE);
																		catalogueLogin.catalogueloginlocators.OperationSOPNo.sendKeys(OperationSOPNo);
																	}
																	
																	public void CleaningSOPNo(String CleaningSOPNo){
																		catalogueLogin.catalogueloginlocators.CleaningSOPNo.sendKeys(Keys.CONTROL + "a", Keys.DELETE);
																		catalogueLogin.catalogueloginlocators.CleaningSOPNo.sendKeys(CleaningSOPNo);
																	}
																	
																	public void MaintenanceSOPNo(String MaintenanceSOPNo){
																		catalogueLogin.catalogueloginlocators.MaintenanceSOPNo.sendKeys(Keys.CONTROL + "a", Keys.DELETE);
																		catalogueLogin.catalogueloginlocators.MaintenanceSOPNo.sendKeys(MaintenanceSOPNo);
																	}
																	
																	public void Description(String Description){
																		catalogueLogin.catalogueloginlocators.Description.sendKeys(Keys.CONTROL + "a", Keys.DELETE);
																		catalogueLogin.catalogueloginlocators.Description.sendKeys(Description);
																	}
																	
																	public void EquipmentCatalogueSave() {
																		catalogueLogin.catalogueloginlocators.EquipmentCatalogueSave.click();
																	}
																	
																	public void EquipmentCatalogueCancel() {
																		catalogueLogin.catalogueloginlocators.EquipmentCatalogueCancel.click();
																	}
																	
																	
																	
																	public void EquipmentCatalogueBlockCodeSearch(String search) {
																		
																		BaseClass.selectDropdown(catalogueLogin.catalogueloginlocators.EquipmentCatalogueBlockCodeSearch, search);
																	}
																													
																	public void EquipmentCatalogueEdit() {
																		catalogueLogin.catalogueloginlocators.EquipmentCatalogueEdit.click();
																	}
																	
																	public void InsideSummarySave() {
																		catalogueLogin.catalogueloginlocators.InsideSummarySave.click();
																	}
																	
																	public void EquipmentCatalogueSpecification() {
																		catalogueLogin.catalogueloginlocators.EquipmentCatalogueSpecification.click();
																	}
																	
																	
																	public void clickEditButton(String eqCode) {
																		WebElement rowByText = BaseClass.getRowByText(
																				catalogueLogin.catalogueloginlocators.EquipmentCatalogueTable,
																				eqCode);
																		WebElement editButton = rowByText.findElement(By.xpath(".//button[@mattooltip='Edit Equipment']"));
																		editButton.click();
																	}
																	
																	
																	
																	public void clickDecommissionButton(String eqCode) {
																		WebElement rowByText = BaseClass.getRowByText(
																				catalogueLogin.catalogueloginlocators.EquipmentCatalogueTable,
																				eqCode);
																		WebElement DecommissionButton = rowByText.findElement(By.xpath(".//button[@mattooltip='Decommission Equipment']"));
																		DecommissionButton.click();
																	}
																	
																	public void clickAtLink(String eqCode) {
																		WebElement rowByText = BaseClass.getRowByText(
																				catalogueLogin.catalogueloginlocators.EquipmentCatalogueTable,
																				eqCode);
																		WebElement link = rowByText.findElement(By.xpath(".//a"));
																		link.click();
																	}
																	
																	public void search(String value) {
																		catalogueLogin.catalogueloginlocators.EquipmentCatalogueSearch.clear();
																		catalogueLogin.catalogueloginlocators.EquipmentCatalogueSearch.sendKeys(value);
																	}
												public class Specification  {
																		
															public void SpecificationAdd() {
																catalogueLogin.catalogueloginlocators.specification.SpecificationAdd.click();
															}
															
															public void SpecificationName(String Name) {
																catalogueLogin.catalogueloginlocators.specification.SpecificationName.clear();
																catalogueLogin.catalogueloginlocators.specification.SpecificationName.sendKeys(Name);
															}
															
															public void SpecificationValue(String Value) {
																catalogueLogin.catalogueloginlocators.specification.SpecificationValue.clear();
																catalogueLogin.catalogueloginlocators.specification.SpecificationValue.sendKeys(Value);
															}
															public void SpecificationsUnit(String Unit) {
																catalogueLogin.catalogueloginlocators.specification.SpecificationsUnit.clear();
																catalogueLogin.catalogueloginlocators.specification.SpecificationsUnit.sendKeys(Unit);
															}
															
															public void SpecificationsSave() {
																catalogueLogin.catalogueloginlocators.specification.SpecificationsSave.click();
															}
															
//															public void SpecificationsCancel() {
//																catalogueLogin.catalogueloginlocators.specification.SpecificationsCancel.click();
//															}
															
															
														
															
															public void clickSpecificatioEditButton(String SpecificatioEditButton) {
																WebElement rowByText = BaseClass.getRowByTexForMatRow(
																		catalogueLogin.catalogueloginlocators.specification.SpecificatioTable,
																		SpecificatioEditButton);
																WebElement SpecificatioEdit = rowByText.findElement(By.xpath(".//button[@mattooltip='Edit specification']"));
																SpecificatioEdit.click();
															}
															
															public void EquipmentConfiguration() {
																catalogueLogin.catalogueloginlocators.specification.EquipmentConfiguration.click();
															}
															
															public void IPAddress(String IPAddress) {
																catalogueLogin.catalogueloginlocators.specification.IPAddress.clear();
																catalogueLogin.catalogueloginlocators.specification.IPAddress.sendKeys(IPAddress);
															}
															public void PortNo(String PortNo) {
																catalogueLogin.catalogueloginlocators.specification.PortNo.clear();
																catalogueLogin.catalogueloginlocators.specification.PortNo.sendKeys(PortNo);
															}
															public void ConnectionType(String contype) {
																
																BaseClass.selectDropdown(catalogueLogin.catalogueloginlocators.specification.ConnectionType, contype);
															}
															public void Location(String Location) {
																catalogueLogin.catalogueloginlocators.specification.Location.clear();
																catalogueLogin.catalogueloginlocators.specification.Location.sendKeys(Location);
															}
															public void ConfigurationSave() {
																catalogueLogin.catalogueloginlocators.specification.ConfigurationSave.click();
															}
															
															
															public void ClickConfigurationEditButton(String ipaddress) {
																WebElement rowByText = BaseClass.getRowByTexForMatRow(catalogueLogin.catalogueloginlocators.specification.ConfigurationTable, ipaddress);
																WebElement configure = rowByText.findElement(By.xpath(".//button[@mattooltip='Edit configuration']"));
																configure.click();
																
																
															}
															
															// SpareParts
															public void SpareParts() {
																catalogueLogin.catalogueloginlocators.specification.SpareParts.click();
															}
															//LogMapping
															public void LogMapping() {
																catalogueLogin.catalogueloginlocators.specification.LogMapping.click();
															}
															
															public void MaintenanceLog() {
																catalogueLogin.catalogueloginlocators.specification.MaintenanceLog.click();
															}
															
															public void clickMaintenanceLogEditButton(String MaintenanceLogEditButton) {
																WebElement rowByText = BaseClass.getRowByText(
																		catalogueLogin.catalogueloginlocators.specification.MaintenanceLogTable,
																		MaintenanceLogEditButton);
																WebElement MaintenanceLogTable = rowByText.findElement(By.xpath("//button[@id='editChecklst']"));
																MaintenanceLogTable.click();
													}
															
															public void ScheduleMapping() {
																catalogueLogin.catalogueloginlocators.specification.ScheduleMapping.click();
															}
															
															public void ScheduleMappingAdd() {
																catalogueLogin.catalogueloginlocators.specification.ScheduleMappingAdd.click();
															}
															
															public void ScheduleMappingScheduleType(String ScheduleType ) {
																BaseClass.selectDropdown(catalogueLogin.catalogueloginlocators.specification.ScheduleMappingScheduleType, ScheduleType);
															}
															
															public void ScheduleMappingScheduleChecklist(String Checklist ) {
																BaseClass.selectDropdown(catalogueLogin.catalogueloginlocators.specification.ScheduleMappingScheduleChecklist, Checklist);
															}
															
															public void ScheduleMappingFrequency1(String Frequency1 ) {
																BaseClass.selectDropdown(catalogueLogin.catalogueloginlocators.specification.ScheduleMappingFrequency1, Frequency1);
															}
															
															public void ScheduleMappingFrequency2(String Frequency2 ) {
																BaseClass.selectDropdown(catalogueLogin.catalogueloginlocators.specification.ScheduleMappingFrequency2, Frequency2);
															}
															
															public void ScheduleMappingDate1(String Date1) {
																catalogueLogin.catalogueloginlocators.specification.ScheduleMappingDate1.sendKeys(Date1);
															}
															
															public void ScheduleMappingDate2(String Date2) {
																catalogueLogin.catalogueloginlocators.specification.ScheduleMappingDate1.sendKeys(Date2);
															}
															
															public void ScheduleMappingSave() {
																catalogueLogin.catalogueloginlocators.specification.ScheduleMappingSave.click();
															}
															
															
													}
																																				

													}
}
