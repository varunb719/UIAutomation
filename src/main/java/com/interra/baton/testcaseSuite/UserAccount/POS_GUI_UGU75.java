package com.interra.baton.testcaseSuite.UserAccount;

import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.AccountsOR;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGU75 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verfiy tasks dispalyed and its users when all users of a group delted");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU75");
		attributeMap.put("SVN_REVISION","BTN-30234");
	}
	
	public POS_GUI_UGU75(Browser browser) {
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
		2.)move to setup>accounts>users page  */ 
		
		
		
		
		
		
		Accounts.accessAccounts().gotoAccountsPage();
		Browser.getBrowserInstance().delay(2);
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Users");
		
		/* 3.)create 2 users with admin rights say user1 and user2  
		5.)login with user1 and schedule some tasks 
		6.)login with user 2 an schedule some tasks */
		createUserInGroup("user1" , "10 minutes.mxf");
		createUserInGroup("user2","¥«¹«§.mxf");
		
		/* 7.)delted user1 from user2  */
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user2","user2", 1);
		
		String [] account1 = {"user1"};
		Accounts.accessAccounts().deleteAccounts(account1, "Users", 1);
		/* 8.)delet user 2 from admin user */
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin", 1);
		
		String [] account2 = {"user2"};
		Accounts.accessAccounts().deleteAccounts(account2, "Users", 1);
		
		/*  9.)Now check for the group 
		 * 10.)check on all task page by clicking on "my group" link */
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("My Groups");
		//gropu is retained with no users On searching on that group, proper result returned
		int flg=0;
		try {
			String s = Browser.getBrowserInstance().getDriverInstance().				
			findElement(By.xpath("//div[contains(@class,'FileNameLink')]")).getText();
			if(s.contains("10 minutes.mxf") || s.contains("¥«¹«§.mxf")) {				
				flg++;
			}
			TLM.accessTLM().addReport("Not exist", 1, "EQ", 0, 1);
		}
		catch(Exception e) {
			TLM.accessTLM().addReport("Not exist", 1, "EQ", 1, 1);
		}
		
	}
	
	
	public void createUserInGroup(String user, String fileName) {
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
		/* Create New Group */
		TreeMap<String, String> map1= new TreeMap<String, String>();
		map1.put("Name *", "Group_UGU68");
		Accounts.accessAccounts().registerGroup(map1, 1);
		
		Accounts.accessAccounts().gotoAccountsPage();
		Browser.getBrowserInstance().delay(2);
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Users");
		Accounts.accessAccounts().clickOnUserLoginID(user);
		//Accounts.accessAccounts().
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		Browser.getBrowserInstance().delay(5);
		Accounts.accessAccounts().clickOnButton("addGroup");
		Browser.getBrowserInstance().delay(5);
	
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("Group_UGU68");
		Browser.getBrowserInstance().delay(5);
		AccountsOR.getDisplayedElement("ADD_GROUP").click();
		Browser.getBrowserInstance().delay(5);
		//Accounts.accessAccounts().clickOnButton("save");
		WebUtility.accessWebUtility().selectFormButton(null,"Save");
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin(user, user,1);
		
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject(user,user);
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().
				getSharedLocationPath()+"/BatonDump/TestStreams/MXF/"+fileName);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
			}
		/** Wait for task finished.**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU75.",	1);
		
     }

}
