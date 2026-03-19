package com.interra.baton.testcaseSuite.Settings;

import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.google.common.util.concurrent.Monitor;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
//import com.sun.javafx.tk.Toolkit.Task;

public class POS_GUI_S0547 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;


	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that if no priority is selected then the reattempted tasks is scheduled through same priority.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0547 , POS_GUI_S0548 , POS_GUI_S0549");
		attributeMap.put("SVN_REVISION", "72645");
	}
	/**  Checker stopped testcases. **/
	public POS_GUI_S0547(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0547 ...",
				1);

		// To go to the baton system settings.
		this.reattemptSetting("ON", "High", "4");
    	String SharedPath = SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath()+"/GXF/Foxtel/MH04927-promo.gxf";
//		String SharedPath= SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/GXFStreams/Astral/HD056849.gxf";
		
		//To schedule the file.
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan With all check enable");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(SharedPath);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
//		Browser.getBrowserInstance().delay(60);
//		MonitorTask.accessMonitorTask().waitForTaskFinished();
		//To get the priority of the tasks.
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);

		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		
		
		MonitorTask.accessMonitorTask().gotoSelectedTaskPages("All Tasks");
		
		String text1 = null;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("img",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			if (elem.getAttribute("src") != null && elem.getAttribute("src").contains("priority")) {
				text1 = elem.getAttribute("src");
				break;
			}
		}
		
		System.out.println("SRC GOT IS ::::: " + text1);
		
		
		TLM.accessTLM().addReport(" [ INFO | Testcase ] : SRC GOT IS ::::: " + text1, 1);
		Browser.getBrowserInstance().delay(5);
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().killExe("CheckerApplication");
		
		WebUtility.accessWebUtility().refreshBrowser();
	
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);

		MonitorTask.accessMonitorTask().gotoSelectedTaskPages("All Tasks");
		
		WebUtility.accessWebUtility().refreshBrowser();
		
		String text2 = null;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("img",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			if (elem.getAttribute("src") != null && elem.getAttribute("src").contains("priority")) {
				text2 = elem.getAttribute("src");
				break;
			}
		}
		
		TLM.accessTLM().addReport(" [ INFO | Testcase ] : SRC GOT IS ::::: " + text2, 1);
		
		this.objBrowser.objTLM.addReport(
				"[ Testcase | executeTestcase ] : Re- attempted task was scheduled through the selected priority ... ", 1, "EQ", (text1.contains("priority_normal") && text2.contains("priority_high")) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0547.", 1);
		SuiteUtility.accessSuiteUtility().killExe("CheckerApplication");
	}

	/***********
	 * Re- attempt function.
	 ***********/
	private void reattemptSetting(String value, String dropval, String attempts) {

		Others.accessOthers().gotoOthers();

		Others.accessOthers().selectoptionfromOthersDropDown("Setup/Others/BatonSystemSettings");

		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();

		WebUtility.accessWebUtility().selectFormButton(null, "Edit");

		int flag = 0;
		outer : for (WebElement elm : ElementParser.accessParser().getListOfElements("th", form)) {
//			if (elm.getText().equals("Always Re-Attempt Aborted Tasks")) {
			if (elm.getText().equals("Always re-attempt aborted tasks")) {
				for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL",
						ElementParser.accessParser().getParentElement(elm))) {
					if (elem.getTagName().equals("input") && null != elem.getAttribute("name")
							&& elem.getAttribute("name").equals("reAttemptAbortedTasks")
							&& elem.getAttribute("aria-checked").equals("false")) {
						System.out.println("click 1");
						elem.click();
					}
					try {
						if (elem.getTagName().equals("td")
								&& elem.getAttribute("class").contains("dijitButtonContents")) {
							WebUtility.accessWebUtility().setDropDownElement(elem, dropval);
							System.out.println("click 2");
							flag = 1;
						}
					} catch (Exception e) {
						System.out.println("exception got");
					}
					if(flag == 1){
						break outer;
					}
				}
			}
		}	
		form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
	}
}