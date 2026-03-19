package com.interra.baton.testcaseSuite.VerificationReport;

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

public class VR_C_0038 {


	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that Audio Qaulity errors are reported in SMPTE format for container formats correctly.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_C_0038");
		attributeMap.put("SVN_REVISION","72300");	
	}
	public VR_C_0038(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {		
		/** Schedule a file. **/
//		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
//		Vector verifyFileParams = new Vector();
//		verifyFileParams.addElement("Global Test Plan With all check enable");
//		verifyFileParams.addElement("");
//		verifyFileParams.addElement("High");
//		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
//				+ "/BatonDemoStreams/Launch/Demo1_color_blackb_blackf-freeze-silence-tone/"
//				+ "Launch_color_blackb_blackf-freeze-silence-tone.vob");	
//		/*******************************************************************/
//		try {
//			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
//		} catch (Exception e2) {
//			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
//			return;
//		}
//		/**3.After stream is scheduled successfully,open its Verification Report.*/
//		MonitorTask.accessMonitorTask().waitForTaskFinished();
//		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Launch_color_blackb_blackf-freeze-silence-tone.vob");
//
//		HashMap<String,HashMap<String,HashMap<String,String>>> data2 = 
//				VerificationReport.accessVerificationReport().getSpecificNodeErrors("MPEG2 Video (ID=224)");
//		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Data 2 : " + data2,1); 
//		int result = 0;
//		for(String key : data2.get("MPEG2 Video (ID=224)").keySet()){
//			if((data2.get("MPEG2 Video (IDMas=224)").get(key).get("selectedStartTimeCode").equals("00:00:00:12")
//					|| data2.get("MPEG2 Video (ID=224)").get(key).get("selectedStartTimeCode").equals("00:00:06:18")) && 
//					(data2.get("MPEG2 Video (ID=224)").get(key).get("duration").equals("00:00:44:16") 
//							|| (data2.get("MPEG2 Video (ID=224)").get(key).get("duration").equals("00:00:02:01")))){
//				result = 1 ;
//				break;
//			}
//		}
//		TLM.accessTLM().addReport("[REPORT | Testcase] : Video Qaulity errors are reported in SMPTE format for container formats correctly.",1,"EQ",result, 1);
//		/** Close VR. **/
//		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);

	}

	/*******************
	 * Clean the State *
	 *******************/	
	public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_C_0038 ..... ",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}
	}
}
