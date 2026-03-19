package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_C_0259 {


	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Check specified criteria and restriction for a check having complex type restriction:Nielsen, video frame rate.>");
		attributeMap.put("JIRA_ID", "BTN-35512");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_C_0259");
		attributeMap.put("SVN_REVISION","95229");	
	}
	public VR_C_0259 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_C_0259", 1);
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}
		String Path = SuiteUtility.accessSuiteUtility().get88Location() + File.separator + "BatonQA" + File.separator + "BatonTestingSetup" + File.separator + "BatonQA" + File.separator + "Data_fs" + File.separator + "DB_Dependent_Streams" + File.separator + "tears_of_steal.mov";
		/**Import a test plan**/
		Navigator.navigateTo("PLANNER");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		try {
			Testplan.accessTestplan().importTestplan("VR_C_0259.xml");
		}catch (Exception e) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Exception while removing and importing test plan.", 1);
		}
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("VR_C_0259");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(Path);
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		}
		catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0, 1);
			return;
		}
		Browser.getBrowserInstance().delay(4);
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		String parentwindow = Browser.getBrowserInstance().getDriverInstance().getWindowHandle();
		// Access the verification report    
		Map<String, ArrayList<String>> data1 = VerificationReport.accessVerificationReport().openVRInNewWindow("tears_of_steal.mov" );
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		Browser.getBrowserInstance().delay(5);
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		Browser.getBrowserInstance().delay(5);
		/**Click on Show Specified Criteria for Description.**/
		outer : for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if(elem.getText().contains("The frame rate of the video is 24.0 fps")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Description Element Found. ", 1);
				for (WebElement ele : ElementParser.accessParser().getListOfFollowingSiblingElements(elem)) {
					if(ele.getTagName().equals("a") && ele.getText().contains("Show specified criteria")) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on Show Specified Criteria. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(ele), 1);
						Browser.getBrowserInstance().delay(3);
						break outer;
					}
				}
			}
		}
		/***Check for Popup***/
		int flag =0;
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		if(null != popup) {
			if(popup.getText().contains("Report as Serious if Frame Rate is not in")) {
				flag =1;
			}
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup not found. ", 1);
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Resrtiction is displayed on Popup. ", 1, "EQ", flag, 1);
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		VerificationReport.accessVerificationReport().closeVRInNewWindow(data1);
		Browser.getBrowserInstance().delay(3);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for VR_C_0259.",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}
		/**Remove the imported test plan**/
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("VR_C_0259", null);
	}
}