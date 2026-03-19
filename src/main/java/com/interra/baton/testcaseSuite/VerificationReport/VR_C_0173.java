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

public class VR_C_0173 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that Chroma Dropout/Line noise Error Region should be marked correctly in UI.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_C_0173");
		attributeMap.put("SVN_REVISION", "76605");
	}

	public VR_C_0173(Browser browser) {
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
		 this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_C_0173.",1);
		 AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		 Object object = null ;
			Vector para = new Vector();
			para.addElement("Global Test Plan");
			para.addElement("Copy of Global Test Plan");
			try{
				object = AdminBaton.execute("Planner.TestPlans.copyTestPlan", para);
				System.out.println(object.toString());
				if(object.toString().equals("true")){
					this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 1, 1);
				}else{ 
					this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 0, 1);
					}
				}catch(Exception e){
					e.printStackTrace();
					}
			/** Open TestPlan */
			Testplan.accessTestplan().openTestplan("Copy of Global Test Plan");
			/** Select Section */
			Testplan.accessTestplan().selectTestplanSection("Video Quality");
			/************************** Change Required checks***********************************/
			HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
			ArrayList<String> value = new ArrayList<String>();
			value.add("Check");
			map.put("Dropout", value);
			Testplan.accessTestplan().selectFeturesLogAndCheck(map);
			/** Save Changes */
			ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_BOTTOM_BUTTON");
			WebElement sec = sectionparser.getElementObj();
			List<WebElement> List2 = ElementParser.accessParser().getListOfElements("input", sec);
			for(WebElement elem : List2){
				try{
					if(elem.getAttribute("value").equalsIgnoreCase("Save Changes")){
						elem.click();
						break;
						}
					}catch(Exception e){}
				}
			Browser.getBrowserInstance().delay(5);
		 /** Schedule a file. **/
			Vector verifyFileParams = new Vector();
			verifyFileParams.addElement("Copy of Global Test Plan");
			verifyFileParams.addElement("");
			verifyFileParams.addElement("High");
			verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedBackupCustomerStreamPath()	
					+ "/Baton/Baton Customer/JIRA/ITAccess Japan/BTN-18638/noise_1.mov");	
			/*******************************************************************/
			try {
				AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
				} catch (Exception e2) {
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
					return;
					}
			MonitorTask.accessMonitorTask().waitForTaskFinished();
			
		 /** Open VR. **/
			Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("noise_1.mov");
			VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
			VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		 /** Check Chroma Dropout/Line noise Error. **/
			Browser.getBrowserInstance().delay(3);
			int result = 0;
			ElementParser elementparser = ElementParser.accessParser().processElementAsForm("VR_ALL_ERROR_PANE");
			WebElement wb = elementparser.getElementObj();
			for(WebElement elem : ElementParser.accessParser().getListOfElements("td", wb)){
				if(elem.getText().equals("Video Sequence with Video Dropout errors detected.")){
					result = 1;
					break;
				}
			}
			if(result == 1){
				TLM.accessTLM().addReport("[ REPORT | Testcase ] : Verify that Chroma Dropout/Line noise Error Region "
						+ "should be marked correctly in UI", 1,"EQ",1, 1);
				}else{
					TLM.accessTLM().addReport("[ REPORT | Testcase ] : Verify that Chroma Dropout/Line noise Error Region "
							+ "should be marked correctly in UI", 1,"EQ",0, 1);
					}
		 /** Close VR. **/
			VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_C_0173.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		/** Remove TestPlan. */
		Object TaskReport2 = null ;
		Vector export2 = new Vector();
		export2.addElement("Copy of Global Test Plan");
		try{
			TaskReport2 = AdminBaton.execute("Planner.TestPlans.remove", export2);
			System.out.println(TaskReport2.toString());
			}catch(Exception e){
				e.printStackTrace();
				}
	}
}
