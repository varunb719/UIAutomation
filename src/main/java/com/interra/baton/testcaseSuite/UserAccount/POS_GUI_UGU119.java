package com.interra.baton.testcaseSuite.UserAccount;

import java.io.File;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.AccountsOR;
import com.interra.baton.guiDataBase.SmartFolderOR;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Folders;

public class POS_GUI_UGU119 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Check converting Non Admin user to Admin then Setting should not be displayed");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU119");
	}

	public POS_GUI_UGU119(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU119.", 1);
		Home.accessHome().batonLogin("admin", "admin",1);
		Testplan.accessTestplan().copyTestPlanUsingAPI("Advanced Systems Format (ASF) Test Plan", "POS_GUI_UGU119");
		String shpth1 = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		String fpath3 = shpth1+"\\AVSStreams\\stream01.avs"; 
	    Vector verifyFileParams = new Vector();
		        verifyFileParams.addElement("POS_GUI_UGU119");
		        verifyFileParams.addElement("");
		        verifyFileParams.addElement("High");
		        verifyFileParams.addElement(fpath3);
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector<String>());
		}
		catch(Exception e){
			System.out.println("No Task to delete"); 
		}
		
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		}
		
		Accounts.accessAccounts().gotoAccountsPage();
		Browser.getBrowserInstance().delay(2);
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Users");	
		String userName = "POS_GUI_UGU119";
		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Name *", userName);
		map.put("Login ID *", userName);
		map.put("Password *", userName);		
		map.put("Confirm Password *",userName);		
		Accounts.accessAccounts().registerUser(map, 1);
		
		Browser.getBrowserInstance().delay(4);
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
		
		
	Home.accessHome().batonLogout(1);
	Home.accessHome().batonLogin(userName, userName, 1);
	Navigator.navigateTo("Users");
	Accounts.accessAccounts().clickOnUserLoginID(userName);
	Accounts.accessAccounts().NavigateToPermissionsinAccountSection();
		
	String permissionLabel = "Apply Test Plan permission on Tasks";
	boolean permissionVisible = false;
	 try {
		  WebElement permissionElement = AccountsOR.getElement("ApplyTaskPermission");
		    if (permissionElement != null && permissionElement.isDisplayed()) {
		          permissionVisible = true;
		        }
		 } catch (Exception ex) {
		       System.out.println("Element ApplyTaskPermission -> " + ex.getMessage());
	 }

		 int actualResult;
		 if (permissionVisible) {
		      actualResult = 0; 
		   } else {
		     actualResult = 1; 
	 }

	 this.objBrowser.objTLM.addReport("[ REPORT | POS_GUI_UGU119 ] : " + permissionLabel + " is visible → [FAIL]", 1, "EQ", actualResult, 1);
		
	 Navigator.navigateTo("Users");
	 Accounts.accessAccounts().clickOnUserLoginID(userName);
	 Accounts.accessAccounts().NavigateToPermissionsinAccountSection();

	 SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Test Plans");
	 Browser.getBrowserInstance().delay(5);
	 WebUtility.accessWebUtility().selectFormButton(null, "Edit");
			
	 SuiteUtility.accessSuiteUtility().clickonsliderbtnaftertext("POS_GUI_UGU119", "Allowed");
	 Accounts.accessAccounts().clickOnButton("save");
	 Navigator.navigateTo("Tasks");
	 int flag = 0;
	 WebElement elem1 = SuiteUtility.accessSuiteUtility().getAnchorTagwithText("stream01.avs");
		if (elem1 != null) {
			   flag = 1;
		}

	this.objBrowser.objTLM.addReport(" [ REPORT | POS_GUI_UGU ] : Testplan with denied permission is in the task list: ", 1, "EQ",flag,1);
}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_UGU119 ..... ",
				1);
		String token = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");
		Home.accessHome().batonLogin("admin", "admin", 1);
		Navigator.navigateTo("Users");
		Accounts.accessAccounts().clickOnUserLoginID("POS_GUI_UGU119");
		Accounts.accessAccounts().NavigateToPermissionsinAccountSection();

		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Test Plans");
		Browser.getBrowserInstance().delay(5);
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Apply Test Plan permission on Tasks"), 0);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("POS_GUI_UGU119");
		String [] account = {"POS_GUI_UGU119"};
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(token);

	}
}
