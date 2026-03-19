package com.interra.baton.testcaseSuite.Monitor;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_AA17 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that three actions on summary page is clubbed into one Administrative actions button when user installs version v7.0");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AA17");
	}

	public POS_GUI_AA17(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AA17.", 1);
		String []Arr = {"Delete All Completed Tasks",
					"Delete All Cancelled Tasks", "Delete All Aborted Tasks",
				"Delete All Tasks", "Abort All Running Tasks", "Cancel All Tasks In Queue", "Reschedule All Aborted Tasks",
				"Reschedule All Cancelled Tasks"};
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		for (WebElement element : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
			SuiteUtility.accessSuiteUtility().waitForPageLoading();
			System.out.println(SuiteUtility.accessSuiteUtility().getValue("Administrative Actions"));
			System.out.println(element.getAttribute("title"));
			if (null != element.getAttribute("title") && element.getAttribute("title")
					.equals(SuiteUtility.accessSuiteUtility().getValue("Administrative Actions"))) {
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on Actionname button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
				break;
			}
		}
		int flag = 0;
		List<String> arr_List = Arrays.asList(Arr);
		for (WebElement e : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("TASKACTION").getElementObj())) {
			System.out.println("e = " + e.getText());
			if(arr_List.contains(e.getText())) {
				flag += 1;
			}
		}

		TLM.accessTLM().addReport(" [ REPORT | TestCase ] :  Administrative Actions button found with all the buttons successfully", 1,
				"EQ", (flag == arr_List.size()) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_AA17.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void adminActions(String action) {
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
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
			System.out.println(e);
			System.out.println(e.getText());
			if (e.getText().equals(action)) {
				Browser.getBrowserInstance().delay(2);
				e.click();
				WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
				TLM.accessTLM().addReport("Clicking done on the cancel " + " ....", 1, "EQ",
						WebUtility.accessWebUtility().selectPopupFormButton(webelementpop, "cancelButton") == 1 ? 1 : 0,
						1);
				return;
			}
		}
	}
}