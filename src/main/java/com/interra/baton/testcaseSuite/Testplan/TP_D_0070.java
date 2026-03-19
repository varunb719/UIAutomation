package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0070 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that a tag can be either added or removed at a time.So, on adding a tag, its remove button will be deactivated and Vice versa for a planner or user role.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_D_0070");
		attributeMap.put("SVN_REVISION", "<77807>");
		attributeMap.put("Edition", "NotStandard");
	}

	public TP_D_0070(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("planner", "planner", 1);
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_D_0070", 1);
		Testplan.accessTestplan().gotoTestplanPage();

		ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement sec = sectionparser.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(sec, "Global Test Plan", "CheckBox", "ON", "Backward");

		for (WebElement Elem : ElementParser.accessParser().getListOfElements("button", sec)) {
			if (Elem.getText().trim().equals("Add/ Remove Tags")) {
				TLM.accessTLM().addReport(" [ REPORT | TP_D_0070 ] :Clicked on Add remove tag button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(Elem), 1);
				break;
			}
		}
		WebElement plusicon= null;
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		int flag = 0;
		outer : for (WebElement Elem : ElementParser.accessParser().getListOfElements("tr", popup)) {
			if (Elem.getText().trim().equals("VFormat")) {
				for (WebElement child : ElementParser.accessParser().getListOfDescendantElements(Elem)) {
					if (flag == 0 && child.getAttribute("class") != null
							&& child.getAttribute("class").equals("addIcon inactive")
							&& child.getAttribute("state").equals("inactive")) {
						plusicon = child;
						TLM.accessTLM().addReport(" [ REPORT | TP_D_0070 ] :Add icon is found inactive", 1, "EQ", 1,
								1);
						flag++;
					}
					if (flag == 1 && child.getAttribute("class") != null
							&& child.getAttribute("class").equals("removeIcon active")
							&& child.getAttribute("state").equals("active")) {
						TLM.accessTLM().addReport(" [ REPORT | TP_D_0070 ] :Remove icon is found active", 1, "EQ", 1,
								1);
						plusicon.click();
						break outer;
					}
				}
			}
		}
		 popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		 flag = 0;
		outer : for (WebElement Elem : ElementParser.accessParser().getListOfElements("tr", popup)) {
			if (Elem.getText().trim().equals("VFormat")) {
				for (WebElement child : ElementParser.accessParser().getListOfDescendantElements(Elem)) {
//					System.out.println(child.getTagName());
//					System.out.println(child.getAttribute("state"));
//					System.out.println(child.getAttribute("title"));
					if (flag == 0 && child.getAttribute("class") != null
							&& child.getAttribute("class").equals("addIcon active")
							&& child.getAttribute("state").equals("active")) {
						TLM.accessTLM().addReport(" [ REPORT | TP_D_0070 ] :Add icon is found active", 1, "EQ", 1,
								1);
						flag++;
					}
					if (flag == 1 && child.getAttribute("class") != null
							&& child.getAttribute("class").equals("removeIcon inactive")
							&& child.getAttribute("state").equals("inactive")) {
						TLM.accessTLM().addReport(" [ REPORT | TP_D_0070 ] :Remove icon is found inactive", 1, "EQ", 1,
								1);
						break outer;
					}
				}
			}
		}
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(
				" [ MESS | cleanState ] : Execution initiated for TP_D_0070 ..... ", 1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
	}
}