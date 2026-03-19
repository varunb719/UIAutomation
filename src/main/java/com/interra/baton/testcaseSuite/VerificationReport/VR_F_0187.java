package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_F_0187 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user with viewer rights can not review the report.");
		attributeMap.put("JIRA_ID", "BTN-28449");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0187");
		attributeMap.put("SVN_REVISION", "63609");
		attributeMap.put("Edition", "NotStandard");
	}

	public VR_F_0187 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0187.", 1);
	
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin", 1);

		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Audio Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath()	+ "/MP3/Err_Omkara.mp3");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		/** To logout and login with viewer */
		Home.accessHome().batonLogout(1);

		Home.accessHome().batonLogin("viewer","viewer", 1);

		/** Ignore All Error. */
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Err_Omkara.mp3");
		
		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		ElementParser Elemantparse = ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB");
    	WebElement wb  = Elemantparse.getElementObj();
    	int flag = 0;
    	for (WebElement elem : ElementParser.accessParser().getListOfElements("div",wb)){
    		try{
    			if(elem.getAttribute("title").equals("Ignore Errors") && elem.isDisplayed()){
    				flag = 1;
    				break;
    				}
    			}catch(Exception e){}
    		}
		System.out.println("FLAG GOT IS ::::::: " + flag);
		TLM.accessTLM().addReport("[ REPORT | Testcase ] : Start Review successfully not found  for viewer login..... ", 1,
				"EQ", flag, 0);
		VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for VR_F_0187.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/** To logout and login with admin. **/
    	Home.accessHome().batonLogout(1);
        Home.accessHome().batonLogin("admin","admin", 1);
	}
}
