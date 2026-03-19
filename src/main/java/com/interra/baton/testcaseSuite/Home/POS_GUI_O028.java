package com.interra.baton.testcaseSuite.Home;

import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_O028 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that 'Delete All Profiles' Pop-up on 'Profile' page gets closed on pressing 'Esc' key");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_O028");
		attributeMap.put("SVN_REVISION", "73964");
	}

	public POS_GUI_O028(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_O028", 1);

		/** Profile a task. **/
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		Folders.accessFolders().profileTask(Path + "/MP4Streams/InflightProductions/nero_2500kbps.mp4",
				new String[] { "ALL" });

		Profiler.accessProfiler().waitForTaskFinished();

		// To go to the profiles tab.
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("MENU_FORM");
		WebElement wb = elementparser.getElementObj();
		List<WebElement> elemList = ElementParser.accessParser().getListOfElements("a", wb);
		for (WebElement element : elemList) {
			if (null != element.getAttribute("menuitem") && element.getAttribute("menuitem").equals("Tasks/Profiles")) {
				TLM.accessTLM()
						.addReport(
								" [ REPORT | TestCase ] : Clicking done on the "
										+ element.getAttribute("menuitem").trim() + " .. ",
								1, "EQ", WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
				break;
			}
		}

		for (WebElement element : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
			if (null != element.getAttribute("data-dojo-attach-point")
					&& element.getAttribute("data-dojo-attach-point").equals("adminactions")) {
				element.click();
				break;
			}
		}

		for (WebElement e : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("TASKACTION").getElementObj())) {
			if (e.getText().equals("Delete All Profiles")) {
				Browser.getBrowserInstance().delay(2);
				e.click();
				break;
			}
		}

		int flag = 0;
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elm : ElementParser.accessParser().getListOfElements("div", popup)) {
			if (elm.getText().contains("Are you sure you want to delete all profiles")) {
				flag = 1;
				break;
			}
		}

		Actions action = new Actions(Browser.getBrowserInstance().getDriverInstance());
		action.sendKeys(Keys.ESCAPE).build().perform();
		Browser.getBrowserInstance().delay(10);

		TLM.accessTLM().addReport(
				"[ Report | TestCase ] : Escape button successfully closes the popup button for delete all profile and proper text found for the popup",
				1, "EQ",
				(null == ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj() && flag == 1)
						? 1 : 0,
				1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS  | cleanState ] : Execution initiated for POS_GUI_O028", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
	}
}