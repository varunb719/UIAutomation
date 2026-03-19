package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.controller.TRM;
import com.interra.baton.guiDataBase.AccountsOR;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_F_0218 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Check that proper ratings are displayed if the ratings are given by LDAP users.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0218,VR_F_0061"); 
		attributeMap.put("SVN_REVISION", "76605");
		attributeMap.put("Edition", "NotStandard");
	}

	public VR_F_0218 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 * *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_F_0218.",1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		 Vector verifyFileParams = new Vector();
		 verifyFileParams.addElement("Material eXchange Format (MXF) Test Plan");
		 verifyFileParams.addElement("");
		 verifyFileParams.addElement("High");
		 verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
					+ "/MXFStreams/10 minutes.mxf");	
		  /*******************************************************************/
		 try {
		 	AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		 	} catch (Exception e2) {
		 		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
		 		return;
		 		}
		/** Wait for task finished.**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/*** LDAP Register. ***/
		HashMap<String,String> data2 = new  HashMap<String,String> ();
		data2.put("Host", "192.168.4.19");
		data2.put("Port", "389");
		data2.put("Use SSL", "OFF");
		data2.put("Bind DN", "CN=media,CN=Users,DC=interranoida,DC=com");
		data2.put("Bind password", "CMmzG^t6HUhw");
		data2.put("Login Attribute", "sAMAccountName");
//		data2.put("Role Attribute", "title");
		Accounts.accessAccounts().registerLDAPServer(data2);
		
		/**** Now go to advanced settings ****/
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Advanced Settings");
		Browser.getBrowserInstance().delay(2);
		
		/**** Add user Search base ****/
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
//		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		
		
		Accounts.accessAccounts().SetSearchBaseForLDAPUserorGroupSettings("ldapUserSettings", "OU=Automation,OU=Interra,DC=interranoida,DC=com", 1);
		
		/**** With this add other settings also ****/
		WebElement id = SuiteUtility.accessSuiteUtility().getInputElementAfterText("ID Attribute");
		WebUtilityNew.accessWebUtilityNew().setElementText(id, "cn");
		
		WebElement title = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Title Attribute");
		WebUtilityNew.accessWebUtilityNew().setElementText(title, "cn");
		
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Search Scope *", 2);
		
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("sub");
		
		/**** Now Enable group settings ****/
		Accounts.accessAccounts().EnableDisableSliderButton("Enable group setting", "Enable");
		
		/**** Add group search base ****/
		Accounts.accessAccounts().SetSearchBaseForLDAPUserorGroupSettings("ldapGroupSettings", "OU=Automation,OU=Interra,DC=interranoida,DC=com", 1);
		
		/**** Save the settings ****/
		//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Save");
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		
		
		/**** Activate LDAP server ****/
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("OK");
		
