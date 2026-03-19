package com.interra.baton.testcaseSuite.Profiler;

import java.util.HashMap;
import java.util.Vector;
import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_W126 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","To verify that the following features #No of Tasks #Rows per page "
				+ "#Auto refresh #Search #GOTO Comes in every below mention pages");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W126");
		attributeMap.put("SVN_REVISION", "67951");
	}

	public POS_GUI_W126(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W126", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		String path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MXFStreams/10 minutes.mxf";
		String path1 = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/GXFStreams/trailer.gxf";
		// To schedule another file.
		Vector parameters1 = new Vector();
		parameters1.addElement(path1);
		try {
			AdminBaton.execute("Profiles.profileFile", parameters1);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,	1);
				return;
				}
		Profiler.accessProfiler().waitForTaskFinished();

		Vector parameters = new Vector();
		parameters.addElement(path);
		// To schedule 15 files.
		for (int i = 0; i < 15; i++) {
			try {
				AdminBaton.execute("Profiles.profileFile", parameters);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ",0, 1);
				return;
			}
		}
		// To go to the profile tab.
		Profiler.accessProfiler().gotoProfiler();
		// To get the all options.
		int flag = 0;
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for (WebElement elm : ElementParser.accessParser().getListOfElements("ALL", form)) {
			if (elm.getTagName().equals("input") && elm.getAttribute("class").equals("searchinput")) {
				flag++;
			}
			if (elm.getTagName().equals("div") && elm.getAttribute("class").equals("dgrid-status")) {
				flag++;
			}
			if (elm.getTagName().equals("span") && elm.getText().contains("Auto Refresh")) {
				flag++;
			}
			if (elm.getTagName().equals("select") && elm.getAttribute("aria-label").equals("Number of rows per page")) {
				flag++;
			}
		}

		TLM.accessTLM().addReport("[ REPORT | Testcase ] : All the options successfully found...... ", 1, "EQ",(flag == 3) ? 1 : 0, 1);

		// To check if the search is working fine.
		form = ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj();
		for (WebElement elm : ElementParser.accessParser().getListOfElements("input", form)) {
			if (elm.getTagName().equals("input") && elm.getAttribute("class").equals("searchinput")) {
				elm.sendKeys("trailer.gxf");
				elm.sendKeys(Keys.ENTER);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);

		int flag2 = 0;
		form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a", form)) {
			if (elem.getText().contains("trailer.gxf")) {
				flag2 = 1;
				}
		}

		TLM.accessTLM().addReport("[ REPORT | Testcase ] : The searched feed successfully found .... ", 1, "EQ", flag2,	1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W126", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
	}
}
