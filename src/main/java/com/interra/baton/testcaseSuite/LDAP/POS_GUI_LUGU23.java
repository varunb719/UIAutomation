package com.interra.baton.testcaseSuite.LDAP;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.AccountsOR;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_LUGU23 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	  Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that non admin created testplan, smart folder, watch folder and report template are visible to admin and he can set the rights to it.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_LUGU23");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_LUGU23(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	  Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_LUGU23.", 1);
		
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
		Browser.getBrowserInstance().delay(3);
		
		/**** Add user Search base ****/
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
//		WebUtility.accessWebUtility().selectFormButton(null,"Edit");
		
		Accounts.accessAccounts().SetSearchBaseForLDAPUserorGroupSettings("ldapUserSettings", "OU=Automation,OU=Interra,DC=interranoida,DC=com", 1);
		
		/**** With this add other settings also ****/
		WebElement id = SuiteUtility.accessSuiteUtility().getInputElementAfterText("ID Attribute");
		WebUtilityNew.accessWebUtilityNew().setElementText(id, "cn");
		
		WebElement title = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Title Attribute");
		WebUtilityNew.accessWebUtilityNew().setElementText(title, "cn");
		
		/**** Save the settings ****/
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
		Browser.getBrowserInstance().delay(2);
		
		/**** Activate LDAP server ****/
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("OK");
		
		/**** Navigate to Baton --> Setup --> Account --> LDAP users ****/
		Browser.getBrowserInstance().delay(2);
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/LdapUsers");
		
		Browser.getBrowserInstance().delay(2);
		/*** Click any user ***/
		List<WebElement> elem = SuiteUtility.accessSuiteUtility().getlinkText("auto.u1");
		
		for (WebElement user : elem){
			if(user.isDisplayed())
				WebUtility.accessWebUtility().clickElement(user);
		}
		
		Browser.getBrowserInstance().delay(3);
		
	//	SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
		WebUtility.accessWebUtility().selectFormButton(null,"Edit");
		
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("System Administrator");
		
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("Test Plans Manager");
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
		
		/*** Login with LDAP user. ***/
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("auto.u1", "xp2#$kal1", 1);
		
		/*** Create testplan, smart folder, watch folder and report template ***/
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
		DescriptionValues.put("Name:", "TestPlanAutomation");
		WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> Arraylist1 = new ArrayList<String>();
		Arraylist1.add("Elementary Video Formats");
		ElementeryFormats.put("Elementary Video Formats", Arraylist1);
		Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 1);

		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});

		SmartFolder.accessSmartFolder().registerSmartFolder(map);

		/**
		 * Change the Smart folder to Advance mode
		 */
		//SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);

		/**
		 * Adding the Pre QC condition
		 */
		TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[]{"CopyPREQC"});
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});	
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[]{"Audio Test Plan","4","Urgent"});
		outermap.put("Perform this action", inneMap2);

		SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		/**
		 * Post QC 
		 */

		outermap= new TreeMap<String, TreeMap<String,String[]>>();
		innemap= new TreeMap<String, String[]>();
		inneMap1= new TreeMap<String, String[]>();
		inneMap2= new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[]{"CopyPOSTQC"});
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});	
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Do Nothing", new String[]{});
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		
		ReportTemplates.accessReportTemplates().addNewReportTemplate("NewReportTemplateAutomation");
		
		/*** Login with the admin login and navigate to “Baton → Setup → accounts--> LDAP User”. ***/
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		
		Accounts.accessAccounts().gotoLDAPServerPage();
		
		Browser.getBrowserInstance().delay(1);
		
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/LdapUsers");
		
		/*** Click on LDAP user(step1 user) and deny the permission for the planner created testplan, smart folder, watch folder and report template ***/
		
		elem = SuiteUtility.accessSuiteUtility().getlinkText("auto.u1");
		
		for (WebElement user : elem){
			if(user.isDisplayed())
				WebUtility.accessWebUtility().clickElement(user);
		}
		Browser.getBrowserInstance().delay(2);
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Permissions");
		
		//SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
		WebUtility.accessWebUtility().selectFormButton(null,"Edit");
		
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Smart Folders");
		
		SuiteUtility.accessSuiteUtility().clickonsliderbtnaftertext("SmartFolderAutomation", "Allowed");
		
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Report Templates");
		
		SuiteUtility.accessSuiteUtility().clickonsliderbtnaftertext("NewReportTemplateAutomation", "Allowed");
		
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Test Plans");
		
		SuiteUtility.accessSuiteUtility().clickOnTdWithText("TestPlanAutomation");
		
		SuiteUtility.accessSuiteUtility().clickonsliderbtnaftertext("TestPlanAutomation", "Allowed");
		
		//SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		/*** Now again login in Baton with LDAP user login ***/
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("auto.u1", "xp2#$kal1", 1);
		
		/***  Navigate to testplan, smart folder, watch folder and report template tab and observe ***/
		Testplan.accessTestplan().gotoTestplanPage();
		
		List<WebElement> testplan = SuiteUtility.accessSuiteUtility().getlinkText("TestPlanAutomation");
		
		SmartFolder.accessSmartFolder().gotoSmartFolderPage();
		
		List<WebElement> smartfolder = SuiteUtility.accessSuiteUtility().getlinkText("SmartFolderAutomation");
		
		ReportTemplates.accessReportTemplates().gotoReportTemplatePage();
		
		List<WebElement> reporttemplate = SuiteUtility.accessSuiteUtility().getlinkText("NewReportTemplateAutomation");

		TLM.accessTLM().addReport("[REPORT | executeTestcase] : testplan, smart folder, watch folder and report template should not be displayed", 1, "EQ",
				(testplan==null && smartfolder==null && reporttemplate==null)?1:0, 1);
		
	}

	/*******************
	  Clean the State *
	 *******************/
	public final void cleanState() {
		
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_LUGU23", 1);
		
		try{
			Home.accessHome().batonLogin("admin","admin", 1);
		}
		catch(Exception e){
			System.out.println("Baton is login state");
		}
		
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){

		}
		
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("TestPlanAutomation", null);
		
		ReportTemplates.accessReportTemplates().deleteReportTemplate("NewReportTemplateAutomation");
		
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
