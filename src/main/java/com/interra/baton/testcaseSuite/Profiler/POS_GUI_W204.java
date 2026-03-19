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

public class POS_GUI_W204 {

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
		attributeMap.put("SCENARIO","<Verifiy that DV Data VCRs Spec Part 2 Video Format works fine while profiling a stream.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W204");
		attributeMap.put("SVN_REVISION","68324");
	}

	public POS_GUI_W204 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W204.",1);
		String Path = SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath();
		/********** Profile a file. *************/
		Folders.accessFolders().profileTask(Path + "/AVI/Memnon/AV-007190_XXXX.avi",new String []{"ALL"});
		Profiler.accessProfiler().waitForTaskFinished();
		/** Open Profiled task with VR.*/
		VerificationReport.accessVerificationReport().openVRInNewWindow("AV-007190_XXXX.avi");
		int result = 0;
		WebElement wb = ElementParser.accessParser().processElementAsForm("VR_HIERARCHYTREE").getElementObj();
 		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",wb)){
 			System.out.println(elem.getText());
 			if(elem.getText().trim().equals("DV data VCRs Spec Part 2")){
 				result = 1;
 				break;
 				}
 			}
 		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : DV Data VCRs Spec Part 2 Video Format "
 				+ "works fine while profiling a stream.",1,"EQ",result, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W204.",1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Copied MPEG-2 Transport Test Plan");
		}

}

