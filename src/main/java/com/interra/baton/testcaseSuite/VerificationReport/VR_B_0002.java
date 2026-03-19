package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_B_0002 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that Task Details tab is  working properly in Verification Report.....>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_B_0002");
		attributeMap.put("SVN_REVISION","71774");	
	}
	public VR_B_0002(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_B_0002.",1);
	    /** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP4Streams/Shakira.mp4");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		String[] keys = new String[]{"Allocated Cores","Checker Server","Completed At","File Path","File Size","Format","Preferred Checkers","Priority","Progress","Scheduled At","Scheduled By","Started At","Status","Task Duration","Task Id","Task Result","Test Plan"};
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Shakira.mp4");
		try{
			if(windowdata != null){
				this.objBrowser.objTLM.addReport("STEP :Verification report is opened successfully.",0,"EQ",1,1);
				}else{
					this.objBrowser.objTLM.addReport("STEP : Verification report is opened successfully.",0,"EQ",0,1);
					}
			}catch(Exception e){}
	
		 int flag=0;
		 TreeMap<String,String> data2 = VerificationReport.accessVerificationReport().getVRSumarryData("Shakira.mp4");		
		 System.out.println(data2);
		 for (String key :data2.keySet()){			
				for(String sublist : keys){
					if(sublist.equals(key) && data2.get(key)!=null){
						flag += 1 ;	
						break;
						}
					}
	  }		
	 TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Verify that Task Details tab is  working properly in Verification Report.",1,"EQ",flag==17? 1 : 0, 1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_B_0002 ..... ",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}
     }
}
