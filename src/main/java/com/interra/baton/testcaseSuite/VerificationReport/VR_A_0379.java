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
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_A_0379 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Check that if there is a logo in the file over a black frame "
				+ "it is not reported as a black frame if the file is unicode>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0379,VR_C_0018");
		attributeMap.put("SVN_REVISION","72848");	
	}
	public VR_A_0379 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_A_0379.",1);
		String Path = SuiteUtility.accessSuiteUtility().getSharedBackupCustomerStreamPath() 
				+ "/Baton/Baton Customer/JIRA/Interra-DMG/BTN-9258";
		String Location = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_1";
		/** Copy file. **/
		SuiteUtility.accessSuiteUtility().directorycontentcopy(Path, Location);
		/** Rename file. **/
		File file1 = new File(SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_1/black.mpg");
		if(file1.isFile()){
			File file2 = new File(SuiteUtility.accessSuiteUtility().getSharedLocationPath() 
					+ "/BatonDump/WatchDump/watch_1/뮻호뮻호.mpg");
			if(file1.renameTo(file2)){
				System.out.println("File renamed properly. ");
			} else {
				System.out.println("File not renamed properly. ");
			}
		}
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedLocationPath() 
				+ "/BatonDump/WatchDump/watch_1/뮻호뮻호.mpg", "Global Test Plan With all check enable", "null");
		/** Wait for task finished.**/                             
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/** Open VR. **/
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("뮻호뮻호.mpg");
		/** Validate the data. **/
		HashMap<String,HashMap<String,HashMap<String,String>>> data = VerificationReport.accessVerificationReport().getAllErrors();
		/**  **/
		System.out.println(data); 
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Data : "+data,1);
		
		for( String outerkey : data.keySet()){
			for( String innerkey : data.get(outerkey).keySet()){
				if(data.get(outerkey).get(innerkey).get("description").contains("black frame")){
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : if there is a logo in the file over a black frame "
				+ "it is not reported as a black frame if the file is unicode.",1,"EQ",0, 1);
					return;
				}
			}
		}
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : if there is a logo in the file over a black frame "
				+ "it is not reported as a black frame if the file is unicode.",1,"EQ",1, 1);
		
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0379.",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		String Location = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(Location);
		
     }
}

