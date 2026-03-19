package com.interra.baton.testcaseSuite.Profiler;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import javax.annotation.MatchesPattern.Checker;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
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

public class POS_GUI_W202 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	private String name = null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that user cannot compareprofiles in progress or profiles in queue.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W202");
		attributeMap.put("SVN_REVISION", "68324");
	}

	public POS_GUI_W202(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W202.", 1);
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		String msgImportTemplate = null;
		/** Profile files. **/
		Folders.accessFolders().profileTask(Path + "/LXFStreams/Bell/TESTPOP1SD-30", new String[] { "ALL" });
		/** Make checker secondary. **/
		Checkers.accessCheckers().makecheckerSecondary(Localchecker + "@" + SuiteUtility.accessSuiteUtility().getCheckerport());
		/** Profile files. **/
		Folders.accessFolders().profileTask(Path + "/MP3/Disa/compl.mp3", new String[] { "ALL" });
		/** Select all file. **/
		Profiler.accessProfiler().gotoProfiler();
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wb, "#", "CheckBox", "ON", "Backward");
		/** Validate the Compare button. **/
		//		ElementParser buttonElementParse =  ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		//		WebElement buttonWB = buttonElementParse.getElementObj();
		//		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",buttonWB)){
		//				if(elem.getText().equals("Compare")){
		//					elem.click();
		//					TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : "
		//							+ "Click on Compare button.",1, "EQ",1, 1);
		//					break;
		//				}
		//		}
//		SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Compare");
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Compare");

		elementparser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		wb = elementparser.getElementObj();
		for (WebElement e : ElementParser.accessParser().getListOfElements("a", wb)) {
			System.out.println(e.getText().trim());
			if (e.getText().trim().equals("Compare Reports")) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking on " + e.getText() + " button for Compare Reports Files", 1,
						"EQ", WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
				break;
			}
		}

		// if(msgImportTemplate.contains("is Ready, Please select Finished Tasks"))
		/** Validate the toaster message. **/
		msgImportTemplate = SuiteUtility.accessSuiteUtility().getToasterMessage();
		TLM.accessTLM().addReport("Toaster msg : " + msgImportTemplate, 1);
		if (msgImportTemplate.contains("is ReadyPlease select Finished Tasks"))
			TLM.accessTLM().addReport("[REPORT | Testcase] : Correct msg is given. (Toaster)", 1, "EQ", 1, 1);
		else
			TLM.accessTLM().addReport("[REPORT | Testcase] : Correct msg is given(Toaster)" + msgImportTemplate, 1,
					"EQ", 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W202.", 1);
		/** Make Checker Primary. **/
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		Checkers.accessCheckers().makecheckerPrimary(Localchecker + "@" + SuiteUtility.accessSuiteUtility().getCheckerport());
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}

}
