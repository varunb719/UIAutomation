package com.interra.baton.testcaseSuite.Home;

import java.util.HashMap;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_O017 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that pop-up of following buttons under 'Administrative Actions' button gets closed using 'Esc' key-> ");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_O017, POS_GUI_O019");
		attributeMap.put("SVN_REVISION", "73964");
	}

	public POS_GUI_O017(Browser browser) {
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

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_O017", 1);

		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		
		String str[] = new String[] { "Delete All Completed Tasks", "Delete All Cancelled Tasks",
				"Delete All Aborted Tasks", "Delete All Tasks", "Abort All Running Tasks", "Cancel All Tasks In Queue",
				"Reschedule All Aborted Tasks", "Reschedule All Cancelled Tasks" };

		for (String s : str) {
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
				if (e.getText().equals(s)) {
					Browser.getBrowserInstance().delay(2);
					e.click();
					SuiteUtility.accessSuiteUtility().getBatonPopup();
					break;
				}
			}

			Actions action = new Actions(Browser.getBrowserInstance().getDriverInstance());
			action.sendKeys(Keys.ESCAPE).build().perform();
			Browser.getBrowserInstance().delay(10);

			TLM.accessTLM().addReport("[ Report | TestCase ] : Escape button successfully closes the popup button for"+s, 1,
					"EQ", (null == ElementParser.accessParser()
							.processElementAsForm("BATON_POP_UP").getElementObj()) ? 1 : 0, 1);
		}

	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS  | cleanState ] : Execution initiated for POS_GUI_O017", 1);
	}
}