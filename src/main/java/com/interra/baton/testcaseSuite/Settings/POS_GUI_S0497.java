package com.interra.baton.testcaseSuite.Settings;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_S0497 {

	private Browser objBrowser;
	public HashMap<String, String> attributeMap;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;


	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that if for any report template the locale is changed to Spanish then the errors in the VR are displayed in spanish");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0497");
		attributeMap.put("SVN_REVISION", "67051");
	}

	public POS_GUI_S0497(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0497 ..... ", 1);
		TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
		innerMap2.put("Display Language", new String[] { "Spanish", "DropDownMenuForm"});
		Browser.getBrowserInstance().delay(4);
		Home.accessHome().editUserPreferancesSettings(innerMap2);
		
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		
		/**  Schedule file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path + File.separator+"MXFStreams"+File.separator+"10 minutes.mxf");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 
		
//		Folders.accessFolders().scheduleTask(Path + "/MXFStreams/10 minutes.mxf","Global Test Plan" ,"null");
		
		
		//To open the VR.
		MonitorTask.accessMonitorTask().waitForTaskFinished();
        
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		Browser.getBrowserInstance().delay(10);
		HashMap<String,HashMap<String,HashMap<String,String>>> data2 = VerificationReport.accessVerificationReport().getSpecificNodeErrors("MPEG2 Video (ID=2,Parent=2)");
		
		
//		System.out.println(">>>>>>>>>>>> " + data2.get("MPEG2 Video (ID=2,Parent=2)").get(String.valueOf(5)).get("description"));
		
		int flag = 0;
		System.out.println(data2);
		if(data2.toString().contains("El nivel de vídeo MPEG es High. Criterios especificados: Reportar como Serio si  ‘Level’ no esta Main.")) {
			flag = 1;
		}
//		for(int i = 0; i <= data2.size() ; i++){
//			
//			if(data2.get("MPEG2 Video (ID=2,Parent=2)").get(String.valueOf(i))!= null && data2.get("MPEG2 Video (ID=2,Parent=2)").get(String.valueOf(i)).get("2").get("description").trim().contains("El nivel de vídeo MPEG es High. Criterios especificados: Reportar como Serious si  'Level' no esta Main.")){
//				flag = 1;
////				El n�vel de v�deo MPEG es High. Criterios especificados: Reportar como Serious si  'Level' no esta Main.
//			}
//		}
				 
	//	VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		
		TLM.accessTLM().addReport(" [ Report | TestCase ] : Errors of verification Report successfully found in spanish upon settings in preferences.... ", 1, "EQ", flag, 1);
			}
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0497 ..... ", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
		innerMap2.put("Display Language", new String[] { "English", "DropDownMenuForm"});
		
		Home.accessHome().editUserPreferancesSettings(innerMap2);
	}
}
