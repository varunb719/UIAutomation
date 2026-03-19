package com.interra.baton.testcaseSuite.UserAccount;

import java.util.ArrayList;
import org.openqa.selenium.JavascriptExecutor;

import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File;
import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.AccountsOR;
import com.interra.baton.guiDataBase.SmartFolderOR;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Accounts;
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

import groovy.time.Duration;

public class POS_GUI_UGG20 {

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
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGG20");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_UGG20(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGG21.", 1);
	/*	"1) Install latest baton.
2) Login with admin user and Go to Setup -> Accounts -> Groups -> Add Group and create 1 group with name 'group1'
3) Go to Setup -> Accounts -> Users and create 1 users 'user1',' give all the users role of 'Test plan manager' and 'User'.
4) Again go to Setup -> Accounts -> Groups and click on group1 created in step 4, Click on Edit, Click on + button against Users and select user1 , Click on 'Save'.
5) Create 4 test plans with names 'mix1', 'mix2', mix3 and mix4
6) Go to Setup -> Accounts -> Users and click on User1 -> Permissions test plans -> Edit and only make check box enabled for 'mix1', 'mix2' and 'mix3'.
7) Schedule files with Test Plans mix1, mix2, mix3 and mix4.
8) Go to Setup -> Others -> Baton System Settings -> Task manager Settings.
11) Click on Edit and enable check box 'Show Tasks Scheduled Using Shared Test Plan(s)'.
12) Log out and login with  User user1, Go to Tasks -> My groups.
13) Logout and login using Admin and go to  Setup -> Accounts -> Users and click on User1 -> Permissions test plans -> Edit and make check box disabled for 'mix1'.
14) delete test plan 'mix2 from planner page.'
15) Logout and login  using 'user1' and go to tasks page.

//"At Step 12 :
//Tasks scheduled with test plan mix1, mix2 and mix3 would be shown. Tasks scheduled with tets plan 'mix4' would not be shown.
//
//At Step 15 : 
//Tasks scheduled with Test Plan mix3 would be shown and tasks schedule with test plans 'mix1', 'mix2' and 'mix4' would not be shown."
//"
		*/
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		TreeMap<String,String> map = new  TreeMap<String,String> ();
		map.put("Name *","Group_UGG20");
		map.put("Description","Group_UGG20");
		Accounts.accessAccounts().registerGroup(map, 1);		
		Accounts.accessAccounts().createUserInGroup("user_UGG20", "user_rights");		
		Navigator.navigateTo("Groups");
		Accounts.accessAccounts().openAccount("Group_UGG20");
		//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Edit");		
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		
		//SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Edit");
		WebUtilityNew.accessWebUtilityNew().clickElement(SuiteUtility.accessSuiteUtility().getDivElement("addUser"));
		WebUtilityNew.accessWebUtilityNew().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("user_UGG20"));		
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Add");		
		//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Save");
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		
	//	SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Save");
		if(!Testplan.accessTestplan().isTestplanExists("mix1") || !Testplan.accessTestplan().isTestplanExists("mix2") || !Testplan.accessTestplan().isTestplanExists("mix3") || !Testplan.accessTestplan().isTestplanExists("mix4")){
			Object object = null ;
			Vector para = new Vector();
			para.addElement("Global Test Plan");
			para.addElement("mix1");
			
			Object object1 = null ;
			Vector para1 = new Vector();
			para1.addElement("Global Test Plan");
			para1.addElement("mix2");
			
			Object object2 = null ;
			Vector para2 = new Vector();
			para2.addElement("Global Test Plan");
			para2.addElement("mix3");
			
			Object object3 = null ;
			Vector para3 = new Vector();
			para3.addElement("Global Test Plan");
			para3.addElement("mix4");
			try{
				object = AdminBaton.execute("Planner.TestPlans.copyTestPlan", para);
				object1 = AdminBaton.execute("Planner.TestPlans.copyTestPlan", para1);
				object2 = AdminBaton.execute("Planner.TestPlans.copyTestPlan", para2);
				object3 = AdminBaton.execute("Planner.TestPlans.copyTestPlan", para3);
				System.out.println(object.toString());
				if(object.toString().equals("true") && object1.toString().equals("true") && object2.toString().equals("true") && object3.toString().equals("true")){
					this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 1, 1);
				}else{ 
					this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 0, 1);
					}
				}catch(Exception e){
					e.printStackTrace();
					}		
			TLM.accessTLM().addReport(" [ REPORT | POS_GUI_UGG21 ] :  Copied TestPlan testplan  is exist .. ",1, "EQ",1, 1);		
		}
		
		
		
		Navigator.navigateTo("Users");
		/* Click on any User */
		Accounts.accessAccounts().clickOnUserLoginID("user_UGG20");
		/* Click on Permission */
		Accounts.accessAccounts().NavigateToPermissionsinAccountSection();
		/* Click on edit Button */
		// Black Theme
		//Accounts.accessAccounts().clickOnButton("edit");

    //	SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Edit");
		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null,"Edit");

		SuiteUtility.accessSuiteUtility().clickonsliderbtnaftertext("mix4", "Allowed");
		Browser.getBrowserInstance().delay(5);

		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null,"Save");
		
		Browser.getBrowserInstance().delay(4);
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
		
		//Schedule files with Test Plans mix1, mix2 and mix3.
				SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
				SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
				
				Navigator.navigateTo("TASKS");
				SuiteUtility.accessSuiteUtility().waitForPageLoading();
