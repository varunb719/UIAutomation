package com.interra.baton.testcaseSuite.LDAP;

import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_LUGU29 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	  Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that any LDAP user can view and open the task from Tasks page --> My Groups if user is not a part of group"
				+ "Check that LDAP user can view his scheduled tasks on my tasks page");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_LUGU29, POS_GUI_LUGU30");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_LUGU29(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	  Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_LUGU29.", 1);
		
		/**** Go to LDAP Server Page and Register ****/
		HashMap<String,String> data = new  HashMap<String,String> ();
		data.put("Host", "192.168.4.19");
		data.put("Port", "389");
		data.put("Use SSL", "OFF");
		data.put("Bind DN", "CN=media,CN=Users,DC=interranoida,DC=com");
		data.put("Bind password", "CMmzG^t6HUhw");
		data.put("Login Attribute", "sAMAccountName");
//		data.put("Role Attribute", "title");

		Accounts.accessAccounts().registerLDAPServer(data);
		
		/**** Now go to advanced settings ****/
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Advanced Settings");
		Browser.getBrowserInstance().delay(1);
		
		/**** Add user Search base ****/
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
		
		Accounts.accessAccounts().SetSearchBaseForLDAPUserorGroupSettings("ldapUserSettings", "OU=Automation,OU=Interra,DC=interranoida,DC=com", 1);
		
		/**** With this add other settings also ****/
		WebElement id = SuiteUtility.accessSuiteUtility().getInputElementAfterText("ID Attribute");
		WebUtilityNew.accessWebUtilityNew().setElementText(id, "cn");
		
		WebElement title = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Title Attribute");
		WebUtilityNew.accessWebUtilityNew().setElementText(title, "cn");
		
		/**** Save the settings ****/
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
		
		/**** Activate LDAP server ****/
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("OK");
		
		/**** Navigate to Baton --> Setup --> Account --> LDAP users ****/
		
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/LdapUsers");
		
		/*** Click any user ***/
		List<WebElement> elem = SuiteUtility.accessSuiteUtility().getlinkText("auto.u1");
		
		for (WebElement user : elem){
			if(user.isDisplayed())
				WebUtility.accessWebUtility().clickElement(user);
		}
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
		
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("System Administrator");
		
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("Test Plans Manager");
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
		
		/**** Navigate to Baton --> Setup --> Account --> LDAP users ****/
		
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/LdapUsers");
		
		/*** Click any user ***/
		elem = SuiteUtility.accessSuiteUtility().getlinkText("auto.u2");
		
		for (WebElement user : elem){
			if(user.isDisplayed())
				WebUtility.accessWebUtility().clickElement(user);
		}
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
				
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("Test Plans Manager");
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
		
		/**** Navigate to Baton --> Setup --> Account --> LDAP users ****/
		
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/LdapUsers");
		
		/*** Click any user ***/
		elem = SuiteUtility.accessSuiteUtility().getlinkText("auto.u3");
		
		for (WebElement user : elem){
			if(user.isDisplayed())
				WebUtility.accessWebUtility().clickElement(user);
		}
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
		
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("User");
		
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("Baton Viewer");
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
		
		/**** Navigate to Baton --> Setup --> Account --> LDAP users ****/
		
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/LdapUsers");
		
		/*** Click any user ***/
		elem = SuiteUtility.accessSuiteUtility().getlinkText("auto.u4");
		
		for (WebElement user : elem){
			if(user.isDisplayed())
				WebUtility.accessWebUtility().clickElement(user);
		}
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
		
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("Baton Viewer");
				
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
		
		String path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation()+"/Baton Regression/Oliver_Data/Data1/TestStreams/MPEG2PSStreams/EastComm/EastComm_Sample.mpg";
		/** Schedule a File.*/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("auto.u1", "xp2#$kal1");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("AllFormatTestPlan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(path);	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 
		/**Wait for task to be finished. */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		/** Schedule file for Profiling. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("auto.u1", "xp2#$kal1");
		Vector parameter = new Vector();
		parameter.addElement(path);
		try {
			AdminBaton.execute("Profiles.profileFile", parameter);
		} catch (Exception e) {
			e.printStackTrace();
		}
		/** Wait for Task to finish. **/
		Profiler.accessProfiler().waitForTaskFinished();
		
		/** Schedule a File.*/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("auto.u2", "xp2#$kal1");
		verifyFileParams = new Vector();
		verifyFileParams.addElement("AllFormatTestPlan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(path);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 
		/**Wait for task to be finished. */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		/** Schedule file for Profiling. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("auto.u2", "xp2#$kal1");
		parameter = new Vector();
		parameter.addElement(path);
		try {
			AdminBaton.execute("Profiles.profileFile", parameter);
		} catch (Exception e) {
			e.printStackTrace();
		}
		/** Wait for Task to finish. **/
		Profiler.accessProfiler().waitForTaskFinished();
		
		/** Schedule a File.*/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("auto.u3", "xp2#$kal1");
		verifyFileParams = new Vector();
		verifyFileParams.addElement("AllFormatTestPlan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(path);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 
		/**Wait for task to be finished. */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		/** Schedule file for Profiling. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("auto.u3", "xp2#$kal1");
		parameter = new Vector();
		parameter.addElement(path);
		try {
			AdminBaton.execute("Profiles.profileFile", parameter);
		} catch (Exception e) {
			e.printStackTrace();
		}
		/** Wait for Task to finish. **/
		Profiler.accessProfiler().waitForTaskFinished();
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("auto.u1", "xp2#$kal1", 1);
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("My Groups");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		List<WebElement> admintask = SuiteUtility.accessSuiteUtility().getlinkText("EastComm_Sample.mpg");
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("My Tasks");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		List<WebElement> adminmytask = SuiteUtility.accessSuiteUtility().getlinkText("EastComm_Sample.mpg");
		
		Profiler.accessProfiler().gotoProfiler();
		
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("My Groups");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		List<WebElement> adminprofile = SuiteUtility.accessSuiteUtility().getlinkText("EastComm_Sample.mpg");
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("My Tasks");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		List<WebElement> adminmytaskprofile = SuiteUtility.accessSuiteUtility().getlinkText("EastComm_Sample.mpg");
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("auto.u2", "xp2#$kal1", 1);
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("My Groups");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		List<WebElement> plannertask = SuiteUtility.accessSuiteUtility().getlinkText("EastComm_Sample.mpg");
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("My Tasks");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		List<WebElement> plannermytask = SuiteUtility.accessSuiteUtility().getlinkText("EastComm_Sample.mpg");
		
		Profiler.accessProfiler().gotoProfiler();
		
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("My Groups");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		List<WebElement> plannerprofile = SuiteUtility.accessSuiteUtility().getlinkText("EastComm_Sample.mpg");
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("My Tasks");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		List<WebElement> plannermytaskprofile = SuiteUtility.accessSuiteUtility().getlinkText("EastComm_Sample.mpg");
		
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("auto.u3", "xp2#$kal1", 1);
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("My Groups");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		List<WebElement> usertask = SuiteUtility.accessSuiteUtility().getlinkText("EastComm_Sample.mpg");
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("My Tasks");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		List<WebElement> usermytask = SuiteUtility.accessSuiteUtility().getlinkText("EastComm_Sample.mpg");
		
		Profiler.accessProfiler().gotoProfiler();
		
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("My Groups");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		List<WebElement> userprofile = SuiteUtility.accessSuiteUtility().getlinkText("EastComm_Sample.mpg");
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("My Tasks");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		List<WebElement> usermytaskprofile = SuiteUtility.accessSuiteUtility().getlinkText("EastComm_Sample.mpg");
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("auto.u4", "xp2#$kal1", 1);
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("My Groups");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		List<WebElement> viewertask = SuiteUtility.accessSuiteUtility().getlinkText("EastComm_Sample.mpg");
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("My Tasks");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		List<WebElement> viewermytask = SuiteUtility.accessSuiteUtility().getlinkText("EastComm_Sample.mpg");
		
		Profiler.accessProfiler().gotoProfiler();
		
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("My Groups");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		List<WebElement> viewerprofile = SuiteUtility.accessSuiteUtility().getlinkText("EastComm_Sample.mpg");
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("My Tasks");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		List<WebElement> viewermytaskprofile = SuiteUtility.accessSuiteUtility().getlinkText("EastComm_Sample.mpg");
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : All the task schduled from Admin/Planner/User roles should be displayed", 1, "EQ",
				(admintask.size()==3 && adminprofile.size()==3 && plannertask.size()==3 && plannerprofile.size()==3 && usertask.size()==3 
				&& userprofile.size()==3 && viewertask.size()==3 && viewerprofile.size()==3)?1:0, 1);
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Only Tasks scheduled form particular user should be displayed in My Task section", 1, "EQ",
				(adminmytask.size()==1 && adminmytaskprofile.size()==1 && plannermytask.size()==1 && plannermytaskprofile.size()==1 && usermytask.size()==1 
				&& usermytaskprofile.size()==1 && viewermytask==null && viewermytaskprofile==null)?1:0, 1);
		
	}
	
	/*******************
	  Clean the State *
	 *******************/
	public final void cleanState() {
		
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_LUGU29", 1);
		
		try{
			Home.accessHome().batonLogin("admin","admin", 1);
		}
		catch(Exception e){
			System.out.println("Baton is login state");
		}
		
		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		
		/** Delete LDAP server. **/
		Accounts.accessAccounts().gotoLDAPServerPage();
		
		Browser.getBrowserInstance().delay(1);
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("deleteButton");
		
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("OK");
		
		/**** Go to LDAP Server Page and Register ****/
		HashMap<String,String> data = new  HashMap<String,String> ();
		data.put("Host", "192.168.4.19");
		data.put("Port", "389");
		data.put("Use SSL", "OFF");
		data.put("Bind DN", "CN=media,CN=Users,DC=interranoida,DC=com");
		data.put("Bind password", "CMmzG^t6HUhw");
		data.put("Login Attribute", "sAMAccountName");
//		data.put("Role Attribute", "title");

		Accounts.accessAccounts().registerLDAPServer(data);
		
		/**** Now go to advanced settings ****/
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Advanced Settings");
		Browser.getBrowserInstance().delay(1);
		
		/**** Add user Search base ****/
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
		
		Accounts.accessAccounts().SetSearchBaseForLDAPUserorGroupSettings("ldapUserSettings", "", 1);
		
		/**** With this add other settings also ****/
		WebElement id = SuiteUtility.accessSuiteUtility().getInputElementAfterText("ID Attribute");
		WebUtilityNew.accessWebUtilityNew().setElementText(id, "");
		
		WebElement title = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Title Attribute");
		WebUtilityNew.accessWebUtilityNew().setElementText(title, "");
			
		/**** Save the settings ****/
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
		
		/**** Activate LDAP server ****/
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Cancel");
		
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Server Settings");
		
		Browser.getBrowserInstance().delay(1);
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("deleteButton");
		
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("OK");
		
	}
}
