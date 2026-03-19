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

public class POS_GUI_UGG18{

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"\"Verify that on enabling check 'Show Tasks Scheduled Using Shared Test Plan(s)' all the users with whom that test plan was shared are able to see the tasks scheduled with that test plan.\r\n"
				+ "\r\n"
				+ "Check for tasks scheduled by API  also.\"");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGG18");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_UGG18(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGG18.", 1);
		/*1) 1) Install latest baton.
2) Login with admin user and Go to Setup -> Accounts -> Groups -> Add Group and create 2 groups with names 'group1' and 'group2'
3) Go to Setup -> Accounts -> Users and create 4 users 'user1', 'user2', 'user3', 'user4' give all the users role of 'Test plan manager' and 'User'.
4) Again go to Setup -> Accounts -> Groups and click on group1 created in step 4, Click on Edit, Click on + button against Users and select user1 and user2 , Click on 'Save'. In same way add user3 and user4 to group2.
5) Create 3 test plans with names 'mix1', 'mix2' and 'mix3'.
6) Setup -> Accounts -> Users and click on User1 -> Permissions test plans -> Edit and only make check box enabled for 'mix1' and 'mix2.
7) Repeat same for user 2, user 3 and user 4.
8) Schedule files with Test Plans mix1, mix2 and mix3.
9) Log out and login with Users user1/user2/user3, Go to tasks -> My groups.
10) Now log out and login with admin user, Go to Setup -> Others -> Baton System Settings -> Task manager Settings.
11) Click on Edit and enable check box 'Show Tasks Scheduled Using Shared Test Plan(s)'.
12) Log out and login with  Users user1/user2/user3, Go to Tasks -> My groups.
13) Go to search page and search on basis of tets plan.

		At Step 9 :
		No Tasks should be shown.

		At Step 10 :
		Here a new setting named 'Show Tasks Scheduled Using Shared Test Plan(s)' should be present.

		At Step 12 :
		Tasks scheduled with test plans mix1 and mix2 should be shown here, summary at the top of the page also should be updated accordingly.

		Tasks scheduled with Mix3 test plan should not be shown.

		At Step 13 :
		Tasks scheduled with test plans mix1 and mix2 should be shown here, summary at the top of the page also should be updated accordingly.

		Tasks scheduled with Mix3 test plan should not be shown
		*/
		TreeMap<String,String> map = new  TreeMap<String,String> ();
		map.put("Name *","Group1");
		map.put("Description","Group1");
		Accounts.accessAccounts().registerGroup(map, 1);	
		
		TreeMap<String,String> map1 = new  TreeMap<String,String> ();
		map1.put("Name *","Group2");
		map1.put("Description","Group2");
		Accounts.accessAccounts().registerGroup(map1, 1);	
		
	// Go to Setup -> Accounts -> Users and create 4 users 'user1', 'user2', 'user3', 'user4' give all the users role of 'Test plan manager' and 'User'.
		Accounts.accessAccounts().createUserInGroup("user1", "TestPlan_rights");
		Accounts.accessAccounts().createUserInGroup("user2", "TestPlan_rights");
		Accounts.accessAccounts().createUserInGroup("user3", "TestPlan_rights");
		Accounts.accessAccounts().createUserInGroup("user4", "TestPlan_rights");
			
		//Again go to Setup -> Accounts -> Groups and click on group1 created in step 4, Click on Edit, Click on + button against Users and select user1 and user2 , Click on 'Save'. In same way add user3 and user4 to group2.
		Navigator.navigateTo("Groups");
		Accounts.accessAccounts().openAccount("Group1");
		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Edit");
		WebUtilityNew.accessWebUtilityNew().clickElement(SuiteUtility.accessSuiteUtility().getDivElement("addUser"));
		WebUtilityNew.accessWebUtilityNew().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("user1"));	
		WebUtilityNew.accessWebUtilityNew().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("user2"));	
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Add");	
		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null,"Save");
//		
		Navigator.navigateTo("Groups");
		Accounts.accessAccounts().openAccount("Group2");
		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Edit");
		WebUtilityNew.accessWebUtilityNew().clickElement(SuiteUtility.accessSuiteUtility().getDivElement("addUser"));
		WebUtilityNew.accessWebUtilityNew().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("user3"));	
		WebUtilityNew.accessWebUtilityNew().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("user4"));	
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Add");		
		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null,"Save");
