package com.interra.baton.testcaseSuite.Profiler;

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

public class POS_GUI_W061 {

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
		attributeMap.put("SCENARIO","<Verify that Cancel button works properly on the Generate Test Plan dialog.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W061");
		attributeMap.put("SVN_REVISION","67951");
	}

	public POS_GUI_W061 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W061.",1);
		String path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MXFStreams/10 minutes.mxf";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector parameters = new Vector();
		parameters.addElement(path);
			try{
				AdminBaton.execute("Profiles.profileFile", parameters);
				}catch(Exception e){
					e.printStackTrace();
					}
		Profiler.accessProfiler().waitForTaskFinished();
		Profiler.accessProfiler().gotoProfiler();
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser= ElementParser.accessParser().processElementAsForm("SEARCHTABLE");
		WebElement wb= elementparser.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wb, "10 minutes.mxf", "CheckBox", "ON", "Backward");
		//Clicking on Generate Test Plan button
		elementparser= ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		wb= elementparser.getElementObj();
		WebUtility.accessWebUtility().selectPopupFormButton(wb, "generatebtn");
		wb=SuiteUtility.accessSuiteUtility().getBatonPopup();
		WebUtility.accessWebUtility().editFormElementForLabel(wb, "Test Plan Name:", "Edit", "POS_GUI_061", "Forward");
		SuiteUtility.accessSuiteUtility().closeBatonPopup();
		if(Testplan.accessTestplan().isTestplanExists("POS_GUI_061")){
			TLM.accessTLM().addReport("[REPORT | Testcase] : Cancel button works properly on the Generate Test Plan dialog.",1,"EQ",0, 1);
		}else{
			TLM.accessTLM().addReport("[REPORT | Testcase] : Cancel button works properly on the Generate Test Plan dialog.",1,"EQ",1, 1);
		}
	}



	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W061.",1);
		/******************** Delete Profile files.. ***************************/
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
	}
}
