package com.interra.baton.testcaseSuite.Profiler;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_W288 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that if we create testplan by the profiled streams then created testplan should be"
				+ " displayed Automatic Start of Media Detection check inside the audio setting in the testplan.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W288");
		attributeMap.put("SVN_REVISION","73314");	
	}
	public POS_GUI_W288 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W288",	1);
		String Path = SuiteUtility.accessSuiteUtility().get88Location() + 
		"/BatonQA/BatonTestingSetup/BatonQA/JIRA_Issues/BTN-12755/Nashville Wives_101_DomesticText-cut.mov";
		/** Schedule a file. **/
		Folders.accessFolders().profileTask(Path , new String []{"ALL"});
		Profiler.accessProfiler().waitForTaskFinished();
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Nashville Wives_101_DomesticText-cut.mov");
		Profiler.accessProfiler().generateTestPlanInVR("POS_GUI_W288");
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		Browser.getBrowserInstance().delay(2);
		Testplan.accessTestplan().testplanSettingsSection("POS_GUI_W288", "Settings", 1);
		Browser.getBrowserInstance().delay(2);
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Audio settings");
		if(!CommonUtility.getElement("AUTOMATIC_START_MEDIA_DETECTION").isSelected()
				&& !CommonUtility.getElement("AUTOMATIC_START_MEDIA_DETECTION").isEnabled()){
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Automatic Start of Media Detection check inside the "
					+ "audio setting in the testplan",1,"EQ",1, 1);
			} else { 
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Automatic Start of Media Detection check inside the "
						+ "audio setting in the testplan",1,"EQ",0,1);
			}
		}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_W288",1); 
		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("POS_GUI_W288");
     }
}

