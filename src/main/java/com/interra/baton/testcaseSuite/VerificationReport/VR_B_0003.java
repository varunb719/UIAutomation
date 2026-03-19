package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_B_0003 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that Task Details tab is  working properly in profiled Report..>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_B_0003");
		attributeMap.put("SVN_REVISION","71927");	
	}
	public VR_B_0003(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_B_0003.",1);
		
		String[] keys = new String[]{"Checker Server","Completed At","File Path","Format","Priority","Profile Id","Profile Result", "Progress","Scheduled At","Scheduled By","Started At","Status","Task Duration","File Size"};
		
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		/************* Profile a file. *******************/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector parameters = new Vector();
		parameters.addElement(Path + "/MXFStreams/MediaSet/MDS_SD_dolby_10_2.mxf");
			try{
				AdminBaton.execute("Profiles.profileFile", parameters);
				}catch(Exception e){
					e.printStackTrace();
					}
		Browser.getBrowserInstance().delay(15);
		
		
		/************* Open Verification Report. *******************/
		Profiler.accessProfiler().gotoProfiler();
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("MDS_SD_dolby_10_2.mxf");
//		String ProfileId =  RestApiCaller.accessRestApiCaller().getIDOfProfile(Path + "/MXFStreams/MediaSet/MDS_SD_dolby_10_2.mxf", null);
//		TLM.taskID_REST = ProfileId; 
		int flag=0;
		 TreeMap<String,String> data2 = VerificationReport.accessVerificationReport().getVRSumarryData("MDS_SD_dolby_10_2.mxf");				
		 for (String key :data2.keySet()){			
				for(String sublist : keys){
					if(sublist.equals(key) && data2.get(key)!=null){
						flag += 1 ;	
						break;
						}
					}
	  }		
	 TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Verify that Task Details tab is  working properly in profiled Report.",1,"EQ",flag==14? 1 : 0, 1);
	 VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
 }			

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_B_0003 ..... ",1); 
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Profiles.deleteAllProfiles", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}}
}

