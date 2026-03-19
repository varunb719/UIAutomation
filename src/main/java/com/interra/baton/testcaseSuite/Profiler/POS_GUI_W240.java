package com.interra.baton.testcaseSuite.Profiler;

import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_W240 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;


	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that on profiling a SstP format stream, the format is displayed as 'MPEG-4 SStP' in the VR");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W240");
		attributeMap.put("SVN_REVISION","72962");
	}

	public POS_GUI_W240 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W240.",1);
		
		try{
			Home.accessHome().batonLogin("admin","admin", 1);
		}
		catch(Exception e){
			TLM.accessTLM().addReport("Baton is login state",1);
		}
		
		/** * Profiling a task.* **/
		String SharedPath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		Folders.accessFolders().profileTask(SharedPath + "/MPEG-4SStP",new String []{"422_720_59P_SQ-(2frame).mxf"});
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		
		/** Navigate to Profile.*/
		Profiler.accessProfiler().gotoProfiler();
		/** Open Profiled task with VR.*/
		VerificationReport.accessVerificationReport().openVRInNewWindow("422_720_59P_SQ-(2frame).mxf");

		int mpeg4_left = 0;
		WebElement wb = ElementParser.accessParser().processElementAsForm("VR_HIERARCHYTREE").getElementObj();
 		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",wb)){
 			System.out.println(elem.getText());
 			if(elem.getText().equals("MPEG4 SStP Video"))
 			{
 				mpeg4_left++;
 				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on < MPEG4 SStP Video > option under heirarchy Tree ",1,"EQ",
 						WebUtility.accessWebUtility().clickElement(elem), 1);
 			}
 			
 		}
		
 		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : < MPEG4 SStP Video > option is available under heirarchy Tree ",1,"EQ",(mpeg4_left == 2) ? 1:0, 1);
 		
 		
 		TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>>> Data = 
				VerificationReport.accessVerificationReport().getVRInfoData();
 		
 		System.out.println(Data.get("MPEG4 SStP Video (MPEG-4 SStP) (ID=2,Parent=2)").keySet()); 
 		
 		int mpeg4_section = 0;
 		if(!(Data.get("MPEG4 SStP Video (MPEG-4 SStP) (ID=2,Parent=2)").keySet().isEmpty()))
 		{
 			mpeg4_section++;
 			
 		}
 		
 		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : < MPEG4 SStP Video > section is available under Info section ",1,"EQ",mpeg4_section, 1);
 		
		 		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W240.",1);
		/** Delete all Scheduled Profile.*/
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
	}
}
