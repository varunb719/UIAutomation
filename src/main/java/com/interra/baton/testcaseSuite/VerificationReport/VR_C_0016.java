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
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_C_0016 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that listing of errors is working fine for Audio Node....>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_C_0016");
		attributeMap.put("SVN_REVISION","71774");	
	}
	public VR_C_0016(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan With all check enable");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/AAC/GeneratedStreams/AACLC48K/horse.aac");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		}
		/**3.After stream is scheduled successfully,open its Verification Report.*/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Map<String, ArrayList<String>> windowdata = 
				VerificationReport.accessVerificationReport().openVRInNewWindow("horse.aac");
		try{
			if(windowdata != null){
				this.objBrowser.objTLM.addReport("STEP :Verification report is opened successfully.",0,"EQ",1,1);
			}else{
				this.objBrowser.objTLM.addReport("STEP : Verification report is opened successfully.",0,"EQ",0,1);
			}
		}catch(Exception e){}
		int flag=0;	     
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		Browser.getBrowserInstance().delay(1);
		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		/** Open Errors tab for video node of report and view the details displayed .*/
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		//A Triangle link for node expansion ( should have tool tip "Collapse All" when expended and "Expand All" when collapsed)
		for(WebElement wb:ElementParser.accessParser().getListOfElements("span",ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())){
			if(wb.getAttribute("data-dojo-attach-point")!=null && wb.getAttribute("data-dojo-attach-point").equals("expandAll")){	        		
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Expand All button of VR of filename  football_3000 .. ",1,"EQ",WebUtility.accessWebUtility().clickElement(wb) == 1 ? 1 : 0, 1);
				break;
			}	   
			//"Configure Report Display" utility at upper part.

			ElementParser elementparser = ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB");
			WebElement wb1 = elementparser.getElementObj();
			for (WebElement elem : ElementParser.accessParser().getListOfElements("div",wb1)){
				try{
					if(elem.getAttribute("title").equals(SuiteUtility.accessSuiteUtility().getValue("Configure Report Display")) && flag==0){
						flag+=1;
						break;
					}
				}catch(Exception e){}
			}

		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Configure Report Display utility at upper part. ",1,"EQ",flag==1?1:0, 1);

		HashMap<String,HashMap<String,HashMap<String,String>>> data2 = 
				VerificationReport.accessVerificationReport().getSpecificNodeErrors("AAC Audio");
		System.out.println(data2.get("AAC Audio").keySet());
		int result = 0;
		for(int i=1 ; i<data2.get("AAC Audio").keySet().size(); i++){
			try{
				if(data2.get("AAC Audio").get(i+"").get("synopsis").equals(SuiteUtility.accessSuiteUtility().getValue("\"The frame size of the audio does not match the specified criteria.\"").replace("\"", ""))){
					System.out.println("check");
					if(data2.get("AAC Audio").get(i+"").keySet().contains("severity") && data2.get("AAC Audio").get(i+"").keySet().contains("duration") 
							&& data2.get("AAC Audio").get(i+"").keySet().contains("errorType") && data2.get("AAC Audio").get(i+"").keySet().contains("selectedEndTimeCode") 
							&& data2.get("AAC Audio").get(i+"").keySet().contains("description")  && data2.get("AAC Audio").get(i+"").keySet().contains("synopsis")){
						result = 1 ; break;
					}
				}
			}catch(Exception e){}
			
		}
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Error listing of Video should expand and shown with columns :Error,Synopsis,Timecode,Type,Severity.",1,"EQ",result, 1);
		//  collapsing
		for(WebElement wb:ElementParser.accessParser().getListOfElements("span",ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())){
			if(wb.getAttribute("data-dojo-attach-point")!=null && wb.getAttribute("data-dojo-attach-point").equals("collapseAll")){
				flag+=1;
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the collapseAll  button of VR of filename  horse.aac .. ",1,"EQ",WebUtility.accessWebUtility().clickElement(wb) == 1 ? 1 : 0, 1);
				break;
			}}
		int collapse=0;
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("VRREPORTERROR");
		WebElement wb1 = elementparser1.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",wb1)){
			if(elem.getAttribute("class").equals("dijitTitlePaneContentOuter")){
				if(elem.getAttribute("data-dojo-attach-point").equals("hideNode")){
					collapse+=1;
					break;
				}
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Error listing showing all errors of video should collapse .",1,"EQ",collapse, 1); 
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_C_0016 ..... ",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
     }
}

