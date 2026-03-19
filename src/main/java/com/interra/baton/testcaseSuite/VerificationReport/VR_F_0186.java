package com.interra.baton.testcaseSuite.VerificationReport;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_F_0186 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that only one user can review the report at a time for LDAP user.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0186");
		attributeMap.put("SVN_REVISION","73889");
		attributeMap.put("Edition", "NotStandard");
	}
	public VR_F_0186 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0186",	1);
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
		
//		HashMap<String,String> MoreSetting = new  HashMap<String,String> ();
//		MoreSetting.put("Search base", "CN=Users,DC=Btnqa,DC=Ent,DC=com");
//		MoreSetting.put("Search scope", "sub");
//		MoreSetting.put("Login attribute", "cn");
//		MoreSetting.put("Principal ID prefix", "ldap.");
//		MoreSetting.put("ID attribute", "cn");
//		MoreSetting.put("Title attribute", "cn");
//		MoreSetting.put("Group search base", "CN=Users,DC=Btnqa,DC=Ent,DC=com");
//		MoreSetting.put("Group search scope", "sub");
//		MoreSetting.put("Group ID attribute", "cn");
//		MoreSetting.put("Group title attribute", "cn");
//		MoreSetting.put("Group members DN", "distinguishedName");
//		MoreSetting.put("Baton role attribute", "title");
//		MoreSetting.put("Group attribute for baton role", "description");
//		Accounts.accessAccounts().editRegisterLDAPServer(data2, MoreSetting, "Save");
		
		/**** Now go to advanced settings ****/
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Advanced Settings");
		Browser.getBrowserInstance().delay(3);
		
		/**** Add user Search base ****/
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
//		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		Browser.getBrowserInstance().delay(2);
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
		
		/** Open Detailed Report Report Template. **/
		ReportTemplates.accessReportTemplates().openReportTemplate("Detailed Report");
		/** Enable Show Review Results option for Detailed Report Report Template. **/
		TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		TreeMap<String, ArrayList<String>> insidemap = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> List = new ArrayList<String>();
		List.add("ON");
		insidemap.put("Show Review Results",List);
		map.put("Errors",insidemap);
		ReportTemplates.accessReportTemplates().EditReportTemplate("Detailed Report", map);
		
		Browser.getBrowserInstance().delay(10);				
		/**  Schedule file. **/
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ "/MXFStreams/10 minutes.mxf";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path);	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 
		
		/**  Wait for Task to schedule. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		Home.accessHome().batonLogout(1);
		Browser.getBrowserInstance().delay(5);
		//Home.accessHome().batonLogin("auto.u9", "CMmzG^t6HUhw", 1);
		Home.accessHome().batonLogin("auto.u9", "xp2#$kal1", 1);
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		for(WebElement element: ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())){
			if(element.getText().equals("All Tasks")){
				WebUtility.accessWebUtility().clickElement(element);
				break;
				}
			}
		
		/**  Open VR. **/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		/**  Start Review. **/
		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		/**  Login using another LDAP user. **/
		Home.accessHome().batonLogout(1);
		Browser.getBrowserInstance().delay(5);
		//Home.accessHome().batonLogin("auto.u2", "CMmzG^t6HUhw", 1);
		Home.accessHome().batonLogin("auto.u2", "xp2#$kal1", 1);
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : VR to be launched again!!!.",1);
		/**  Open VR again for verification of comment. **/
		windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		
		/**  Verify Finish Review option is still available instead of Start Review. **/
		int finish_flag = 0;
    	WebElement wb  = ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB").getElementObj();
    	for (WebElement elem : ElementParser.accessParser().getListOfElements("span",wb)){
    		if(elem.getText().contains("Currently this task is being reviewed by ldap.auto.u9")){
    			finish_flag++;
    			break;
    		}
    	}
		
    	TLM.accessTLM().addReport(" [ REPORT | Testcase ] : < Other user is being reviewed > message is appearing successfully!!!.",1,"EQ", finish_flag,1);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);

	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0186",1); 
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
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("Delete");
		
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
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Edit");
		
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
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Save");
		
		/**** Activate LDAP server ****/
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Cancel");
		
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Server Settings");
		
		Browser.getBrowserInstance().delay(1);
		
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Delete");
		
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("OK");
     }
	  
}

