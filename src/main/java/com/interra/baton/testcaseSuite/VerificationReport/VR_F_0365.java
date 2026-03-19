package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;

public class VR_F_0365 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Now info Related to Report review by Admin would be logged in Baton Logs");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0365");
		
	}
	public VR_F_0365 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

	public final void executeTestcase(){
		
			this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0365",	1);
			/**  Schedule file. **/
			RestApiCaller.accessRestApiCaller().deleteAlltask(null);
			Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
					+ "/MXFStreams/MediaSet/MDS_SD_dolby_10_2.mxf","Material eXchange Format (MXF) Test Plan","null");
			MonitorTask.accessMonitorTask().waitForTaskFinished();		
			Map<String, ArrayList<String>> windowdata =VerificationReport.accessVerificationReport().openVRInNewWindow("MDS_SD_dolby_10_2.mxf");	
			
			VerificationReport.accessVerificationReport().addReportComment("VR_F_0365 Comment added ", "4");
			
			
			Browser.getBrowserInstance().delay(2);
		
			String TaskID = RestApiCaller.accessRestApiCaller().getIdOftask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
					+ "/MXFStreams/MediaSet/MDS_SD_dolby_10_2.mxf", null);
			
			
			System.out.println("TAskID " + TaskID);
			String taskId = TaskID;
			
			// jira issue filled for export system info response install_dir showing api-server path- that should be C:\Baton only
			//Right now using full path here. asjira issue fixed- will use method getInstallationInfoValue 

			String search = "[task::"+TaskID+"]: Report rating of 4 is given by Administrator and added comment as: VR_F_0365 Comment added ";
			
			boolean found = SuiteUtility.accessSuiteUtility().searchFromBottom("C:\\Baton\\api_server\\var\\logs\\Baton.log", search);
		
			TLM.accessTLM().addReport(" [ REPORT | Testcase | VR_F_0365 ] : Api Server log discplayed Comment at error level  ",1,"EQ",  found?1:0 , 1);
			
				
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		  try {
			this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0365",1); 
			RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		  }catch(Exception e){
				e.printStackTrace();
			}

     }
	  
}

