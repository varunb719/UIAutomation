package com.interra.baton.testcaseSuite.Profiler;

import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_W200 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that user cannot compare more then 2 profiled reports.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W200");
		attributeMap.put("SVN_REVISION","68324");
	}

	public POS_GUI_W200 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W200.",1);
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		/** Profile files. **/
		Folders.accessFolders().profileTask(Path + "/LXFStreams/Bell/TESTPOP1SD-30" ,new String []{"ALL"});
		Browser.getBrowserInstance().delay(5);
		Folders.accessFolders().profileTask(Path + "/H264Bitstreams/BBC/Adaptive_test_interra.264",new String []{"ALL"});
		Browser.getBrowserInstance().delay(5);
		Folders.accessFolders().profileTask(Path + "/MP3/Disa/compl.mp3",new String []{"ALL"});
		/** Wait for finishing the profile. **/
		Profiler.accessProfiler().waitForTaskFinished();
		/** Select all file. **/
		Profiler.accessProfiler().gotoProfiler();
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wb, "#", "CheckBox", "ON","Backward");
		/** Validate the Compare button. **/
		ElementParser buttonElementParse =  ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		WebElement buttonWB = buttonElementParse.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",buttonWB)){
				if(elem.getAttribute("class") != null && elem.getAttribute("class").equals("comboBtnDisabled compactBtn")){
					TLM.accessTLM().addReport(" [ REPORT | enableDisableAlert ] : "
							+ "user cannot compare more then 2 profiled reports",1, "EQ",1, 1);
					return;
				}
		}
		TLM.accessTLM().addReport(" [ REPORT | enableDisableAlert ] : user cannot compare more then 2 profiled reports",1, "EQ",0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W200.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		}

}
