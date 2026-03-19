package com.interra.baton.testcaseSuite.MonitorSearchOthers;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.RootState;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_Y224 {

	private Browser objBrowser;
	public HashMap<String, String> attributeMap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that search report is displayed properly XLS/PDF report");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y224");
	}

	public POS_GUI_Y224(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	TreeMap<String, String> SMTP_ServerMAP = new TreeMap<String, String>();

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_Y224.", 1);
		String Path =SuiteUtility.accessSuiteUtility().getSharedStreamPath() +"/MXFStreams/10 minutes.mxf";
		Folders.accessFolders().scheduleTask(Path,"Global Test Plan","null");
		/*** ADD USER Group **********/
//		TreeMap<String, String> map= new TreeMap<String, String>();
//		map.put("name", "New Group1");
//		map.put("description", "New group for POS_GUI_Y224");
//		/** Edit Group. */
//		Object addedGroup = RestApiCaller.accessRestApiCaller().addGroupAccount(map, null);
//		System.out.println(addedGroup.toString());
//		String []listOfpermissions = {"admin"};
//		RestApiCaller.accessRestApiCaller().editSelectedGroup("New Group1", listOfpermissions);
//		List<HashMap<String, Object>> groupData = RestApiCaller.accessRestApiCaller().getListofAllGroups(null);
//		System.out.println(groupData);
//		
//		
//		/**** Go to LDAP Server Page and Register ****/
//		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/LDAP Server");
//		HashMap<String,String> data = new  HashMap<String,String> ();
//		data.put("Host", "192.168.4.19");
//		data.put("Port", "389");
//		data.put("Use SSL", "OFF");
//		data.put("Bind DN", "CN=media,CN=Users,DC=interranoida,DC=com");
//		data.put("Bind password", "X5b4-NoFriPH");
//		data.put("Login Attribute", "sAMAccountName");
//		String message = RestApiCaller.accessRestApiCaller().addLDAPServer(data);
//		System.out.println(message);
//		TLM.accessTLM().addReport("[REPORT | Testcase] :  Server is  resistered successfully... ", 1, "EQ", message.equals("LDAP Server registered successfully") ? 1: 0, 1);
//		
//		String activate_message = RestApiCaller.accessRestApiCaller().activateLDAPServer();
//		TLM.accessTLM().addReport("[REPORT | Testcase] :  Server is  activated successfully... ", 1, "EQ", activate_message.equals("LDAP activated.") ? 1: 0, 1);
//		System.out.println("checked");
//		
		Accounts.accessAccounts().gotoLDAPServerPage();
//		/**** Now go to advanced settings ****/
//		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Advanced Settings");
//		Browser.getBrowserInstance().delay(1);
//		
//		/**** Add user Search base ****/
//		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
//		
//		Accounts.accessAccounts().SetSearchBaseForLDAPUserorGroupSettings("ldapUserSettings", "OU=Automation,OU=Interra,DC=interranoida,DC=com", 1);
//		
//		/**** With this add other settings also ****/
//		WebElement id1 = SuiteUtility.accessSuiteUtility().getInputElementAfterText("ID Attribute");
//		WebUtilityNew.accessWebUtilityNew().setElementText(id1, "cn");
//		
//		WebElement title = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Title Attribute");
//		WebUtilityNew.accessWebUtilityNew().setElementText(title, "cn");
//		
//		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Search Scope *", 2);
//		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("sub");
//		
//		/**** Now Enable group settings ****/
//		Accounts.accessAccounts().EnableDisableSliderButton("Enable group setting", "Enable");
//		
//		/**** Add group search base ****/
//		Accounts.accessAccounts().SetSearchBaseForLDAPUserorGroupSettings("ldapGroupSettings", "OU=Automation,OU=Interra,DC=interranoida,DC=com", 1);
//		
//		/**** Save the settings ****/
//		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
		
		
		/*** Schedule 1 file from LDAP Admin role ***/
		/**** Navigate to Baton --> Setup --> Account --> LDAP users ****/
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/LdapUsers");
		
		String []roleArr = {"baton.Admin","baton.Planner","baton.User","baton.Viewer"};
		String messageUpdate = RestApiCaller.accessRestApiCaller().updateLDAPServerRolesOfParticularUser("auto.u1", roleArr);
		TLM.accessTLM().addReport("[REPORT | Testcase] :  [auto.u1] is  update with new role successfully... ", 1, "EQ", messageUpdate.equals("updated successfully") ? 1: 0, 1);
		
		messageUpdate = RestApiCaller.accessRestApiCaller().updateLDAPServerRolesOfParticularUser("Autog1", roleArr);
		TLM.accessTLM().addReport("[REPORT | Testcase] :  [Autog1] group is  update with new permission successfully... ", 1, "EQ", messageUpdate.equals("updated successfully") ? 1: 0, 1);
		
		
		RootState.accessRootState().changeSMTPServerSettings();
		/*** Login Baton With LDAP Admin role ***/
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("auto.u1", "xp2#$kal1", 1);
		TLM.accessTLM().addReport("LDAP user [auto.u1] is showing button [Reset to Default]..", 1, "EQ", checkButton("auto.u1"), 1);
		
		Path =SuiteUtility.accessSuiteUtility().getSharedStreamPath() +"/Mpeg2TPTStreams/CSM_MultitaskingKids.mpg";
		Folders.accessFolders().scheduleTask(Path,"Global Test Plan","null");
		/*** Logout Baton With LDAP Non Admin role ***/
		Home.accessHome().batonLogout(1);
		
		Home.accessHome().batonLogin("admin", "admin", 1);
		ArrayList<String> list=new ArrayList<String>();
		TreeMap<String , String> map11= new TreeMap<String, String>();
		List<String> internalList= new ArrayList<String>();
		TreeMap<String, ArrayList<String>> map1=new TreeMap<String, ArrayList<String>>();
		list.add("New Group1");
		map1.put("Group Name", list);  
		MonitorTask.accessMonitorTask().searchTasks(map11,map1, "OFF");
		
		String downloadFolderPath = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(downloadFolderPath);
		/**Click on configure Columns**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
			if(null != elem.getAttribute("title") && elem.getAttribute("title").contains("Export as PDF")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Export as PDF. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(20);
		/**Click on configure Columns**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
			if(null != elem.getAttribute("title") && elem.getAttribute("title").contains("Export as excel")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Export as excel. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(20);
		String pdfFilePath = downloadFolderPath + File.separator + "Search-Tasks-Report.pdf";
		String XLSFilePath = downloadFolderPath + File.separator + "Search-Tasks-Report.pdf";
		File f = new File(pdfFilePath);
		if(f.exists()) {
			HashMap<String, String> pdfData = SuiteUtility.accessSuiteUtility().readPdfToMap(pdfFilePath);
			System.out.println(pdfData);
			int flag = 0;
			if(pdfData.get("text").contains("File Name") && pdfData.get("text").contains("Test Plan") && pdfData.get("text").contains("Task Results")){
				flag = 1;
			}
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : PDF contains [# File Name Test Plan Task Results]. ", 1, "EQ", flag, 1);
			return;
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : PDF file is not exists... ", 1, "EQ", 0, 1);
		File f1 = new File(pdfFilePath);
		if(f1.exists()) {
			Map<String, Map<Integer, List<Object>>> xlsData = SuiteUtility.accessSuiteUtility().readExcelAsMap(XLSFilePath);
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : XLS has data. ", 1, "EQ", xlsData.keySet().size()>0 ? 1: 0, 1);
		}else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : XLS file not found. ", 1, "EQ", 0, 1);
		}
		
	}
	
	
	private int checkButton(String userName){
		/******************************/
		SuiteUtility.accessSuiteUtility().selectMenuTab("SETUP", 1);
		NetworkServices.accessNetworkSer().valuesDropDown("Mail Server");
		Browser.getBrowserInstance().delay(3);
		/********************************************/
		Browser.getBrowserInstance().delay(2);
		int flag = 0;
		WebElement buttomElem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='buttons']"));
		for (WebElement buttonName : ElementParser.accessParser().getListOfElements("button", buttomElem)) {
			System.out.println(buttonName.getText());
			if(buttonName.getText().equals("Reset to Default")) {
				flag = 1;
			}
		}
		return flag;
	}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y224.", 1);
//		Home.accessHome().batonLogout(1);
//		Home.accessHome().batonLogin("admin", "admin", 1);
//		RootState.accessRootState().changeSMTPServerSettings();
//		RestApiCaller.accessRestApiCaller().deleteLDAPServer();
	}
}
