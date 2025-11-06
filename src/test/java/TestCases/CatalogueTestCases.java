package TestCases;

import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import Utility.BaseClass;
import actionMethod.loginaction;

public class CatalogueTestCases 
{

									public loginaction login;
									public CataloguelAction cataloguelaction;
									
									@BeforeSuite
									public void BeforeSuite()
									{
										BaseClass.startdriver();
										login = new loginaction();
										cataloguelaction = new CataloguelAction();
										
									}
	
											@Test
											public void AtTest() throws InterruptedException
											{
												login.log.neulandID("AUTO_NK_QA_MGR");
												login.log.neulandPassword("Mes@12345678");
												login.log.clickherelink1();
												
												BaseClass.movetoMenu("Catalogue", "Equipment Catalogue");
												Thread.sleep(2000);
												
												cataloguelaction.equipmentcatalogue.EquipmentCatalogueAdd();
												BaseClass.sleep();
												
												String equipmentCode ="EQ-VK" +BaseClass.enterRandomNumbers(4);
												System.out.println("EQ Code: "+equipmentCode);
												cataloguelaction.equipmentcatalogue.EquipmentCode(equipmentCode);
												cataloguelaction.equipmentcatalogue.EquipmentCatalogueBlockCode("BC-ECC_240725_1921");
												BaseClass.sleep();
												cataloguelaction.equipmentcatalogue.ContainsInstrument();
												cataloguelaction.equipmentcatalogue.EquipmentType("SSR");
												cataloguelaction.equipmentcatalogue.Movable();
												cataloguelaction.equipmentcatalogue.Make("Equipment Catalogue Make");
												cataloguelaction.equipmentcatalogue.Model("Equipment Catalogue Model");
												cataloguelaction.equipmentcatalogue.GrossCapacity("18");
												cataloguelaction.equipmentcatalogue.CapacityUnit("mg");
												cataloguelaction.equipmentcatalogue.SerialNumber("VK18");
												cataloguelaction.equipmentcatalogue.UsageType("MFG");
												cataloguelaction.equipmentcatalogue.OperationSOPNo("Equipment Catalogue OperationSOP 1");
												cataloguelaction.equipmentcatalogue.CleaningSOPNo("Equipment Catalogue Cleaning SOP 1");
												cataloguelaction.equipmentcatalogue.MaintenanceSOPNo("Equipment Catalogue MaintenanceSOP 1");
												cataloguelaction.equipmentcatalogue.Description("Equipment Catalogue Description");
												cataloguelaction.equipmentcatalogue.EquipmentCatalogueSave();
												BaseClass.sleep();
												cataloguelaction.equipmentcatalogue.EquipmentCatalogueBlockCodeSearch("BC-ECC_240725_1921 [CPL4]");
												
												//edit
												
												BaseClass.sleep();
												
												cataloguelaction.equipmentcatalogue.search(equipmentCode);
												cataloguelaction.equipmentcatalogue.clickEditButton(equipmentCode);
												
												cataloguelaction.equipmentcatalogue.UsageType("WH");
												cataloguelaction.equipmentcatalogue.Movable();
												cataloguelaction.equipmentcatalogue.Model("Model Catalogue Equipment ");
												cataloguelaction.equipmentcatalogue.OperationSOPNo("1 OperationSOP Catalogue Equipment ");
												cataloguelaction.equipmentcatalogue.CleaningSOPNo("1 Cleaning SOP Catalogue Equipment");
												cataloguelaction.equipmentcatalogue.MaintenanceSOPNo("1 MaintenanceSOP Catalogue Equipment");
												cataloguelaction.equipmentcatalogue.GrossCapacity("17");
												cataloguelaction.equipmentcatalogue.Description("Description Catalogue Equipment");
												cataloguelaction.equipmentcatalogue.InsideSummarySave();
												
												//Specification
												BaseClass.sleep();
												BaseClass.closeToastMsg();
												cataloguelaction.equipmentcatalogue.EquipmentCatalogueSpecification();
												cataloguelaction.equipmentcatalogue.specification.SpecificationAdd();
												cataloguelaction.equipmentcatalogue.specification.SpecificationName( "VKSpecificationName");
												cataloguelaction.equipmentcatalogue.specification.SpecificationValue("VKSpecificationValue");
												cataloguelaction.equipmentcatalogue.specification.SpecificationsUnit("VKSpecificationUnit");
												cataloguelaction.equipmentcatalogue.specification.SpecificationsSave();
												//cataloguelaction.equipmentcatalogue.specification.SpecificationsCancel();
												cataloguelaction.equipmentcatalogue.specification.clickSpecificatioEditButton("VKSpecificationName");
												cataloguelaction.equipmentcatalogue.specification.SpecificationName( "SpecificationNameVK");
												cataloguelaction.equipmentcatalogue.specification.SpecificationValue("SpecificationValueVK");
												cataloguelaction.equipmentcatalogue.specification.SpecificationsUnit("SpecificationUnitVK");
												cataloguelaction.equipmentcatalogue.specification.SpecificationsSave();
												BaseClass.sleep();
												cataloguelaction.equipmentcatalogue.specification.EquipmentConfiguration();
												cataloguelaction.equipmentcatalogue.specification.IPAddress("10.106.101.83");
												cataloguelaction.equipmentcatalogue.specification.PortNo("1044");
												cataloguelaction.equipmentcatalogue.specification.ConnectionType("LAN");
												cataloguelaction.equipmentcatalogue.specification.Location("Banglore");
												cataloguelaction.equipmentcatalogue.specification.ConfigurationSave();	
												
												cataloguelaction.equipmentcatalogue.specification.ClickConfigurationEditButton("10.106.101.83");
												//cataloguelaction.equipmentcatalogue.specification.IPAddress("10.106.101.38");
												cataloguelaction.equipmentcatalogue.specification.PortNo("4401");
												cataloguelaction.equipmentcatalogue.specification.ConnectionType("USB");
												cataloguelaction.equipmentcatalogue.specification.Location("Chennai");
												cataloguelaction.equipmentcatalogue.specification.ConfigurationSave();
												
												//SpareParts
												BaseClass.sleep();
												cataloguelaction.equipmentcatalogue.specification.SpareParts();
												//LogMapping
												cataloguelaction.equipmentcatalogue.specification.LogMapping();
												//MaintenanceLog
												cataloguelaction.equipmentcatalogue.specification.MaintenanceLog();
												cataloguelaction.equipmentcatalogue.specification.clickMaintenanceLogEditButton(equipmentCode);
												//ScheduleMapping
												cataloguelaction.equipmentcatalogue.specification.ScheduleMapping();  
												cataloguelaction.equipmentcatalogue.specification.ScheduleMappingAdd();
												cataloguelaction.equipmentcatalogue.specification.ScheduleMappingScheduleType("GB_Equipment Schedule");
												cataloguelaction.equipmentcatalogue.specification.ScheduleMappingScheduleChecklist("GB_Equipment Schedule");
												cataloguelaction.equipmentcatalogue.specification.ScheduleMappingScheduleChecklist("GB_Equipment Schedule");
//												cataloguelaction.equipmentcatalogue.specification.ScheduleMappingFrequency1("MONTHLY");
//												cataloguelaction.equipmentcatalogue.specification.ScheduleMappingFrequency2("MONTHLY");
												cataloguelaction.equipmentcatalogue.specification.ScheduleMappingDate1("23-10-2025");
												cataloguelaction.equipmentcatalogue.specification.ScheduleMappingDate2("23-10-2025");
												cataloguelaction.equipmentcatalogue.specification.ScheduleMappingSave();
											}
	
}
