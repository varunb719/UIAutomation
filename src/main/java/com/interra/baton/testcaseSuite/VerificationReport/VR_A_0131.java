package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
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

public class VR_A_0131 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that Baton analyze the ultravilot Stream from FTP location.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0131,VR_C_0021");
		attributeMap.put("SVN_REVISION","72734");	
	}
	public VR_A_0131 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_A_0131.",1);
		String source = SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ 
				"/MP4Streams/UltraViolet/DECE_UV_854_23_640x75/Solekai021_854_23_640x75";
		String destination = SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation() +"/WatchDump/watch_1"; 
		SuiteUtility.accessSuiteUtility().directorycontentcopy(source, destination);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getFTPLocation() 
				+ "WatchDump/watch_1/Solekai021_854_23_640x75.uvu");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		/** Wait for task finished.**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		ArrayList<String> nodelist = new ArrayList<String>(); 
		Map<String, ArrayList<String>> windowdata = 
				VerificationReport.accessVerificationReport().openVRInNewWindow("Solekai021_854_23_640x75.uvu");
		WebElement wb = ElementParser.accessParser().processElementAsForm("VR_HIERARCHYTREE").getElementObj();
 		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",wb)){
 			System.out.println(elem.getText());
 			if(elem.getAttribute("class") != null && elem.getAttribute("class").equals("dijitTreeLabel")){
 				nodelist.add(elem.getText().trim());
 				}
 			}
 		if(nodelist.toString().equals("[Content, Container, MP4 File, Video, H264 Video, Audio, AAC Audio (ID=1), "
 				+ "AAC Audio (ID=2), AAC Audio (ID=3), Other, Undefined Track, Undefined Track, Undefined Track]")){
			TLM.accessTLM().addReport("[REPORT | Testcase] : Baton analyze the ultravilot Stream from FTP location.",1,"EQ",1, 1);
		}else {
			TLM.accessTLM().addReport("[REPORT | Testcase] : Baton analyze the ultravilot Stream from FTP location.",1,"EQ",0, 1);
		}
 		TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>>> Data = 
				VerificationReport.accessVerificationReport().getVRInfoData();
 		TLM.accessTLM().addReport("Data : " + Data,1);
 		Set<String> setofInfo = Data.get("AAC Audio (ID=1)").keySet();
		if(setofInfo.contains("Applied Channel Configuration") && setofInfo.contains("Audio Channels") &&
				setofInfo.contains("Bit Rate") && setofInfo.contains("Bits per sample") 
				&& setofInfo.contains("Encoded Bitrate Mode") && setofInfo.contains("Duration") &&
				setofInfo.contains("Sampling Frequency")) {
			TLM.accessTLM().addReport("[REPORT | Testcase] : Baton analyze the ultravilot Stream from FTP location.",1,"EQ",1,1);
			} else {
				TLM.accessTLM().addReport("[REPORT | Testcase] : Baton analyze the ultravilot Stream from FTP location.",1,"EQ",1,0);
				}
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0131.",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		String destination = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1"; 
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(destination);
     }
}


