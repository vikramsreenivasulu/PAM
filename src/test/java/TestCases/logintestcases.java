package TestCases;

import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import Utility.BaseClass;
import actionMethod.loginaction;




public class logintestcases {
	
	
	public loginaction login;
	public PlantInformationAction plantInformationAction;
	
	@BeforeSuite
	public void beforesuite()
	{
		BaseClass.startdriver();
		login = new loginaction();
		plantInformationAction = new PlantInformationAction();
	}
	
	@Test
	public void Attest() throws InterruptedException
	{
		//login.log.clickherelink();
		//login.log.clickbackto();
		login.log.neulandID("AUTO_NK_QA_MGR");
		login.log.neulandPassword("Mes@12345678");
		login.log.clickherelink1();
		//login.log.clickherelink2();
		Thread.sleep(2000);
		login.log.MaintDue();
		login.log.CalendarView();
		login.log.SelectMonth();
		login.log.SelectNov();
		login.log.MonthNovEnter();
		BaseClass.movetoMenu("Plant Information", "Plant Details");
		Thread.sleep(2000);
		//plantinformationlogin
		plantInformationAction.pliaction.ClickHere();
		plantInformationAction.pliaction.Save();
		plantInformationAction.pliaction.PlantDetailsAdd();
		String plantname="ABCPlant-"+BaseClass.enterRandomNumbers(3);
		String plantCode="VK-"+BaseClass.enterRandomNumbers(3);
		
		
		plantInformationAction.pliaction.PlantDetalsAddplantname(plantname);
		plantInformationAction.pliaction.PlantDetalsAddplantcode(plantCode);
		plantInformationAction.pliaction.PlantDetalsAddapproxarea();
		plantInformationAction.pliaction.PlantDetailsAddstartdate();
		plantInformationAction.pliaction.PlantDetalsAddselectdate();
		plantInformationAction.pliaction.PlantDetalsAddaddressline1("3rd Floor");
		plantInformationAction.pliaction.PlantDetalsAddaddressline2("4th floor");
		plantInformationAction.pliaction.PlantDetalsAddcity("Bangalore");
		plantInformationAction.pliaction.PlantDetalsAddstate("Karnatak");
		plantInformationAction.pliaction.PlantDetalsAddcountry();
		plantInformationAction.pliaction.PlantDetalsAddpincode("560066");
		plantInformationAction.pliaction.PlantDetalsAddphone("123456789");
		plantInformationAction.pliaction.PlantDetalsAddfax("8523");
		plantInformationAction.pliaction.PlantDetalsAddemail("Vk@gmail.com");
		plantInformationAction.pliaction.PlantDetailsAddsave();
		plantInformationAction.pliaction.ABCAdd(plantname);
		

		plantInformationAction.pliaction.PlantDetalsAddaddressline1("5nd floor");
		plantInformationAction.pliaction.PlantDetalsAddaddressline2("6th floor");
		plantInformationAction.pliaction.PlantDetalsAddcity("Chennai");
		plantInformationAction.pliaction.PlantDetalsAddstate("tamil nadu");
		plantInformationAction.pliaction.PlantDetalsAddcountry();
		plantInformationAction.pliaction.PlantDetalsAddpincode("600026");
		plantInformationAction.pliaction.PlantDetalsAddphone("987456321");
		plantInformationAction.pliaction.PlantDetalsAddfax("3258");
		plantInformationAction.pliaction.PlantDetalsAddemail("kv@gmail.com");
		plantInformationAction.pliaction.PlantDetailsAddsave();
		
		
	}
	@Test
	public void BlockDetailsRun() throws InterruptedException {
		
		login.log.neulandID("AUTO_NK_QA_MGR");
		login.log.neulandPassword("Mes@12345678");
		login.log.clickherelink1();
		BaseClass.movetoMenu("Plant Information", "Block Details");
		BaseClass.sleep();
		plantInformationAction.blockdetailsaction.BlockDetailsAdd();
		plantInformationAction.blockdetailsaction.PlantCodeClick();
		plantInformationAction.blockdetailsaction.PlantCodeCpl4();
		plantInformationAction.blockdetailsaction.BlockDetailsBlockCodeClick("qwer");
//		plantInformationAction.blockdetailsaction.BlockDetailsBlockCode("qwer"); 
		plantInformationAction.blockdetailsaction.BlockDetailsBlockName("ASDF");
//		plantInformationAction.blockdetailsaction.BlockDetailsBlockStatus();
		plantInformationAction.blockdetailsaction.BlockDetailsBlockStatusActive();
		plantInformationAction.blockdetailsaction.BlockDetailsCommissioningDate();
		plantInformationAction.blockdetailsaction.BlockDetailsDescription("plantcodeajcbjhcbdhj");
		plantInformationAction.blockdetailsaction.BlockDetailsSave();
		plantInformationAction.blockdetailsaction.BlockDetailsCancel();
		plantInformationAction.blockdetailsaction.BlockDetailsSearch("qwer");
		BaseClass.sleep();
		BaseClass.sleep();
		plantInformationAction.blockdetailsaction.BlockDetailsEdit();
		
		
		plantInformationAction.blockdetailsaction.BlockDetailsDescription("poiuytrewq");
		BaseClass.sleep();
		plantInformationAction.blockdetailsaction.BlockDetailsSave();
	}
	
	@Test
	public void RoomDetailsRun() throws InterruptedException {
		
		login.log.neulandID("AUTO_NK_QA_MGR");
		login.log.neulandPassword("Mes@12345678");
		login.log.clickherelink1();
		BaseClass.movetoMenu("Plant Information", "Room Details");
		BaseClass.sleep();
		
		plantInformationAction.roomdetails.RoomDetailsAdd();
		BaseClass.sleep();
		BaseClass.sleep();
		plantInformationAction.roomdetails.RoomDetailsBlockCode("qwer");
		plantInformationAction.roomdetails.RoomDetailsBlockCodeClick();
		plantInformationAction.roomdetails.RoomDetailsRoomCode("VK18");
		plantInformationAction.roomdetails.RoomDetailsRoomName("Cheek Packing WareHouse");
		//plantInformationAction.roomdetails.RoomDeatailsUsageTypeClick();
		plantInformationAction.roomdetails.UsageTypeClickWH("WH");
		plantInformationAction.roomdetails.RoomDetailsRoomArea("16");
		plantInformationAction.roomdetails.RoomAreaSqaure();
		BaseClass.sleep();
		plantInformationAction.roomdetails.RoomAreaSqft();
		plantInformationAction.roomdetails.RoomDetailsDescription("zxcvbnm");
		plantInformationAction.roomdetails.RoomDetailsSave();
		plantInformationAction.roomdetails.RoomDetailsCancel();
		
		BaseClass.sleep();
		plantInformationAction.roomdetails.RoomDetailsSearch("qwer");
		BaseClass.sleep();
		plantInformationAction.roomdetails.RoomDetailsEdit();
		BaseClass.sleep();
		plantInformationAction.roomdetails.RoomDetailsRoomArea("18");
		plantInformationAction.roomdetails.RoomDetailsDescription("mnbvcxz");
		plantInformationAction.roomdetails.RoomDetailsSave();
	}
	
	
	
//	@AfterSuite
//	public void aftersuite()
//	{
//		BaseClass.stopDriver();
//	}
//	
}
