
package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_J_0110 {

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
				"<Verify that in installed  Testplan which supports Video, in Video and Image settings Thumbnail Dumping Interval Large thumbnails for quality issues Number of Erroneous Neighboring Thumbnails Mark Regions for Baton Media Player Mark Regions for quality issues will be shown>");
		attributeMap.put("JIRA_ID", "none");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_J_0110");
		attributeMap.put("SVN_REVISION", "74997");
	}

	public TP_J_0110(Browser browser) {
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
		// Calling importing and copy testplan Api
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_J_0110", 1);
		Testplan.accessTestplan().openTestplan("AS-11 UK DPP HD v1.1");

		for (WebElement elem : Browser.getBrowserInstance().getDriverInstance().findElements(By.tagName("span"))) {
			if (elem.getText().trim().equals("Test Plan Settings")) {
				TLM.accessTLM()
						.addReport(
								" [ REPORT | testplanSettingsSection ] : Clicking done on the " + elem.getText().trim()
										+ " .. ",
								1, "EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}

		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		wb = elementparser1.getElementObj();
		List<WebElement> SettingName = ElementParser.accessParser().getListOfElements("span", wb);
		for (WebElement Name : SettingName) {
			if (Name.getText().equals("Common settings")) {
				Name.click();
			}
			if (Name.getText().equals("Video and Image settings")) {
				Name.click();
				break;
			}
		}

		ArrayList<String> CheckList = new ArrayList<String>();
		CheckList.add("Thumbnail Dumping Interval");
		CheckList.add("Number of Erroneous Neighboring Thumbnails");
		CheckList.add("Large thumbnails for quality issues");
		CheckList.add("Mark Regions for quality issues");
		CheckList.add("Mark Regions for Baton Media Player");
		int i = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (CheckList.contains(elem.getText())) {
				i++;
			} 
			
			if (i == 5) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : All checks are there under Thumbnails label", 1, "EQ", 1,
						1);
				break;
			}

		}
		if(i<5 && i>5){
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : All checks are there under Thumbnails label", 1, "EQ", 0,
					1);
		}
}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0110", 1);

	}
}