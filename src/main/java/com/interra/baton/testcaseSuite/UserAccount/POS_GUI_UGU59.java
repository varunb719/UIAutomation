package com.interra.baton.testcaseSuite.UserAccount;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_UGU59 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify the new owner of tasks which was scheduled by deleted user");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU59");
		attributeMap.put("SVN_REVISION","BTN-30234");
	}
	
	public POS_GUI_UGU59(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU59.",	1);
		/* 1.)Login to baton using admin user 
		 * 2.)move to setup>accounts>users page 
		 */
		/*  Go to User Account */	
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}
		Accounts.accessAccounts().gotoAccountsPage();
		Browser.getBrowserInstance().delay(2);
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Users");
		
		/* 3.)create 2 users with admin rights say user1 and user2 */
		createUser("user1");
		createUser("user2");
		
		/* 4.)login with user1 and schedule some tasks */		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user1", "user1",1);
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("user1","user1");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().
				getSharedLocationPath()+"/BatonDump/TestStreams/MXF/10 minutes.mxf");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
			}
		/** Wait for task finished.**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		/* 5.)now logout and login with user2  */
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user2","user2", 1);
		Browser.getBrowserInstance().delay(2);
		
		/* 6.)delete user1  */		
		Accounts.accessAccounts().gotoAccountsPage();
		Browser.getBrowserInstance().delay(2);
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Users");
		String [] account = {"user1"};
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
	
		/* 7.)Now check the user of tasks scheduled by user1 on all tasks page, 
		 * search page and VR of such tasks
		 */		
		Navigator.navigateTo("TASKS");
		int UserFlg= MonitorTask.accessMonitorTask().AddRemoveColumnUsingXpath("User",1);		
		TLM.accessTLM().addReport("[Testcase | UserAccount] : User Config Column Working",1 ,"EQ",1, (UserFlg > 0 ?1:0));
		
		Browser.getBrowserInstance().delay(6);
		WebElement userExist = MonitorTask.accessMonitorTask().getMonitorColumn("User");		
		TLM.accessTLM().addReport("[Testcase | UserAccount] : owner should remain the same (user1) ",userExist.getText().contains("user1"));
		
		boolean disableUser = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@style='color:#727272;']")).isDisplayed();
		TLM.accessTLM().addReport("[Testcase | UserAccount] : Deleted user should be indicated on search page as disbaled",disableUser);
			
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		TLM.accessTLM().addReport("[UserAccount | Testcase] : VR of such tasks should open properly", 1);
		TreeMap<String , String> map = new TreeMap<String, String>();
		List<String> internalList = new ArrayList<String>();
		
		ArrayList<String> list = new ArrayList<String>();
		TreeMap<String, ArrayList<String>> map1 = new TreeMap<String, ArrayList<String>>();
		list.add("user1");
		map1.put("User Name", list); 
		
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		Browser.getBrowserInstance().delay(5);
		internalList = this.conditionCheck();
		if(internalList.size() == 2 && internalList.contains("10 minutes.mxf")){
			this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] :  Search of such tasks should work fine", 1, "EQ", 1, 1);
			return;
			}
		
		this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] :  Search of such tasks should work fine", 1, "EQ", 0, 1);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		
		TreeMap<String,String> data2 = VerificationReport.accessVerificationReport().getVRSumarryData("10 minutes.mxf");
		 String scheduledBy = data2.get("Scheduled By");
		 System.out.println("result1 : " +scheduledBy);
		 
				
		 TLM.accessTLM().addReport(" [ UserAccount | POS_GUI_UGU59 ] : Verification report showing deleted user name ",scheduledBy.contains("user1(deleted)"));
			
	}
		/**
		 * This method is used to verify the result
		 */
		private List<String> conditionCheck(){
			Browser.getBrowserInstance().delay(5);
			  int fileName = -1;
			  for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
						ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
				  Table objTable = new Table(elem);
					fileName = objTable.getColIdxOfHeader("File");
					if (fileName > 0 )
						break;
			  }
			  List<String> list1= new ArrayList<String>();
		      	  List<WebElement> l= new ArrayList<WebElement>();
		      	  l=ElementParser.accessParser().getListOfElements("table",
							ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj());
			  for (WebElement elem : l){
	        Table objTable = new Table(elem);  
		        	for(WebElement ele : objTable.getElementObjListOfCell(0, fileName) ){
	                  list1.add(ele.getText());
			  }
			  }
			list1=SuiteUtility.accessSuiteUtility().removeDuplicates(list1);
			return list1;
		}
	
		
		
	
	public void createUser(String user) {
		/* Register user  */
		String userName = user;
		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Name *", userName);
		map.put("Login ID *", userName);
		map.put("Password *", userName);		
		map.put("Confirm Password *",userName);		
		Accounts.accessAccounts().registerUser(map, 1);
				
		/* Give Admin rights to assign all roles */
		Accounts.accessAccounts().clickOnUserLoginID(userName);
		HashMap <String, String> Name = new HashMap <String, String>();
		HashMap <String, String> LoginID = new HashMap <String, String>();
		LoginID.put("Login ID", userName);		
		HashMap <String, String> Email = new HashMap <String, String>();
		Email.put("E-mail", "abc@abc.com");
		Name.put("Name", userName);		
		HashMap <String, String> Role = new HashMap <String, String>();
		Role.put("User", "yes");
		Role.put("Baton Viewer", "yes");
		Role.put("Test Plans Manager", "yes");
		Role.put("System Administrator", "yes");
		HashMap <String, HashMap <String, String>> data = new HashMap <String, HashMap <String, String>>();
		data.put("Name", Name);
		data.put("E-mail", Email);
		data.put("Login ID", LoginID);
		data.put("Roles", Role);				
		Accounts.accessAccounts().editUserAccount(data, "Save");
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU59.",	1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin",1);
		String [] account = {"user2"};
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
		Navigator.navigateTo("TASKS");
		
		/* Delete scheduled file */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}
     }


}
