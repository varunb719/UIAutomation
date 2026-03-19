package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.google.common.collect.Multimap;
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

public class VR_C_0230 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that if a file has multiple cadence patterns it is "
				+ "displayed in info section correctly.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_C_0230,VR_C_0228");
		attributeMap.put("SVN_REVISION","74176");	
	}
	public VR_C_0230 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_C_0230",	1);
		/** Import Testplan. **/
		String Path = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/batonDump/TestPlan/Cadence Pattern.xml";
		try{
			SuiteUtility.accessSuiteUtility().importSingleTestPlan(Path);
			}catch(Exception e){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Testplan not get import. Reason : " + e.getMessage(),1,"EQ",0, 1);
				return;
			}
		Browser.getBrowserInstance().delay(30);
		/** Schedule a file. **/
		String FilePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/StreamsForQualityChecks/External/VideoQualityChecks/Digibase/008_interlaced_lines_and_Pulse.m2ps";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Cadence Pattern");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(FilePath);	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		/** Wait for file to complete.  **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/** Open Verification Report. **/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("008_interlaced_lines_and_Pulse.m2ps");
		/** Get data of Specific Error. **/
		Browser.getBrowserInstance().delay(3);
		HashMap<String ,String> data = new HashMap<String ,String>();
		data.put("nodename", "MPEG2 Video (ID=224)");
		data.put("synopsis", "The Cadence for the video stream does not match the specified criteria.");
		HashMap<String, HashMap<String, String>> map1 = VerificationReport.accessVerificationReport().getSpecificErrorDetails(data);
		/** Validate the data. **/
		System.out.println(map1);
		/** Modified the condition as earlier error is not reporting now. **/
		TLM.accessTLM().addReport("[REPORT | Testcase] : New error windows data : " + map1,1);
		if(map1.containsKey("OtherDetails") && map1.containsKey("Details") && map1.containsKey(SuiteUtility.accessSuiteUtility().getValue("SMPTE Timecode"))
				&& map1.containsKey(SuiteUtility.accessSuiteUtility().getValue("Frame Index")) && map1.containsKey("hh:mm:ss:msec")){
			TLM.accessTLM().addReport("[REPORT | Testcase] : Verify the Structure of the newly Added Error Details Window.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : Verify the Structure of the newly Added Error Details Window.",1,"EQ",0, 1);
				}
		if(map1.get(SuiteUtility.accessSuiteUtility().getValue("SMPTE Timecode")).get("Start").equals("--")){
			TLM.accessTLM().addReport("[REPORT | Testcase] : The description is The Codec Type is Canopus HQ "
				+ "displayed proper in the verification report page.",1,"EQ",1, 1);
		}else{
			TLM.accessTLM().addReport("[REPORT | Testcase] : The description is The Codec Type is Canopus HQ "
				+ "displayed proper in the verification report page.",1,"EQ",0, 1);
		}
		/** Goto info Page. **/
		VerificationReport.accessVerificationReport().clickRightSectionTab("Info");
		/** Get Info. **/
		int result = 0;
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("VRINFOCONTAINER");
		 WebElement wb = elementparser.getElementObj();
		 for(WebElement elem : ElementParser.accessParser().getListOfElements("table", wb)){
			 System.out.println(elem.getText());
			 if(elem.getText().contains("Cadence Pattern (Encoded)")&&
					 elem.getText().contains("2-2")&&
					 elem.getText().contains("Cadence Pattern (Source)")&&
					 elem.getText().contains("Cadence Start End")&&
					 elem.getText().contains("4-4 00:00:11:28 00:00:14:11")&&
					 elem.getText().contains("Cadence Pattern (Source) Percentage")&&
					 elem.getText().contains("Cadence Percentage")&&
					 elem.getText().contains("4-4 17.1292")&&
					 elem.getText().contains("Cadence Change (Source)")&&
					 elem.getText().contains("True")&&
					 elem.getText().contains("Cadence Change (Encoded)")&&
					 elem.getText().contains("False")){
				 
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
		 /** Close VR. **/
		 VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_C_0230.",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		Vector export2 = new Vector();
		export2.addElement("Cadence Pattern");
		try{
			AdminBaton.execute("Planner.TestPlans.remove", export2);
			}catch(Exception e){
				e.printStackTrace();
				}
		}
}
