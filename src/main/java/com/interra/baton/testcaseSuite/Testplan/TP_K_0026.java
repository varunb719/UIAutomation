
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
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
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

public class TP_K_0026 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;
	TreeMap<String, String> usermap;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Eyeball  Quality checks are listed in Search page.");
		attributeMap.put("JIRA_ID", "none");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_K_0026");
		attributeMap.put("SVN_REVISION", "76844");
	}

	public TP_K_0026(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_K_0026", 1);

		/******** Go to search page ***********/

		Browser.getBrowserInstance().delay(5);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals("Search")) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim() + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}

		elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		wb = elementparser1.getElementObj();

		Browser.getBrowserInstance().delay(5);
		List<WebElement> list_2 = new ArrayList<WebElement>();
		list_2 = ElementParser.accessParser().getListOfElements("label", wb);

		
		
		outer: for (WebElement e : list_2) {
			System.out.println("E get text == " +e.getText());
			if (e.getText().equals("Audio")) {
				WebElement parent = ElementParser.accessParser().getParentElement(e);
				list_2.clear();
				list_2 = ElementParser.accessParser().getListOfDescendantElements(parent);
				for (WebElement desc : list_2) {

					System.out.println("-"+desc.getText()+"-");
					if (desc.getText().equals("0 item(s) selected") && desc.getAttribute("class") != null
							) {
						WebUtility.accessWebUtility().clickElement(desc);
						break outer;
					}
				}
			}
		}
		flag = 0;

		//WebUtility.accessWebUtility().clickElement(CommonUtility.getElement("BATON_LOGO"));
		list_2.clear();
		elementparser1 = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
		wb = elementparser1.getElementObj();
		list_2 = ElementParser.accessParser().getListOfElements("tr", wb);
		for (WebElement elem : list_2) {
			System.out.println(elem.getAttribute("aria-label"));
			if (flag == 4) {
				break;
			}
			if (elem.getAttribute("aria-label").trim().equals("AV Sync")
					|| elem.getAttribute("aria-label").trim().equals("Audio and CC Sync")
					|| elem.getAttribute("aria-label").trim().equals("Hum")
					|| elem.getAttribute("aria-label").trim().equals("Unclear Audio")) {
				flag++;
				
			}
		}
		TLM.accessTLM().addReport(
				" [ REPORT | Testcase ] :  Audio Quality checks of Eyeball QC section is present in the Search page", 1,
				"EQ", flag, 4);

		WebUtility.accessWebUtility().clickElement(CommonUtility.getElement("BATON_LOGO"));
		Browser.getBrowserInstance().delay(5);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals("Search")) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim() + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}

		
		elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		wb = elementparser1.getElementObj();

		Browser.getBrowserInstance().delay(5);
		list_2.clear();
		list_2 = ElementParser.accessParser().getListOfElements("label", wb);
		outer: for (WebElement e : list_2) {
			System.out.println("E get text == " +e.getText());
			if (e.getText().trim().contains("Video/Image")) {
				WebElement parent = ElementParser.accessParser().getParentElement(e);
				list_2.clear();
				list_2 = ElementParser.accessParser().getListOfDescendantElements(parent);
				for (WebElement desc : list_2) {
					System.out.println("-"+desc.getText()+"-");
					Browser.getBrowserInstance().delay(5);
					//System.out.println(desc.getAttribute("class"));
					if (desc.getText().contains("0 item(s) selected") ) {
						//desc.click();

						WebUtility.accessWebUtility().clickElement(desc);
						break outer;
					}
					
				}
			}
		}
		
		
		flag = 0;
		list_2.clear();
		elementparser1 = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
		wb = elementparser1.getElementObj();
		list_2 = ElementParser.accessParser().getListOfElements("tr", wb);
		for (WebElement elem : list_2) {
			//System.out.println(elem.getAttribute("aria-label"));
			if (flag == 5) {
				break;
			}
			if (elem.getAttribute("aria-label").trim().equals("Aliasing")
					|| elem.getAttribute("aria-label").trim().equals("Aspect Ratio")
					|| elem.getAttribute("aria-label").trim().equals("Progressive Rollers")
					|| elem.getAttribute("aria-label").trim().equals("Slate")
					|| elem.getAttribute("aria-label").trim().equals("Spelling and Punctuation")) {
				flag++;
				
			}
		}
	//	WebUtility.accessWebUtility().clickElement(CommonUtility.getElement("USER_ACCOUNT_IMAGE"));
	//	WebUtility.accessWebUtility().clickElement(CommonUtility.getElement("USER_ACCOUNT_IMAGE"));
		
		TLM.accessTLM().addReport(
				" [ REPORT | Testcase ] :  Video Quality checks of Eyeball QC section is present in the Search page", 1,
				"EQ", flag, 5);

		
		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TC_TP_1314", 1);
	}
}
