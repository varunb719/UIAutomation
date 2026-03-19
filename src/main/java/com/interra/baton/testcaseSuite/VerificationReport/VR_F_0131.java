package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;

public class VR_F_0131 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that log is present in 'Audit Trail' tab for manually added error.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0131");
		attributeMap.put("SVN_REVISION", "72734");
	}

	public VR_F_0131(Browser browser) {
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

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0131", 1);

		/** Schedule a file from shared location. */
		String SharedPath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SharedPath + "/GXFStreams/trailer.gxf");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		MonitorTask.accessMonitorTask().waitForTaskFinished();

		/** To open the VR. */
		VerificationReport.accessVerificationReport().openVRInNewWindow("trailer.gxf");

		Map<String, String> map = new HashMap<String, String>();
		map.put("Item:", "Dropout");
		map.put("Severity:", "Serious");
		map.put("Start Time:", "00:00:00:04");
		map.put("End Time:", "00:00:00:08");
		map.put("Synopsis:", "The check specified on the Audio Content Type for AAC audio failed.");
		map.put("Description:", "Error for Audio");
		map.put("Comment:", "Comment for Audio");

		VerificationReport.accessVerificationReport().addManualError("LPCM Audio (ID=1)", map);

		Browser.getBrowserInstance().delay(20);
		
		VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");

		HashMap<String , HashMap<String , String >> validate1 = 
				VerificationReport.accessVerificationReport().getAuditTrial("Any", "All");

		TLM.accessTLM().addReport("VALIDATE 1 FOUND ::: " + validate1, 1);
		
		int flag = 0;
		if(SuiteUtility.accessSuiteUtility().batonEdition().equals("Standard Edition")){
			if(validate1.get("1").get("Comment").contains("A new error was added by Anonymous")){
				flag = 1;
			}
		}else{
			if(validate1.get("1").get("Comment").contains("A new error was added by Administrator")){
				flag = 1;
			}
		}
		
		System.out.println("value of flag is :::::: " + flag);
		
		TLM.accessTLM().addReport("[ REPORT | Testcase ] : Manual Error successfully added for the Audio Quality and its log successfully found in the audit trail... ",
				1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS  | cleanState ] : Execution initiated for VR_F_0131", 1);
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}