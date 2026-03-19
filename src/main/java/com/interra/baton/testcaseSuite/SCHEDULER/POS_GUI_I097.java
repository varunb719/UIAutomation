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

public class POS_GUI_I097 {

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
		attributeMap.put("SCENARIO","<Verify that Baton would schedule the files from FTP content location.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I097");
		attributeMap.put("SVN_REVISION","71526");
	}

	public POS_GUI_I097 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I097.",1);
		String Path = SuiteUtility.accessSuiteUtility().getSharedBackupCustomerStreamPath();
		String Path2 = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_1";
		/** Copy file. **/
		SuiteUtility.accessSuiteUtility().filecopy(Path + "/Baton/Baton Customer/JIRA/Eval-Customer/BTN-10997/DV_SD_TTV_218205_AGENT_ODC_1.avi", Path2);  
		/** Schedule the file. **/
		Folders.accessFolders().scheduleTask(Path2 + "/DV_SD_TTV_218205_AGENT_ODC_1.avi","Global Test Plan", "Normal");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		/** Open VR. **/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("DV_SD_TTV_218205_AGENT_ODC_1.avi");
		Browser.getBrowserInstance().delay(3);
		/**  Validate or tab. **/
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		int flag = 0;
		SuiteUtility.accessSuiteUtility().dyn_values.put("%(ChromaFormat)s", "4:2:2");
		SuiteUtility.accessSuiteUtility().dyn_values.put("%(severity)s", "Serious");
		SuiteUtility.accessSuiteUtility().dyn_values.put("%(restriction)s", " 'Chroma Format' ");
		for(WebElement elem : ElementParser.accessParser().getListOfElements("ALL",
				ElementParser.accessParser().processElementAsForm("VRREPORTERROR").getElementObj())){
			// The chroma format of the video is 4:2:2. Specified criteria: Report as Serious if  'Chroma Format'  is not 4:2:0.
			System.out.println(elem.getText()); // The chroma format of the video is 4:2:2. Specified criteria: Report as Serious if  'Chroma Format' is not 4:2:0.
			System.out.println(SuiteUtility.accessSuiteUtility().getValue("\"The chroma format of the video is %(ChromaFormat)s.\"")+
					" "+SuiteUtility.accessSuiteUtility().getValue("\"Specified criteria: Report as %(severity)s if %(restriction)s\"")+
					SuiteUtility.accessSuiteUtility().getValue("\"is not\"")+" 4:2:0.");
			if(elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("\"The chroma format of the video is %(ChromaFormat)s.\"")+
					" "+SuiteUtility.accessSuiteUtility().getValue("\"Specified criteria: Report as %(severity)s if %(restriction)s\"")+
					SuiteUtility.accessSuiteUtility().getValue("\"is not\"")+" 4:2:0.") ){ 
				flag = 1 ;           
				break;  
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Baton would schedule the files from FTP content location." ,1,"EQ",flag, 1);
		/************* Close VR of file. *******************/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_I097.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getSharedLocationPath() 
				+ "/BatonDump/WatchDump/watch_1");

	}

}

