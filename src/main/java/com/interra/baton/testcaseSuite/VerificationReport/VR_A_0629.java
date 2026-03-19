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

public class VR_A_0629 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that the program parts information is correctly displayed in the HTML report.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0629"); 
		attributeMap.put("SVN_REVISION", "76605");
	}

	public VR_A_0629 (Browser browser) {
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
		 this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0629.",1);
		 String Path = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/batonDump/TestPlan/POS_GUI_R1031 TestPlan.xml";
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
		 verifyFileParams.addElement("POS_GUI_R1031 TestPlan");
		 verifyFileParams.addElement("");
		 verifyFileParams.addElement("High");
		 verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() 
					+ "/Baton Regression/BatonQA/StreamsforPriorityRegression/DPP/New DPP Part2/dm_test_file_131.mxf");
		 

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
		 Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("dm_test_file_131.mxf");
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
			
			for(WebElement elem : ElementParser.accessParser().getListOfChildElements(wb)){
				if(elem.getText().contains("AS-11")){
					for(WebElement e : ElementParser.accessParser().getListOfDescendantElements(elem)){
						if(e.getText().contains("Start Timecode")&&
								 e.getText().contains("End TimeCode")&&
								 e.getText().contains("Duration")&&
								 e.getText().contains("10:00:00:00")&&
								 e.getText().contains("10:00:02:00")&&
								 e.getText().contains("00:00:02:00")&&
								 e.getText().contains("10:00:03:00")&&
								 e.getText().contains("10:00:04:00")&&
								 e.getText().contains("00:00:01:00")){
							 
							 result = 1;
							 break;
							 }
					}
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
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0629.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		Vector export2 = new Vector();
		export2.addElement("POS_GUI_R1031 TestPlan");
		try{
			AdminBaton.execute("Planner.TestPlans.remove", export2);
			}catch(Exception e){
				e.printStackTrace();
				}
		if(Testplan.accessTestplan().isTestplanExists("POS_GUI_R1031 TestPlan")){
			TLM.accessTLM().addReport(" [ REPORT | POS_GUI_R1160 ] : POS_GUI_R1160 Testplan Testplan is deleted .. ",1, "EQ",0,1);		
		}
		else{
			TLM.accessTLM().addReport(" [ REPORT | POS_GUI_R1160 ] :  POS_GUI_R1160 Testplan Testplan is deleted ... ",1, "EQ",1,1);	
		}
	}
}
