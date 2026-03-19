package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.google.common.collect.Multimap;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_F_0013 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton; 
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that user is able to add long comments at Report level in Verification Report.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "VR_F_0013");
		attributeMap.put("SVN_REVISION","72996");	
	}
	public VR_F_0013(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0013.",	1);
		/**  Schedule a file.  */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Audio Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP3/Err_Omkara.mp3");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Err_Omkara.mp3");
		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		VerificationReport.accessVerificationReport().addReportComment("abcdefghijklmnopqrstwxyz1234567890abcdefghijklmnopjsji!@#@@!#$ismssklskskkskkksskksssskls88829902jjkakmakaik","4");
		VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		//VERIFICATION STEP
		int flag=0;
		Map<String, ArrayList<String>> windowdata1 = VerificationReport.accessVerificationReport().openVRInNewWindow("Err_Omkara.mp3");
		VerificationReport.accessVerificationReport().clickRightSectionTab("Comments");			
		ElementParser Elemantparse = ElementParser.accessParser().processElementAsForm("VR_COMMENTFORM");
    	WebElement wb  = Elemantparse.getElementObj();
    	for (WebElement elem : ElementParser.accessParser().getListOfElements("div",wb)){
    		if((elem.getText().contains("abcdefghijklmnopqrstwxyz1234567890abcdefghijklmnopjsji!@#@@!#$ismssklskskkskkksskksssskls88829902jjkakmakaik"))){
    			flag+=1;
    			break;
    		}
    	}    	
       TLM.accessTLM().addReport(" [ REPORT | VR_F_0013 ] :Verified that user is able to add long comments at Report level in Verification Report",1,"EQ",flag==1?1:0, 1);   
	   VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata1);
	}
	
	
	
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0013 ..... ",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}
     }
}
