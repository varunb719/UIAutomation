package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_A_0691 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Check that Warping in frame detected in the given stream if "
				+ "check for Image Tilting enabled at video quality> Common section in the testplan.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_A_0691,VR_A_0693");
		attributeMap.put("SVN_REVISION","74176");	
	}
	public VR_A_0691 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_A_0691",	1);
		Testplan.accessTestplan().importTestplan("Image tilting check.xml");
		/** Schedule a file. **/
		 AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		 Vector verifyFileParams = new Vector();
		 verifyFileParams.addElement("Image tilting check");
		 verifyFileParams.addElement("");
		 verifyFileParams.addElement("High");
		 verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().get88Location()
				 + "\\JiraStreamArchive\\BTN\\Upto_2018\\Altec International Limited\\BTN-26247\\Warp1\\709280.dpx");
		 /*******************************************************************/
		 try {
			 AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			 } catch (Exception e2) {
				 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				 return;
				 }
		 /**  Wait for Task to schedule. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("709280.dpx");
		Browser.getBrowserInstance().delay(2);
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		Browser.getBrowserInstance().delay(2);
		HashMap<String,String> data1 = new HashMap<String,String>();
		data1.put("synopsis", "Video sequence with Image Tilting detected.");
		data1.put("nodename", "DPX Video");
		HashMap<String, HashMap<String, String>> map1 = VerificationReport.accessVerificationReport().getSpecificErrorDetails(data1);
		TLM.accessTLM().addReport("[REPORT | Testcase] : New error windows data : " + map1,1);
		System.out.println(SuiteUtility.accessSuiteUtility().getValue("\"Video sequence with Image Tilting was detected at %(starttimecode)s for a duration of %(duration)s.\"").
				split("null")[0].trim());
		if(map1.get("Details").get("Description").contains(SuiteUtility.accessSuiteUtility().getValue("\"Video sequence with Image Tilting was detected at %(starttimecode)s for a duration of %(duration)s.\"").
				split("null")[0].trim())){
			TLM.accessTLM().addReport("[REPORT | Testcase] : Verify the Structure of the newly Added Error Details Window.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : Verify the Structure of the newly Added Error Details Window.",1,"EQ",0, 1);
				}
		 /****************************************************************************************/
		 VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0691.",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Image tilting check");
     }
}

