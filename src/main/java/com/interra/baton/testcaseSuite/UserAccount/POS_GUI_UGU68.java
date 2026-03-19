package com.interra.baton.testcaseSuite.UserAccount;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_UGU68 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify new owner of tasks , alerts, SF when owner deltes a user having lesser role than the owner");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU68");
		
	}
	
	public POS_GUI_UGU68(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU75.",	1);
		/* 1.)Login to baton using admin user 
		2.)move to setup>accounts>users page 
		3.)create 2 users say user1 with user rights and user2 with admin rights 
		4.)login with user1 and schedule some tasks 5.)now logout and login with user2 
		6.)delete user1 
		7.)Now check the user of tasks scheduled by user1 on all tasks page, search page and VR of such tasks
	*/
		//Navigator.navigateTo("Users");
		createUserInGroup("user1" , "user_rights");
		createUserInGroup("user2", "admin_rights");	
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user1", "user1",1);
		String filePath = "10 minutes.mxf";
		
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("user1","user1");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().
				getSharedLocationPath()+"/BatonDump/TestStreams/MXF/"+filePath);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
			}
		/** Wait for task finished.**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user2", "user2", 1);
		
		Browser.getBrowserInstance().delay(2);
		Navigator.navigateTo("Users");
		
		String [] account = {"user1"};
		
		/* Delete New Account */
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
		
		Navigator.navigateTo("Tasks");
		Browser.getBrowserInstance().delay(10);
	//	SuiteUtility.accessSuiteUtility().clickOnDivWithText("All Tasks");
		
		int Userflg = MonitorTask.accessMonitorTask().AddRemoveColumnUsingXpath("User",1);		
		TLM.accessTLM().addReport("[UserAccount| POS_GUI_UGU30] : User Config Column Working", (Userflg > 0));
		
		WebElement DeletedUser = SuiteUtility.accessSuiteUtility().getDivElementText("user1");
		
		TLM.accessTLM().addReport("[REPORT | Testcase] : Deleted user Name showing in Task Page.",1,"EQ",0, (DeletedUser.isDisplayed()?0:1));
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow(filePath);
		Browser.getBrowserInstance().delay(8);
		TLM.accessTLM().addReport("[ UserAccount  | POS_GUI_UGU68 ] : VR Open Properly ", 1, "EQ",1 , (windowdata==null)?0:1);
		
		TreeMap<String,String> Summarydetails = VerificationReport.accessVerificationReport().getVRSumarryData(filePath);
		if(Summarydetails.get("Scheduled By").contains("user1(deleted)")){
			TLM.accessTLM().addReport("[REPORT | Testcase] : User1 Name showing in VR.",1,"EQ",1, 1);
		}else {
			TLM.accessTLM().addReport("[REPORT | Testcase] : : User1 Name showing in VR.",1,"EQ",0, 1);
		}
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		
		
		TreeMap<String , String> map = new TreeMap<String, String>();
		ArrayList<String> list2 = new ArrayList<String>();
		TreeMap<String, ArrayList<String>> map2 = new TreeMap<String, ArrayList<String>>();
		List<String> internalList = new ArrayList<String>();
		list2.add("New User");
		map2.put("User Name", list2); 
		MonitorTask.accessMonitorTask().searchTasks(map,map2, "OFF");
		/******************** Validation of Search through New user name. ****************************/
		Browser.getBrowserInstance().delay(5);
		internalList = this.conditionCheck();
		if(internalList.size()==2 && internalList.contains("10 minutes.mxf")){
			this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] : Search based on user1 .", 1, "EQ", 1, 1);
			return;
			}
		this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] :   Search based on user1 .", 1, "EQ", 0, 1);
		
		
		
	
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
	
	public void createUserInGroup(String user, String rights) {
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
		if(rights.contains("admin_rights")) {
			Role.put("Test Plans Manager", "yes");
			Role.put("System Administrator", "yes");
		}
		
		HashMap <String, HashMap <String, String>> data = new HashMap <String, HashMap <String, String>>();
		data.put("Name", Name);
		data.put("E-mail", Email);
		data.put("Login ID", LoginID);
		data.put("Roles", Role);				
		Accounts.accessAccounts().editUserAccount(data, "Save");

		/*** POS_GUI_UGG2 starts here ***/
		TreeMap<String,String> map1 = new  TreeMap<String,String> ();
		map1.put("Name *","Group_UGU68");
		map1.put("Description","Group_UGU68");
		Accounts.accessAccounts().registerGroup(map1, 1);;
		
		Accounts.accessAccounts().gotoAccountsPage();
		Browser.getBrowserInstance().delay(2);
	//	Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Users");
		Accounts.accessAccounts().clickOnUserLoginID(user);
		//Accounts.accessAccounts().clickOnButton("edit");
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		Browser.getBrowserInstance().delay(5);
		Accounts.accessAccounts().clickOnButton("addGroup");
		Browser.getBrowserInstance().delay(5);
	
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("Group_UGU68");
		Browser.getBrowserInstance().delay(5);
		//CommonUtility.getDisplayedElement("ADD_GROUP").click();
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Add");
		Browser.getBrowserInstance().delay(5);

		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		
		
		
		
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU75.",	1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		
		Browser.getBrowserInstance().delay(2);
		Navigator.navigateTo("Users");
		
		String [] account = {"user2"};
		
		/* Delete New Account */
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
		

		String [] accountGroup = {"Group_UGU68"};
		Accounts.accessAccounts().deleteAccounts(accountGroup, "Groups", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
     }

}

