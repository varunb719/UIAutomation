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

public class VR_C_0035 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that the Start and End column are displayed in the VR for Audio Quality Errors>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_C_0035, VR_C_0036");
		attributeMap.put("SVN_REVISION","72058");	
	}
	public VR_C_0035(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_C_0035.",1);
		String Path = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/batonDump/TestPlan/POS_GUI_R191.xml";
		try{
			SuiteUtility.accessSuiteUtility().importSingleTestPlan(Path);
			}catch(Exception e){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Testplan not get import. Reason : " + e.getMessage(),1,"EQ",0, 1);
				return;
			}
		Browser.getBrowserInstance().delay(3);
		/** Schedule File. */	
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("POS_GUI_R191");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/BatonDemoStreams/Launch/Demo1_color_blackb_blackf-freeze-silence-tone/"
				+ "Launch_color_blackb_blackf-freeze-silence-tone.vob");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				e2.printStackTrace();
				}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Launch_color_blackb_blackf-freeze-silence-tone.vob");
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		
		HashMap<String,HashMap<String,HashMap<String,String>>> data2 = 
				VerificationReport.accessVerificationReport().getSpecificNodeErrors("AC3 Audio (ID=128)");
		System.out.println(data2);
		int result = 0;
		SuiteUtility.accessSuiteUtility().dyn_values.put("%(RoomType)s", "Not Indicated");
		SuiteUtility.accessSuiteUtility().dyn_values.put("%(severity)s", "Serious");
		SuiteUtility.accessSuiteUtility().dyn_values.put("%(restriction)s", " 'Room Type' ");
		/** Japanese **/
//		AC3オーディオのルームタイプはNot Indicatedです。 検出条件：の場合にシリアスとして報告する 「Room Type」 is not Large Room.
//		AC3オーディオのルームタイプはNot Indicatedです。 検出条件： 'Room Type' の場合にシリアスとして報告するis not Large Room.
		
		//9.1 - garima
		// Chinese
		//AC3音频的室内类型：Not Indicated。 规定：如果 ，报告为 严重 'Room Type' 不是 Large Room.
		//AC3音频的室内类型：Not Indicated。 规定：如果  'Room Type' ，报告为 严重不是 Large Room.
		
		//Japanese
	//	AC3オーディオのルームタイプはNot Indicatedです。 重大度：シリアス、検査基準： 「Room Type」 is not Large Room.
	//	AC3オーディオのルームタイプはNot Indicatedです。 重大度：シリアス、検査基準： 'Room Type' is not Large Room.
		
		System.out.println(data2.get("AC3 Audio (ID=128)").get("2").get("description")); 
		System.out.println(SuiteUtility.accessSuiteUtility().getValue("\"The Room Type of the AC3 audio is %(RoomType)s.\"")+" "+
				SuiteUtility.accessSuiteUtility().getValue("\"Specified criteria: Report as %(severity)s if %(restriction)s\"")+
				SuiteUtility.accessSuiteUtility().getValue("\"is not\"")+" Large Room.");
		if(data2.get("AC3 Audio (ID=128)").get("2").get("description").equals(SuiteUtility.accessSuiteUtility().getValue("\"The Room Type of the AC3 audio is %(RoomType)s.\"")+" "+
				SuiteUtility.accessSuiteUtility().getValue("\"Specified criteria: Report as %(severity)s if %(restriction)s\"")+
				SuiteUtility.accessSuiteUtility().getValue("\"is not\"")+" Large Room.")){
//		if(data2.get("AC3 Audio (ID=128)").get("2").get("description").equals("The Room Type of the AC3 audio is Not Indicated. Specified criteria: Report as Serious if  'Room Type' is not Large Room.")){
			if(data2.get("AC3 Audio (ID=128)").get("2").get("selectedStartTimeCode").equals("00:00:00:00")){
				result = 1 ;
			}
		}
		TLM.accessTLM().addReport("[REPORT | Testcase] : Start and End column display the timecode in SMPTE format (hh:mm:ss:frame) correctly.",1,"EQ",result, 1);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);	
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_C_0035 ..... ",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		Vector export3 = new Vector();
		export3.addElement("POS_GUI_R191");
		try{
			AdminBaton.execute("Planner.TestPlans.remove", export3);
			}catch(Exception e){
				e.printStackTrace();
				}
     }
}