//		Browser.getBrowserInstance().delay(15);
		
		try{
			Home.accessHome().batonLogout(1);
			}catch(Exception e){
				System.out.println("Alreday baton is logout");
				}
		
		Browser.getBrowserInstance().delay(3);
		try{
//			Home.accessHome().batonLogin("btngui_admin_user","xp2#$kal1", 1);
			Home.accessHome().batonLogin("auto.u9","xp2#$kal1", 1);
			}catch(Exception e){
				System.out.println("Baton is login state");
				}
		
		TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
		innerMap2.put("Display Language", new String[] { TRM.Language, "DropDownMenuForm"});
		Browser.getBrowserInstance().delay(3);
		Home.accessHome().editUserPreferancesSettings(innerMap2);
		Browser.getBrowserInstance().delay(3);
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		
		Map<String, ArrayList<String>> windowdata = 
				VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		Browser.getBrowserInstance().delay(2);
		VerificationReport.accessVerificationReport().addReportComment("my comment POS_GUI_R1151 admin" , "4");
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		/*******************************************************************/
		Browser.getBrowserInstance().delay(2);
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		try{
			Home.accessHome().batonLogout(1);
			}catch(Exception e){
				System.out.println("Alreday baton is logout");
				}
		
		Browser.getBrowserInstance().delay(3);
		try{
//			Home.accessHome().batonLogin("btngui","xp2#$kal1", 1);
			Home.accessHome().batonLogin("auto.u8","xp2#$kal1", 1);
			}catch(Exception e){
				System.out.println("Baton is login state");
				}
		
		innerMap2 = new TreeMap<String, String[]>();
		innerMap2.put("Display Language", new String[] { TRM.Language, "DropDownMenuForm"});
		Browser.getBrowserInstance().delay(3);
		Home.accessHome().editUserPreferancesSettings(innerMap2);
		Browser.getBrowserInstance().delay(3);
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		/*******************************************************************/
		Map<String, ArrayList<String>> windowdata1 = 
				VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		Browser.getBrowserInstance().delay(2);
		VerificationReport.accessVerificationReport().addReportComment("my comment POS_GUI_R1151 planner" , "2");
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata1);
		Browser.getBrowserInstance().delay(2);
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		/*******************************************************************/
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
		/*******************************************************************/
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		Map<String, ArrayList<String>> windowdata2 = 
				VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		Browser.getBrowserInstance().delay(2);
		int result = 0;
		ElementParser Elemantparse = ElementParser.accessParser().processElementAsForm("BREADCRUM");
    	WebElement wb  = Elemantparse.getElementObj();
    	Outer : for (WebElement elem : ElementParser.accessParser().getListOfElements("div",wb)){
    		try{
    			if( elem.getAttribute("data-dojo-attach-point") != null 
    					&& elem.getAttribute("data-dojo-attach-point").endsWith("avgRatingDiv")){
    				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : rating : " + elem.getAttribute("title") ,1);
    				if( elem.getAttribute("title") != null 
        					&& elem.getAttribute("title").endsWith(SuiteUtility.accessSuiteUtility().getValue("Average Rating")+": 3")){
    					result = 1 ;
    					break Outer;
    					}
    				}
    			}catch(Exception e){}
    		}
    	TLM.accessTLM().addReport(" [ REPORT | Testcase ] : rating shown in recent task and at top corner of "
				+ "verification report is average of rating given by all users.",1,"EQ",result, 1);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata2);
			
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0218.", 1);

		TRM.BatonToken = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin","admin");
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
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
		
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Delete");
		
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("OK");
		
/**** Go to LDAP Server Page and Register ****/
		
		HashMap<String,String> data = new  HashMap<String,String> ();
		data.put("Host", "192.168.4.19");
		data.put("Port", "389");
		data.put("Use SSL", "OFF");
		data.put("Bind DN", "CN=media,CN=Users,DC=interranoida,DC=com");
		data.put("Bind password", "CMmzG^t6HUhw");
		data.put("Login Attribute", "sAMAccountName");
		data.put("Role Attribute", "title");

		Accounts.accessAccounts().registerLDAPServer(data);
		
		/**** Now go to advanced settings ****/
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Advanced Settings");
		Browser.getBrowserInstance().delay(1);
		
		/**** Add user Search base ****/
		//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Edit");
				WebUtility.accessWebUtility().selectFormButton(null,"Edit");
				
				
				Accounts.accessAccounts().SetSearchBaseForLDAPUserorGroupSettings("ldapUserSettings", "", 1);
				
				/**** With this add other settings also ****/
				WebElement id = SuiteUtility.accessSuiteUtility().getInputElementAfterText("ID Attribute");
				WebUtilityNew.accessWebUtilityNew().setElementText(id, "");
				
				WebElement title = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Title Attribute");
				WebUtilityNew.accessWebUtilityNew().setElementText(title, "");
				
				SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Search Scope *", 2);
				
				SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("(no value)");
				
				/**** Add group search base ****/
				Accounts.accessAccounts().SetSearchBaseForLDAPUserorGroupSettings("ldapGroupSettings", "", 1);
				
				/**** Now Disable group settings ****/
				Accounts.accessAccounts().EnableDisableSliderButton("Enable group setting", "Disable");
				
				/**** Save the settings ****/
				//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Save");
				WebUtility.accessWebUtility().selectFormButton(null,"Save");
				
				
				/**** Activate LDAP server ****/
				SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Cancel");
				//WebUtility.accessWebUtility().selectFormButton(null,"Cancel");
				//SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("cancelButton");
				
				
				
				
				SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Server Settings");
				
				Browser.getBrowserInstance().delay(1);
				
			//	SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Delete");
				SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("deleteButton");
				
				SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("OK");
		     }
		
	
}
