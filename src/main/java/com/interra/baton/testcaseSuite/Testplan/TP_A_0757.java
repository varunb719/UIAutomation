package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;
import java.util.Vector;
import java.io.File;
import java.util.ArrayList;

import org.apache.xmlrpc.XmlRpcException;
import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Profiler;

public class TP_A_0757 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that testplan created from profile can be searched on the Test Plan page>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_A_0757");
		attributeMap.put("SVN_REVISION", "75282");
	}

	public TP_A_0757(Browser browser) {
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
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_757", 1);
		String path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + File.separator + "Baton Regression"
				+ File.separator + "Oliver_Data" + File.separator + "Data1" + File.separator + "TestStreams"
				+ File.separator + "GXFStreams"+ File.separator+"Profile.gxf";

		// Profile a file
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector parameters = new Vector();
		parameters.addElement(path);
			try {
				AdminBaton.execute("Profiles.profileFile", parameters);
			} catch (Exception e) {
				e.printStackTrace();
			}
			Profiler.accessProfiler().waitForTaskFinished();
		ArrayList<String> list = new ArrayList<String>();
		list.add("Profile.gxf");
		// Generate testplan
		Profiler.accessProfiler().generateProfiledTestPlan(list, "TP_A_0757");
		Testplan.accessTestplan().gotoTestplanPage();
		WebElement elem = ElementParser.accessParser().processElementAsForm("FEATURESEARCH_TESTPLAN").getElementObj();
		for (WebElement ele : ElementParser.accessParser().getListOfElements("input", elem)) {
			if (ele.getAttribute("type").equals("text") && ele.getAttribute("title") != null
					&& ele.getAttribute("title").equals("Search Test Plans")) {
				//Enter testplan name to search
              WebUtility.accessWebUtility().clickElement(ele);			
             ele.sendKeys("TP_A_0757");
			ele.sendKeys(Keys.ENTER);
			TLM.accessTLM().addReport("Report|Testcase]: Testcase name to search  entered", 1);
			 break;

			}
		}
		for (WebElement element : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("TESTPLAN_LIST").getElementObj())) {
			if (element.getText().trim().equalsIgnoreCase("TP_A_0757")) {
				flag = 1;
				break;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Testcase is listed", 1, "EQ", flag, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0757", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0757");
		/********************
		 * Delete Profile files..
		 ***************************/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Profiles.deleteAllProfiles", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
