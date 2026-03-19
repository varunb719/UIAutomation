package com.interra.baton.testcaseSuite.Monitor;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J190 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that all the test plans are present in the list while rescheduling the file with other test plan");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J190");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public POS_GUI_J190(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	@SuppressWarnings("null")
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_J190.", 1);
		ArrayList<String> testPlanList = new ArrayList<String>();
		Navigator.navigateTo("PLANNER");
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj())) {
			if (elem.isDisplayed() && elem.getAttribute("href")!=null&& elem.getAttribute("href").contains("#Planner/TestPlans")) {
				testPlanList.add(elem.getText());
				System.out.println("   elem is :  "+elem.getText());
			}
		}
		Navigator.navigateTo("TASKS");
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() +File.separator + "MXFStreams" +File.separator+"10 minutes.mxf","Material eXchange Format (MXF) Test Plan" ,"none");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Clicked on check box before task", 1 ,"EQ", 
				WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("10 minutes.mxf")),1);
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Checkbox selected.", 1);
		Browser.getBrowserInstance().delay(2);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : CLicking on reschedule arrow.", 1,
				"EQ", (WebUtility.accessWebUtility().clickElement(CommonUtility.getElement("RESCHEDULE_ARROW")) ==1 ) ? 1 : 0, 1);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  Clicking on reschedule with.", 1,
				"EQ", (WebUtility.accessWebUtility().clickElement(CommonUtility.getElement("RESCHEDULE_WITH")) ==1 ) ? 1 : 0, 1);
		WebUtility.accessWebUtility().clickElement(TestplanOR.getElement("200rowsperpage"));//function
		WebElement ReschdulePopup = SuiteUtility.accessSuiteUtility().getBatonPopup("Select Test Plan to Reschedule Task");
		ArrayList<String> popupTestPlanNameList = new ArrayList<String>();
		ArrayList<WebElement> popupTestPlanList = new ArrayList<WebElement>();
		popupTestPlanList = CommonUtility.getListOfElements("POPUP_TESTPLAN_LIST");
		for(WebElement element :popupTestPlanList ) {
		 inner:	if(element.getText().isEmpty()) {
				break inner;
			}
			else {
			popupTestPlanNameList.add(element.getText());
			}
		}
		if(testPlanList.containsAll(popupTestPlanNameList)) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : All the test plans are present in the list while rescheduling the file with other test plan.", 1,
					"EQ",1, 1);
		} else {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : All the test plans are present in the list while rescheduling the file with other test plan.", 1,
					"EQ",0, 1);
		}
		
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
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