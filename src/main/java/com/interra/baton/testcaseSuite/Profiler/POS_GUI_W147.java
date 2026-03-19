package com.interra.baton.testcaseSuite.Profiler;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;
import org.apache.xmlrpc.XmlRpcClient;
import org.junit.runners.Suite;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_W147 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that sorting order is retained for Tasks | Profile | Recent Profiles page for �Status� column.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W147");
		attributeMap.put("SVN_REVISION", "72962");
	}

	public POS_GUI_W147(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W147.", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		String path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP4Streams/hantro/Hantro1.mp4";
		String path2 = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP4Streams/Broadpeak Tv/stream202.ismv";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector parameters = new Vector();
		parameters.addElement(path);
		try {
			AdminBaton.execute("Profiles.profileFile", parameters);
			} catch (Exception e) {
				e.printStackTrace();
				}
		// To change the priority of the checker.
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		Checkers.accessCheckers().makecheckerSecondary(Localchecker + "@" + SuiteUtility.accessSuiteUtility().getCheckerport());
	    Browser.getBrowserInstance().delay(5);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		parameters = new Vector();
		parameters.addElement(path2);
		try {
			AdminBaton.execute("Profiles.profileFile", parameters);
			} catch (Exception e) {
				e.printStackTrace();
				}
		Profiler.accessProfiler().waitForTaskFinished();
		Browser.getBrowserInstance().delay(5);
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		outer: for (WebElement elm : ElementParser.accessParser().getListOfElements("th", form)) {
			if (null != elm.getAttribute("class")
					&& elm.getAttribute("class").contains("field-Status dgrid-sortable dgrid-focus dgrid-sort-down")) {
				elm.click();
				System.out.println("Successfully clicked on the scheduling time sorting");
				break outer;

			} else {
				System.out.println("Already sorted .... ");
				break outer;
			}
		}
		/** To get the list of sorted file.. **/
		List<String> list = new LinkedList<String>();
		for (WebElement elm : ElementParser.accessParser().getListOfElements("ALL", form)) {
			if (null != elm.getAttribute("class") && elm.getAttribute("class").equals("FileNameLink")) {
				list.add(elm.getText());
			}
		}
		System.out.println("FILE GOT IS ::: " + list);
		int flag = 0;
		if (list.get(0).contains("Hantro1.mp4")) {
			flag++;
		}
		if (list.get(1).contains("stream202.ismv")) {
			flag++;
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Files successfully got sorted on clicking the sort icon.", 1, "EQ",flag, 2);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W147.", 1);
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		Checkers.accessCheckers().makecheckerPrimary(Localchecker + "@" + SuiteUtility.accessSuiteUtility().getCheckerport());
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}
}