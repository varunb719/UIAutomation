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
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_A_0083 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that Export Report icon is  working properly in Verification Report.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0083");
		attributeMap.put("SVN_REVISION","71847");	
	}
	public VR_A_0083(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase() throws XmlRpcException {
		String mediaFilePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP4Streams/Shakira.mp4";
		/**  Schedule file. **/
//		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
//		Vector verifyFileParams = new Vector();
//		verifyFileParams.addElement("MP4 Test Plan");
//		verifyFileParams.addElement("");
//		verifyFileParams.addElement("High");
//		verifyFileParams.addElement(mediaFilePath);	
//		/*******************************************************************/
//		try {
//			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
//		} catch (Exception e2) {
//			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
//			return;
//		} 
//		
//		/**3.After stream is scheduled successfully,open its Verification Report.*/
//		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(mediaFilePath, "XML");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(mediaFilePath, "XLS");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(mediaFilePath, "PDF");
		
		
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Shakira.mp4");
        int result = 0;	     	 
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB");
		WebElement wb1 = elementparser.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL",wb1)){
			if(elem.getAttribute("class") != null && elem.getAttribute("class").equals("exportReporticon")){
				WebUtility.accessWebUtility().clickElement(elem);
				break;
				}
		}
		ElementParser elementparser2 = ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB");
		WebElement wb2 = elementparser2.getElementObj();
		for (WebElement obj : ElementParser.accessParser().getListOfElements("span",wb2)){
			if( obj.getText() != null){
				if(obj.getText().contains("PDF") || obj.getText().contains("EXCEL") || obj.getText().contains("XML") || obj.getText().contains("JSON") ||
						obj.getText().contains("Statistical") || obj.getText().contains("Flashiness")){
					result += 1 ;
					}
				}
			}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Verified  that Reports/Actions tab is  "
				+ "working properly in Verification Report sucessfully .",1,"EQ",result == 6 ? 1 : 0, 1);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);

 }			
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0083 ..... ",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
     }
}

