package actionMethod;

import locator.LogInPage;

public class loginaction 
{

	public Log log;
	

	public LogInPage loginpage = new LogInPage();

	public loginaction() 
	{

		log = new Log();
	}

	public class Log
	{

		//public void clickherelink(){
		//loginpage.loginLocator.ClickHere.click();
		//}
		//public void clickbackto(){
		//loginpage.loginLocator.BackToLogIn.click();
		//}
		public void neulandID(String ID){
			loginpage.loginLocator.neulandID.sendKeys(ID);                             //Naveen_PM         AUTO_NK_QA_MGR 
			
		}
		public void neulandPassword(String Password){
			loginpage.loginLocator.neulandPassword.sendKeys(Password);					//Naveenk@11399			Mes@12345678
		}
		public void clickherelink1(){
			loginpage.loginLocator.ClickHere1.click();
		}
		//public void clickherelink2(){
			//loginpage.loginLocator.ClickHere2.click();
		//}
		public void MaintDue(){
			loginpage.logInPam.MaintDue.click();
		}
		public void CalendarView() {
			loginpage.logInPam.CalendarView.click();
		}
		public void SelectMonth() {
			loginpage.logInPam.SelectMonth.click();
		}
		public void SelectNov() {
			loginpage.logInPam.SelectNov.click();
		}
		public void MonthNovEnter() {
			loginpage.logInPam.MonthNovEnter.click();
		}
	}

}
