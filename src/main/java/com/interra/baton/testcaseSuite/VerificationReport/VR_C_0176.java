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

public class VR_C_0176 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that user can expand / collapse all the pane at Error tab in VR for package format stream.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "VR_C_0176");
		attributeMap.put("SVN_REVISION", "76605");
	}

	public VR_C_0176(Browser browser) {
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
		 this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_C_0176.",1);
		 /**  Schedule file. **/
		 AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
			Vector verifyFileParams1 = new Vector();
			verifyFileParams1.addElement("Global Test Plan");
			verifyFileParams1.addElement("");
			verifyFileParams1.addElement("High");
			verifyFileParams1.addElement(SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + "/Baton Regression/BatonQA/StreamsforPriorityRegression/PackageFormat/MPEGDash"
					+ "/BTN-10395/DASH_HD_SPE_international_the_trailer_US_07_59_49_Incomplete/DASH_vod.mpd");
			/*******************************************************************/
			try {
				AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
			}
		 /**  Wait for Task to schedule. **/
		 MonitorTask.accessMonitorTask().waitForTaskFinished();
		 /**  Open VR. **/
		 Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("DASH_vod.mpd");
		 VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		 /** Goto Error Page. **/
		 VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		 /** Click on Expand  Button. **/
		 for(WebElement wb:ElementParser.accessParser().getListOfElements("span",ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())){
			 if(wb.getAttribute("data-dojo-attach-point")!=null && wb.getAttribute("data-dojo-attach-point").equals("expandAll")&& wb.isDisplayed()){
				 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Expand All button of VR.",1,"EQ",
						 WebUtility.accessWebUtility().clickElement(wb) == 1 ? 1 : 0, 1);
				 break;
				 }
			 }
		 Browser.getBrowserInstance().delay(3);
		 int result = 0;
		 ElementParser elementparser = ElementParser.accessParser().processElementAsForm("VR_ALL_ERROR_PANE");
		 WebElement wb = elementparser.getElementObj();
		 for(WebElement elem : ElementParser.accessParser().getListOfElements("td", wb)){
			 System.out.println(elem.getText());
			 if(elem.getText().trim().equals("The number of audio tracks in the System Stream does not match the specified criteria.")){
				 result = 1;
				 break;
				 }
			 }
		 if(result == 1){
			 TLM.accessTLM().addReport("[ REPORT | Testcase ] : User can expand all the pane at Error tab in VR.", 1,"EQ",1, 1);
				}else{
					TLM.accessTLM().addReport("[ REPORT | Testcase ] : User can expand all the pane at Error tab in VR.", 1,"EQ",0, 1);
					}
		 /********************************************************************************************************************/
		 /** Click on Expand  Button. **/
		 for(WebElement wb1 : ElementParser.accessParser().getListOfElements("span",ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())){
			 if(wb1.getAttribute("data-dojo-attach-point")!=null && wb1.getAttribute("data-dojo-attach-point").equals("collapseAll")&& wb1.isDisplayed()){
				 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the collapse All button of VR.",1,"EQ",
						 WebUtility.accessWebUtility().clickElement(wb1) == 1 ? 1 : 0, 1);
				 break;
				 }
			 }
		 Browser.getBrowserInstance().delay(3);
		 int result1 = 0;
		 ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("VR_ALL_ERROR_PANE");
		 WebElement wb1 = elementparser1.getElementObj();
		 for(WebElement elem : ElementParser.accessParser().getListOfElements("td", wb1)){
			 if(elem.getText().equals("The number of audio tracks in the System Stream does not match the specified criteria.")){
				 result1 = 1;
				 break;
				 }
			 }
		 if(result1 == 1){
			 TLM.accessTLM().addReport("[ REPORT | Testcase ] : User can collapse all the pane at Error tab in VR.", 1,"EQ",0, 1);
				}else{
					TLM.accessTLM().addReport("[ REPORT | Testcase ] : User can collapse all the pane at Error tab in VR.", 1,"EQ",1, 1);
					}
		 /** Close VR. **/
		 VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_C_0176.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
	}
}
