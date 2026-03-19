package com.interra.baton.testcaseSuite.MonitorSearchOthers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_Y309 {

	private int flag = 0;
	private Browser objBrowser;
	public HashMap<String, String> attributeMap;
	public TreeMap<String, ArrayList<String>> AddRemove;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify if the search is taking place when the testplan has a long name of length 80 characters added to input for Chrome, IE and FireFox>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y309");
		attributeMap.put("SVN_REVISION", "72262");
	}

	public POS_GUI_Y309(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_Y309.", 1);
		/**
		 * Import Test plan SF_WarningTP.xml
		 */
		Testplan.accessTestplan().copyTestplan("Material eXchange Format (MXF) Test Plan",
				"qwertyuioplkjhgfdsazxcvbn56789011111111aaabbbbccccddddddee", "OK");
		SuiteUtility.accessSuiteUtility().selectMenuTab("FOLDERS", 1);
		Browser.getBrowserInstance().delay(2);

		for (WebElement web : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if (web.getAttribute("title") != null
					&& web.getAttribute("title").equalsIgnoreCase("Click to explore registered locations")) {
				web.click();
				this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : Clicked on explore registered locations", 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);

		for (WebElement web : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if (web.getAttribute("class") != null && web.getAttribute("class").equalsIgnoreCase("newexploreinput")) {
//				web.clear();
				web.sendKeys(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MXFStreams/10 minutes.mxf");
				web.sendKeys(Keys.ENTER);
				this.objBrowser.objTLM.addReport("The File or Folder path is set in Search Box  on Right side in BreadCrum.", 1);
				break;
			}

		}

		this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : Working for Scheduling  for Verification.", 1);
		Browser.getBrowserInstance().delay(2);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("SCHEDULE");
		WebElement wb = elementparser.getElementObj();
		// Clicking on The Checbox which will select all the Sub Folders and
		// File in the Main Folder
		WebUtility.accessWebUtility().editFormElementForLabel(wb, "Name", "CheckBox", "ON", "Backward");
		// Clicking on the Verification button
		elementparser = ElementParser.accessParser().processElementAsForm("FOLDERBUTTON");
		wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().selectPopupFormButton(wb, "verifyBtnDom");
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement e : ElementParser.accessParser().getListOfElements("input", webelementpop)) {
			if (null != e.getAttribute("data-dojo-attach-point")
					&& e.getAttribute("data-dojo-attach-point").contains("searchTP")) {

				e.clear();
				e.click();
				e.sendKeys("qwertyuioplkjhgfdsazxcvbn56789011111111aaabbbbccccddddddee");
				break;
			}
		}
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		Folders.accessFolders().clickonRadioButtonTestPlan(webelementpop,
				"qwertyuioplkjhgfdsazxcvbn56789011111111aaabbbbccccddddddee");
		Folders.accessFolders().clickverifybutton(webelementpop);
		List<String> list1 = new ArrayList<String>();
		list1 = MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit();
		if (list1.size() == 1 && list1.contains("10 minutes.mxf")) {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Testcase ] :As you will start typing the initial characters,the testplan will get sorted out and the user is able to select the testplan.",
					1, "EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Testcase ] :As you will start typing the initial characters,the testplan will get sorted out and the user is able to select the testplan",
					1, "EQ", 0, 1);
			return;
		}

		// Now Validate that the file is Scheduled by the same Test Plan
		int TestPlan = -1;
		int FileCol = -1;
		int reportflag = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			Table objTable = new Table(elem);
			FileCol = objTable.getColIdxOfHeader("File");
			TestPlan = objTable.getColIdxOfHeader("Test Plan");
			if (TestPlan > 0)
				break;
		}

		for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			Table objTable = new Table(elemObj);
			try {
				if (objTable.getCellInstance(0, FileCol).getText().equals("10 minutes.mxf")
						&& objTable.getCellInstance(0, TestPlan).getText()
								.equals("qwertyuioplkjhgfdsazxcvbn56789011111111aaabbbbccccddddddee")) {
					reportflag = 1;
					break;
				}
			} catch (Exception e) {
			}
		}

		this.objBrowser.objTLM.addReport(
				" [Report::MonitorTask] : Correct testplan is used for qwertyuioplkjhgfdsazxcvbn56789011111111aaabbbbccccddddddee stream .......",
				1, "EQ", reportflag, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y309..... ", 1);

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		/** Delete Task. */
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("qwertyuioplkjhgfdsazxcvbn56789011111111aaabbbbccccddddddee", null);
	}
}
