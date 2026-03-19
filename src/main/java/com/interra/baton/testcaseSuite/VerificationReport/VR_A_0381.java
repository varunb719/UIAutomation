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

public class VR_A_0381 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Check that newly created report template are also displayed in the "
				+ "dropdown for configure report display and VR is changed according to the settings done.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_A_0380, VR_A_0381, VR_A_0382 , VR_A_0576");
		attributeMap.put("SVN_REVISION","72848");	
	}
	public VR_A_0381 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_A_0381.",1);
		/** Copy report Template. **/
		ReportTemplates.accessReportTemplates().CopyReportTemplate("Audio Errors Report", "New Audio Template", "okButton");
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/Mpeg2TPTStreams/NTV 722000 03-28 22-06-42.ts");	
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
		Map<String, ArrayList<String>> windowdata2 = VerificationReport.accessVerificationReport().openVRInNewWindow("NTV 722000 03-28 22-06-42.ts");
		Browser.getBrowserInstance().delay(3);
		VerificationReport.accessVerificationReport().configureReportDisplay("Baton Default Report");
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata2);
		Browser.getBrowserInstance().delay(3);
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("NTV 722000 03-28 22-06-42.ts");
		/** Validate 576. **/
		Browser.getBrowserInstance().delay(3);
		WebElement form = ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", form)) {
			try {
				if (elem.getAttribute("title").equals(SuiteUtility.accessSuiteUtility().getValue("Configure Report Display"))) {
					elem.click();
					break;
				}
			} catch (Exception e) {
			}
		}
		Browser.getBrowserInstance().delay(3);
		WebElement webpopup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		String text = null;
		for(WebElement elm : ElementParser.accessParser().getListOfElements("option", webpopup)){
			if(null != elm.getAttribute("selected") && elm.getAttribute("selected").contains("true") 
					&& elm.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Baton Default Report")) ){
				text = elm.getText();
			}
		}
		TLM.accessTLM().addReport(" [ Report | TestCase ] : Upon renaming the the report template, "
				+ "correct option found in VR", 1, "EQ", text.contains(SuiteUtility.accessSuiteUtility().getValue("Baton Default Report")) ? 1 : 0, 1);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input",webpopup)){
			if(elem.getAttribute("value")!=null &&elem.getAttribute("value").equals(SuiteUtility.accessSuiteUtility().getValue("Save"))){
				elem.click();
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		try {
			WebElement secondpopup = SuiteUtility.accessSuiteUtility().getBatonPopup();
			if(secondpopup != null ) {
				for (WebElement elem : ElementParser.accessParser().getListOfElements("input",secondpopup)){
					if(elem.getAttribute("value")!=null &&elem.getAttribute("value").equals(SuiteUtility.accessSuiteUtility().getValue("Save"))){
						elem.click();
						break;
					}
				}
			}
		}catch(Exception e) {
			
		}
		/** **/
		VerificationReport.accessVerificationReport().configureReportDisplay("New Audio Template");
		/** Validate the data. **/
		HashMap<String,HashMap<String,HashMap<String,String>>> data = VerificationReport.accessVerificationReport().getAllErrors();
		System.out.println(data);
		if(data.keySet().contains("MPEG4 Audio (AAC) (ID=640)")  && data.keySet().size()==1){
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  newly created report template are also displayed in the "
				+ "dropdown for configure report display and VR is changed according to the settings done.",1,"EQ",1, 1);
		}else{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  newly created report template are also displayed in the "
				+ "dropdown for configure report display and VR is changed according to the settings done.",1,"EQ",0, 1);
		}
		/** Validate the data. **/
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		HashMap<String,HashMap<String,HashMap<String,String>>> data2 = VerificationReport.accessVerificationReport().getAllErrors();
		System.out.println(data2);
		if(data2.keySet().contains("MPEG2 Transport")  && data2.keySet().contains("MPEG4 Audio (AAC) (ID=640)")  &&
				data2.keySet().contains("H264 Video (ID=512)")  && data2.keySet().size()==3){
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Check that the layout of the VR "
					+ "changes when report template is changed.",1,"EQ",1, 1);
		}else{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Check that the layout of the VR "
					+ "changes when report template is changed.",1,"EQ",0, 1);
		}
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0381.",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		ArrayList<String> array = new ArrayList<String>();
		 array.add("New Audio Template");
    	 ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
     }
}

