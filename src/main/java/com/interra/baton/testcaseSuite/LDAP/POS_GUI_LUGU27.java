package com.interra.baton.testcaseSuite.LDAP;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.AccountsOR;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_LUGU27 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> usermap;
	private XmlRpcClient AdminBaton;

	/***********************
	  Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Verification report is working fine if we login with any user"
				+ "Note: Check with LDAP users (which has all roles, check one by one role)");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_LUGU27");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_LUGU27(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	  Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_LUGU27.", 1);
		
		String path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation()+"/Baton Regression/Oliver_Data/Data1/TestStreams/MPEG2PSStreams/EastComm/EastComm_Sample.mpg";
		/** Schedule a File.*/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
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
		
		/**** Click any LDAP user ****/
		WebElement user = AccountsOR.getListOfElements("USERORGROUPNAMES").get(1);
		
		String admin = user.getText();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on user", 1, "EQ",
				WebUtilityNew.accessWebUtilityNew().clickElement(user), 1);
		
		/****  ADMIN role.****/
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
		
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("System Administrator");
		
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("Test Plans Manager");
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Message as 'Role(s) updated successfully.' is displayed.", 1, "EQ",
				SuiteUtility.accessSuiteUtility().verifyToastContent("User details updated successfully"), 1);
		
		/**** Navigate to Baton --> Setup --> Account --> LDAP users ****/
		
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/LdapUsers");
		
		/**** Click any LDAP user ****/
		user = AccountsOR.getListOfElements("USERORGROUPNAMES").get(2);
		
		String planner = user.getText();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on user", 1, "EQ",
				WebUtilityNew.accessWebUtilityNew().clickElement(user), 1);
		
		/****  planner role.****/
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
		
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("Test Plans Manager");
				
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Message as 'Role(s) updated successfully.' is displayed.", 1, "EQ",
				SuiteUtility.accessSuiteUtility().verifyToastContent("User details updated successfully"), 1);
		
		/**** Navigate to Baton --> Setup --> Account --> LDAP users ****/
		
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/LdapUsers");
		
		/**** Click any LDAP user ****/
		user = AccountsOR.getListOfElements("USERORGROUPNAMES").get(3);
		
		String User = user.getText();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on user", 1, "EQ",
				WebUtilityNew.accessWebUtilityNew().clickElement(user), 1);
		
		/****  user role.****/
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
		
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("Baton Viewer");
				
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Message as 'Role(s) updated successfully.' is displayed.", 1, "EQ",
				SuiteUtility.accessSuiteUtility().verifyToastContent("User details updated successfully"), 1);
		
		/**** Navigate to Baton --> Setup --> Account --> LDAP users ****/
		
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/LdapUsers");
		
		/**** Click any LDAP user ****/
		user = AccountsOR.getListOfElements("USERORGROUPNAMES").get(4);
		
		String viewer = user.getText();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on user", 1, "EQ",
				WebUtilityNew.accessWebUtilityNew().clickElement(user), 1);
		
		/****  viewer role.****/
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
		
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("User");
		
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("Baton Viewer");
				
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Message as 'Role(s) updated successfully.' is displayed.", 1, "EQ",
				SuiteUtility.accessSuiteUtility().verifyToastContent("User details updated successfully"), 1);
		
		/**** Login in Baton with LDAP user ****/
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin(admin, "xp2#$kal1", 1);
		
		/**** Open VR of already scheduled task and select detailed report template ****/
		Navigator.navigateTo("TASKS");
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("EastComm_Sample.mpg");
		
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		
		/**** Goto different tabs and sub-tabs of following – 
		 * Summary, error, info, content layout, audio timeline, statistics,comments, audit trails. ****/
		int flag = 0;
		String array[] = {"Errors","Info","Content Layout","Audio Timeline","Statistics","Comments","SCTE","Scene Change","Audit Trail","Summary"};
		for(String tab : array){
			flag = flag + SuiteUtility.accessSuiteUtility().clickOnDivWithText(tab);
		}
	
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : With all users same tab and information should be displayed", 1, "EQ",
				flag, 10);
		
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		
		/**** Login in Baton with LDAP user ****/
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin(planner, "xp2#$kal1", 1);
		
		/**** Open VR of already scheduled task and select detailed report template ****/
		Navigator.navigateTo("TASKS");
		windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("EastComm_Sample.mpg");
		
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		
		/**** Goto different tabs and sub-tabs of following – 
		 * Summary, error, info, content layout, audio timeline, statistics,comments, audit trails. ****/
		flag = 0;
		for(String tab : array){
			flag = flag + SuiteUtility.accessSuiteUtility().clickOnDivWithText(tab);
		}
	
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : With all users same tab and information should be displayed", 1, "EQ",
				flag, 10);
		
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		
		/**** Login in Baton with LDAP user ****/
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin(User, "xp2#$kal1", 1);
		
		/**** Open VR of already scheduled task and select detailed report template ****/
		Navigator.navigateTo("TASKS");
		windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("EastComm_Sample.mpg");
		
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		
		/**** Goto different tabs and sub-tabs of following – 
		 * Summary, error, info, content layout, audio timeline, statistics,comments, audit trails. ****/
		flag = 0;
		for(String tab : array){
			flag = flag + SuiteUtility.accessSuiteUtility().clickOnDivWithText(tab);
		}
	
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : With all users same tab and information should be displayed", 1, "EQ",
				flag, 10);
		
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		
		/**** Login in Baton with LDAP user ****/
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin(viewer, "xp2#$kal1", 1);
		
		/**** Open VR of already scheduled task and select detailed report template ****/
		Navigator.navigateTo("TASKS");
		windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("EastComm_Sample.mpg");
		
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		
		/**** Goto different tabs and sub-tabs of following – 
		 * Summary, error, info, content layout, audio timeline, statistics,comments, audit trails. ****/
		flag = 0;
		for(String tab : array){
			flag = flag + SuiteUtility.accessSuiteUtility().clickOnDivWithText(tab);
		}
	
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : With all users same tab and information should be displayed", 1, "EQ",
				flag, 10);
		
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	
	}

	/*******************
	  Clean the State *
	 *******************/
	public final void cleanState() {
		
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_LUGU27", 1);
		
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}
		Browser.getBrowserInstance().delay(5);
		try{
			Home.accessHome().batonLogout(1);
			}catch(Exception e){
				System.out.println("Alreday baton is logout");
				}
		
		Browser.getBrowserInstance().delay(3);
		try{
			Home.accessHome().batonLogin("admin","admin", 1);
			}catch(Exception e){
				System.out.println("Baton is login state");
				}
		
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
