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

public class POS_GUI_W205 {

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
		attributeMap.put("SCENARIO","<Verify that proper reason of failed TS verification should be given.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W205");
		attributeMap.put("SVN_REVISION","68324");
	}

	public POS_GUI_W205 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W205.",1);
		// TODO : currently file not exist on 66 location. this issue has been reported already.  
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Copied MPEG-2 Transport Test Plan");
		String Path = SuiteUtility.accessSuiteUtility().getSharedBackupCustomerStreamPath();
		/********** Profile a file. *************/
		Folders.accessFolders().profileTask(Path + "/Baton/Baton Customer/JIRA/Amino Communications/BTN-11716/"
				+ "Snow_White_And_The_Huntsman.TC.IPTV.SD.2.0EN2.0TR.16x9.Subbed.ts",new String []{"ALL"});
		Profiler.accessProfiler().waitForTaskFinished();
		/** Open Profiled task with VR.*/
		VerificationReport.accessVerificationReport().openVRInNewWindow("Snow_White_And_The_Huntsman.TC.IPTV.SD.2.0EN2.0TR.16x9.Subbed.ts");
		VerificationReport.accessVerificationReport().clickRightSectionTab("Info");
		/** get all data.**/
		int result = 1 ;
		WebElement wb = ElementParser.accessParser().processElementAsForm("VR_CENTERCONTENTPANE").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",wb)){
			if(elem.getAttribute("class") != null && elem.getAttribute("class").equals("taskinfotable")){
				for(WebElement el : ElementParser.accessParser().getListOfElements("td",elem)){
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : values : " + el.getText(),1);
					if(!el.getText().trim().contains("Info not found") && !el.getText().trim().contains("Not Present")){
						result = 0 ;
						break;
						}
					}
				}
			}
 		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Proper reason of failed TS verification should be given.",1,"EQ",result, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W205.",1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Copied MPEG-2 Transport Test Plan");
		}

}

