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

public class POS_GUI_O020 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that Pop-up of 'Delete' button on 'Profiles' page gets closed using 'Esc' key.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_O020, POS_GUI_O021");
		attributeMap.put("SVN_REVISION", "73964");
	}

	public POS_GUI_O020(Browser browser) {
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

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_O020", 1);

		/** Profile a task. **/
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		Folders.accessFolders().profileTask(Path + "/MP4Streams/InflightProductions/nero_2500kbps.mp4", new String[] { "ALL" });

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

		// To click the checkbox of the stream.
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("SEARCHTABLE");
		WebElement wb1 = elementparser1.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wb1, "nero_2500kbps.mp4", "CheckBox", "ON", "Backward");

		// Clicking on Generate Test Plan button
		String text = null;
		elementparser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().selectPopupFormButton(wb, "generatebtn");
		wb = SuiteUtility.accessSuiteUtility().getBatonPopup();

		for (WebElement elm : ElementParser.accessParser().getListOfElements("span", wb)) {
			text = elm.getText();
			break;
		}

		Actions action = new Actions(Browser.getBrowserInstance().getDriverInstance());
		action.sendKeys(Keys.ESCAPE).build().perform();
		Browser.getBrowserInstance().delay(10);

		TLM.accessTLM().addReport("[ Report | TestCase ] : Escape button successfully closes the popup button for generate test plan", 1,
				"EQ", (null == ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj() && text.contains("Generate Test Plan")) ? 1 : 0, 1);

		elementparser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().selectPopupFormButton(wb, "deletebtn");
		wb = SuiteUtility.accessSuiteUtility().getBatonPopup();

		int flag = 0;
		for (WebElement elm : ElementParser.accessParser().getListOfElements("div", wb)) {
			if (elm.getText().contains("Are you sure you want to delete selected task(s)")) {
				flag = 1;
				break;
			}
		}

		action = new Actions(Browser.getBrowserInstance().getDriverInstance());
		action.sendKeys(Keys.ESCAPE).build().perform();
		Browser.getBrowserInstance().delay(10);

		TLM.accessTLM().addReport("[ Report | TestCase ] : Escape button successfully closes the popup button for delete popup and proper text found for the popup",
				1, "EQ", (null == ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj() && flag == 1) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS  | cleanState ] : Execution initiated for POS_GUI_O020", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
	}
}