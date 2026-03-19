package com.interra.baton.testcaseSuite.UserAccount;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File;
import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.AccountsOR;
import com.interra.baton.guiDataBase.SmartFolderOR;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGG21 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that on enabling check 'Show Tasks Scheduled Using Shared Test Plan(s)' all the users with whom that test plan  was shared are able to see the tasks scheduled with the version of that test plan.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGG21");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_UGG21(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGG21.", 1);
		/*"1) Log in with admin.
		2) Create a test plan with name 'mix1' and create it's version from version tab of this test plan with name 'version1'.
		3) Go to Setup -> Accounts -> Groups -> Add Group and create 1 group with name 'group1'.
		4) Go to Setup -> Accounts -> Users and create 1 users 'user1'.
		5)  Go to Setup -> Accounts -> Groups and click on group1 created in step 4, Click on Edit, Click on + button against Users and select user1 , Click on 'Save.
		6) Go to Setup -> Accounts -> Users and click on User1 -> Permissions test plans -> Edit and only make check box enabled for 'mix1'.
		7) Schedule files with 'version1' of Test Plans mix1.
		8) log out and login with user 'user1.'
		9) log out and login with admin, Go to Setup -> Others -> Baton System Settings -> Task manager Settings.
		10) Click on Edit and enable check box 'Show Tasks Scheduled Using Shared Test Plan(s)'
		11) Log out and login with user 'user1' and go to tasks page."
		*
		*/
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		if(!Testplan.accessTestplan().isTestplanExists("mix1")){
			Object object = null ;
			Vector para = new Vector();
			para.addElement("Global Test Plan");
			para.addElement("mix1");
			try{
				object = AdminBaton.execute("Planner.TestPlans.copyTestPlan", para);
				System.out.println(object.toString());
				if(object.toString().equals("true")){
					this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 1, 1);
				}else{ 
					this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 0, 1);
					}
				}catch(Exception e){
					e.printStackTrace();
					}		
			TLM.accessTLM().addReport(" [ REPORT | POS_GUI_UGG21 ] :  Copied TestPlan testplan  is exist .. ",1, "EQ",1, 1);		
		}
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
		Testplan.accessTestplan().createTestplanVersion("mix1", "version1");		
		TreeMap<String,String> map = new  TreeMap<String,String> ();
		map.put("Name *","Group_UGG21");
		map.put("Description","Group_UGG21");
		Accounts.accessAccounts().registerGroup(map, 1);		
		Accounts.accessAccounts().createUserInGroup("user_UGG21", "user_rights");		
		Navigator.navigateTo("Groups");
		Accounts.accessAccounts().openAccount("Group_UGG21");
		//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Edit");		

	//	SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Edit");
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		WebUtilityNew.accessWebUtilityNew().clickElement(SuiteUtility.accessSuiteUtility().getDivElement("addUser"));
		WebUtilityNew.accessWebUtilityNew().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("user_UGG21"));		
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Add");		
		//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Save");

		//SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Save");
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		
		/*
		 * 6) Go to Setup -> Accounts -> Users and click on User1 -> Permissions test plans -> Edit and only make check box enabled for 'mix1'.
		7) Schedule files with 'version1' of Test Plans mix1.
		8) log out and login with user 'user1.'
		9) log out and login with admin, Go to Setup -> Others -> Baton System Settings -> Task manager Settings.
		10) Click on Edit and enable check box 'Show Tasks Scheduled Using Shared Test Plan(s)'
		11) Log out and login with user 'user1' and go to tasks page."
		*/
		
		try {
			Testplan.accessTestplan().openTestplan("mix1");
			
			Navigator.navigateTo("Users");
			
			Accounts.accessAccounts().clickOnUserLoginID("user_UGG21");
			/* Click on Permission */
			Accounts.accessAccounts().NavigateToPermissionsinAccountSection();
			
			//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Test Plans");
			
			WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null,"Edit");
	
			SuiteUtility.accessSuiteUtility().clickonsliderbtnaftertext("mix1", "Allowed");
			Browser.getBrowserInstance().delay(5);
	
			WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null,"Save");
			
		}catch(Exception e) {
			TLM.accessTLM().addReport("Mix1 tp permission not set", false);
		}
				
		
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
		String FilePath1 = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation()+ "/Baton Regression/Oliver_Data/Data1/TestStreams/GXFStreams/dv.gxf";
		
		Folders.accessFolders().scheduleTaskWithVersion(FilePath1, "mix1","High","1");
		
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("mix1");
		verifyFileParams.addElement("1");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(FilePath1);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled from mix1 with version1 TestPlan." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}			
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user_UGG21", "user_UGG21", 1);
		Navigator.navigateTo("TASKS");
       
		String FileName1 = "dv.gxf";
		int FileExist =0;
		
		FileExist = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText(FileName1);
		
		
		
		TLM.accessTLM().addReport("[REPORT | Testcase] : No Tasks should be shown from user_UGG21 login for mix 1..",1,"EQ",0,(FileExist==0)?0:1 );
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		Browser.getBrowserInstance().delay(5);
		
		List<HashMap<String, Object>> settingsList = new ArrayList<>();
        // Example: task_manager setting
	    HashMap<String, Object> taskManagerSettings = new HashMap<>();
	    HashMap<String, Object> taskManagerValue = new HashMap<>();
	    
	    // Correct way to add the key-value pair (no need for escape characters)
	    taskManagerValue.put("tasks_extended_group_resource", true);
	    
	    taskManagerSettings.put("name", "task_manager");
	    taskManagerSettings.put("value", taskManagerValue);
	
	    // Add task_manager setting to the list
	    settingsList.add(taskManagerSettings);
	
	    for (HashMap<String, Object> setting : settingsList) {
	        JSONObject settingsMap = new JSONObject(setting);	      
	    }
	        // Call the update method
	    RestApiCaller.accessRestApiCaller().updateBatonSystemSetting(settingsList, null);
		
	//	SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Save");
		
	    
