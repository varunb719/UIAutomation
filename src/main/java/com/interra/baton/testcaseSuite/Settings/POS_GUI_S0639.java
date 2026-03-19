package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_S0639 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that license status tab is working fine.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0639");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public POS_GUI_S0639(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0639.", 1);
		/** Navigate to License tab under Setup **/
		WebElement wb = null;
		SuiteUtility.accessSuiteUtility().selectMenuTab("SETUP", 1);
		Browser.getBrowserInstance().delay(3);
		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals("License")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on License tab under SETUP!!.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break outer;
			}
		}

		/** Check for upload button in License Page **/
		int upload_flag = 0;
		wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("button", wb)) {
			if (elem.getText().equals("Upload")) {
				upload_flag++;
			}

		}

		TLM.accessTLM().addReport(
				" [ REPORT | Testcase ] : Button < Upload License > will be displayed at the botton right side of the page!!.",
				1, "EQ", upload_flag, 1);

		/** Check for header in table in License page **/
		LinkedHashMap<String, String> map1 = new LinkedHashMap<String, String>();
		LinkedHashMap<String, String> map2 = new LinkedHashMap<String, String>();

		map2 = SuiteUtility.accessSuiteUtility().getLicenseInfo("checker", map2);
		map1 = SuiteUtility.accessSuiteUtility().getLicenseInfo("vm", map1);
		System.out.println("MAP2 ::::: " + map2);

		String Edition = SuiteUtility.accessSuiteUtility().batonEdition();

		int flag = 0;
		for (String str : map2.keySet()) {
			if (str.contains("Checker Server")) {
				flag++;
			}
		}
		if (!(map1.equals(null))) {
			flag++;
		}
		TLM.accessTLM().addReport(
				" [ REPORT | Testcase ] : License status page opens successfully having following information: Different columns Verification Manager, Features, Optional Features, Checker Server, Feature!!.",
				1, "EQ", flag, 2);

		int vr_license_flag = 0;
		for (String str : map1.keySet()) {
			if (str.contains("BATON Edition") || str.contains("BATON Product Version") || str.contains("Build")
					|| str.contains("Host Machine Name") || str.contains("Number of Checker Servers")
					|| str.contains("Number of Licensed Cores") || str.contains("Number of EyeballQC Licenses")) {
				vr_license_flag++;
			}
		}

		TLM.accessTLM().addReport(
				" [ REPORT | Testcase ] : Verification Manager contains: BATON Edition,BATON Product Version,Build,Host Machine Name,Number of Checker Servers,Number of Licensed Cores,Number of EyeballQC Licenses !!.",
				1, "EQ", vr_license_flag, 7);

		int optional_license_flag = 0;
		if (!Edition.equals("BATONSTANDARD")) {
			for (String str : map1.keySet()) {
				if (str.contains("BATONACTIVEVM") || str.contains("BATONVMGROUP")) {
					optional_license_flag++;
				}
			}
			TLM.accessTLM().addReport(
					"[ REPORT | Testcase ] : Optional Feature contains: BATONACTIVEVM and BATONVMGROUP.", 1, "EQ",
					optional_license_flag, 2);
		} else {
			TLM.accessTLM().addReport(
					"[ REPORT | Testcase ] : Skipped optional feature check (BATONACTIVEVM and BATONVMGROUP) — not applicable in Standard Edition.",
					1, "EQ", 1, 1);
		}

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_S0639.", 1);

		TreeMap<Integer, HashMap<String, String>> checkersMap = new TreeMap<Integer, HashMap<String, String>>();
		HashMap<String, String> innerMap = new HashMap<String, String>();
		innerMap.put("Address", SuiteUtility.accessSuiteUtility().getSystemIP());
		innerMap.put("Port", "9000");
		checkersMap.put(1, innerMap);
		Checkers.accessCheckers().registerCheckerServers(checkersMap);
	}
}
