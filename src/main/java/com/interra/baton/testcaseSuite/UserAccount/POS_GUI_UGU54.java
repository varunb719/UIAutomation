package com.interra.baton.testcaseSuite.UserAccount;

import java.io.File;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGU54 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

		/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","check that if permission of smart folder/report template is disabled then baton user and self created user is not able to create or edit the smart folder.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU54");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_UGU54(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {
		
		/** Create a temporary location. */
		String newDir = SuiteUtility.accessSuiteUtility().getSharedLocationPath()  + "/BatonDump/WatchDump/temp283";
		File newFile = new File(newDir);
		if(newFile.isDirectory()){
			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Content Location is already exist.", 1);
		}else{
			newFile.mkdir();
		}
		/** Register a smart folder with resume. */
		 TreeMap<String, String[]> map1= new TreeMap<String, String[]>();
		 map1.put("Path",new String[]{newDir});
		 map1.put("Name:",new String[]{ "SmartFolderAutomation"});
		 SmartFolder.accessSmartFolder().registerSmartFolder(map1);
		 
			
		/* Register user with blank field */
		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Name *", "POS_GUI_UGU54");
		map.put("Login ID *", "POS_GUI_UGU54");
		map.put("Password *", "POS_GUI_UGU54");		
		map.put("Confirm Password *","POS_GUI_UGU54");		
		Accounts.accessAccounts().registerUser(map, 1);
		
		Accounts.accessAccounts().clickOnUserLoginID("POS_GUI_UGU54");
		HashMap <String, String> Name = new HashMap <String, String>();
		HashMap <String, String> LoginID = new HashMap <String, String>();
		LoginID.put("Login ID", "POS_GUI_UGU54");		
		HashMap <String, String> Email = new HashMap <String, String>();
		Email.put("E-mail", "abc@abc.com");
		Name.put("Name", "POS_GUI_UGU54");		
		HashMap <String, String> Role = new HashMap <String, String>();
		Role.put("User", "yes");
		Role.put("Baton Viewer", "yes");
		
		  
		HashMap <String, HashMap <String, String>> data = new HashMap <String, HashMap <String, String>>();
		data.put("Name", Name);
		data.put("E-mail", Email);
		data.put("Login ID", LoginID);
		data.put("Roles", Role);				
		Accounts.accessAccounts().editUserAccount(data, "Save");
		/*1. Navigate to “Setup --> Accounts --> Users”. */
		
		Accounts.accessAccounts().gotoAccountsPage();		
		/* 2. Click on any user say “user” and navigate to “Permissions --> Advanced Permissions”. */
		
		Accounts.accessAccounts().clickOnUserLoginID("POS_GUI_UGU54");
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Permissions");
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Advanced Permissions");
//		WebElement editBtn = SuiteUtility.accessSuiteUtility().getDivElement("edit");
//		WebUtility.accessWebUtility().clickElement(editBtn);
	//	SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Edit");
		Browser.getBrowserInstance().delay(5);
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		Browser.getBrowserInstance().delay(5);

		SuiteUtility.accessSuiteUtility().clickonsliderbtnaftertext("Manage(Create/Edit) Smart Folder permissions", "Allowed");
		
		SuiteUtility.accessSuiteUtility().clickonsliderbtnaftertext("Manage(Create/Edit) Report Template permissions", "Allowed");
		
		//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Save");
		//SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Save");
		Browser.getBrowserInstance().delay(5);

		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		
		/* 4. Now login with user login,*/
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("POS_GUI_UGU54", "POS_GUI_UGU54", 1);
		
		/* 4. Check that this user should not be able to create any new smart folder 
		and is neither allowed to edit already registered 
		smart folder also check the same behavior with report templates.
		*/
		
		Navigator.navigateTo("FOLDERS");
        SuiteUtility.accessSuiteUtility().waitForPageLoading();
		WebElement registerBtn = SuiteUtility.accessSuiteUtility().getDivElement("RegisterBtn");
		System.out.println(registerBtn.isDisplayed());
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Smart Folder disable.",1,"EQ",0,((registerBtn.isDisplayed()==false)?0:1));
		
		Browser.getBrowserInstance().delay(3);
		SmartFolder.accessSmartFolder().gotoSmartFolderPage();
		SmartFolder.accessSmartFolder().openSmartFolder(newDir);
		int EditBtn = SuiteUtility.accessSuiteUtility().checkButtonExist("editBasicFiltersButton");
		TLM.accessTLM().addReport("[Testcase | POS_GUI_UGU54]", 1, "EQ", 0, EditBtn);
		
		ReportTemplates.accessReportTemplates().gotoReportTemplatePage();
		int addBtn = SuiteUtility.accessSuiteUtility().checkButtonExist("add");		
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Add button on Report Template.",1,"EQ",0,addBtn);
		
		ReportTemplates.accessReportTemplates().openReportTemplate("Detailed Report");
		
		ReportTemplates.accessReportTemplates().gotoReportTemplatePage();
		int Edit = SuiteUtility.accessSuiteUtility().checkButtonExist("edit");		
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Edit button on Report Template.",1,"EQ",0,Edit);
				
		
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_UGU23.",1);
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		String [] account1 = {"POS_GUI_UGU54"};
		Accounts.accessAccounts().deleteAccounts(account1, "Users", 1);
		
		
    }
}
