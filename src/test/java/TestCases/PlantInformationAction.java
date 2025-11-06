package TestCases;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;

import Utility.BaseClass;

public class PlantInformationAction {

	public PLIAction pliaction;
	public BlockDetailsAction blockdetailsaction;
	public RoomDetails roomdetails;
	public PlantInformationLogIn plantinformationlogin = new PlantInformationLogIn();
	
	
	public PlantInformationAction()
	{
		pliaction  = new PLIAction();
		blockdetailsaction	   = new BlockDetailsAction();
		roomdetails					= new RoomDetails();
		
	}
	
	public class PLIAction
	{
		
		public void ClickHere() {
			plantinformationlogin.plantloginlocator.ClickHere.click();
			
		}
		public void Save() {
			plantinformationlogin.plantloginlocator.Save.click();
		}
		public void PlantDetailsAdd() {
			plantinformationlogin.plantloginlocator.PlantDetailsAdd.click();
		}
		public void PlantDetalsAddplantname(String name) {
			plantinformationlogin.plantloginlocator.PlantDetalsAddplantname.sendKeys(name);
		}
		public void PlantDetalsAddplantcode(String name) {
			plantinformationlogin.plantloginlocator.PlantDetalsAddplantcode.sendKeys(name);
		}
		public void PlantDetalsAddapproxarea() {
			plantinformationlogin.plantloginlocator.PlantDetalsAddapproxarea.click();
			plantinformationlogin.plantloginlocator.PlantDetalsAddapproxarea.clear();
			plantinformationlogin.plantloginlocator.PlantDetalsAddapproxarea.sendKeys("5216596");
		}
		public void PlantDetailsAddstartdate() {
			plantinformationlogin.plantloginlocator.PlantDetailsAddstartdate.click();
		}
		
		public void PlantDetalsAddselectdate() throws InterruptedException {
			BaseClass.sleep();
			plantinformationlogin.plantloginlocator.PlantDetalsAddselectdate.click();
		}
		public void PlantDetalsAddaddressline1(String address) {
			BaseClass.sleep();
			plantinformationlogin.plantloginlocator.PlantDetalsAddaddressline1.sendKeys(Keys.CONTROL + "a", Keys.DELETE);
			plantinformationlogin.plantloginlocator.PlantDetalsAddaddressline1.sendKeys(address);
		}
		public void PlantDetalsAddaddressline2(String address2) {
			plantinformationlogin.plantloginlocator.PlantDetalsAddaddressline2.sendKeys(Keys.CONTROL + "a", Keys.DELETE);
			plantinformationlogin.plantloginlocator.PlantDetalsAddaddressline2.sendKeys(address2);
		}
		public void PlantDetalsAddcity(String city) {
			plantinformationlogin.plantloginlocator.PlantDetalsAddcity.sendKeys(Keys.CONTROL + "a", Keys.DELETE);
			plantinformationlogin.plantloginlocator.PlantDetalsAddcity.sendKeys(city);
		}
		public void PlantDetalsAddstate(String state) {
			plantinformationlogin.plantloginlocator.PlantDetalsAddstate.sendKeys(Keys.CONTROL + "a", Keys.DELETE);
			plantinformationlogin.plantloginlocator.PlantDetalsAddstate.sendKeys(state);
		}
		public void PlantDetalsAddcountry() {
			
			plantinformationlogin.plantloginlocator.PlantDetalsAddcountry.sendKeys("india");
		}
		public void PlantDetalsAddpincode(String Addpincode) {
			plantinformationlogin.plantloginlocator.PlantDetalsAddpincode.sendKeys(Keys.CONTROL + "a", Keys.DELETE);
			plantinformationlogin.plantloginlocator.PlantDetalsAddpincode.sendKeys(Addpincode);
		}
		public void PlantDetalsAddphone(String Addphone) {
			plantinformationlogin.plantloginlocator.PlantDetalsAddphone.sendKeys(Keys.CONTROL + "a", Keys.DELETE);
			plantinformationlogin.plantloginlocator.PlantDetalsAddphone.sendKeys(Addphone);
		}
		public void PlantDetalsAddfax(String Addfax) {
			plantinformationlogin.plantloginlocator.PlantDetalsAddfax.sendKeys(Keys.CONTROL + "a", Keys.DELETE);
			plantinformationlogin.plantloginlocator.PlantDetalsAddfax.sendKeys(Addfax);
		}
		public void PlantDetalsAddemail(String Addemail) {
			plantinformationlogin.plantloginlocator.PlantDetalsAddemail.sendKeys(Keys.CONTROL + "a", Keys.DELETE);
			plantinformationlogin.plantloginlocator.PlantDetalsAddemail.sendKeys(Addemail);
		}
		public void PlantDetailsAddsave() {
			plantinformationlogin.plantloginlocator.PlantDetailsAddsave.click();
		}
		
		public void ABCAdd(String name) throws InterruptedException {
			BaseClass.scrolldown();
			
			BaseClass.driver.findElement(By.xpath("//div[div[@class='panelTitle' and text()='"
					+ name + "']]//mat-icon")).click();
//			plantinformationlogin.plantloginlocator.ABCAdd.click();
		}
		
		}
public class BlockDetailsAction{
			
		
		//BlockDetailsAdd
		public void BlockDetailsAdd() {
			plantinformationlogin.plantloginlocator.PlantDetailsAdd.click();
		}
		
