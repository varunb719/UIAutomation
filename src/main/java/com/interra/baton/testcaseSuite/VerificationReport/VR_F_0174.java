package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_F_0174 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that Re-execute post QC action is not available for tasks scheduled through API.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "VR_F_0174");
		attributeMap.put("SVN_REVISION", "73563");
	}

	public VR_F_0174(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 * *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		 this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_F_0174.",1);
		 String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath()+"/MP3/Err_Omkara.mp3";
			/** Schedule a file. **/
			AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
			Vector verifyFileParams = new Vector();
			verifyFileParams.addElement("Global Test Plan With all check enable");
			verifyFileParams.addElement("");
			verifyFileParams.addElement("High");
			verifyFileParams.addElement(Path);	
			/*******************************************************************/
			try {
				AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
				} catch (Exception e2) {
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
					return;
					}
			MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Err_Omkara.mp3");
		
		HashMap<String,String> data1 = new HashMap<String,String>(); 
		data1.put("synopsis", "Level Mismatch detected between the Left and Right audio channel.");
		data1.put("nodename", "MPEG Audio");
		data1.put("ignore", "yes");
		VerificationReport.accessVerificationReport().actionOnspecificSynopsis(data1);
		
		Browser.getBrowserInstance().delay(3);
		
		WebElement elem = SuiteUtility.accessSuiteUtility().getBatonPopup("Confirm");
		this.objBrowser.objTLM.addReport(" [REPORT | TESTCASE] : Re-Run Post QC Actions Pop Up not found when file is scheduled manually", 1,"EQ",elem==null?1:0,1);
		int flag = 1;
		ElementParser Elemantparse = ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB");
    	WebElement wb  = Elemantparse.getElementObj();
    	for (WebElement e : ElementParser.accessParser().getListOfElements("div",wb)){
    		try{
    			if(e.getAttribute("title").equals("Re-Run Post QC Actions") && e.isDisplayed()){
    				flag = 0;
    				break;
    			}
    		}catch(Exception mess){}
    	}
    	this.objBrowser.objTLM.addReport(" [REPORT | TESTCASE] : Re-Run Post QC Actions button not found when file is scheduled manually", 1,"EQ",flag,1);
		
    	VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		
	}
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0174 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
	}
}
