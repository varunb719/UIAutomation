package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class VR_A_0733 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<VR_A_0733 : Check that if any vorbis audio file is scheduled its PCM values is not dumped in batonsites folder.>");
		attributeMap.put("JIRA_ID", "BTN-34175");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "VR_A_0733");
		attributeMap.put("SVN_REVISION", "92609");
	}

	public VR_A_0733(Browser browser) {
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
	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_A_0733", 1);
		/**Delete All Tasks.**/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/***Import the Test plan VR_A_0733.xml at batondump location.**/
		try {
			Testplan.accessTestplan().RemoveAndImportTestPlan("VR_A_0733");
		} catch (Exception e) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Test Plan already present. ", 1);
		}
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "WebM"
				+ File.separator + "elephants-dream.webm";
		/**Schedule and verify task at the above mentioned path**/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("VR_A_0733");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		/**Wait for task to be finished.**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/**After the task is finished, look for file at the location. : C:\batonSites\Python27\Lib\site-packages\win32**/
		String dlocation = "C:"+File.separator+"Baton"+File.separator+"Python310"+ File.separator +"Lib"+File.separator+"site-packages"+File.separator+"win32";
		String downloadname = null;
		File dir = new File(dlocation);
		for(File f: dir.listFiles()){
			downloadname = f.getName();
			System.out.println("Name of File is : "+downloadname.toString());
		}
		if(downloadname != null && downloadname.contains("WaveFileAudio.bin")) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] :  If any vorbis audio file is scheduled its PCM values is not dumped in batonsites folder. ", 1, "EQ", 0, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] :  If any vorbis audio file is scheduled its PCM values is not dumped in batonsites folder. ", 1, "EQ", 1, 1);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0733.", 1);
		/** Delete above scheduled profile. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**Delete the test plan.**/
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("VR_A_0733", null);
	}
}