		public void PlantCodeClick() {
			BaseClass.sleep();
			plantinformationlogin.plantloginlocator.PlantCodeClick.click();
		}
		
		public void PlantCodeCpl4() {
			plantinformationlogin.plantloginlocator.PlantCodeCpl4.click();
		}
		public void BlockDetailsBlockCodeClick(String BlockCode ) {    //String BlockCode
			plantinformationlogin.plantloginlocator.BlockDetailsBlockCodeClick.click();
			plantinformationlogin.plantloginlocator.BlockDetailsBlockCodeClick.sendKeys(BlockCode);
		}
		public void BlockDetailsBlockName(String BlockName) {
			plantinformationlogin.plantloginlocator.BlockDetailsBlockName.sendKeys(BlockName);
		}
		public void BlockDetailsBlockStatus(){
			plantinformationlogin.plantloginlocator.BlockDetailsBlockStatus.click();
		}
		public void BlockDetailsBlockStatusActive() {
//			plantinformationlogin.plantloginlocator.BlockDetailsBlockStatusActive.click();
			
			BaseClass.selectDropdown(plantinformationlogin.plantloginlocator.BlockDetailsBlockStatus, "ACTIVE");
		}
		
		public void BlockDetailsCommissioningDate() {
			plantinformationlogin.plantloginlocator.CommissioningDate.click();
			BaseClass.sleep();
			plantinformationlogin.plantloginlocator.BlockDetailsCommissioningDate.click();
	   }
		public void BlockDetailsDescription(String Description ) {
			plantinformationlogin.plantloginlocator.BlockDetailsDescription.sendKeys(Keys.CONTROL + "a", Keys.DELETE);
			plantinformationlogin.plantloginlocator.BlockDetailsDescription.sendKeys(Description);
		}
		
		public void BlockDetailsSave() {
				plantinformationlogin.plantloginlocator.BlockDetailsSave.click();
			}
		public void BlockDetailsCancel() {
				plantinformationlogin.plantloginlocator.BlockDetailsCancel.click();
			}
		public void BlockDetailsSearch(String Search) {
			plantinformationlogin.plantloginlocator.BlockDetailsSearch.sendKeys(Search);
			
		}
		public void BlockDetailsEdit() {
			plantinformationlogin.plantloginlocator.BlockDetailsEdit.click();
		}
	}
public class RoomDetails{
	
	public void RoomDetailsAdd() {
		plantinformationlogin.plantloginlocator.RoomDetailsAdd.click();
	}
	
	public void RoomDetailsBlockCode(String BlockCode) {
		plantinformationlogin.plantloginlocator.RoomDetailsBlockCode.sendKeys(BlockCode);
		
	}
	
	public void RoomDetailsBlockCodeClick() {
		plantinformationlogin.plantloginlocator.RoomDetailsBlockCodeClick.click();
	}
	public void RoomDetailsRoomCode(String RoomCode) {
		plantinformationlogin.plantloginlocator.RoomDetailsRoomCode.sendKeys(RoomCode);
	}
	
	public void RoomDetailsRoomName(String RoomName) {
		plantinformationlogin.plantloginlocator.RoomDeatilsRoomName.sendKeys(RoomName);
	}
	
//	public void RoomDeatailsUsageTypeClick() {
//		plantinformationlogin.plantloginlocator.RoomDeatailsUsageTypeClick.click();
//	}
	public void UsageTypeClickWH(String ClickWH ){
		plantinformationlogin.plantloginlocator.UsageTypeClickWH.sendKeys(ClickWH);
	}
	public void RoomDetailsRoomArea(String RoomArea) {
		plantinformationlogin.plantloginlocator.RoomDetailsRoomArea.sendKeys(Keys.CONTROL + "a", Keys.DELETE);
		plantinformationlogin.plantloginlocator.RoomDetailsRoomArea.sendKeys(RoomArea);
	}
	public void RoomAreaSqaure() {
		plantinformationlogin.plantloginlocator.RoomAreaSqaure.click();
	}
	public void RoomAreaSqft() {
		plantinformationlogin.plantloginlocator.RoomAreaSqft.click();
	}
	public void RoomDetailsDescription(String Description) {
		plantinformationlogin.plantloginlocator.RoomDetailsDescription.sendKeys(Keys.CONTROL + "a", Keys.DELETE);
		plantinformationlogin.plantloginlocator.RoomDetailsDescription.sendKeys(Description);  
	}
	public void RoomDetailsSave() {
		plantinformationlogin.plantloginlocator.RoomDetailsSave.click();
	}
	
	public void RoomDetailsCancel() {
		plantinformationlogin.plantloginlocator.RoomDetailsCancel.click();
	}
	
	public void RoomDetailsSearch(String Search ) {
		plantinformationlogin.plantloginlocator.RoomDetailsSearch.sendKeys(Search);
	}
	
	
	public void RoomDetailsEdit() {
		plantinformationlogin.plantloginlocator.RoomDetailsEdit.click();
	}
	
	
	
	
	
}
}
