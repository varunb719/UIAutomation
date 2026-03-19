package com.interra.baton.testcaseSuite.Profiler;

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

public class POS_GUI_W274 {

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
		attributeMap.put("SCENARIO","<Verify that Correct Values for J2C Per Packet  are reported When Stream is Profiled.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W274");
		attributeMap.put("SVN_REVISION","67951");
	}

	public POS_GUI_W274 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W274.",1);
		String path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+File.separator+"MXFStreams" + File.separator+"LOC" + File.separator+"1189265-1-1.mxf";
		/************* Profile a file. *******************/
		Folders.accessFolders().profileTask(path ,new String []{"ALL"});
		Profiler.accessProfiler().waitForTaskFinished();
		/************* Open VR of file.  *******************/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("1189265-1-1.mxf");
		Browser.getBrowserInstance().delay(3);
		/************* Check The Track Id layout. *******************/
		VerificationReport.accessVerificationReport().clickRightSectionTab("Info");	
		Browser.getBrowserInstance().delay(3);
		int flag = 0;
		for(WebElement wb:ElementParser.accessParser().getListOfElements("span",ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())){
        	if(wb.getAttribute("data-dojo-attach-point")!=null && wb.getAttribute("data-dojo-attach-point").equals("expandAll") && wb.isDisplayed()){
                TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Expand All button of VR of .. ",1,"EQ", WebUtility.accessWebUtility().clickElement(wb) == 1 ? 1 : 0, 1);
                break;
            }
        }
		Browser.getBrowserInstance().delay(3);
		ElementParser Elemantparse = ElementParser.accessParser().processElementAsForm("VRINFOCONTAINER");
    	WebElement wb  = Elemantparse.getElementObj();
    	for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL",wb)){
    		if(elem.getText().contains("J2C per Packet") && elem.getText().contains("1")){
    			flag = 1;
    			break;
    			}
    		}
    	TLM.accessTLM().addReport("[REPORT | Testcase] :  Correct Values for J2C Per Packet  are reported When Stream is Profiled",1,"EQ",flag, 1);
		/************* Close VR of file. *******************/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W274.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
	}
}
