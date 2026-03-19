package com.interra.baton.testcaseSuite.Checker;

import java.io.File;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_E120 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Install fresh latest baton and open Baton / Setup / Others / "
				+ "Baton System Settings and check the Task manager settings Keep inaccessible "
				+ "files in queue default status.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_E120");
		attributeMap.put("SVN_REVISION", "64587");
	}

	public POS_GUI_E120 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_E120.",1);
		Others.accessOthers().gotoOthers();
		Others.accessOthers().selectoptionfromOthersDropDown("Setup/Others/BatonSystemSettings");
		//click on edit button.
		WebElement form = ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", form)) {
			if (elem.getText().contains("Edit")) {
				TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Edit button.",1,"EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break ;
				}
			}
		// Validate : Check Keep inaccessible files in queue presence and its value.	 
		int flag = 0;
		form = ElementParser.accessParser().processElementAsForm("TASKMANAGERSETTINGS").getElementObj();
		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("tr", form)) {
			System.out.println(elem.getText());
			if (elem.getText().contains("Keep inaccessible files in queue")) {
				for (WebElement elm : ElementParser.accessParser().getListOfElements("input", elem)) {
					if (null != elm.getAttribute("value") && elm.getAttribute("value").contains("15")) {
						flag++;
						break outer;
					}
				}
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] :Keep inaccessible files in queue settings "
				+ "value is same after upgrade", 1,"EQ", flag, 1);
		
		}		
		
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_E120.", 1);
	}

}
