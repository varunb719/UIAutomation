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
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_C_0190 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<check that info for error is reported as given in the expected "
				+ "if the check for mxf compliance for DPP is enabled and check for apply encoded slate is enabled."
				+ "For BWF Audio(ID=2001) when dialnorm loudness mismatch check is enabled");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_C_0190"); 
		attributeMap.put("SVN_REVISION", "76605");
	}

	public VR_C_0190 (Browser browser) {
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
		 this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_C_0190.",1);
		 String Path = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/batonDump/TestPlan/POS_GUI_R1160 Testplan.xml";
			try{
				SuiteUtility.accessSuiteUtility().importSingleTestPlan(Path);
				}catch(Exception e){
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Testplan not get import. Reason : " + e.getMessage(),1,"EQ",0, 1);
					return;
				}
		Browser.getBrowserInstance().delay(10);
		
		 /** Schedule a file. **/
		 AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		 Vector verifyFileParams = new Vector();
		 verifyFileParams.addElement("POS_GUI_R1160 Testplan");
		 verifyFileParams.addElement("");
		 verifyFileParams.addElement("High");
		 verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() 
					+ "/Baton Regression/BatonQA/StreamsforPriorityRegression/DPP/analyser_test_files_part1/Test_A1_01.mxf");
		  /*******************************************************************/
		 try {
		 	AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		 	} catch (Exception e2) {
		 		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
		 		return;
		 		}
		 /** Wait for task finished.**/
		 MonitorTask.accessMonitorTask().waitForTaskFinished();
		 /**  Open VR. **/
		 Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Test_A1_01.mxf");
		 VerificationReport.accessVerificationReport().clickRightSectionTab("Info");
		 /** Click on Expand  Button. **/
		 for(WebElement wb:ElementParser.accessParser().getListOfElements("span",ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())){
			 if(wb.getAttribute("data-dojo-attach-point")!=null && wb.getAttribute("data-dojo-attach-point").equals("expandAll")&& wb.isDisplayed()){
				 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Expand All button of VR.",1,"EQ",
						 WebUtility.accessWebUtility().clickElement(wb) == 1 ? 1 : 0, 1);
				 break;
				 }
			 }
		 Browser.getBrowserInstance().delay(3);
		 /** Get Info. **/
			int result = 0;
			ElementParser elementparser = ElementParser.accessParser().processElementAsForm("VRINFOCONTAINER");
			 WebElement wb = elementparser.getElementObj();
			 for(WebElement elem : ElementParser.accessParser().getListOfElements("table", wb)){
				 System.out.println(elem.getText());
				 if(elem.getText().contains("Program Loudness(CALM Act)")&&
						 elem.getText().contains("EBU Loudness")&&
						 elem.getText().contains("OP59 Loudness")&&
						 /*elem.getText().contains("Average Loudness")&&*/
						 elem.getText().contains("Average Loudness(ARIB)")&&
						 elem.getText().contains("-23.6 LKFS")&&
						 elem.getText().contains("00:00:30:016")&&
						 elem.getText().contains("00:00:35:008")){
					 
					 result = 1;
					 break;
					 }
				 }
			 if(result == 1){
				 TLM.accessTLM().addReport("[ REPORT | Testcase ] : Verify that if a file has multiple "
				 		+ "cadence patterns it is displayed in info section correctly.", 1,"EQ",1, 1);
					}else{
						TLM.accessTLM().addReport("[ REPORT | Testcase ] : Verify that if a file has multiple "
				 		+ "cadence patterns it is displayed in info section correctly.", 1,"EQ",0, 1);
						}
		 VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		 		 
		 
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_C_0190.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		Vector export2 = new Vector();
		export2.addElement("POS_GUI_R1160 Testplan");
		try{
			AdminBaton.execute("Planner.TestPlans.remove", export2);
			}catch(Exception e){
				e.printStackTrace();
				}
		if(Testplan.accessTestplan().isTestplanExists("POS_GUI_R1160 Testplan")){
			TLM.accessTLM().addReport(" [ REPORT | VR_C_0190 ] : VR_C_0190 Testplan Testplan is deleted .. ",1, "EQ",0,1);		
		}
		else{
			TLM.accessTLM().addReport(" [ REPORT | VR_C_0190 ] :  VR_C_0190 Testplan Testplan is deleted ... ",1, "EQ",1,1);	
		}
	}
}
