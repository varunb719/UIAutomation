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

public class POS_GUI_W173 {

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
		attributeMap.put("SCENARIO","<Verify that Values for All Sub Checks is Correctly Reported When "
				+ "Stream is Profiled>");
		attributeMap.put("JIRA_ID", "BTN-35631");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W173");
		attributeMap.put("SVN_REVISION","68324");
	}

	public POS_GUI_W173 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W173.",1);
		/** Profile a task. **/
		Folders.accessFolders().profileTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/MXFStreams/LibraryCongress/jpeg2k.mxf" ,new String []{"ALL"});
		/** Wait for profiling. **/
		Profiler.accessProfiler().waitForTaskFinished();
		/** Open VR of profile task. **/
		Map<String, ArrayList<String>> windowprofile = VerificationReport.accessVerificationReport().openVRInNewWindow("jpeg2k.mxf");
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
			if(elem.getText().trim().contains("Field Dominance") && elem.getText().trim().contains("Field 1 first")
					&& elem.getText().trim().contains("Edit Rate Numerator") && elem.getText().trim().contains("60000")
					&& elem.getText().trim().contains("Edit Rate Denominator") && elem.getText().trim().contains("1001")){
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
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W173.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		}

}
