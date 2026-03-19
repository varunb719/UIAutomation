package com.interra.baton.testcaseSuite.SCHEDULER;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_I173 {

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
		attributeMap.put("SCENARIO","<Check that test plan created from profile of "
				+ "dpx files and wav files have proper checks enabled>");
		attributeMap.put("JIRA_ID", "BTN-37389");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I173, POS_GUI_I172");
		attributeMap.put("SVN_REVISION","71047");
	}

	public POS_GUI_I173 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I173.",1);
		/** Profile a task. **/
		String Path = SuiteUtility.accessSuiteUtility().get88Location();
		Folders.accessFolders().profileTask(Path + "/BatonQA/BatonTestingSetup"
				+ "/BatonQA/JIRA_Issues/BTN-13122/Duizend ogen_00000.dpx",new String []{"ALL"});
		Profiler.accessProfiler().waitForTaskFinished();
		Profiler.accessProfiler().gotoProfiler();
		/** Open Verification Report. **/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Duizend ogen_00000.dpx");
		Browser.getBrowserInstance().delay(3);
		/**  Validate or tab. **/
		int flag = 0;
		/** Click on info Tab. **/
		VerificationReport.accessVerificationReport().clickRightSectionTab("Info");
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("VRINFOCONTAINER").getElementObj())){
			if(elem.getText().equals("Elementary Audio Video Related files") 
					|| elem.getText().equals("DPX Video Duizend ogen_00000.dpx") 
					|| elem.getText().equals("LPCM Audio All_audioQualityCheck1.wav") 
					|| elem.getText().equals("LPCM Audio average_level_check.wav") ){
				flag += 1 ;
				
			}

		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Correct tab are present.." + flag ,1,"EQ",flag, 4);
		Profiler.accessProfiler().generateTestPlanInVR("Testplan173");
		/************* Close VR of file. *******************/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		/************* Open TestPlan. *******************/
		Testplan.accessTestplan().openTestplan("Testplan173");
		Testplan.accessTestplan().selectTestplanSection("Video Description");
		ArrayList<String> FeatureList = new ArrayList<String>(); 
		FeatureList.add("Frame Rate");
		FeatureList.add("Color Information");
		HashMap<String, HashMap<String , String>> data = Testplan.accessTestplan().getFeturesLogAndCheck(FeatureList);
		System.out.println(data);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Data : . " + data,	1);
		/********** Validate The log and checks. *************/
		if(data.get("Color Information").get("Check").equals("ON") && data.get("Color Information").get("Log").equals("ON") 
				&& data.get("Frame Rate").get("Check").equals("ON") && data.get("Frame Rate").get("Log").equals("ON")){
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Correct Checks and logs are get.",	1,"EQ",1, 1);
			} else {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Correct Checks and logs are get.",1,"EQ",0, 1);
			}
		}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_I173.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		/** Remove TestPlan. */
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Testplan173");
	}
}

