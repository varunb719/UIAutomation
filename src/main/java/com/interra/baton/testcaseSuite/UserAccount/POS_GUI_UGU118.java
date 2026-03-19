package com.interra.baton.testcaseSuite.UserAccount;

import java.io.File;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.AccountsOR;
import com.interra.baton.guiDataBase.SmartFolderOR;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Folders;

public class POS_GUI_UGU118 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that Only Available tasks should be displayed as search Result in case non admin user searches any group of tasks");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU118");
	}

	public POS_GUI_UGU118(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
	this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU118.", 1);
	Home.accessHome().batonLogin("planner", "planner",1);
	Testplan.accessTestplan().copyTestPlanUsingAPI("Advanced Systems Format (ASF) Test Plan", "POS_GUI_UGU118");
	HashMap<String, String> taskMap = new HashMap<>();
	String shpth1 = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
	String fpath3 = shpth1+"\\AVSStreams\\stream01.avs"; 
	taskMap.put("media_file", fpath3);
    taskMap.put("priority", "High");
    taskMap.put("test_plan", "POS_GUI_UGU118");
	RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
			
	
	HashMap<String, String> taskMap1 = new HashMap<>();
	String path1 =SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "GXFStreams"
			+ File.separator + "Profile.gxf";
	taskMap1.put("media_file", path1);
    taskMap1.put("priority", "Normal");
    taskMap1.put("test_plan", "Global Test Plan");
	RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap1, null);
	
	Home.accessHome().batonLogin("admin", "admin",1);	
	Accounts.accessAccounts().createUserInGroup("POS_GUI_UGU118", "TestPlan_rights");
	Browser.getBrowserInstance().delay(5);
	Navigator.navigateTo("Users");
	Accounts.accessAccounts().clickOnUserLoginID("POS_GUI_UGU118");
	Accounts.accessAccounts().NavigateToPermissionsinAccountSection();
	SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Test Plans");
	Browser.getBrowserInstance().delay(5);
	WebUtility.accessWebUtility().selectFormButton(null, "Edit");
	SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("Apply Test Plan permission on Tasks");
	SuiteUtility.accessSuiteUtility().clickonsliderbtnaftertext(
					"POS_GUI_UGU118", "Allowed");
	WebUtility.accessWebUtility().selectFormButton(null, "Save");
	Home.accessHome().batonLogout(1);
	Home.accessHome().batonLogin("POS_GUI_UGU118", "POS_GUI_UGU118",1);
	Navigator.navigateTo("Tasks");	
	
	
	WebElement elem1 = SuiteUtility.accessSuiteUtility().getAnchorTagwithText("Profile.gxf");
	
	TLM.accessTLM().addReport(" [ REPORT | POS_GUI_UGU118] : Task with Allow TestPlan permission is in the task list: ",1,"EQ",(elem1!= null)?1:0,1);
	
    WebElement elem = SuiteUtility.accessSuiteUtility().getAnchorTagwithText("stream01.avs");
   
    TLM.accessTLM().addReport(" [ REPORT | POS_GUI_UGU118] : Task with denied TestPlan permission is not in the task list: ",1,"EQ",(elem == null)?1:0,1);
    
    TreeMap<String , String> map= new TreeMap<String, String>();
	List<String> internalList= new ArrayList<String>();
	ArrayList<String> list=new ArrayList<String>();
	TreeMap<String, ArrayList<String>> map1=new TreeMap<String, ArrayList<String>>();
	list.add("Finished");
	list.add("Aborted");
	list.add("Cancelled");
	list.add("Running");
	list.add("Ready");
	map1.put("Status", list);  

	MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
	WebElement element = SuiteUtility.accessSuiteUtility().getAnchorTagwithText("Profile.gxf");
	TLM.accessTLM().addReport(" [ REPORT | POS_GUI_UGU118] : Task with Allow TestPlan permission is in the task list: ",1,"EQ",(element!= null) ? 1 : 0,1);
    WebElement el = SuiteUtility.accessSuiteUtility().getAnchorTagwithText("stream01.avs");
    TLM.accessTLM().addReport(" [ REPORT | POS_GUI_UGU118] : Task with denied TestPlan permission is not in the task list: ",1,"EQ", (el == null) ? 1 : 0,1);
		
}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
	try {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_UGU118 ..... ",
				1);
		String token = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");
		Home.accessHome().batonLogin("admin", "admin",1);
		Navigator.navigateTo("Users");
		Accounts.accessAccounts().clickOnUserLoginID("POS_GUI_UGU118");
		Accounts.accessAccounts().NavigateToPermissionsinAccountSection();

		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Test Plans");
		Browser.getBrowserInstance().delay(5);
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Apply Test Plan permission on Tasks"), 0);
		String [] account = {"POS_GUI_UGU118"};
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
		//Testplan.accessTestplan().RemoveTestPlanUsingAPI("POS_GUI_UGU118");
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("POS_GUI_UGU118", null);
		RestApiCaller.accessRestApiCaller().deleteAlltask(token);
	 } catch (Exception e) {
	        this.objBrowser.objTLM.addReport(
	            " [ Testcase | cleanState ] : Execution failed due to exception - " + e.getMessage(), 1
	        );
	        e.printStackTrace(); 
	    }
	}
}