//		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
//		
//
//		
//		//Create 3 test plans with names 'mix1', 'mix2' and 'mix3'.
//		
		if(!Testplan.accessTestplan().isTestplanExists("mix1") || !Testplan.accessTestplan().isTestplanExists("mix2") || !Testplan.accessTestplan().isTestplanExists("mix3")){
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
			
			try{
				object = AdminBaton.execute("Planner.TestPlans.copyTestPlan", para);
				object1 = AdminBaton.execute("Planner.TestPlans.copyTestPlan", para1);
				object2 = AdminBaton.execute("Planner.TestPlans.copyTestPlan", para2);
				System.out.println(object.toString());
				if(object.toString().equals("true") && object1.toString().equals("true") && object2.toString().equals("true") ){
					this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 1, 1);
				}else{ 
					this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 0, 1);
					}
				}catch(Exception e){
					e.printStackTrace();
					}		
			TLM.accessTLM().addReport(" [ REPORT | POS_GUI_UGG21 ] :  Copied TestPlan testplan  is exist .. ",1, "EQ",1, 1);	
			
		
		}
		
		//Setup -> Accounts -> Users and click on User1 -> Permissions test plans -> Edit and only make check box enabled for 'mix1' and 'mix2.
		
		try { 
			Navigator.navigateTo("Users");
		
		Accounts.accessAccounts().clickOnUserLoginID("user1");
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Permissions");
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Test Plans");
		
		
		Browser.getBrowserInstance().delay(5);
		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Edit");
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().clickonsliderbtnaftertext("mix3", "Allowed");
		Browser.getBrowserInstance().delay(5);

		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null,"Save");
		
		
		Navigator.navigateTo("Users");
		Accounts.accessAccounts().clickOnUserLoginID("user2");
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Permissions");
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Test Plans");
		
		
		Browser.getBrowserInstance().delay(5);
		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Edit");
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().clickonsliderbtnaftertext("mix3", "Allowed");
		Browser.getBrowserInstance().delay(5);

		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null,"Save");
		
		Navigator.navigateTo("Users");
		Accounts.accessAccounts().clickOnUserLoginID("user3");
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Permissions");
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Test Plans");
//		
//		
		Browser.getBrowserInstance().delay(5);
		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Edit");
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().clickonsliderbtnaftertext("mix3", "Allowed");
		Browser.getBrowserInstance().delay(5);

		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null,"Save");
		
		Navigator.navigateTo("Users");
		Accounts.accessAccounts().clickOnUserLoginID("user4");
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Permissions");
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Test Plans");
		
		
		Browser.getBrowserInstance().delay(5);
		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Edit");
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().clickonsliderbtnaftertext("mix3", "Allowed");
		Browser.getBrowserInstance().delay(5);

		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null,"Save");
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}

		//Schedule files with Test Plans mix1, mix2 and mix3.
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
		
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
//		Browser.getBrowserInstance().delay(3);
	//	String FilePath1 = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation()+"/Baton Regression/Oliver_Data/Data1/TestStreams/MP4Streams/MOV/AppleProRES/aceofbase.mp4_422_1440_1080_30p_48khz.mov"; 
////
		String FilePath1 = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation()+ "/Baton Regression/Oliver_Data/Data1/TestStreams/GXFStreams/dv.gxf";

		String FilePath2 = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation()+"/Baton Regression/Oliver_Data/Data1/TestStreams/GXFStreams/Cartoon_GXF.gxf";

		String FilePath3 = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation()+"/Baton Regression/Oliver_Data/Data1/TestStreams/GXFStreams/Profile.gxf";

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
//
//	
//		
////		10) Now log out and login with admin user, Go to Setup -> Others -> Baton System Settings -> Task manager Settings.
////		11) Click on Edit and enable check box 'Show Tasks Scheduled Using Shared Test Plan(s)'.
////		12) Log out and login with  Users user1/user2/user3, Go to Tasks -> My groups.
////		13) Go to search page and search on basis of tets plan.
//		//Log out and login with Users user1/user2/user3, Go to tasks -> My groups.
//		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user1", "user1", 1);
		Navigator.navigateTo("TASKS");
