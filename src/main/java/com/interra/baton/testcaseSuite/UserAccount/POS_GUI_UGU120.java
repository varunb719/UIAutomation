package com.interra.baton.testcaseSuite.UserAccount;

import java.io.File;
import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGU120 {
	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String,String> usermap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check converting Admin user to non-Admin then Setting should be displayed,  Check when Setting is disabled but any test plan is denied permission then all tasks should be displayed only Test plan should be hidden ");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU120, POS_GUI_UGU121");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_UGU120(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU120.",	1);
		
	/*	"1. Convert an Admin user to a Non Admin role.
		2. Check for restricted settings, like ""Apply Test Plan permission on Tasks"".
		3. Verify task permissions."
		*/
		//Open Account Page 
		
		HashMap<String, String> taskMap = new HashMap<>();
		String path = SuiteUtility.accessSuiteUtility().
				getSharedLocationPath()+File.separator+"BatonDump"+File.separator+"TestStreams"+ File.separator+ "MXF"+ File.separator+ "10 minutes.mxf";
		taskMap.put("media_file", path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "AllFormatTestPlan");
        taskMap.put("needed_cores", "4");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		
		Accounts.accessAccounts().gotoAccountsPage();
		Accounts.accessAccounts().createUserInGroup("POS_GUI_UGU120", "admin_rights");
		SuiteUtility.accessSuiteUtility().closeToastMessageDialog();
		Browser.getBrowserInstance().delay(10);

//		Accounts.accessAccounts().gotoAccountsPage();
//		Accounts.accessAccounts().clickOnUserLoginID("POS_GUI_UGU120");		
		/** Edit User account **/
		HashMap <String, String> Name = new HashMap <String, String>();
		HashMap <String, String> LoginID = new HashMap <String, String>();
		LoginID.put("Login ID", "POS_GUI_UGU120");		
		HashMap <String, String> Email = new HashMap <String, String>();
		Email.put("E-mail", "abc@abc.com");
		Name.put("Name", "POS_GUI_UGU120");		
		HashMap <String, String> Role = new HashMap <String, String>();
		Role.put("User", "yes");
		Role.put("Baton Viewer", "yes");
		Role.put("Test Plans Manager", "yes");
		Role.put("System Administrator", "no");	
		HashMap <String, HashMap <String, String>> data = new HashMap <String, HashMap <String, String>>();
		data.put("Name", Name);
		data.put("E-mail", Email);
		data.put("Login ID", LoginID);
		data.put("Roles", Role);				
		Accounts.accessAccounts().editUserAccount(data, "Save");

		SuiteUtility.accessSuiteUtility().closeToastMessageDialog();
		Browser.getBrowserInstance().delay(10);
		
		Accounts.accessAccounts().gotoAccountsPage();
		Accounts.accessAccounts().clickOnUserLoginID("POS_GUI_UGU120");
		
		Accounts.accessAccounts().NavigateToPermissionsinAccountSection();
		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Edit");
		
		WebElement getCheckboxBeforePermissionSetting = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Apply Test Plan permission on Tasks");
		if(getCheckboxBeforePermissionSetting.isSelected()) {
			TLM.accessTLM().addReport("[UserAccount | Testcase] : NON Admin User ::  By Default Checkbox for setting Apply Test Plan permission on Tasks should be disable  .",1,"EQ",1,0);
			
		}else {
			SuiteUtility.accessSuiteUtility().clickonlabelwithtext("Apply Test Plan permission on Tasks");
		}
		
		getCheckboxBeforePermissionSetting = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Apply Test Plan permission on Tasks");
		
		TLM.accessTLM().addReport("[UserAccount | Testcase] : NON Admin User ::  Checkbox with new Setting Apply Test Plan Permission on Tasks Visible  .",1,"EQ",getCheckboxBeforePermissionSetting.isDisplayed() ? 1:0 ,1);
		
		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Save");
		SuiteUtility.accessSuiteUtility().closeToastMessageDialog();
		Browser.getBrowserInstance().delay(10);
			
		
		Accounts.accessAccounts().gotoAccountsPage();
		Accounts.accessAccounts().clickOnUserLoginID("admin");
		
		Accounts.accessAccounts().NavigateToPermissionsinAccountSection();
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		
		getCheckboxBeforePermissionSetting = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Apply Test Plan permission on Tasks");
		
		TLM.accessTLM().addReport("[UserAccount | Testcase] :  Admin User ::Checkbox with new Setting Apply Test Plan Permission on Tasks Visible .",1,"EQ",getCheckboxBeforePermissionSetting!=null ? 1:0 ,0);
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("POS_GUI_UGU120", "POS_GUI_UGU120", 1);
		
		Navigator.navigateTo("Tasks");
		
		int FileExist =0;
		FileExist = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText("10 minutes.mxf");
		TLM.accessTLM().addReport("[UserAccount | Testcase]  | Apply Test Plan Permission on Tasks enable :  Tasks should be shown from POS_GUI_UGU120 login as Apply Test Plan Permission on Tasks setting enabled..",1,"EQ",1,(FileExist==1)?1:0 );
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		
		Accounts.accessAccounts().gotoAccountsPage();
		Accounts.accessAccounts().clickOnUserLoginID("POS_GUI_UGU120");
		
		Accounts.accessAccounts().NavigateToPermissionsinAccountSection();
		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Edit");

		SuiteUtility.accessSuiteUtility().clickonsliderbtnaftertext("AllFormatTestPlan", "Allowed");
		Browser.getBrowserInstance().delay(5);
		
		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Save");
		SuiteUtility.accessSuiteUtility().closeToastMessageDialog();
		Browser.getBrowserInstance().delay(10);
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("POS_GUI_UGU120", "POS_GUI_UGU120", 1);
		
		Navigator.navigateTo("Tasks");
		
		FileExist =0;
		FileExist = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText("10 minutes.mxf");
		TLM.accessTLM().addReport("[UserAccount | Testcase]  | Apply Test Plan Permission on Tasks enable :  Tasks should not be shown from POS_GUI_UGU120 login as Apply Test Plan Permission on Tasks setting enabled and Testplan is Denied..",1,"EQ",1,(FileExist==0)?1:0 );
		
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		
		Accounts.accessAccounts().gotoAccountsPage();
		Accounts.accessAccounts().clickOnUserLoginID("POS_GUI_UGU120");
		
		Accounts.accessAccounts().NavigateToPermissionsinAccountSection();
		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Edit");		
		SuiteUtility.accessSuiteUtility().clickonlabelwithtext("Apply Test Plan permission on Tasks");		
		getCheckboxBeforePermissionSetting = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Apply Test Plan permission on Tasks");
				
		TLM.accessTLM().addReport("[UserAccount | Testcase] : NON Admin User ::  Checkbox with new Setting Apply Test Plan Permission on Tasks Visible - unchecked setting  .",1,"EQ",getCheckboxBeforePermissionSetting.isSelected() ? 0 :1 ,1);
		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Save");
		SuiteUtility.accessSuiteUtility().closeToastMessageDialog();
		Browser.getBrowserInstance().delay(10);
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("POS_GUI_UGU120", "POS_GUI_UGU120", 1);
		Navigator.navigateTo("Tasks");
		
		FileExist =0;
		FileExist = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText("10 minutes.mxf");
		TLM.accessTLM().addReport("[UserAccount | Testcase]  | Apply Test Plan Permission on Tasks enable :  Tasks should  be shown from POS_GUI_UGU120 login as Apply Test Plan Permission on Tasks setting disabled  ..",1,"EQ",1,(FileExist==1)?1:0 );
		
		
		
		if(Testplan.accessTestplan().isTestplanExists("AllFormatTestPlan")){
			TLM.accessTLM().addReport(" [ USERACCOUNT | Testcase ] :  Test plan should be hidden after denied TP .... ",1, "EQ",1, 1);		
		}
		else{
			TLM.accessTLM().addReport(" [ USERACCOUNT | Testcase ] :  Test plan should be hidden after denied TP .... ",1, "EQ",0, 1);			
		}
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_UGU120.",1);
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		String [] account1 = {"POS_GUI_UGU120"};
		Accounts.accessAccounts().deleteAccounts(account1, "Users", 1);
		
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		
		
		
		
    }
	
	

}
