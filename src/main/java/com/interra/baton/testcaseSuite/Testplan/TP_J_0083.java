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
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_J_0083 {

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
				"<Check that on fresh installation the check for accelarated mode decoder is enabled in test plan settings.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_J_0083");
		attributeMap.put("SVN_REVISION", "74867");
	}

	public TP_J_0083(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 * *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		// open testplan
		Testplan.accessTestplan().openTestplan("Video Test Plan");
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
		WebElement wb = elementparser1.getElementObj();
		List<WebElement> SettingName = ElementParser.accessParser().getListOfElements("span", wb);
		for (WebElement Name : SettingName) {
			if (Name.getText().equals("Common settings")) {
				Name.click();
			}
			if (Name.getText().equals("H.264 Video settings")) {
				Name.click();
				break;
			}
		}
			int flag=  0;
		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("td", ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (elem.getAttribute("id") != null && elem.getAttribute("id").equals("AcceleratedModeDecoder")) {
				for (WebElement ele : ElementParser.accessParser().getListOfDescendantElements(elem) ) {
					if (ele.getTagName().equals("input") && ele.getAttribute("type").equals("checkbox") && ele.getAttribute("checked")!=null && ele.getAttribute("aria-checked").equals("true")) {
						flag = 1;
						break outer;
						}
					}
				}
		}
		TLM.accessTLM().addReport(" [ REPORT | TP_J_0782] :The Use Accelerated Mode Decoder check is enabled", 1,
				"EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0083 ..... ", 1);
		
	}
}