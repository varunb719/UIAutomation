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

public class POS_GUI_W203 {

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
		attributeMap.put("SCENARIO","<Verify that Baton report same PCR duration "
				+ "when the stream is analyzed in full verification and profiler( The stream should be CBR).>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W203,POS_GUI_W164");
		attributeMap.put("SVN_REVISION","68324");
	}

	public POS_GUI_W203 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W203.",1);
		Testplan.accessTestplan().RemoveAndImportTestPlan("MPEG-2 Transport Test Plan");
		Testplan.accessTestplan().copyTestPlanUsingAPI("MPEG-2 Transport Test Plan", "Copied MPEG-2 Transport Test Plan");
		/** Open TestPlan */
		Testplan.accessTestplan().openTestplan("Copied MPEG-2 Transport Test Plan");
		/** Select Section */
		Testplan.accessTestplan().selectTestplanSection("MPEG-2 Transport");
		/** Change Required checks */
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Log");
		map.put("PCR Duration", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		/** Save Changes */
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
//		ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_BOTTOM_BUTTON");
//		WebElement sec = sectionparser.getElementObj();
//		List<WebElement> List2 = ElementParser.accessParser().getListOfElements("input", sec);
//		for(WebElement elem : List2){
//			try{
//				if(elem.getAttribute("value").equalsIgnoreCase("Save Changes")){
//					elem.click();
//					break;
//				}
//			}catch(Exception e){}
//		}
//		/** Schedule given file. **/
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/Mpeg2TPTStreams/201108144754r.m2t","Copied MPEG-2 Transport Test Plan","null");
		/** Wait for task finish. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/** Open VR of above task. **/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("201108144754r.m2t");
		/** Get info of PCR Duration. **/
		System.out.println("Hye");
		/** Click on info Tab. **/
		VerificationReport.accessVerificationReport().clickRightSectionTab("Info");
		/** Click on expend all button. **/
		for(WebElement wb:ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())){
			if(wb.getAttribute("data-dojo-attach-point")!=null && wb.getAttribute("data-dojo-attach-point").equals("expandAll")){
				TLM.accessTLM().addReport(	" [ REPORT | Testcase ] : Clicking done on the Expand All button of VR",1,"EQ",
						WebUtility.accessWebUtility().clickElement(wb) == 1 ? 1 : 0, 1);
				break;
			}
		}
		/** Get PCR Duration Value. **/
		int FileResult = 0;
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("VRINFOCONTAINER");
		WebElement wb = elementparser.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("ALL",wb)){
			System.out.println("elem : " + elem.getText());
			if(elem.getText().trim().contains("00:00:46:194") && elem.getText().trim().contains("PCR Duration")){
				FileResult = 1;
				break;
			}
		}
		/** Close VR of above task. **/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		/** Profile a task. **/
		Folders.accessFolders().profileTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/Mpeg2TPTStreams/201108144754r.m2t" ,new String []{"ALL"});
		/** Wait for profiling. **/
		Profiler.accessProfiler().waitForTaskFinished();
		/** Open VR of profile task. **/
		Map<String, ArrayList<String>> windowprofile = VerificationReport.accessVerificationReport().openVRInNewWindow("201108144754r.m2t");
		/** Get info of profile task. **/
		/** Click on info Tab. **/
		VerificationReport.accessVerificationReport().clickRightSectionTab("Info");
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
		TLM.accessTLM().addReport("[REPORT | Testcase] : Value present in Task VR.",1,"EQ",FileResult, 1);
		TLM.accessTLM().addReport("[REPORT | Testcase] : Value present in Profile VR.",1,"EQ",ProfileResult, 1);
		/** Close VR of profile task.**/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowprofile);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W203.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		/** Remove TestPlan. */
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Copied MPEG-2 Transport Test Plan");
	}
}
