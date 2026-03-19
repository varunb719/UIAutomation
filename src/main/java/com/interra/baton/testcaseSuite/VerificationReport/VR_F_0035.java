package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_F_0035 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that user can do sorting on basis of rating in all tasks page.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_F_0035");
		attributeMap.put("SVN_REVISION","");	
	}
	public VR_F_0035 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0035.",	1);
		MonitorTask.accessMonitorTask().AddRemoveColumnUsingXpath("Rating", 1);
		String path1 = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/TestStreams/MXF/10 minutes.mxf";
		String path2 = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/TestStreams/smallStream/xyz.mp3";
		String path3 = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/TestStreams/MP3/ABC.mxf";
		List<String> list = new ArrayList<String>();
		list.add(path1);
		list.add(path2);
		list.add(path3);
		/** Schedule a file. **/
		for(String fPath: list) {
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(fPath);	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		}
		
	   		/** Wait for task finished.**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Map<String, String> ListofFile = new HashMap<>();
		ListofFile.put("10 minutes.mxf","3");
		ListofFile.put("xyz.mp3", "2");
		ListofFile.put("ABC.mxf", "1");
		int count = 1;
		/** Open VR. **/
		for(Map.Entry<String, String> fileName : ListofFile.entrySet()) {
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow(fileName.getKey());
		 VerificationReport.accessVerificationReport().addReportComment("my comment" , fileName.getValue());
				/** Close VR.**/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		}
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		Browser.getBrowserInstance().delay(3);
		WebElement el = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//th[text()='Rating']"));
		WebUtility.accessWebUtility().clickElement(el);
		Browser.getBrowserInstance().delay(3);
		// Get Sorted file
		List<WebElement> afterSorting = SuiteUtility.accessSuiteUtility().getAnchorWithClass("withoutColour FileNameLink");
		String[] fname = new String[] {"ABC.mxf","xyz.mp3","10 minutes.mxf" };
		int flag = 0;
		int count1 = 0;
		for(WebElement fileName: afterSorting) {
			if(fileName.getText().equalsIgnoreCase(fname[count1])) {
				count1++;
				flag++;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : user can do sorting on basis of rating in all tasks page.",1,"EQ",flag, 3);
		
		
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0035.",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		MonitorTask.accessMonitorTask().AddRemoveColumnUsingXpath("Rating", 0);
     }


}
