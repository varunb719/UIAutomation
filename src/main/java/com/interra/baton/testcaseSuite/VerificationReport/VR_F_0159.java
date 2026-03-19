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

public class VR_F_0159 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that user is able to ignore errors after start review."
				+ "Verify that user is able to restore errors after start review.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_F_0159, VR_F_0160, VR_A_0050");
		attributeMap.put("SVN_REVISION","73780");	
	}
	public VR_F_0159 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0159, POS_GUI_R1044",	1);
		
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
		
		/**  Schedule file. **/
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ "/MXFStreams/10 minutes.mxf";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path);	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 
		
		/**  Wait for Task to schedule. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();

		/**  Open VR. **/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		
		/**  Start Review. **/
		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		
		HashMap<String ,String> data = new HashMap<String ,String>();
		data.put("nodename", "BWF Audio (ID=3,Parent=2)");
		data.put("synopsis", "The number of audio channels does not match the specified criteria.");
		VerificationReport.accessVerificationReport().actionOnSynopsisLevelForReview(data, "Ignore this error", null);

		/**  Finish Review. **/
		VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
    	WebUtility.accessWebUtility().refreshBrowser();
    	
    	VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
    	WebElement wb1 = ElementParser.accessParser().processElementAsForm("VRREPORTERROR").getElementObj();
		int error_strike = 0;
		for (WebElement elem1 : ElementParser.accessParser().getListOfElements("table",wb1)){
			if(elem1.getAttribute("class").equals("dgrid-row-table dgrid-row-ignored"))
			{
				error_strike=1;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | VR ] : Errors has been ignored successfully ....... ",1,"EQ", error_strike, 1);
		
		/** Validate through audit trail. **/
		HashMap<String , HashMap<String , String >> validate1 = 
				VerificationReport.accessVerificationReport().getAuditTrial("Any", "All");
		System.out.println(validate1);
		SuiteUtility.accessSuiteUtility().dyn_values.put("%(errors)s", "1");
		SuiteUtility.accessSuiteUtility().dyn_values.put("%(user)s", "Administrator");
		System.out.println(SuiteUtility.accessSuiteUtility().getValue("\"%(errors)s error(s) ignored by %(user)s\""));
		if(SuiteUtility.accessSuiteUtility().batonEdition().equals("Standard Edition")){
			SuiteUtility.accessSuiteUtility().dyn_values.put("%(user)s", "Anonymous");
			if(validate1.get("1").get("Comment").equals(SuiteUtility.accessSuiteUtility().getValue("\"%(errors)s error(s) ignored by %(user)s\""))){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ignore error manage comments options are "
						+ "available in error description tab in Audit Trials.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ignore error manage comments options are "
						+ "available in error description tab in Audit Trials.",1,"EQ",0, 1);
			}
		}else{
			if(validate1.get("1").get("Comment").equals(SuiteUtility.accessSuiteUtility().getValue("\"%(errors)s error(s) ignored by %(user)s\""))){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ignore error manage comments options are "
						+ "available in error description tab in Audit Trials.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ignore error manage comments options are "
						+ "available in error description tab in Audit Trials.",1,"EQ",0, 1);
			}
		}
		
		/**  POS_GUI_R1044. **/
		/**  Start Review. **/
		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		
		data.clear();
		data.put("nodename", "BWF Audio (ID=3,Parent=2)");
		data.put("synopsis", "The number of audio channels does not match the specified criteria.");
		VerificationReport.accessVerificationReport().actionOnSynopsisLevelForReview(data, "Restore this error", null);

		/**  Finish Review. **/
		VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
    	WebUtility.accessWebUtility().refreshBrowser();
    	
    	VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
    	wb1 = ElementParser.accessParser().processElementAsForm("VRREPORTERROR").getElementObj();
		error_strike = 0;
		for (WebElement elem1 : ElementParser.accessParser().getListOfElements("table",wb1)){
			if(elem1.getAttribute("class").equals("dgrid-row-table dgrid-row-ignored") && 
					elem1.getCssValue("text-decoration").equals("line-through"))
			{
				error_strike=1;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | VR ] : Errors has been Restored successfully ....... ",1,"EQ", error_strike, 0);
		
		/** Validate through audit trail. **/
		validate1.clear();
		validate1 = VerificationReport.accessVerificationReport().getAuditTrial("Any", "Restored Errors");
		System.out.println(validate1);
		SuiteUtility.accessSuiteUtility().dyn_values.put("%(errors)s", "1");
		SuiteUtility.accessSuiteUtility().dyn_values.put("%(user)s", "Administrator");
		if(SuiteUtility.accessSuiteUtility().batonEdition().equals("Standard Edition")){
			SuiteUtility.accessSuiteUtility().dyn_values.put("%(user)s", "Anonymous");
			if(validate1.get("1").get("Comment").equals(SuiteUtility.accessSuiteUtility().getValue("\"%(errors)s error(s) restored by %(user)s\""))){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Restore error manage comments options are "
						+ "available in error description tab in Audit Trials.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Restore error manage comments options are "
						+ "available in error description tab in Audit Trials.",1,"EQ",0, 1);
			}
		}else{
			if(validate1.get("1").get("Comment").equals(SuiteUtility.accessSuiteUtility().getValue("\"%(errors)s error(s) restored by %(user)s\""))){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Restore error manage comments options are "
						+ "available in error description tab in Audit Trials.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Restore error manage comments options are "
						+ "available in error description tab in Audit Trials.",1,"EQ",0, 1);
			}
		}
		/**  Close VR. **/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0159, POS_GUI_R1044",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}

     }
	  
	 
}

