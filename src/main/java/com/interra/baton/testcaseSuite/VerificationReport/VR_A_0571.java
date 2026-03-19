package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_A_0571 {
	private Browser objBrowser;
	public HashMap<String, String> attributeMap;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that if the check of show complete Media file path is "
				+ "enabled/disabled then after copy also the same check is enabled/disabled");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0571");
		attributeMap.put("SVN_REVISION", "72734");
	}

	public VR_A_0571 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ REPORT | TestCase ] : Execution initiated for VR_A_0571",1);
		ReportTemplates.accessReportTemplates().CopyReportTemplate("Baton Compact Report", "Copy Baton Compact Report571", "okButton");
		ReportTemplates.accessReportTemplates().openReportTemplate("Copy Baton Compact Report571");
		/** Make changes on Report Template. **/
		WebElement wb = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Edit button........", 1, "EQ",
				WebUtility.accessWebUtility().selectFormButton(null, "Edit"), 1);
		/**Navigate to PDF Options.***/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("TABLIST").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("tabLabel") && elem.getText().trim().contains("PDF Options")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on PDF Options. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			} 
		}
		WebElement chkbox = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Show complete Media File path");
		if(!chkbox.isSelected()) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on checkbox to enable.", 1, "EQ", WebUtility.accessWebUtility().clickElement(chkbox), 1);
			Browser.getBrowserInstance().delay(2);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Checkbox is already enabled. ", 1);
		}
		if(!chkbox.isSelected()) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on checkbox to enable ONCE AGAIN.", 1, "EQ", WebUtility.accessWebUtility().clickElement(chkbox), 1);
			Browser.getBrowserInstance().delay(2);
		}
		wb = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Save button........", 1, "EQ",
				WebUtility.accessWebUtility().selectFormButton(null, "Save"), 1);
		/** Schedule File. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath()
				+ File.separator + "MXFStreams" + File.separator + "10 minutes.mxf");	
		  /*******************************************************************/
		 try {
		 	AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		 	} catch (Exception e2) {
		 		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
		 		return;
		 		}
		/** Wait for task finished.**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Map<String, ArrayList<String>> windowdata = 
				VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		/** Change the report template. **/
		VerificationReport.accessVerificationReport().configureReportDisplay("Copy Baton Compact Report571");
		TreeMap<String,String> Summarydetails =  VerificationReport.accessVerificationReport().getVRSumarryData("10 minutes.mxf");
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Summary Data : " + Summarydetails ,1);
		 if(Summarydetails.get("File Path").equals(SuiteUtility.accessSuiteUtility().getSharedStreamPath()
					+ File.separator + "MXFStreams" + File.separator + "10 minutes.mxf")){
			 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Verify that File Format of Stream is Correct",1,"EQ",1, 1);
			 }
		 else{
			 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Verify that File Format of Stream is Correct",1,"EQ",0, 1);
			 }
		
		/** Close Verification Report. **/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for VR_A_0571.",1);
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch (Exception e) {
			e.printStackTrace();
			}
		ArrayList<String> array = new ArrayList<String>();
		array.add("Copy Baton Compact Report571");
		ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
	}
}
