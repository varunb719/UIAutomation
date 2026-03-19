package com.interra.baton.testcaseSuite.SCHEDULER;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_I062 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	private String name=null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<A new setting Assign tasks to checkers in advance has been added in Baton.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I062");
		attributeMap.put("SVN_REVISION","71047");
	}

	public POS_GUI_I062 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I062.",1);
		SuiteUtility.accessSuiteUtility().selectMenuTab("SETUP", 1);
		WebElement list = ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",list)) {
			if (elem.getText().trim().equals("Others")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Other tab",1,"EQ",	
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
				}
			}
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		wb = elementparser.getElementObj();
		int flag = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL",wb)) {
			if(flag == 1){
				if(elem.getAttribute("role") != null && elem.getAttribute("role").equals("checkbox")){
					if(elem.isSelected() && elem.isDisplayed()){
						TLM.accessTLM().addReport("[REPORT | Testcase] :  checkbox of Assign tasks to "
								+ "checker servers in advance is disable.",1,"EQ",0, 1);
						return;
					}else{
						TLM.accessTLM().addReport("[REPORT | Testcase] :  checkbox of Assign tasks to "
								+ "checker servers in advance is disable.",1,"EQ",1, 1);
						return;
						}
					}
				}else{
					if(elem.getText().trim().equals("Assign tasks to checker servers in advance")){
						flag = 1;
						}
					}
			}
		}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_I062.",1);
		}

}
