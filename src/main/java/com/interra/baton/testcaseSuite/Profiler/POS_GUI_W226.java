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

public class POS_GUI_W226 {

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
		attributeMap.put("SCENARIO","<check that the check for moire pattern is present in the test plan created from profile.>");
		attributeMap.put("JIRA_ID", "BTN-34970");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W226");
		attributeMap.put("SVN_REVISION","68324");
	}

	public POS_GUI_W226 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W226.",1);
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		/************* Profile a file. *******************/
		Folders.accessFolders().profileTask(Path + "/MVCBitstreams/MVC_Inside_TPT/Panasonic/00001.MTS",new String []{"ALL"});
		Profiler.accessProfiler().waitForTaskFinished();
		/************* Open Verification Report. *******************/
		Profiler.accessProfiler().gotoProfiler();
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("00001.MTS");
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
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",wb)){
			if(elem.getText().contains("L C R SL SR LFE")){
				flag = 1;
				break;
			}
		}
		/************* Close Verification Report. *******************/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		Browser.getBrowserInstance().delay(3);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Track Id layout is correct. ",1,"EQ",flag, 1);
		Profiler.accessProfiler().gotoProfiler();
		ArrayList<String> list= new ArrayList<String>();
		list.add("00001.MTS");
		Profiler.accessProfiler().generateProfiledTestPlan(list,"Testplan226");
		/************* Open TestPlan. *******************/
		Testplan.accessTestplan().openTestplan("Testplan226");
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W226.",1);

		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Testplan226");
	}
}
