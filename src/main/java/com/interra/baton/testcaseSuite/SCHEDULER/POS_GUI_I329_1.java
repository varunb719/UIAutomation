package com.interra.baton.testcaseSuite.SCHEDULER;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.DRM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_I329_1 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String> User1;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that file is analysed properly in both scheduling and profilng "
				+ "if get the DRM keys");
		attributeMap.put("JIRA_ID", "none");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I329_1");
		attributeMap.put("SVN_REVISION", "82770");
	}

	public POS_GUI_I329_1(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I329_1.", 1);
		/** Goto DRM Page. **/
//		DRM.accessDRM().goto_DRM_Page();
//		/** Import First .csv file **/
//		DRM.accessDRM().upload_CSV_File(SuiteUtility.accessSuiteUtility().get_SATA_StorageLocation() 
//				+ File.separator + "Baton" + File.separator + "Baton Customer" + File.separator + "JIRA" + File.separator 
//				+ "Interra-DMG" + File.separator + "BTN-30117" + File.separator + "cnc.csv", "Common Encryption");
//		/** Import Second .csv file **/
//		DRM.accessDRM().upload_CSV_File(SuiteUtility.accessSuiteUtility().get_SATA_StorageLocation() 
//				+ File.separator + "Baton" + File.separator + "Baton Customer" + File.separator + "JIRA" + File.separator 
//				+ "Interra-DMG" + File.separator + "BTN-30117" + File.separator + "sample_aes.csv", "Sample AES");
		/** Import Testplan. **/
		String Path = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "batonDump" 
				+ File.separator + "TestPlan" + File.separator + "L1 testplan.xml";
		try{
			SuiteUtility.accessSuiteUtility().importSingleTestPlan(Path);
		}catch(Exception e){
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Testplan not get import. Reason : " + e.getMessage(),1,"EQ",0, 1);
			return;
		}
		Browser.getBrowserInstance().delay(30);
		/** Schedule a file. **/
		String FilePath = SuiteUtility.accessSuiteUtility().get_SATA_StorageLocation() 
				+ File.separator + "Baton" + File.separator + "Baton Customer" + File.separator + "JIRA" + File.separator 
				+ "Showtime" + File.separator + "BTN-22814" + File.separator + "raydonovans301_3412722_hss" + File.separator 
				+ "raydonovans301_3412722_0127.ism";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("L1 testplan");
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
		Navigator.navigateTo("TASKS");
		/** Open Verification Report. **/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("raydonovans301_3412722_0127.ism");

		HashMap<String,HashMap<String,HashMap<String,String>>> Errorlist = VerificationReport.accessVerificationReport().getSpecificNodeErrors("Smooth Streaming");
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Data "+Errorlist,1);
		int result = 0;
		try{
			if(Errorlist.get("Smooth Streaming").get("1").keySet().contains("severity") && Errorlist.get("Smooth Streaming").get("1").keySet().contains("description")
					&& Errorlist.get("Smooth Streaming").get("1").get("synopsis").equals("Inconsistency of tracks found between Server and Client Manifests.")){
				result = 1 ;
			}
		}catch(Exception e){}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : file is analysed properly in both scheduling and profilng.",1,"EQ",result, 1);

		/** Close VR. **/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_I329_1.", 1);
		DRM.accessDRM().deleteAllKeys();
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("L1 testplan");
	}
}