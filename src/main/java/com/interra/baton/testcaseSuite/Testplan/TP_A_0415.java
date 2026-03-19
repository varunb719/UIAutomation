package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;

import java.util.HashMap;
import java.util.List;


import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0415 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that new check for DVB subtitle is present in the DVB subtitle check.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_0415,TP_A_0416");
		attributeMap.put("SVN_REVISION", "75282");
	}

	public TP_A_0415(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0415", 1);
		Testplan.accessTestplan().copyTestPlanUsingAPI("MPEG-2 Transport Test Plan", "TP_A_0415");
		Testplan.accessTestplan().openTestplan("TP_A_0415");
		Testplan.accessTestplan().selectTestplanSection("MPEG-2 Transport");
		// Enable check for DVB Subtitle feature
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Check");
		map.put("DVB Subtitle", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		// Validate feature is present with is in, is not options
		
		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		WebElement tablist = tabparser.getElementObj();
		 WebUtility.accessWebUtility().editFormElementForLabelForTestplan(tablist, "DVB Subtitle Language",
				"DropDown", "is not in", "Forward", 1);
		 WebUtility.accessWebUtility().editFormElementForLabelForTestplan(tablist, "DVB Subtitle Language",
				"DropDown", "is in", "Forward", 1);
		/** Testcase 0416 starts **/
		for (WebElement tab : ElementParser.accessParser().getListOfElements("div", tablist)) {
			{
				if (tab.getText().equals("English")) {
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the select language option", 1,
							"EQ", WebUtility.accessWebUtility().clickElement(tab) == 1 ? 1 : 0, 1);
					break;
				}
			}

		}
		List<String> l1 = new ArrayList<String>();
		l1.add("English");
		l1.add("French");
		l1.add("Japanese");
		l1.add("Spanish");
		l1.add("Arabic");
		l1.add("Russian");
		l1.add("Hungarian");
		l1.add("German");
		l1.add("Italian");
		l1.add("Dutch");
		l1.add("Greek");
		l1.add("Romanian");
		l1.add("Hindi");
		l1.add("Hebrew");
		l1.add("Portuguese");
		l1.add("Norwegian");
		l1.add("Danish");
		l1.add("Swedish");
		l1.add("Finnish");
		l1.add("Polish");
		l1.add("Chinese");
		l1.add("Malay");
		l1.add("Estonian");
		WebElement options = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		for (WebElement e : ElementParser.accessParser().getListOfElements("tr", options)) {

			if (e.getText().contains("German") || e.getText().contains("Spanish")) {
				for (WebElement ele1 : ElementParser.accessParser().getListOfElements("input", e))
					TLM.accessTLM().addReport("[Report|Testcase]: Clicked on " + e.getText(), 1, "EQ",
							WebUtility.accessWebUtility().clickElement(ele1) == 1 ? 1 : 0, 1);
			}
		}
		options = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		for (WebElement e : ElementParser.accessParser().getListOfElements("td", options)) {
			if (null!= e.getAttribute("class") && e.getAttribute("class").contains("field-Language") && l1.contains(e.getText().trim())) {
				l1.remove(e.getText().trim());
				if (l1.size() == 0) {
					break;
				}
			}
		}
		// Save the changes
		for (WebElement e : ElementParser.accessParser().getListOfElements("input", options)) {
			if (e.getAttribute("value") != null && e.getAttribute("value").equals("OK")) {
				TLM.accessTLM().addReport("[Report|Testcase]: Clicked on save ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
				break;
			}
		}
		// Validate languages are present
		if (l1.size() > 0) {
			flag = l1.size();
		}
		TLM.accessTLM().addReport("[Report| Testcase]:Values found"+ l1, 1, "EQ", flag, 0);
		/** Testcase 0416 starts **/

		// Validate Languages are selected
		for (WebElement tab : ElementParser.accessParser().getListOfElements("div", tablist)) {
			if (tab.getText().trim().contains("Arabic, Chinese, Danish")) {
				
              flag=1;				
				break;
			}
		}
		TLM.accessTLM().addReport("[Report| Testcase]: Multiple Values saved successfully ", 1, "EQ", flag, 1);


	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0415", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0415");

	}
}
