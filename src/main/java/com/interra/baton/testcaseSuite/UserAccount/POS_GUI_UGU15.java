package com.interra.baton.testcaseSuite.UserAccount;

import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGU15 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that TP/WF/SF/CL/Report template/E-mail template section is present in the user and group page");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU15");
		attributeMap.put("SVN_REVISION","");
	}
	
	public POS_GUI_UGU15(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU15.",	1);
		/*Pre-requisite: 1. Group should be created
		2. Create new user also
		*/
		/*  Go to User Account */		
		Accounts.accessAccounts().gotoAccountsPage();
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Users");
		
		TreeMap<String, String> map1= new TreeMap<String, String>();
		map1.put("Name *", "Group_UGU15");
		Accounts.accessAccounts().registerGroup(map1, 1);		
		/* Register user  */
		
		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Name *", "test");
		map.put("Login ID *", "test");
		map.put("Password *", "test");		
		map.put("Confirm Password *","test");		
		Accounts.accessAccounts().registerUser(map, 1);
		

//		1. Navigate to “Baton --> Setup -->  Accounts--> users”.
//		2. Click on default user and new user.
//		3. Navigate to “Baton --> Setup -->  Accounts--> Groups”.
//		4. Click on group
		
		ArrayList<String> user  = new ArrayList<>();
		user.add("user");
		user.add("test");
		
		for(String usr : user) {
			Accounts.accessAccounts().gotoAccountsPage();
			Accounts.accessAccounts().clickOnUserLoginID(usr);
			WebElement basicDetail = SuiteUtility.accessSuiteUtility().getDivElement("basicInfoBtn");
			TLM.accessTLM().addReport("[UserAccount | POS_GUIUGU15] : BASIC DETAIL DISPLAY", 1, "EQ", WebUtility.accessWebUtility().
					clickElement(basicDetail),1);
			WebElement permissionSection = SuiteUtility.accessSuiteUtility().getDivElement("permissionInfoBtn");
			TLM.accessTLM().addReport("[UserAccount | POS_GUIUGU15] : PERMISSION SECTION DISPLAY", 1, "EQ", WebUtility.accessWebUtility().
					clickElement(permissionSection),1);
			
			WebUtility.accessWebUtility().
			clickElement(basicDetail);
			int BasicFlg = 0;
			List<WebElement> tableData = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//table[@data-dojo-attach-point='editTable']//td[1]"));
			for(WebElement basicData : tableData){
				if(basicData.getText().contains("Login ID") || basicData.getText().contains("Name") || basicData.getText().contains("E-mail") || 
						basicData.getText().contains("Groups") || basicData.getText().contains("Roles")){
					BasicFlg++;
				}
			}
			TLM.accessTLM().addReport("[UserAccount | POS_GUI_UGU15] : In Basic section, Login ID, Name, E-mail, Password, Groups and Roles options should be displayed.", 1, "EQ",
					BasicFlg, 5);
			
			WebUtility.accessWebUtility().clickElement(permissionSection);
			int PermissionFlg=0;
			
			List<WebElement> tabList = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//div[@role='tablist']//child::span[2]"));
			for(WebElement tabSpan : tabList){
				if(tabSpan.getText().contains("Test Plans") || tabSpan.getText().contains("Content Locations")  || 
						tabSpan.getText().contains("Smart Folders") || tabSpan.getText().contains("Virtual Smart Folders") || tabSpan.getText().contains("Report Templates")
						|| tabSpan.getText().contains("Email Templates") || tabSpan.getText().contains("Advanced Permissions")){
					PermissionFlg++;
				}
			}
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : In Permissions, Testplan, Content location, Watch folder, Smart folder, Report template and report templates tab should be displayed.", 1, "EQ",
					PermissionFlg, 7);
		
			
		}
		
		
		Accounts.accessAccounts().gotoAccountsPage();
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Groups");
		Accounts.accessAccounts().clickOnUserLoginID("Group_UGU15");
		WebElement basicDetail = SuiteUtility.accessSuiteUtility().getDivElement("basicInfoBtn");
		TLM.accessTLM().addReport("[GROUP | POS_GUIUGU15] : BASIC DETAIL DISPLAY UNDER GROUP ", 1, "EQ", WebUtility.accessWebUtility().
				clickElement(basicDetail),1);
		WebElement permissionSection = SuiteUtility.accessSuiteUtility().getDivElement("permissionInfoBtn");
		TLM.accessTLM().addReport("[GROUP | POS_GUIUGU15] : PERMISSION SECTION DISPLAY UNDER GROUP ", 1, "EQ", WebUtility.accessWebUtility().
				clickElement(permissionSection),1);
		WebUtility.accessWebUtility().
		clickElement(basicDetail);
		int GroupBasicFlg = 0;
		List<WebElement> tableData = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//table[@data-dojo-attach-point='editTable']//td[1]"));
		for(WebElement basicData : tableData){
			System.out.println(basicData.getText());
			if(basicData.getText().contains("Name") || basicData.getText().contains("Description") || basicData.getText().contains("Users") ){
				GroupBasicFlg++;
			}
		}
		TLM.accessTLM().addReport("[GROUP | POS_GUI_UGU15] : In Basic section, Name, Description and Users options should be displayed.", 1, "EQ",
				GroupBasicFlg, 3);
		
		WebUtility.accessWebUtility().clickElement(permissionSection);
		int PermissionFlg=0;
		
		List<WebElement> tabList = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//div[@role='tablist']//child::span[2]"));
		for(WebElement tabSpan : tabList){
			if(tabSpan.getText().contains("Test Plans") || tabSpan.getText().contains("Content Locations") || 
					tabSpan.getText().contains("Smart Folders") || tabSpan.getText().contains("Virtual Smart Folders") || tabSpan.getText().contains("Report Templates")
					|| tabSpan.getText().contains("Email Templates") || tabSpan.getText().contains("Advanced Permissions")){
				PermissionFlg++;
			}
		}
		TLM.accessTLM().addReport("[GROUP | POS_GUI_UGU15] : In Permissions, Testplan, Content location, Smart folder, Report template and report templates tab should be displayed.", 1, "EQ",
				PermissionFlg, 7);
		
		
		
	
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU15.",	1);
		String [] user = {"test"};
		Accounts.accessAccounts().deleteAccounts(user,"Users", 1);
		String [] group = {"Group_UGU15"};
		Accounts.accessAccounts().deleteAccounts(group,"Groups", 1);
		
		
     }
}
