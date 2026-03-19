package com.interra.baton.testcaseSuite.Settings;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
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
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0665 {

	private int flag = 0;
	private Browser objBrowser;
	public HashMap<String, String> attributeMap;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that Error message is logged in z3.log file when a task is rescheduled in Baton which was earlier scheduled with version of test plan and now the version of the test plan is deleted from Baton.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0665");
		attributeMap.put("SVN_REVISION", "67051");
	}

	public POS_GUI_S0665(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0665 ..... ", 1);

		// To copy a test plan
		Testplan.accessTestplan().copyTestplan("Audio Test Plan", "POS_GUI_S0665", "okButton");
		Browser.getBrowserInstance().delay(5);
		Testplan.accessTestplan().createTestplanVersion("POS_GUI_S0665", "test1");
		

		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();

		// To schedule with testplan version.
		Folders.accessFolders().gotoFoldersPage();
		SuiteUtility.accessSuiteUtility().selectMenuTab("FOLDERS", 1);
		Browser.getBrowserInstance().delay(2);

		for (WebElement web : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if (web.getAttribute("title") != null
					&& web.getAttribute("title").equalsIgnoreCase("Click to explore registered locations")) {
				web.click();
				this.objBrowser.objTLM
				.addReport("ALB [Folders::scheduleTask] : Clicked on explore registered locations", 1);
				break;
			}
		}

		Browser.getBrowserInstance().delay(2);

		for (WebElement web : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if (web.getAttribute("class") != null && web.getAttribute("class").equalsIgnoreCase("newexploreinput")) {
//				web.clear();
				web.sendKeys(Path + File.separator+"MP3"+File.separator+"Err_Omkara.mp3");
				web.sendKeys(Keys.ENTER);
				this.objBrowser.objTLM.addReport("The File or Folder path is set in Search Box  on Right side in BreadCrum.", 1);
				break;
			}

		}

		Browser.getBrowserInstance().delay(2);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("SCHEDULE");
		WebElement wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wb, "Name", "CheckBox", "ON", "Backward");
		elementparser = ElementParser.accessParser().processElementAsForm("FOLDERBUTTON");
		wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().selectPopupFormButton(wb, "verifyBtnDom");
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();

		outer: for (WebElement elm : ElementParser.accessParser().getListOfElements("tr", webelementpop)) {
			if (elm.getText().contains("POS_GUI_S0665")) {
				for (WebElement elem : ElementParser.accessParser().getListOfElements("span", elm)) {
					if (elem.getText().contains("Select Version")) {
						elem.click();
						break outer;
					}
				}
			}
		}
		WebElement versionitem = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj();
		for (WebElement e : ElementParser.accessParser().getListOfElements("td", versionitem)) {
			System.out.println("The value entered in the value is    " + e.getText());
			if (e.getText().equals("1")) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking on the version of the  " + " Test Plan  .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Folders.accessFolders().clickverifybutton(webelementpop);

		Browser.getBrowserInstance().delay(5);
		Testplan.accessTestplan().deleteTestplanVersion("POS_GUI_S0665", "1", "test1", 1);
		Browser.getBrowserInstance().delay(5);

		// To reschedule the file.
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		String[] TaskName = { "Err_Omkara.mp3" };
		wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for (String Task : TaskName) {
			WebUtility.accessWebUtility().editFormElementForLabel(wb, Task, "CheckBox", "ON", "Backward");
		}
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicking done on the  Reschedule Button....", 1, "EQ",
				WebUtility.accessWebUtility().selectPopupFormButton(wb, "reschedulebtn") == 1 ? 1 : 0, 1);


		Browser.getBrowserInstance().delay(30);

		// To check the z3 logs.
		String toasterMessage = null;
		toasterMessage = SuiteUtility.accessSuiteUtility().getToasterMessage();
	    int flag = 0;
	    if(toasterMessage.contains("Task(s) cannot be rescheduled.")) {
	    	flag = 1;
	    }
		TLM.accessTLM().addReport(
				" [ REPORT | TestCase ] : Error message for rescheduling from Shared location will be displayed in z3.log.....",
				1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0665 ..... ",
				1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("POS_GUI_S0665", null);
	}
}
