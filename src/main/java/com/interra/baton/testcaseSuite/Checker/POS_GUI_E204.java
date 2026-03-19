package com.interra.baton.testcaseSuite.Checker;
import java.io.File;
import java.util.HashMap;
import java.util.Vector;
import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_E204 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify content size is dumped correctly in case of spot analaysis");
		attributeMap.put("JIRA_ID", "BTN-35382");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_E204");
		attributeMap.put("SVN_REVISION", "95678");
	}

	public POS_GUI_E204 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_E204.", 1);
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		HashMap <String,String> Data = new HashMap<String, String>();
		Data.put("Copy shared files for verification", "ON");
		Checkers.accessCheckers().basicSettiingAction(Localchecker, Data, "Save");
		HashMap<String,String> data = new  HashMap<String,String>();
		/***   Clean Project Directory.  ***/ 
		String oldDir = "C:\\Baton\\projects";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(oldDir);

		/*** Changes in TestPlan ***/
		Testplan.accessTestplan().RemoveAndImportTestPlan("Video Test Plan");
		Testplan.accessTestplan().openTestplan("Video Test Plan");
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Common settings");
		Browser.getBrowserInstance().delay(2);
		WebElement elem1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();		
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem1,"Selective Analysis","CheckBox","ON","Forward", 1);
		WebElement wb = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", wb)) {
			if (elem.getAttribute("value")!=null && elem.getAttribute("type").equals("radio") && elem.getAttribute("value").equals("spot-checking")){
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0081] :Clicked on SPOT CHECKING" , 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		elem1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem1, "Begin", "Edit", "10", "Forward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem1, "Middle", "Edit", "10", "Forward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem1, "End", "Edit", "10", "Forward", 1);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();

		/*** Schedule a task. ***/
		Object TaskReport = null;
		XmlRpcClient AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector<String> verifyFileParams = new Vector<String>();
		verifyFileParams.addElement("Video Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath()+"/MP3/Err_Omkara.mp3");
		/*******************************************************************/
		try {
			TaskReport = AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,1);
			return;
		}
		/** Wait for task finished.*/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/** Get file name and call.*/
		String path = "";
		File file1 = new File(oldDir);
		if(file1.isDirectory()){
			for(String name : file1.list()){
				if(name.contains("in-process")){
					System.out.println("in-process folder");
				}else{
					path = oldDir + "\\" + name;
					data = Checkers.accessCheckers().getCheckercfgDetail(path);
					System.out.println(data);
				}
			}
		}
		TLM.accessTLM().addReport(" REPORT | TestCases ] : ContentSize reported correctly",1, "EQ",data.get("contentsize").equals("9279749")? 1:0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_E204.", 1);
		Testplan.accessTestplan().RemoveAndImportTestPlan("Video Test Plan");
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		HashMap <String,String> Data = new HashMap<String, String>();
		Data.put("Copy shared files for verification", "OFF");
		Checkers.accessCheckers().basicSettiingAction(Localchecker, Data, "Save");
	}
}