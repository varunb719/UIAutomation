package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;

public class VR_B_0009 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Task ID is displayed in the verification Summary of the PDF report of a file profiled");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_B_0009");
		attributeMap.put("SVN_REVISION","");	
	}
	public VR_B_0009 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_B_0009.",1);
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MP4Streams" + File.separator + "bodyguard.mp4";
		
		RestApiCaller.accessRestApiCaller().createProfiles(Path, null);		
		Profiler.accessProfiler().waitForTaskFinished();
		Navigator.navigateTo("Profiles");
		Map<String, ArrayList<String>> window = VerificationReport.accessVerificationReport().openVRInNewWindow("bodyguard.mp4");
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Profile", "Baton Default Report");	
		
		Map<String, String> data = RMLParser.accessRMLParser().parseVerificationSummary(rml_filename);
        System.out.println("Verification Summary : ");
        System.out.println(data);
		
        String ProfileID =  data.get("Profile Id");
        TreeMap<String, String> summary = VerificationReport.accessVerificationReport().getVRSumarryData("bodyguard.mp4");        
        System.out.println(summary);
        
        
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Summary Data : " + summary, 1);
		if (summary.get("Profile Id").equals(ProfileID)) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase | VR_B_0009 ] : 'Profile  ID' should be displayed in the verification summary and PDF Report Same ", 1, "EQ",
					1, 1);
		} else {
			TLM.accessTLM().addReport(" [ REPORT | Testcase  | VR_B_0009] : 'Profile  ID' should be displayed in the verification summary and PDF Report Same", 1, "EQ",
					0, 1);
		}
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_B_0009.",1);		
		try {
			  SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		} catch (Exception e) {
			e.printStackTrace();
		}
     }
}
