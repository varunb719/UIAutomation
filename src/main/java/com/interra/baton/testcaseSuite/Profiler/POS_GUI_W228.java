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
import org.openqa.selenium.interactions.Actions;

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

public class POS_GUI_W228 {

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
		attributeMap.put("SCENARIO","<Check that support of HEVC is add in MP4 format when profile the stream.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W228");
		attributeMap.put("SVN_REVISION","68324");
	}

	public POS_GUI_W228 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W228.",1);
		String Path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
		/************* Profile a file. *******************/
		Folders.accessFolders().profileTask(Path + "/Baton Regression/BatonQA/"
				+ "StreamsforPriorityRegression/v6.0/HEVC_MP4/BTN-11475/Generated_HEVC.mp4",new String []{"ALL"});
		Profiler.accessProfiler().waitForTaskFinished();
		//		/************* Open VR of file.  *******************/  
		Profiler.accessProfiler().gotoProfiler();
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Generated_HEVC.mp4");
		Browser.getBrowserInstance().delay(5);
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
		Browser.getBrowserInstance().delay(5);
		int count =0;
		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("VR_PROFILE_TREE");
		WebElement tab = tabparser.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", tab)){
			if(elem.getText().contains("HEVC Video")){  /////////////////////////////////////////
				count++;
			}
		}
		if(count>0){
			TLM.accessTLM().addReport("[REPORT | Testcase] :  Baton is showing "+ count +" HEVC Audio nodes inside the profiled file.",1,"EQ",1, 1);
		}else{
			TLM.accessTLM().addReport("[REPORT | Testcase] :  Baton is showing "+ count +" HEVC Audio nodes inside the profiled file.",1,"EQ",0, 1);
		}
		Profiler.accessProfiler().generateTestPlanInVR("Testplan228");
		/************* Close VR of file. *******************/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);

		/************* Open TestPlan. *******************/
		Testplan.accessTestplan().openTestplan("Testplan228");

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W228.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Testplan228");
	}
}
