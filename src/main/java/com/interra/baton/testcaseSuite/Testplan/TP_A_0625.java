package com.interra.baton.testcaseSuite.Testplan;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.ModuleExcel;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0625 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	// private String JSESSIONID = "";
	// private String ipPort1 = null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify the widget for picture scanning type check in section criteria.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0625");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_A_0625(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for TP_A_0625.", 1);
		/** Copy TestPlan */
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_A_0625");
		/** Open TestPlan */
		Testplan.accessTestplan().openTestplan("TP_A_0625");
		Testplan.accessTestplan().selectTestplanSection("Video Description");
		/***************************************************************************************/
		Browser.getBrowserInstance().setAPIStepMark(1);
		/** create criteria. **/
		HashMap<String, String> data = new HashMap<String, String>();
		data.put("Name", "Criteria1");
		Testplan.accessTestplan().createNewCriteria("Video Description", data);

		ElementParser eleparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_CRITERIA_SETTING");
		WebElement elem = eleparser.getElementObj();

		WebElement ele = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		List<WebElement> list = new ArrayList<WebElement>();
		list = ElementParser.accessParser().getListOfElements("span", ele);
		outer: for (WebElement e : list) {
			System.out.println(e.getAttribute("componentname"));
			if (e.getAttribute("componentname") != null
					&& e.getAttribute("componentname").equals("Picture Scanning Type")) {
				for (WebElement desc : ElementParser.accessParser().getListOfDescendantElements(e)) {
					System.out.println(desc.getAttribute("role"));
					if (desc.getAttribute("role") != null && desc.getAttribute("role").equals("option")) {
						TLM.accessTLM().addReport(" [ REPORT | TP_A_0625] :Clicking on dropdown to open the dropdown",
								1, "EQ", WebUtility.accessWebUtility().clickElement(desc) == 1 ? 1 : 0, 1);
						break outer;
					}
				}
			}
		}
		int flag = 0;
		ElementParser DropDown = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
		List<WebElement> list1 = new ArrayList<WebElement>();
		list1 = ElementParser.accessParser().getListOfElements("ALL", DropDown.getElementObj());
		for (WebElement elem1 : list1) {
			System.out.println(elem1.getText());
			if (flag == 0 && elem1.getText().contains("Unspecified") && elem1.getText().contains("Progressive")
					&& elem1.getText().contains("Interlaced")) {
				flag++;
				break;
			}
		}
		for (WebElement elem1 : ElementParser.accessParser().getListOfElements("td", DropDown.getElementObj())) {
		if (elem1.getText().equals("Interlaced")) {
			WebUtility.accessWebUtility().clickElement(elem1);
			flag++;
			break;
		}
		}
		TLM.accessTLM().addReport(
				" [ REPORT | TP_A_0625] : All the three values are present under dropdown of Picture Scanning Type and user is able to select the va;ue inside dropdown",
				1, "EQ", flag, 2);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_A_0625.",
				1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0625");
	}

}
