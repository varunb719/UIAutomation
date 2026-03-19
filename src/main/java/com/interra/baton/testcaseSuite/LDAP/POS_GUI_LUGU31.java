package com.interra.baton.testcaseSuite.LDAP;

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
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_LUGU31 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	  Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that able to search task and save with 'User Name' on Search page");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_LUGU31");
		attributeMap.put("SVN_REVISION", "");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_LUGU31(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	  Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_LUGU31.", 1);
		
		/**** Go to LDAP Server Page and Register ****/
		HashMap<String,String> data = new  HashMap<String,String> ();
		data.put("Host", "192.168.4.19");
		data.put("Port", "389");
		data.put("Use SSL", "OFF");
		data.put("Bind DN", "CN=media,CN=Users,DC=interranoida,DC=com");
		data.put("Bind password", "X5b4-NoFriPH");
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
		
		/**** Login in Baton with LDAP admin  ****/
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin(admin, "xp2#$kal1", 1);
		
		String path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation()+"/Baton Regression/Oliver_Data/Data1/TestStreams/MPEG2PSStreams/EastComm/EastComm_Sample.mpg";
		/** Schedule a File.*/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject(admin, "xp2#$kal1");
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

		/**** Login in Baton with LDAP Planner role ****/
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin(planner, "xp2#$kal1", 1);
		
		/** Schedule a File.*/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject(planner, "xp2#$kal1");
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
		
		/**** Navigate to Tasks --> Search page  ****/
		List<WebElement> search = SuiteUtility.accessSuiteUtility().getlinkText("Search");
		for(WebElement elem : search){
			if(elem.isDisplayed()){
				WebUtility.accessWebUtility().clickElement(elem);
				break;
			}
				
		}	
		
		/**** Select 'LDAP Admin role' from dropdown under 'User Name' ****/
		ArrayList<String> list=new ArrayList<String>();
		TreeMap<String , String> map= new TreeMap<String, String>();
		List<String> internalList= new ArrayList<String>();
		TreeMap<String, ArrayList<String>> map1=new TreeMap<String, ArrayList<String>>();
		list.add(admin);
		map1.put("User Name", list);  
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		
		/**** Check 'My Tasks' ****/
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("My Tasks");
		
		Browser.getBrowserInstance().delay(1);
		
		List<WebElement> elem = SuiteUtility.accessSuiteUtility().getlinkText("EastComm_Sample.mpg");
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] :  No task should be displayed", 1, "EQ",
					elem==null?1:0, 1);
		
		/**** Check 'My Groups' ****/
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("My Groups");
		
		elem = SuiteUtility.accessSuiteUtility().getlinkText("EastComm_Sample.mpg");
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Task should be displayed which were schduled from Admin right only", 1, "EQ",
				elem.size()==1?1:0, 1);
		
		/**** Save search ****/		
		WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getSpanWithtitle("Save Search"));

		WebUtility.accessWebUtility().setElementText(SuiteUtility.accessSuiteUtility().getInputElementAfterText("Name"), "test");
		
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("Save");
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("Save");
		
		/**** Refresh the page ****/
		WebUtility.accessWebUtility().refreshBrowser();
		
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		
		/**** Now Search based on saved search ****/
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("test");
		
		elem = SuiteUtility.accessSuiteUtility().getlinkText("EastComm_Sample.mpg");
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Task should be displayed which were schduled from Admin right only", 1, "EQ",
				elem.size()==1?1:0, 1);
	}

	/*******************
	  Clean the State *
	 *******************/
	public final void cleanState() {
		
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_LUGU31", 1);
		
		try{
			Home.accessHome().batonLogin("admin","admin", 1);
		}
		catch(Exception e){
			System.out.println("Baton is login state");
		}
		
		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		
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
		data.put("Bind password", "X5b4-NoFriPH");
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
