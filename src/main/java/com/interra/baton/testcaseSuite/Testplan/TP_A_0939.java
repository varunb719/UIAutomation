package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0939 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that dropdown is available in File size check.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_0939, TP_A_0945");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public TP_A_0939(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_A_0939", 1);
		//Test Case TP_A_0940 code has been added- need to remove its code as the test case has been greyed out

		int flag = 0;
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		Browser.getBrowserInstance().delay(2);
		Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "TP_A_0939");
		Testplan.accessTestplan().openTestplan("TP_A_0939");
		Testplan.accessTestplan().selectTestplanSection("Container Description");

		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Check");
		map.put("File Size", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);

		if (VerifyValuesInsideDropdown())
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  All the bytes option are present", 1, "EQ", 1, 1);
		else
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  All the bytes option are present", 1, "EQ", 0, 1);

		ElementParser eleparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		WebElement elem = eleparser.getElementObj();

		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "File Size", "Edit", "1024", "Forward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "File Size", "DropDown", "Kilo Bytes",
				"Forward", 2);
		
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		Browser.getBrowserInstance().delay(3);
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(5);
		// Verify value set in the edit field
		Testplan.accessTestplan().ClickOnTestPlanCheck("File Size");

		if (VerifyValues("1", "Mega Bytes")) {
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] :  User is able to set file size in Container Description>> File size check ",
					1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] :  User is able to set file size in Container Description>> File size check ",
					1, "EQ", 0, 1);
		}

		Testplan.accessTestplan().selectTestplanSection("DPX Video");

		map.clear();
		value.clear();
		value.add("Check");
		map.put("File Size", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);

		if (VerifyValuesInsideDropdown())
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  All the bytes option are present", 1, "EQ", 1, 1);
		else
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  All the bytes option are present", 1, "EQ", 0, 1);

		Home.accessHome().ClickOnLogOutDropDown();
		eleparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		elem = eleparser.getElementObj();
		
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "File Size", "Edit", "1024", "Forward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "File Size", "DropDown", "Kilo Bytes",
				"Forward", 2);
		
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		
		Browser.getBrowserInstance().delay(3);
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(5);
		Testplan.accessTestplan().selectTestplanSection("DPX Video");
		// Verify value set in the edit field
		Testplan.accessTestplan().ClickOnTestPlanCheck("File Size");
		if (VerifyValues("1", "Mega Bytes")) {
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] :  User is able to set file size in DPX Video>> File size check ", 1, "EQ",
					1, 1);
		} else {
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] :  User is able to set file size in DPX Video>> File size check ", 1, "EQ",
					0, 1);
		}

		Testplan.accessTestplan().selectTestplanSection("Image Description");

		map.clear();
		value.clear();
		value.add("Check");
		map.put("File Size", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);

		if (VerifyValuesInsideDropdown())
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  All the bytes option are present", 1, "EQ", 1, 1);
		else
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  All the bytes option are present", 1, "EQ", 0, 1);

		eleparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		elem = eleparser.getElementObj();

		Home.accessHome().ClickOnLogOutDropDown();
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "File Size", "Edit", "1024", "Forward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "File Size", "DropDown", "Mega Bytes",
				"Forward", 2);

		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		Browser.getBrowserInstance().delay(3);
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(5);
		// Verify value set in the edit field
		Testplan.accessTestplan().selectTestplanSection("Image Description");
		Testplan.accessTestplan().ClickOnTestPlanCheck("File Size");
		if (VerifyValues("1", "Giga Bytes")) {
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] :  User is able to set file size in Image Description>> File size check ",
					1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] :  User is able to set file size in Image Description>> File size check ",
					1, "EQ", 0, 1);
		}

	}

	private boolean VerifyValues(String values, String bytes) {
		ElementParser eleparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		WebElement elem = eleparser.getElementObj();
		int flag = 0;
		
		Boolean check = false;
		for (WebElement elem1 : ElementParser.accessParser().getListOfElements("table", elem)) {
			System.out.println(elem1.getText());
			if (elem1.getText().contains(bytes)) {
				flag++;
				break;

			}
		}

		for (WebElement elem1 : ElementParser.accessParser().getListOfElements("input", elem)) {
			System.out.println(elem1.getAttribute("value"));
			System.out.println(elem1.getAttribute("name"));
			if (elem1.getAttribute("name") != null && elem1.getAttribute("name").replace(" ", "").equalsIgnoreCase("FileSize")
					&& elem1.getAttribute("value").equals(values)) {
				flag++;
				break;

			}
		}
		if (flag == 2) {
			check = true;
		}
		return check;
	}

	private boolean VerifyValuesInsideDropdown() {
		// Verify different Values in dropdwon
		Boolean option = false;
		ElementParser eleparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		WebElement elem = eleparser.getElementObj();
		for (WebElement ele : ElementParser.accessParser().getListOfElements("td", elem)) {
			if (ele.getText() != null && ele.getText().trim().equals("Bytes")) {
				WebUtility.accessWebUtility().clickElement(ele);
				break;
			}
		}
		// step 2 :Click to select override option
		ElementParser DropDown = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
		List<WebElement> list1 = new ArrayList<WebElement>();
		list1 = ElementParser.accessParser().getListOfElements("table", DropDown.getElementObj());
		for (WebElement elem1 : list1) {
			if (elem1.getText().contains("Bytes") && elem1.getText().contains("Kilo Bytes")
					&& elem1.getText().contains("Mega Bytes") && elem1.getText().contains("Giga Bytes")) {
				option = true;
				break;

			}
		}
		return option;

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_1550", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0939");
	}

}
