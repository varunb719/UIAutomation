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
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Folders;

public class POS_GUI_UGU110 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that if for any non Admin user and Test plan is denied permission and setting \"Apply Test Plan permission on Tasks\" is enabled then Tasks scheduled from that Test plan wont be visible to that User- Check for Planner"
		+ "Verify that if for any non Admin user and Test plan is denied permission and setting Apply Test Plan permission on Tasks is enabled then Tasks scheduled from that Test plan wont be visible to that User- Check for User"
		+ "Verify that if for any non Admin user and Test plan is denied permission and setting \"Apply Test Plan permission on Tasks\" is enabled then Tasks scheduled from that Test plan wont be visible to that User- Check for New non Admin User");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU110,POS_GUI_UGU111,POS_GUI_UGU112");
	}

	public POS_GUI_UGU110(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU110.", 1);
		Home.accessHome().batonLogin("admin", "admin",1);
		Testplan.accessTestplan().copyTestPlanUsingAPI("Advanced Systems Format (ASF) Test Plan", "POS_GUI_UGU110");
		String shpth1 = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		String fpath3 = shpth1+"\\AVSStreams\\stream01.avs"; 
	    Vector verifyFileParams = new Vector();
		        verifyFileParams.addElement("POS_GUI_UGU110");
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
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "GXFStreams"
				+ File.separator + "Profile.gxf";
		
		Vector verifyFileParams1 = new Vector();
		verifyFileParams1.addElement("Global Test Plan");
		verifyFileParams1.addElement("");
		verifyFileParams1.addElement("Normal");
		verifyFileParams1.addElement(Path);
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		}
		
		Accounts.accessAccounts().createUserInGroup("user2", "user_rights");
		Browser.getBrowserInstance().delay(5);
		 ArrayList<String> userRoles = new ArrayList<>();
	        userRoles.add("planner");
	        userRoles.add("user");
	        userRoles.add("user2");

	        for (String role : userRoles) {
	    Home.accessHome().batonLogin("admin", "admin", 1);
		Navigator.navigateTo("Users");
		Accounts.accessAccounts().clickOnUserLoginID(role);
		Accounts.accessAccounts().NavigateToPermissionsinAccountSection();

		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Test Plans");
		Browser.getBrowserInstance().delay(5);
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("Apply Test Plan permission on Tasks");
		
		Browser.getBrowserInstance().delay(1);
		SuiteUtility.accessSuiteUtility().clickonsliderbtnaftertext( 
				"POS_GUI_UGU110", "Allowed");
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		
		Browser.getBrowserInstance().delay(2);
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin(role, role, 1);
		Navigator.navigateTo("Tasks");
		
		int flag = 0;
		WebElement elem1 = SuiteUtility.accessSuiteUtility().getAnchorTagwithText("Profile.gxf");
		if(elem1!= null) {
			flag =1;
		}
		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_UGU] : Testplan with Allow permission is in the task list: ",1,"EQ",flag,1);
		
		
		int flg = 0;
		    WebElement elem = SuiteUtility.accessSuiteUtility().getAnchorTagwithText("stream01.avs");
		    flg= (elem == null) ? 1 : 0;

		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_UGU] : Testplan with denied permission is not in the task list: ",1,"EQ",flg,1);
		
		
		Home.accessHome().batonLogin("admin", "admin", 1);
		Navigator.navigateTo("Users");
		Accounts.accessAccounts().clickOnUserLoginID(role);
		Accounts.accessAccounts().NavigateToPermissionsinAccountSection();

		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Test Plans");
		Browser.getBrowserInstance().delay(5);
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Apply Test Plan permission on Tasks"), 0);
		Home.accessHome().batonLogout(1);
	}
	        
}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Cleanup initiated for POS_GUI_UGU110 ..... ",
				1);
		String token = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");
		Home.accessHome().batonLogin("admin", "admin",1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("POS_GUI_UGU110");
		String [] account = {"user2"};
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(token);

	}
}
