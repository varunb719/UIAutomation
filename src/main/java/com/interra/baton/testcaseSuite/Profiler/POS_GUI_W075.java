package com.interra.baton.testcaseSuite.Profiler;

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
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_W075 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	private String name=null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that test plan version can be saved for the newly created test plan from LXF profiled stream.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W075");
		attributeMap.put("SVN_REVISION","67951");
	}

	public POS_GUI_W075 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W075.",1);
		Vector export = new Vector();
		export.addElement("Testplan015");
		try{
			AdminBaton.execute("Planner.TestPlans.remove", export);
		}catch(Exception e){
			e.printStackTrace();
		}
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		/******************** Profile a file ********************/
		Folders.accessFolders().profileTask(Path + "/LXFStreams/Avcom/LEITCH6M",new String []{"ALL"});
		Profiler.accessProfiler().waitForTaskFinished();
		HashMap<String,String> TestData = new HashMap <String, String>();
		TestData.put("Source", "Profile");
		TestData.put("Profile", "LEITCH6M");
		TestData.put("Name", "Testplan015");
		TestData.put("Confirmation", "Stay On This Page");   
		Testplan.accessTestplan().createTestPlan(TestData);
		System.out.println("end");
		Browser.getBrowserInstance().setAPIStepMark(1);
		HashMap<String,String> TestData2 = new HashMap <String, String>();
		TestData2.put("Source", "Profile");
		TestData2.put("Profile", "LEITCH6M");
		TestData2.put("Name", "Testplan015");
		TestData2.put("Confirmation", "Stay On This Page");   
		Testplan.accessTestplan().createTestPlan(TestData2);
		/** Validate it with toaster message.*/
		//		String msg = null;
		//		msg = SuiteUtility.accessSuiteUtility().getToasterMessage();
		//		System.out.println(msg);
		//	    if(msg.equals("Test Plan with same name already exists"))
		//	    	TLM.accessTLM().addReport("[REPORT | Testcase] :  (Toaster) ",1,"EQ",1, 1);
		//	    else
		//	    	TLM.accessTLM().addReport("[REPORT | Testcase] :  (Toaster) " + msg,1,"EQ",0, 1);
		int flag = SuiteUtility.accessSuiteUtility().verifyToastContent("Test Plan with same name already exists");
		TLM.accessTLM().addReport("[REPORT | Testcase] :  (Toaster) ",1,"EQ",flag, 1);
		try{
			SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		} catch(Exception e){}

		//Folders.accessFolders().profileTask(Path + "/LXFStreams/Bell/TESTPOP1SD-30",new String []{"ALL"});
		
		RestApiCaller.accessRestApiCaller().createProfiles(Path + File.separator+"LXFStreams"+File.separator+"Bell" + File.separator+"TESTPOP1SD-30", null);
		Profiler.accessProfiler().waitForTaskFinished();
		ArrayList<String> list= new ArrayList<String>();
		list.add("LEITCH6M");
		list.add("TESTPOP1SD-30");
		Profiler.accessProfiler().generateProfiledTestPlan(list,"ProfileTestplan015");

		//Folders.accessFolders().profileTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MXFStreams/Amtec/HJC41306.mxf",new String []{"ALL"});
		RestApiCaller.accessRestApiCaller().createProfiles(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MXFStreams/Amtec/HJC41306.mxf", null);
		Profiler.accessProfiler().waitForTaskFinished();
		ArrayList<String> list3 = new ArrayList<String>();
		list3.add("LEITCH6M");
		list3.add("TESTPOP1SD-30");
		list3.add("HJC41306.mxf");
		Profiler.accessProfiler().generateProfiledTestPlan(list3,"ProfileMultiTestplan015");

		Testplan.accessTestplan().createTestplanVersion("ProfileMultiTestplan015", "New Version");


//		ArrayList<String> array = new ArrayList<String>();
//		array.add("Testplan015");
//		array.add("ProfileMultiTestplan015");
//		Testplan.accessTestplan().deleteTestplan(array,"OK");

	}



	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W075.",1);
		/******************** Delete Profile files.. ***************************/
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		/********************** Remove TestPlan *************************/
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("ProfileTestplan015");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Testplan015");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("ProfileMultiTestplan015");
	}

}
