package com.interra.baton.testcaseSuite.SCHEDULER;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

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

public class POS_GUI_I170 {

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
		attributeMap.put("JIRA_ID", "BTN-35177");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I170");
		attributeMap.put("SVN_REVISION","71047");
	}

	public POS_GUI_I170 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I170.",1);
		
		String Path = SuiteUtility.accessSuiteUtility().get88Location();
		/** Schedule the file. **/
		Folders.accessFolders().scheduleTask(Path + "/BatonQA/BatonTestingSetup"
				+ "/BatonQA/JIRA_Issues/BTN-13122/Duizend ogen_00000.dpx","Global Test Plan With all check enable", "Normal");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		/** Open VR. **/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Duizend ogen_00000.dpx");
		Browser.getBrowserInstance().delay(3);
		/**  Validate or tab. **/
//		/ TODO : Schedule file and get all nodes name.
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		int flag = 0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("para",
				ElementParser.accessParser().processElementAsForm("VRREPORTERROR").getElementObj())){
		
			System.out.println("The value of the text is "+elem.getText());
			if(elem.getText().equals("Elementary Audio Video Related files") 
					|| elem.getText().equals("DPX Video Duizend ogen_00000.dpx") 
					||	elem.getText().equals("LPCM Audio All_audioQualityCheck1.wav") 
					|| elem.getText().equals("LPCM Audio average_level_check.wav") )
					{
				flag += 1 ;
				
			}

		}
		System.out.println("The value of the flag is   "+flag);
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Correct tab are present.." + flag ,1,"EQ",flag, 4);
		/** Close VR of profile task. **/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	
		}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_I170.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}

}

