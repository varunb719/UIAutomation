package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import javax.mail.Folder;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_A_0528 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","verify that if we scheduled package format files from different content location then "
				+ "verification reports should be displayed proper hierarchy of package format node in UI.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0528");
		attributeMap.put("SVN_REVISION","73314");	
	}
	public VR_A_0528 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_A_0528",	1);
		/** Copy File to shared location */
		String Path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + "/Baton Regression/BatonQA/StreamsforPriorityRegression/PackageFormat/CPL/BedtimeStories";
		/** Navigate to Ignored Files in Folder */
		ArrayList<String> list= new ArrayList<String>();
		list.add("xml");
		Folders.accessFolders().deleteIgnoredFiles(list);
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path	+ "/CPL_d0abc0fe-cb76-46df-be04-25b7927ad860.xml");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		/** Wait for task finished.**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("BedtimeStories_TSR-1_F_EN-XX_US-GB_51_2K_DI_20080910_TDC");

		String[] BedtimeStories_golden = {"Content","Container","Digital Cinema Package","PictureTrack_1","Container","MXF","MXF (ID=1) jp2k_02e61c6f-6efb-4dc6-b3af-acb126b0cb04_video.mxf",
				"Source Package ID = 1","Motion JPEG2000 Video","SoundTrack_1","Container","MXF","MXF (ID=1) wav_c43b3a35-54d5-40d9-a9b3-5828e0a11f65_audio.mxf",
				"Source Package ID = 1","BWF Audio"};

		List<String> BedtimeStories_result = new ArrayList<String>();
		WebElement wb  = ElementParser.accessParser().processElementAsForm("VR_HIERARCHYTREE").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",wb)){
			if(elem.getAttribute("class").equals("dijitTreeLabel")){
				TLM.accessTLM().addReport(elem.getText(),1);
				BedtimeStories_result.add(elem.getText().trim());
				}
			}
				
		int flag = 0;
		try{
			for(int i = 0; i < BedtimeStories_result.size(); i++){
				if(BedtimeStories_result.get(i).contentEquals(BedtimeStories_golden[i])){
					flag++;
					}
				}
			}catch(Exception e){
				TLM.accessTLM().addReport("Array Out of bound exception appeared!!!",1);
				}
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Check that different video preview is displayed for different video nodes and each has its proper node information...... ", 1, "EQ", 
    			flag, 13);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0528",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		Folders.accessFolders().addPatternExtension("xml","Extension");

     }
	  
}

