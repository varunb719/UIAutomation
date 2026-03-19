package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_G_0034 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that errors that have no timecode associated with it are "
				+ "still displayed when we compare two streams (Comparing two container formats)");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_G_0034");
		attributeMap.put("SVN_REVISION","74176");	
	}
	public VR_G_0034 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_G_0034",	1);
		/**  Schedule file. **/
		String FilePath1 = SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
		+ File.separator + "MOV" + File.separator + "EXP-AP006318.mov";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("MP4 Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(FilePath1);	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 
		verifyFileParams.clear();
		verifyFileParams.addElement("MP4 Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(FilePath1);	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 
		
		/**  Wait for Task to schedule. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();

		TreeMap<String, String> TracksMap = new TreeMap<String, String>();
		TracksMap.put("TrackName", "MPEG2 Video");
		TracksMap.put("Info", "Yes");
		TracksMap.put("Errors", "Yes");
		TracksMap.put("Summary", "Yes");
		TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>> Details = new TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>>();
		Details = VerificationReport.accessVerificationReport().CompareVRofTwoFiles("EXP-AP006318.mov", "EXP-AP006318.mov",TracksMap);
		TLM.accessTLM().addReport("DETAILS : "+Details, 1);
		
		// verify Info, Error, Summary Tab Info
		int flag = 0;
		
		if(Details.get("Errors").get("Common errors").get("1").get("Synopsis").contains("The chroma format of the video does not match the specified criteria.") && 
		   (Details.get("Infotable").get("Info").get("1").get("Field").equals("Chroma Format") && 
				   Details.get("Infotable").get("Info").get("1").get("Left").equals("4:2:2") &&
				   Details.get("Infotable").get("Info").get("1").get("Right").equals("4:2:2")) &&
				   (Details.get("Summarytable").get("Summary").get("5").get("Field").equals("Type") && 
						   Details.get("Summarytable").get("Summary").get("5").get("Left").equals("Video") &&
						   Details.get("Summarytable").get("Summary").get("5").get("Right").equals("Video"))){
			flag = 1;
		   }
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :the functionality of button Compare selected tracks present at bottom of comparison window of VR for Video Nodes is working fine",1,"EQ", flag, 1);
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_G_0034",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}

     }
	  
}

