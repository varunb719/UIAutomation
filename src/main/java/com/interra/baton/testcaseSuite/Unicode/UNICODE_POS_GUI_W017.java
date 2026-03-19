package com.interra.baton.testcaseSuite.Unicode;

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

public class UNICODE_POS_GUI_W017 {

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
		attributeMap.put("SCENARIO","<Verify that Baton application allows to create an Manual test plan  through profiler for every file format  with default name if profiled file name is named in Unicode.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "UNICODE_POS_GUI_W017, UNICODE_POS_GUI_W021");
		attributeMap.put("SVN_REVISION","71047");
	}

	public UNICODE_POS_GUI_W017 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for UNICODE_POS_GUI_W017.",1);
		String Path =  SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/TestStreams/UniCodeMP3/";
		
		/** UNICODE_POS_GUI_W016  **/
		/******************** Profile a file ********************/
		Folders.accessFolders().profileTask(Path + "¥«¹«§.mxf",new String []{"ALL"});
		HashMap<String,String> TestData = new HashMap <String, String>();
		TestData.put("Source", "Profile");
		TestData.put("Profile", "¥«¹«§.mxf");
		TestData.put("TestplanLevel", "3 (Full Decoding)");
		TestData.put("WorkFlowStage", "Analog Tape Ingest");
		TestData.put("Name", "¥«¹«§017");
		TestData.put("Confirmation", "Stay On This Page");   
		Testplan.accessTestplan().createTestPlan(TestData);
		Testplan.accessTestplan().openTestplan("¥«¹«§017");  // Validation : 
		/** UNICODE_POS_GUI_W017  **/
		/******************** Profile a file ********************/
		Folders.accessFolders().profileTask(Path + "¥«¹«§A.ts",new String []{"ALL"});
		Profiler.accessProfiler().waitForTaskFinished();
		ArrayList<String> list= new ArrayList<String>();
      	list.add("¥«¹«§A.ts");
      	Browser.getBrowserInstance().delay(10);
		Profiler.accessProfiler().generateProfiledTestPlan(list,"¥«¹«§AU017");
		Browser.getBrowserInstance().delay(2);
		Testplan.accessTestplan().openTestplan("¥«¹«§AU017");  // Validation :
		
		/** UNICODE_POS_GUI_W021  **/
		/******************** Deleting Profiled Files With Unicode Name********************/
//		String [] deleteProfiletask = {"¥«¹«§.mxf","¥«¹«§A.ts"};
//		Profiler.accessProfiler().deleteProfileTask(deleteProfiletask, 1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		int flag = 1;
		try{
    		ElementParser parse = ElementParser.accessParser().processElementAsForm("SEARCHTABLE");
        	WebElement wb  = parse.getElementObj();
    		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",wb)){
    			if(elem.getText().trim().equals("¥«¹«§.mxf") || elem.getText().trim().equals("¥«¹«§A.ts")){
    				flag = 0;
    				break;
    				}
    			}
    		}catch(Exception e ){}
    	this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : File deleted Successfully", 1, "EQ",flag,1);
	}
		

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for UNICODE_POS_GUI_W017.",1);
		/******************** Delete Profile files.. ***************************/
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		/********************** Remove TestPlan *************************/
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("¥«¹«§017");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("¥«¹«§AU017");

	}

}
