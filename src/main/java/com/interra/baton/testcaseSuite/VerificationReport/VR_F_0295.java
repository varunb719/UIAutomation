package com.interra.baton.testcaseSuite.VerificationReport;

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

public class VR_F_0295 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that if disable Show Review Results and Ignore "
				+ "all errors/warnings then Errors should not be shown in the Timeline of VR.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0295,VR_F_0296,VR_F_0297,VR_F_0298,VR_F_0075,VR_C_0126");
		attributeMap.put("SVN_REVISION","74176");	
	}
	public VR_F_0295 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0295",	1);
		/** Open Detailed Report Report Template. **/
		 ReportTemplates.accessReportTemplates().openReportTemplate("Detailed Report");
		 /** Enable Show Review Results option for Detailed Report Report Template. **/
		 TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		 TreeMap<String, ArrayList<String>> insidemap = new TreeMap<String, ArrayList<String>>();
		 ArrayList<String> List = new ArrayList<String>();
		 List.add("OFF");
		 insidemap.put("Show Review Results",List);
		 map.put("Errors",insidemap);
		 ReportTemplates.accessReportTemplates().EditReportTemplate("Detailed Report", map);
		 Browser.getBrowserInstance().delay(10);
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("General eXchange Format (GXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/GXFStreams/Fox/afd_cc_test_30s.gxf");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		/** Wait for task finished.**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("afd_cc_test_30s.gxf");
		/**********************************************************/
		 VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		 Browser.getBrowserInstance().delay(2);
			
		 TreeMap<String,String> data2 = VerificationReport.accessVerificationReport().getVRSumarryData("afd_cc_test_30s.gxf");
		 
		 SuiteUtility.accessSuiteUtility().dyn_values.put("%(taskType)s", "Task");
		 String result1 = data2.get(SuiteUtility.accessSuiteUtility().getValue("\"%(taskType)s Result\"").replace("\"", "").trim());
		 TLM.accessTLM().addReport("result1 : " +result1, 1);
		 
		
		 SuiteUtility.accessSuiteUtility().dyn_values.put("%(warnings)s", "0");
		 SuiteUtility.accessSuiteUtility().dyn_values.put("%(errors)s", "8");
		 
//		 if(result1.contains("Failure (File has 8 errors, 0 warnings)")){
		 if(result1.contains(SuiteUtility.accessSuiteUtility().getValue("Failure")+" ("+SuiteUtility.accessSuiteUtility().getValue("\"File has %(errors)s errors\"").replace("\"", "")+", "+SuiteUtility.accessSuiteUtility().getValue("\"%(warnings)s warnings\"").replace("\"", "")+")" )){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Verification report contains as many error description as much as the stream has Errors",1,"EQ",1,1);
			}else{
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Verification report contains as many error description as much as the stream has Errors",1,"EQ",0,1);
			}
		 VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		 VerificationReport.accessVerificationReport().ignoreActions("All Errors and Warnings");
		 VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		 
		 /**********************************************************/
			int Result =1;
			WebElement wb = ElementParser.accessParser().processElementAsForm("VR_HIERARCHYTREE").getElementObj();
			for (WebElement elem : ElementParser.accessParser().getListOfElements("span",wb)){
				System.out.println(elem.getText());
				if(elem.getAttribute("class") != null && elem.getAttribute("class").contains("Error")){
					Result = 0;
					break;
				}
			}
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Verify that if disable Show Review Results and "
					+ "Ignore all errors/warnings then Errors should not be shown in the "
					+ "Content Hierarchy of Video/Audio.",1,"EQ",Result,1);
		 /**********************************************************/
		 TreeMap<String,String> data_afterRemovingAllErrors = VerificationReport.accessVerificationReport().getVRSumarryData("10 minutes.mxf");
		 String result_afterRemovingAllErrors = data_afterRemovingAllErrors.get(SuiteUtility.accessSuiteUtility().getValue("\"%(taskType)s Result\"").replace("\"", "").trim());
		 System.out.println("result1 : " +result_afterRemovingAllErrors);
		 if(result_afterRemovingAllErrors.equals(SuiteUtility.accessSuiteUtility().getValue("Success")+" ("+ SuiteUtility.accessSuiteUtility().getValue("\"File has no errors\"").replace("\"", "")+")")){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Result after review has changed to success when all errors have been removed",1,"EQ",1,1);
			}else{
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Result after review has changed to success when all errors have been removed",1,"EQ",0,1);
			}
		 /***************************************************************/
		 VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		 WebElement wb1 = ElementParser.accessParser().processElementAsForm("ERROR_SUB_TAB").getElementObj();
			for (WebElement elem : ElementParser.accessParser().getListOfElements("div",wb1)){
				System.out.println(elem.getText());
				if(elem.getAttribute("class") != null && elem.getAttribute("class").contains("timelineOption")){
					WebUtility.accessWebUtility().clickElement(elem);
					break;
					}
				}
		int result = 0;	
		WebElement wb2 = ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",wb2)){
			System.out.println(elem.getText());
			if(elem.getAttribute("class") != null && elem.getAttribute("class").contains("dgrid-no-data")){
				if(elem.getText().equalsIgnoreCase(SuiteUtility.accessSuiteUtility().getValue("No data available to show on timeline."))){
					result = 1;
					break;
					}
				}
			}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : if disable Show Review Results and Ignore "
				+ "all errors/warnings then Errors should not be shown in the Timeline of VR.",1,"EQ",result,1);
		/*****************************************************/
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("VR_ALL_ERROR_PANE");
		WebElement wb4 = elementparser.getElementObj();
		int final1 = 0 ;
		for(WebElement key : ElementParser.accessParser().getListOfChildElements(wb4)){
			if(null != key.getAttribute("trackname") && key.getAttribute("trackname").equals("GXF")){
				System.out.println(key.getAttribute("trackname"));
				System.out.println(key.getText());
				System.out.println(SuiteUtility.accessSuiteUtility().getValue("\"No errors\"")+", "+SuiteUtility.accessSuiteUtility().getValue("\"no warnings\""));
				if(key.getText().contains(SuiteUtility.accessSuiteUtility().getValue("\"No errors\"")+", "+SuiteUtility.accessSuiteUtility().getValue("\"no warnings\""))){
					final1 = 1;
					break;
					}
				}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Errors should not be shown "
				+ "in headers of Video/Audio..",1,"EQ",final1,1);
		 VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0295.",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		/** Open Detailed Report Report Template. **/
		 ReportTemplates.accessReportTemplates().openReportTemplate("Detailed Report");
		 /** Enable Show Review Results option for Detailed Report Report Template. **/
		 TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		 TreeMap<String, ArrayList<String>> insidemap = new TreeMap<String, ArrayList<String>>();
		 ArrayList<String> List = new ArrayList<String>();
		 List.add("ON");
		 insidemap.put("Show Review Results",List);
		 map.put("Errors",insidemap);
		 ReportTemplates.accessReportTemplates().EditReportTemplate("Detailed Report", map);
		 Browser.getBrowserInstance().delay(10);
     }
}
