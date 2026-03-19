package com.interra.baton.testcaseSuite.VerificationReport;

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
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;

public class VR_B_0014 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that for profile file task information tab and content "
				+ "summary Combined data to be displayed in Summary tab in task details section.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_B_0014");
		attributeMap.put("SVN_REVISION","74176");	
	}
	public VR_B_0014 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_B_0014.",1);
		String path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MXFStreams/10 minutes.mxf";
		/** Profile  files. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector parameters = new Vector();
		parameters.addElement(path);
		try{
			AdminBaton.execute("Profiles.profileFile", parameters);
			}catch(Exception e){
				e.printStackTrace();
				}
		/**** Wait for 40 secs. ****/
		Browser.getBrowserInstance().delay(40);
		/** To get the green flag. **/
		Profiler.accessProfiler().gotoProfiler();
		/**  Open VR. **/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		TreeMap<String,String> Summarydetails = VerificationReport.accessVerificationReport().getVRSumarryData("10 minutes.mxf");
		 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Summary Data : " + Summarydetails.keySet() ,1);
		 SuiteUtility.accessSuiteUtility().dyn_values.put("%(taskType)s", "Profile");
		 Set<String> Set = new HashSet<String>();
		 Set.add(SuiteUtility.accessSuiteUtility().getValue("\"Checker Server\""));
		 Set.add(SuiteUtility.accessSuiteUtility().getValue("\"Completed At\""));
		 Set.add(SuiteUtility.accessSuiteUtility().getValue("\"File Path\""));
		 Set.add(SuiteUtility.accessSuiteUtility().getValue("\"File Size\""));
		 Set.add(SuiteUtility.accessSuiteUtility().getValue("\"Format\""));
		 Set.add(SuiteUtility.accessSuiteUtility().getValue("\"Priority\""));
		 Set.add(SuiteUtility.accessSuiteUtility().getValue("\"Profile Id\""));
		 Set.add(SuiteUtility.accessSuiteUtility().getValue("\"%(taskType)s Result\"").trim());
		 Set.add(SuiteUtility.accessSuiteUtility().getValue("\"Progress\""));
		 Set.add(SuiteUtility.accessSuiteUtility().getValue("\"Scheduled At\"").trim());
		 Set.add(SuiteUtility.accessSuiteUtility().getValue("\"Scheduled By\""));
		 Set.add(SuiteUtility.accessSuiteUtility().getValue("\"Started At\""));
		 Set.add(SuiteUtility.accessSuiteUtility().getValue("\"Status\""));
		 Set.add(SuiteUtility.accessSuiteUtility().getValue("\"Task Duration\""));
		 Set.add(SuiteUtility.accessSuiteUtility().getValue("\"Scheduled with\""));
		 Set.add(SuiteUtility.accessSuiteUtility().getValue("\"Project Folder\""));
		 
		 if(Summarydetails.keySet().equals(Set)){
			TLM.accessTLM().addReport("[ REPORT | Testcase ] : task information tab and content summary Combined data "
				+ "to be displayed in Summary tab in task details section.", 1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport("[ REPORT | Testcase ] : task information tab and content summary Combined data "
				+ "to be displayed in Summary tab in task details section.", 1,"EQ",0, 1);
				}
		
		/** Close VR. **/
		 VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_B_0014.",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Profiles.deleteAllProfiles", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
     }
}
