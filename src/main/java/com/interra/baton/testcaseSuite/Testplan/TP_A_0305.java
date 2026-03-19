
package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_A_0305 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that Option Low & High Sensitivity has been added in 5.5 under Flashiness in Video Quality>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0305");
		attributeMap.put("SVN_REVISION", "74603");
	}

	public TP_A_0305(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0305", 1);
		Testplan.accessTestplan().RemoveAndImportTestPlan("Video Test Plan");
		Testplan.accessTestplan().openTestplan("Video Test Plan");
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		// Click on the feature
		Testplan.accessTestplan().ClickOnTestPlanCheck("PSE Video Flash");
		TestplanNew.accessTestplanNew().setCheckForFeature("Flashy Video");
		TestplanNew.accessTestplanNew().setCheckboxWithName("Flashy Video", 0);
		Browser.getBrowserInstance().delay(2);
		Testplan.accessTestplan().OpenRelatedSettings();
		int i = 0;
		flag = 0;
		ElementParser eleparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		WebElement elem = eleparser.getElementObj();
		for (WebElement ele : ElementParser.accessParser().getListOfElements("span", elem)) {

			if (ele.getText() != null && ele.getText().trim().equals("Spatial Pattern Detection")) {
				flag = 1;
				i++;
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] :The" + ele.getText() + "field found", 1, "EQ", 1,
						1);
			}
			if (flag == 1 && ele.getText() != null && ele.getText().equals("Low Sensitivity 1.0")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] :The" + ele.getText() + "field found", 1, "EQ", 1,
						1);
				i++;
				return;
			}

		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :The Spatial Pattern Detection and Low Sensitivity 1.0 field found", 1, "EQ", 0,
				1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0305 ..... ", 1);

	}
}