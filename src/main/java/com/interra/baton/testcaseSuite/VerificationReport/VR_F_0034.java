package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.io.FileNotFoundException;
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
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_F_0034 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that same user cannot give two ratings to same report.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "VR_F_0034");
		attributeMap.put("SVN_REVISION","72734");	
	}
	public VR_F_0034 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0034.",	1);
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/TestStreams/MXF/10 minutes.mxf");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		/** Wait for task finished.**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/** Open VR. **/
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		 VerificationReport.accessVerificationReport().addReportComment("my comment" , "4");
		HashMap<String , HashMap<String , String >> validate1 = 
				VerificationReport.accessVerificationReport().getAuditTrial("Any", "All");
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Audit trial data : " + validate1,1);
		if(SuiteUtility.accessSuiteUtility().batonEdition().equals("Standard Edition")){
			if(validate1.get("1").get("Comment").equals("Report rating of 4 is given by Anonymous and added comment as: my comment")){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ignore error manage comments options are "
						+ "available in error description tab.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ignore error manage comments options are "
						+ "available in error description tab.",1,"EQ",0, 1);
			}
		}else{
			if(validate1.get("1").get("Comment").equals("Report rating of 4 is given by Administrator and added comment as: my comment")){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ignore error manage comments options are "
						+ "available in error description tab.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ignore error manage comments options are "
						+ "available in error description tab.",1,"EQ",0, 1);
			}
		}
		/** **/
		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		VerificationReport.accessVerificationReport().clickRightSectionTab("Comments");
		Browser.getBrowserInstance().delay(3);
		/** Click Add Report Comment button.  */
//    	ElementParser Elemantparse = ElementParser.accessParser().processElementAsForm("VR_BUTTON_PANEL");
//    	WebElement wb  = Elemantparse.getElementObj();
//    	for (WebElement elem : ElementParser.accessParser().getListOfElements("span",wb)){
//    		try{
//    			if(elem.getText().equals("Add Report Comment")){
//    				WebUtility.accessWebUtility().clickElement(elem);
//    				break;
//    				}
//    			}catch(Exception e){}
//    		}
		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Add Report Comment");
    	int flag =1;
    	ElementParser PopUpParse = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
    	WebElement popup  = PopUpParse.getElementObj();
    	for (WebElement Elem : ElementParser.accessParser().getListOfElements("label", popup)){
    		try{
    			if(Elem.getAttribute("for") != null){
    				flag = 0 ;
    				break;
    				}
    			}catch(Exception e){}
    		}
    	TLM.accessTLM().addReport(" [ REPORT | Testcase ] : same user cannot give two ratings to same report.",1,"EQ",flag, 1);
		/** Close VR.**/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		
		
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0034.",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
     }
}

