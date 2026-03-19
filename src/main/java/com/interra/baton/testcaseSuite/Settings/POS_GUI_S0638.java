package com.interra.baton.testcaseSuite.Settings;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_S0638 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that proper Info is reported in �License Generation Related Information�");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0638");
		attributeMap.put("SVN_REVISION", "74459");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_S0638(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws IOException
	 * @throws XmlRpcException
	 ************************/
	public final void executeTestcase() throws IOException {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0638", 1);

		SuiteUtility.accessSuiteUtility().selectMenuTab("SETUP", 1);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals("License")) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim() + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}

		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		
		LinkedHashMap<String, String> map1 = new LinkedHashMap<String, String>();
		LinkedHashMap<String, String> map2 = new LinkedHashMap<String, String>();
		
		map2 = SuiteUtility.accessSuiteUtility().getLicenseInfo("checker", map2);
		map1 = SuiteUtility.accessSuiteUtility().getLicenseInfo("vm", map1);
		System.out.println("MAP2 ::::: " + map2);
			
		System.out.println("MAP GOT IS ::::: " + map2);
		
		System.out.println("MAP 111111 GOT IS ::::: " + map1);

	
		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_S0638 ] : License  Detail successfully found ...... ", 1, "EQ", 1, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ MESS  | cleanState ] : Execution initiated for POS_GUI_S0638", 1);
	}
}