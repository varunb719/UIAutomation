package com.interra.baton.testcaseSuite.Monitor;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_J189 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that the file already scheduled can be rescheduled with different testplan using “Reschedule with” button");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J189");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public POS_GUI_J189(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_J189.", 1);
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() +File.separator + "MXFStreams" +File.separator+"10 minutes.mxf","Material eXchange Format (MXF) Test Plan" ,"none");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		WebElement chkBox = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("10 minutes.mxf");
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Checkbox selected", 1 ,"EQ", WebUtility.accessWebUtility().clickElement(chkBox),1);
		Browser.getBrowserInstance().delay(2);
		if(chkBox.isSelected()) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Checkbox is Selected. ", 1);
		} else {
			TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Clicking Checkbox ONCE AGAIN !!!", 1 ,"EQ", WebUtility.accessWebUtility().clickElement(chkBox),1);
			Browser.getBrowserInstance().delay(2);
		}
		Browser.getBrowserInstance().delay(2);
		String [] str = {"10 minutes.mxf"};
		MonitorTask.accessMonitorTask().performRescheduleActionOnAllTask(str, "Reschedule With", "AllFormatTestPlan", 1, null);
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		boolean firstTestPlan = false;
		boolean secondTestPlan = false;
		int FileCol = -1;
		int TestPlanCol = -1;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			Table objTable = new Table(elem);
			FileCol = objTable.getColIdxOfHeader("File");
			TestPlanCol = objTable.getColIdxOfHeader("Test Plan");
			if (FileCol > 0 && TestPlanCol > 0 )
				break;
		}
		/* Enter Value in Required Combo. */
		for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			Table objTable = new Table(elemObj);
			try {
				if (objTable.getCellInstance(0, FileCol).getText().equals("10 minutes.mxf")
						&& objTable.getCellInstance(0, TestPlanCol).getText().equals("Material eXchange Format (MXF) Test Plan")) {
					firstTestPlan = true;	
				}
				if (objTable.getCellInstance(0, FileCol).getText().equals("10 minutes.mxf")
						&& objTable.getCellInstance(0, TestPlanCol).getText().equals("AllFormatTestPlan")) {
					secondTestPlan = true;	
				}
			} catch (Exception e) {
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  Both the tasks are scheduled.", 1,
				"EQ", (firstTestPlan == true && secondTestPlan ==true) ? 1 : 0, 1);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_J189 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Task not deleted. Error : " + e.toString(),1);
			}
	}
}