//				Browser.getBrowserInstance().delay(3);
			//	String FilePath1 = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation()+"/Baton Regression/Oliver_Data/Data1/TestStreams/MP4Streams/MOV/AppleProRES/aceofbase.mp4_422_1440_1080_30p_48khz.mov"; 
		////
				String FilePath1 = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation()+ "/Baton Regression/Oliver_Data/Data1/TestStreams/GXFStreams/dv.gxf";

				String FilePath2 = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation()+"/Baton Regression/Oliver_Data/Data1/TestStreams/GXFStreams/Cartoon_GXF.gxf";

				String FilePath3 = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation()+"/Baton Regression/Oliver_Data/Data1/TestStreams/GXFStreams/Profile.gxf";

				String FilePath4 = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation()+"/Baton Regression/Oliver_Data/Data1/TestStreams/GXFStreams/trailer.gxf";

				
				Vector verifyFileParams = new Vector();
				verifyFileParams.addElement("mix1");
				verifyFileParams.addElement("0");
				verifyFileParams.addElement("High");
				verifyFileParams.addElement(FilePath1);
				/*******************************************************************/
				try {
					AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
				} catch (Exception e2) {
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled from mix1 with version1 TestPlan." + e2.getMessage(), 1, "EQ", 0,
							1);
					//return;
				}		
				

				Vector verifyFileParams1 = new Vector();
				verifyFileParams1.addElement("mix2");
				verifyFileParams1.addElement("0");
				verifyFileParams1.addElement("High");
				verifyFileParams1.addElement(FilePath2);
				/*******************************************************************/
				try {
					AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
				} catch (Exception e2) {
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled from mix1 with version1 TestPlan." + e2.getMessage(), 1, "EQ", 0,
							1);
			//		return;
				}
				Vector verifyFileParams2 = new Vector();
				verifyFileParams2.addElement("mix3");
				verifyFileParams2.addElement("0");
				verifyFileParams2.addElement("High");
				verifyFileParams2.addElement(FilePath3);
				/*******************************************************************/
				try {
					AdminBaton.execute("Tasks.verifyFile", verifyFileParams2);
				} catch (Exception e2) {
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled from mix1 with version1 TestPlan." + e2.getMessage(), 1, "EQ", 0,
							1);
				//	return;
				}
				
				Vector verifyFileParams4 = new Vector();
				verifyFileParams4.addElement("mix4");
				verifyFileParams4.addElement("0");
				verifyFileParams4.addElement("High");
				verifyFileParams4.addElement(FilePath4);
				/*******************************************************************/
				try {
					AdminBaton.execute("Tasks.verifyFile", verifyFileParams4);
				} catch (Exception e2) {
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled from mix4 with version1 TestPlan." + e2.getMessage(), 1, "EQ", 0,
							1);
				//	return;
				}
		
			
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
		//		SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Save");
		Navigator.navigateTo("TASKS");
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user_UGG20", "user_UGG20", 1);
		Navigator.navigateTo("TASKS");
       
		int FileExist =0;

		
		String FileName1 = "dv.gxf";
        String FileName2 = "Cartoon_GXF.gxf";
        String FileName3 = "Profile.gxf";
        String FileName4 = "trailer.gxf";
        
		
		FileExist = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText(FileName1);
		TLM.accessTLM().addReport("[REPORT | Testcase] :  Tasks should be shown from user_UGG20 login for mix1..",1,"EQ",1,(FileExist==1)?1:0 );
		
	    FileExist = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText(FileName2);
		TLM.accessTLM().addReport("[REPORT | Testcase] :  Tasks should be shown from user_UGG20 login for mix2..",1,"EQ",1,(FileExist==1)?1:0 );
		
		FileExist = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText(FileName3);
		TLM.accessTLM().addReport("[REPORT | Testcase] :  Tasks should be shown from user_UGG20 login for mix3..",1,"EQ",1,(FileExist==1)?1:0 );
		
		
	    FileExist = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText(FileName4);
		TLM.accessTLM().addReport("[REPORT | Testcase] : No Tasks should be shown from user_UGG20 login for mix 4..",1,"EQ",0,(FileExist==0)?0:1 );
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		// Right now issue is permission not saving and as issue fixed, will check if mix1 is clickabe or not 
//		try {
//		    // Open the Test Plan
//		    Testplan.accessTestplan().openTestplan("mix1");
//		    Navigator.navigateTo("Users");
//
//		    // Click on User Login ID
//		    Accounts.accessAccounts().clickOnUserLoginID("user_UGG20");
//
//		    // Navigate to Permissions section
//		    Accounts.accessAccounts().NavigateToPermissionsinAccountSection();
//
//		    // Wait for the 'Edit' button to be visible and click it
//		    WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Edit");
//
//		    String xpath = "//*[text()='mix1']//following-sibling::td//div[@title='Allowed'][1]";
//			
//		    // Locate the "mix1" element (replace the XPath with the actual locator for "mix1")
//		    WebElement mix1Element = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));  // Example XPath
//
//		    // Scroll to the "mix1" element and ensure it is in the viewport
//		    ((JavascriptExecutor) Browser.getBrowserInstance().getDriverInstance()).executeScript("arguments[0].scrollIntoView(true);", mix1Element);
//
//		    // Explicit wait to ensure the element is clickable
//		    WebDriverWait wait = new WebDriverWait(Browser.getBrowserInstance().getDriverInstance(), 10);
//		   // WebElement allowedButton = wait.until(ExpectedConditions.elementToBeClickable(mix1Element));
//		    WebElement allowedButton =  wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
//			
//		    // Click the "mix1" element after ensuring it's clickable
//		    allowedButton.click();  // This clicks the "mix1" button once it's visible and clickable
//
//		    // Adding delay for any page interactions
//		    Browser.getBrowserInstance().delay(5);
//
//		    // Save the changes
//		    WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Save");
//		} catch (Exception e) {
//		    TLM.accessTLM().addReport("Mix1 tp permission not set", false);
//		}

		
		try {
			Testplan.accessTestplan().openTestplan("mix1");
		Navigator.navigateTo("Users");
		
		Accounts.accessAccounts().clickOnUserLoginID("user_UGG20");
		/* Click on Permission */
		Accounts.accessAccounts().NavigateToPermissionsinAccountSection();
		
		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null,"Edit");

		SuiteUtility.accessSuiteUtility().clickonsliderbtnaftertext("mix1", "Allowed");
		Browser.getBrowserInstance().delay(5);

		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null,"Save");
		}catch(Exception e) {
			TLM.accessTLM().addReport("Mix1 tp permission not set", false);
		}
				
		ArrayList<String> array = new ArrayList<String>();
		array.add("mix2");
		Testplan.accessTestplan().deleteTestplan(array,"OK");
		
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user_UGG20", "user_UGG20", 1);
		Navigator.navigateTo("TASKS");
       
		        
		
	    SuiteUtility.accessSuiteUtility().autoRefreshSettingFromUI("OFF");
		FileExist = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText(FileName1);
		TLM.accessTLM().addReport("[REPORT | Testcase] :  Tasks should be shown from user_UGG20 login for mix1..",1,"EQ",0,(FileExist==0)?0:1 );
		
	    FileExist = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText(FileName2);
		TLM.accessTLM().addReport("[REPORT | Testcase] :  Tasks should be shown from user_UGG20 login for mix2..",1,"EQ",0,(FileExist==0)?0:1 );
		
		FileExist = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText(FileName3);
		TLM.accessTLM().addReport("[REPORT | Testcase] :  Tasks should be shown from user_UGG20 login for mix3..",1,"EQ",1,(FileExist==1)?1:0 );
		
		
	    FileExist = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText(FileName4);
		TLM.accessTLM().addReport("[REPORT | Testcase] : No Tasks should be shown from user_UGG20 login for mix 4..",1,"EQ",0,(FileExist==0)?0:1 );
		
		
		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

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
	    array.add("mix3");
		array.add("mix1");
		array.add("mix4");
		Testplan.accessTestplan().deleteTestplan(array,"OK");
		
		String [] account = {"user_UGG20"};
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
		Browser.getBrowserInstance().delay(3);
		

		String [] group = {"Group_UGG20"};
		Accounts.accessAccounts().deleteAccounts(group, "Groups", 1);
		Browser.getBrowserInstance().delay(3);
		
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		
	}
}
 