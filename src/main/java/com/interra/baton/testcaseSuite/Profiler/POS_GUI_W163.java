package com.interra.baton.testcaseSuite.Profiler;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_W163 {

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
		attributeMap.put("SCENARIO","<To check that the values displayed in the field Start time "
				+ "code are equivalent for HH:MM:SS:MSEC and HH:MM:SS:frames>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W163");
		attributeMap.put("SVN_REVISION","68324");
	}

	public POS_GUI_W163 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W163.",1);
		/** Profile a task. **/
		Folders.accessFolders().profileTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/Mpeg2TPTStreams/201108144754r.m2t" ,new String []{"ALL"});
		/** Wait for profiling. **/
		Profiler.accessProfiler().waitForTaskFinished();
		Profiler.accessProfiler().gotoProfiler();
		/** Open VR of profile task. **/
		Map<String, ArrayList<String>> windowprofile = VerificationReport.accessVerificationReport().openVRInNewWindow("201108144754r.m2t");
		/** Get info of profile task. **/
		/** Click on info Tab. **/
		Browser.getBrowserInstance().delay(2);
		VerificationReport.accessVerificationReport().clickRightSectionTab("Info");
		Browser.getBrowserInstance().delay(2);
		/** Click on expend all button. **/
		for(WebElement wb1 : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())){
			if(wb1.getAttribute("data-dojo-attach-point")!=null && wb1.getAttribute("data-dojo-attach-point").equals("expandAll")){
				TLM.accessTLM().addReport(	" [ REPORT | Testcase ] : Clicking done on the Expand All button of VR",1,"EQ",
						WebUtility.accessWebUtility().clickElement(wb1) == 1 ? 1 : 0, 1);
				break;
				}
			}
		/** Get PCR Duration Value. **/
		int ProfileResult = 0;
		ElementParser profileelementparser = ElementParser.accessParser().processElementAsForm("VRINFOCONTAINER");
		WebElement profilewb = profileelementparser.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("ALL",profilewb )){
			System.out.println("elem : " + elem.getText());
			if(elem.getText().trim().contains("00:00:46:194") && elem.getText().trim().contains("PCR Duration")){
				ProfileResult = 1;
				break;
				}
			}
		/** Validate the data. **/
		TLM.accessTLM().addReport("[REPORT | Testcase] : Value present in Profile VR.",1,"EQ",ProfileResult, 1);
		/** Close VR of profile task.**/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowprofile);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W163.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		}

}
