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
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_A_0438 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that spot check is done properly for Nested HLS Files.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0438");
		attributeMap.put("SVN_REVISION", "72734");
	}

	public VR_A_0438 (Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_A_0438.", 1);
		/** Clean Project Directory. **/ 
		String oldDir = null;
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform()=="Win"){
			oldDir = "C:\\Baton\\projects";
			}else{
				oldDir = "/Applications/Baton/batonSites/CheckerServer/projects";
			}
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(oldDir);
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
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + File.separator +
				"Baton Regression" + File.separator + "BatonQA"	+ File.separator 
				+ "StreamsforPriorityRegression" + File.separator + "PackageFormat" 
				+ File.separator + "v5.0.2_streams" + File.separator
				+ "Nested_HLS" + File.separator + "BBB HLS 50 sec" + File.separator
				+ "BBB HLS 50 sec" + File.separator	+ "bbb_01_HLS_50sec_Index.m3u8");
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
		/** Get left VR HIERARCHY TREE **/
		ArrayList<String> nodelist = new ArrayList<String>();
		 WebElement wb = ElementParser.accessParser().processElementAsForm("VR_HIERARCHYTREE").getElementObj();
		 for (WebElement elem : ElementParser.accessParser().getListOfElements("span",wb)){
			 System.out.println(elem.getText());
			 if(elem.getAttribute("class") != null && elem.getAttribute("class").equals("dijitTreeLabel")){
				 nodelist.add(elem.getText().trim());
				 }
			 }
		 TLM.accessTLM().addReport("[REPORT | Testcase] : Node List 1 : " + nodelist,1);
		 if(nodelist.toString().equals("[Content, Container, HTTP Live Streaming, bbb_01_HLS_50sec_index0.m3u8, "
		 		+ "Container, MPEG2 Transport, Program ID = 1, H264 Video (ID=2064) bbb_01_HLS_50sec_index0.m3u8, "
		 		+ "AAC Audio (ID=2068) bbb_01_HLS_50sec_index0.m3u8, bbb_01_HLS_50sec_index1.m3u8, "
		 		+ "Container, MPEG2 Transport, Program ID = 1, H264 Video (ID=2064) bbb_01_HLS_50sec_index1.m3u8, "
		 		+ "AAC Audio (ID=2068) bbb_01_HLS_50sec_index1.m3u8, bbb_01_HLS_50sec_index2.m3u8, Container, "
		 		+ "MPEG2 Transport, Program ID = 1, H264 Video (ID=2064) bbb_01_HLS_50sec_index2.m3u8, AAC Audio "
		 		+ "(ID=2068) bbb_01_HLS_50sec_index2.m3u8, bbb_01_HLS_50sec_index3.m3u8, Container, MPEG2 Transport, "
		 		+ "Program ID = 1, H264 Video (ID=2064) bbb_01_HLS_50sec_index3.m3u8, AAC Audio (ID=2068) "
		 		+ "bbb_01_HLS_50sec_index3.m3u8]")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : spot check is done properly for Nested HLS Files.",1,"EQ",1, 1);
			}else {
				TLM.accessTLM().addReport("[REPORT | Testcase] : spot check is done properly for Nested HLS Files.",1,"EQ",0, 1);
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
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0438.", 1);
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
		}
}