////       
//		
// // And testplan name validation pending
        String FileName1 = "dv.gxf";
        String FileName2 = "Cartoon_GXF.gxf";
        String FileName3 = "Profile.gxf";
        int FileExist =0;
		FileExist = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText(FileName1);
		TLM.accessTLM().addReport("[REPORT | Testcase] : No Tasks should be shown from user1 login..",1,"EQ",0,(FileExist==0)?0:1 );
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user2", "user2", 1);
		Navigator.navigateTo("TASKS");
       
	    FileExist = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText(FileName2);
		TLM.accessTLM().addReport("[REPORT | Testcase] : No Tasks should be shown from user2 login..",1,"EQ",0,(FileExist==0)?0:1 );
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user3", "user3", 1);
		Navigator.navigateTo("TASKS");
       
	    FileExist = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText(FileName3);
		TLM.accessTLM().addReport("[REPORT | Testcase] : No Tasks should be shown from user3 login..",1,"EQ",0,(FileExist==0)?0:1 );
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		Browser.getBrowserInstance().delay(5);
		

//		TreeMap<String, TreeMap<String, ArrayList<String>>> map11 = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
//		ArrayList<String> list = new ArrayList<String>();
//		list.add("CheckBox");
//		list.add("ON");
//		TreeMap<String, ArrayList<String>> innermap=new TreeMap<String, ArrayList<String>>();
//		innermap.put("Show Tasks scheduled using shared Test Plan(s)", list);
//		map11.put("Task Manager Settings", innermap);
//		Others.accessOthers().editbatonSystemSettings(map11);
		
		List<HashMap<String, Object>> settingsList = new ArrayList<>();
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
            System.out.println("Formatted JSON: ");
            System.out.println(settingsMap.toString(2));  // Pretty print with indent of 2
        }
	        // Call the update method
	    RestApiCaller.accessRestApiCaller().updateBatonSystemSetting(settingsList, null);

		Navigator.navigateTo("Tasks");
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user1", "user1", 1);
		Navigator.navigateTo("TASKS");

		
		FileExist = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText(FileName1);
		TLM.accessTLM().addReport("[REPORT | Testcase] :  Tasks should be shown from user1 login for mix1..",1,"EQ",1,(FileExist==1)?1:0 );
		
	    FileExist = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText(FileName2);
		TLM.accessTLM().addReport("[REPORT | Testcase] :  Tasks should be shown from user2 login for mix2..",1,"EQ",1,(FileExist==1)?1:0 );
		
	    FileExist = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText(FileName3);
		TLM.accessTLM().addReport("[REPORT | Testcase] : No Tasks should be shown from user3 login..",1,"EQ",0,(FileExist==0)?0:1 );
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user2", "user2", 1);
		Navigator.navigateTo("TASKS");
       
		FileExist = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText(FileName1);
		TLM.accessTLM().addReport("[REPORT | Testcase] :  Tasks should be shown from user1 login for mix1..",1,"EQ",1,(FileExist==1)?1:0 );
		
	    FileExist = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText(FileName2);
		TLM.accessTLM().addReport("[REPORT | Testcase] :  Tasks should be shown from user2 login for mix2..",1,"EQ",1,(FileExist==1)?1:0 );
		
	    FileExist = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText(FileName3);
		TLM.accessTLM().addReport("[REPORT | Testcase] : No Tasks should be shown from user3 login..",1,"EQ",0,(FileExist==0)?0:1 );
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user3", "user3", 1);
		Navigator.navigateTo("TASKS");
       
		FileExist = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText(FileName1);
		TLM.accessTLM().addReport("[REPORT | Testcase] :  Tasks should be shown from user1 login for mix1..",1,"EQ",1,(FileExist==1)?1:0 );
		
	    FileExist = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText(FileName2);
		TLM.accessTLM().addReport("[REPORT | Testcase] :  Tasks should be shown from user2 login for mix2..",1,"EQ",1,(FileExist==1)?1:0 );
		
	    FileExist = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText(FileName3);
		TLM.accessTLM().addReport("[REPORT | Testcase] : No Tasks should be shown from user3 login..",1,"EQ",0,(FileExist==0)?0:1 );
		
		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_UGG18 ..... ",
				1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);

		String [] group = {"Group1","Group2"};
		Accounts.accessAccounts().deleteAccounts(group,"Groups", 1);
		
		String [] user = {"user1","user2","user3","user4"};
		Accounts.accessAccounts().deleteAccounts(user,"Users", 1);
		

		List<HashMap<String, Object>> settingsList = new ArrayList<>();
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
            System.out.println("Formatted JSON: ");
            System.out.println(settingsMap.toString(2));  // Pretty print with indent of 2
        }
	        // Call the update method
	    RestApiCaller.accessRestApiCaller().updateBatonSystemSetting(settingsList, null);
		
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("mix2", null);

		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("mix3", null);

		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("mix1", null);
		
		
	}
}
 