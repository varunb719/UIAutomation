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

public class POS_GUI_W215 {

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
		attributeMap.put("SCENARIO","<Verify that a separate node will be added in the hierarchy as "
				+ "VBI data track, if we profiling the streams.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W215");
		attributeMap.put("SVN_REVISION","68324");
	}

	public POS_GUI_W215 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W215.",1);
		/** Profile a task. **/
		Folders.accessFolders().profileTask(SuiteUtility.accessSuiteUtility().getSharedBackupCustomerStreamPath() 
				+ "/Baton/Baton Customer/JIRA/Unknown Customer/BTN-13161/##_PR_PCE0973#01_01-01.16.mov" ,new String []{"ALL"});
		/** Wait for profiling. **/
		Profiler.accessProfiler().waitForTaskFinished();
		/** Open VR of profile task. **/
		Map<String, ArrayList<String>> windowprofile = VerificationReport.accessVerificationReport().openVRInNewWindow("##_PR_PCE0973#01_01-01.16.mov");
		/** Check Node. **/
		/************* Fine MVC Audio. *******************/
		ElementParser treeparser = ElementParser.accessParser().processElementAsForm("VR_PROFILE_TREE");
		int flag = 0;
		do{
			flag = 0;
			for(WebElement elem : ElementParser.accessParser().getListOfElements("ALL", treeparser.getElementObj())){
				try{
					if(elem.getAttribute("class").contains("dijitInline dijitTreeExpando dijitTreeExpandoClosed")){
						elem.click();
						flag = 1;
					}
				}catch(Exception e){}
			}
		}while(flag == 1);

		int count =0;
		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("VR_PROFILE_TREE");
		WebElement tab = tabparser.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", tab)){
			if(elem.getText().contains("VBI Data Track")){ 
				count++;
			}
		}
		if(count>0){
			TLM.accessTLM().addReport("[REPORT | Testcase] :  Baton is showing "+ count +" VBI Data Track nodes inside the profiled file.",1,"EQ",1, 1);
		}else{
			TLM.accessTLM().addReport("[REPORT | Testcase] :  Baton is showing "+ count +" VBI Data Track nodes inside the profiled file.",1,"EQ",0, 1);
		}

		/** Close VR of profile task.**/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowprofile);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W215.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}
}
