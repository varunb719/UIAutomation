package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;

public class VR_A_0439 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that proper errors is displayed if child "
				+ ".ts files are missing for some m3u8 file.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "VR_A_0439,VR_A_0440");
		attributeMap.put("SVN_REVISION", "72734");
	}

	public VR_A_0439 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_A_0439.", 1);
		/** Clean Project Directory. **/ 
		String oldDir = null;
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform()=="Win"){
			oldDir = "C:\\Baton\\projects";
			}else{
				oldDir = "/Applications/Baton/batonSites/CheckerServer/projects";
			}
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(oldDir);
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		SuiteUtility.accessSuiteUtility().directorycontentcopy(
				SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + File.separator +
				"Baton Regression" + File.separator + "BatonQA"	+ File.separator 
				+ "StreamsforPriorityRegression" + File.separator + "PackageFormat" 
				+ File.separator + "v5.0.2_streams" + File.separator
				+ "Nested_HLS" + File.separator + "BBB HLS 50 sec" + File.separator
				+ "BBB HLS 50 sec", path);
		String Dpath = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1/bbb_01_HLS_50sec/bbb_01_HLS_50sec_layer1_2080000";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(Dpath);
		/** Import a testplan. **/
		String Path = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "batonDump"
				+ File.separator + "TestPlan" + File.separator + "VR_A_438.xml";
		try{
			SuiteUtility.accessSuiteUtility().importSingleTestPlan(Path);
			}catch(Exception e){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Testplan not get import. Reason : " + e.getMessage(),1,"EQ",0, 1);
				return;
				}
		Browser.getBrowserInstance().delay(30);
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("VR_A_438");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(path + File.separator	+ "bbb_01_HLS_50sec_Index.m3u8");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		/** Wait for task finished. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/** Open Verification Report. **/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("bbb_01_HLS_50sec_Index.m3u8");
		/** validate error. **/
		Browser.getBrowserInstance().delay(2);
		 HashMap<String,String> data1 = new HashMap<String,String>();
		 data1.put("synopsis", "Verification of the track could not take place.");
		 data1.put("nodename", "HTTP Live Streaming");
		 HashMap<String, HashMap<String, String>> map1 =VerificationReport.accessVerificationReport().getSpecificErrorDetails(data1);
		 System.out.println(map1);
		 TLM.accessTLM().addReport("[REPORT | Testcase] : New error windows data : " + map1,1);
		 if(map1.get("Details").get("Description").contains("Verification was not done for the track with track name")){
			 TLM.accessTLM().addReport("[REPORT | Testcase] : Verify the Structure of the newly Added Error Details Window.",1,"EQ",1, 1);
			 }else{
				 TLM.accessTLM().addReport("[REPORT | Testcase] : Verify the Structure of the newly Added Error Details Window.",1,"EQ",0, 1);
				 }
 		/** close VR **/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		File file1 = new File(oldDir);
		if(file1.isDirectory()){
			for(String name : file1.list()){
				if(name.contains("bbb_01_HLS_50sec_Index_m3u8")){
					File innerfiles = new File(oldDir +"\\" +name);
					if(innerfiles.isDirectory()){
						for(String finalname : innerfiles.list()){
							File requiredfiles = new File(oldDir +"\\" +name + "\\" + finalname);
							if(requiredfiles.isDirectory()){
								if(finalname.contains("bbb_01_HLS_50sec_index")){
									this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : "
											+ "spot check is done properly for Nested HLS Files.", 1, "EQ",1, 1);
									return;
									}
								}
							}
						}
					}
				}
			}
		this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : spot check is done properly for Nested HLS Files", 1, "EQ",0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0439.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch (Exception e) {
			e.printStackTrace();
			}
		Vector export2 = new Vector();
		export2.addElement("VR_A_438");
		try{
			AdminBaton.execute("Planner.TestPlans.remove", export2);
			}catch(Exception e){
				e.printStackTrace();
				}
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		}
}