//	    At Step 8 :
//	    No Tasks should be shown.
//
//	    At Step 11 :
//	    Tasks scheduled with version1 of test plan mix1 should be shown.
	    
		Navigator.navigateTo("TASKS");
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user_UGG21", "user_UGG21", 1);
		Navigator.navigateTo("TASKS");
       
		FileExist = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText(FileName1);
		TLM.accessTLM().addReport("[REPORT | Testcase] :  Tasks should be shown from user_UGG21 login for mix3..",1,"EQ",1,(FileExist==1)?1:0 );
		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_UGU50 ..... ",
				1);
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_UGU50 ..... ",
				1);
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		
		
		List<HashMap<String, Object>> settingsList = new ArrayList<>();
        // Example: task_manager setting
	    HashMap<String, Object> taskManagerSettings = new HashMap<>();
	    HashMap<String, Object> taskManagerValue = new HashMap<>();
	    
	    // Correct way to add the key-value pair (no need for escape characters)
	    taskManagerValue.put("tasks_extended_group_resource", false);
	    
	    taskManagerSettings.put("name", "task_manager");
	    taskManagerSettings.put("value", taskManagerValue);
	
	    // Add task_manager setting to the list
	    settingsList.add(taskManagerSettings);
	
	    for (HashMap<String, Object> setting : settingsList) {
	        JSONObject settingsMap = new JSONObject(setting);	      
	    }
	        // Call the update method
	    RestApiCaller.accessRestApiCaller().updateBatonSystemSetting(settingsList, null);
	    ArrayList<String> array = new ArrayList<String>();	    
		array.add("mix1");		
		Testplan.accessTestplan().deleteTestplan(array,"OK");
		
		String [] account = {"user_UGG21"};
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
		Browser.getBrowserInstance().delay(3);
		

		String [] group = {"Group_UGG21"};
		Accounts.accessAccounts().deleteAccounts(group, "Groups", 1);
		Browser.getBrowserInstance().delay(3);
		
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		
	}
}
 