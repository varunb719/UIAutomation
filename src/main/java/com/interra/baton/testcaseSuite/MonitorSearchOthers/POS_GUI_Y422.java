package com.interra.baton.testcaseSuite.MonitorSearchOthers;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_Y422 {
	
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	private XmlRpcClient AdminBaton;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<POS_GUI_Y422 :Verify that Baton is able to search task based on error severity from the top strip shown at Search page – Fatal.>");
		attributeMap.put("JIRA_ID", "BTN-30637");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y422");
		attributeMap.put("SVN_REVISION","91570");	
	}
	
	public POS_GUI_Y422(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for POS_GUI_Y422. ",1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		/**
		 * Import Test Plan.
		 */
		TestplanNew.accessTestplanNew().importTestplan("VR_A_0718.xml");
		/**
		 * Schedule a File.
		 */
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MP4Streams"
				+ File.separator + "MOV" + File.separator + "SonyDADC" + File.separator + "NG_DigitalHit_001306_Benson_Ep031_EngMono_SE2216_4x3_133_SD2997_ProResHQ_Archival.mov";
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("VR_A_0718");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(Path);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		/**
		 * Wait for task to be finished.
		 */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**Navigate to Tasks and Further to Search Menu.**/
		Navigator.navigateTo("PLANNER");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().set200RowsPerPage();
		Browser.getBrowserInstance().delay(4);
		/**Click on Search on Menu.**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if(null != elem.getAttribute("href") && elem.getAttribute("href").contains("#Tasks/Search") && elem.getText().trim().equals("Search")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Search on Menu Tab.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(5);
				break;
			}
		}
		Browser.getBrowserInstance().delay(10);
		/** Click on search button **/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").equals("searchbutton")
					&& elem.getText().trim().equals("Search")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Search Button.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(15);
		/**Click on Fatal Tasks number.**/
		String seriousTasks = null;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if(null != elem.getAttribute("name") && elem.getAttribute("name").equals("Fatal") && elem.getAttribute("class").contains("content link")) {
				seriousTasks = elem.getText().trim();
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Fatal Tasks number hyperlink. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/**Verify the number of tasks now shown.**/
		String seriousTasksResult = null;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("PAGINATION_TESTPLAN").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("dgrid-status")) {
				seriousTasksResult = elem.getText().trim();
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Baton is able to search task based on error severity from the top strip shown at Search page – Fatal. ", 1, "EQ", seriousTasksResult.contains(seriousTasks)?1:0, 1);
		/**Change back the All tasks page to default Setting.**/
		Navigator.navigateTo("PLANNER");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y422. ", 1);
		/**Remove the imported Testplan VR_A_0718.xml**/
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("VR_A_0718", null);
	}
}

