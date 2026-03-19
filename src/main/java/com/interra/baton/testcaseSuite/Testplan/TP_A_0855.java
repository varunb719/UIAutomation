package com.interra.baton.testcaseSuite.Testplan;

import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0855 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that User will be able see Test Image page browsing through the path �Baton > Planner > Test Plans > Audio Video Interleaved (AVI) Test Plan (Any video Quality Test Plan)> Video Quality > Common > Image Presence > Upload Image.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "TP_A_0855");
		attributeMap.put("SVN_REVISION", "76706");
	}

	public TP_A_0855(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0855", 1);
		/******** Open testplan and select section . ***********/
		Testplan.accessTestplan().copyTestPlanUsingAPI("Video Test Plan", "TP_A_0855");
		Testplan.accessTestplan().openTestplan("TP_A_0855");
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		// Select check for Freeze frame feature
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Check");
		map.put("Image Presence", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		int ctr = 0;
		WebElement ele = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		for (WebElement eleinner : ElementParser.accessParser().getListOfElements("span", ele)) {
			if (eleinner.getAttribute("data-dojo-attach-point") != null
					&& eleinner.getAttribute("data-dojo-attach-point").equals("imageUploader")) {
				TLM.accessTLM().addReport("[Report| Testcase]: Clicked on upload image", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(eleinner) == 1 ? 1 : 0, 1);

				break;
			}
		}
		ele = ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj();
		for (WebElement eleinner : ElementParser.accessParser().getListOfElements("span", ele)) {
			if (eleinner.getText().trim().equals("Upload Test Image")) {
				ctr = 1;
				break;
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: Upload test image page is visible", 1, "EQ", ctr, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0855", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0855");
	}
}
