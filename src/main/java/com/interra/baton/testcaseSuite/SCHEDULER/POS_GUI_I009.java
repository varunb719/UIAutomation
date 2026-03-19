package com.interra.baton.testcaseSuite.SCHEDULER;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_I009 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private XmlRpcClient AdminBaton;
	private String ipPort1 = null;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Win Only: Verify that application does not crashes on scheduling the files if we rename a valid streams into some Mac specific character.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I009");
		attributeMap.put("SVN_REVISION","72999");
	}

	public POS_GUI_I009(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I009 ..... ",1);
		
		
		try{
			Home.accessHome().batonLogin("admin","admin", 1);
		}
		catch(Exception e){
			TLM.accessTLM().addReport("Baton is login state",1);
		}
		
		
		/** Copy file in FTP location.*/
		String SharedPath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		String FTPpath = SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation()+"/WatchDump/watch_2";
		SuiteUtility.accessSuiteUtility().directorycontentcopy(SharedPath+"/MXFStreams/10TV", FTPpath);
		
		
		File file = new File(FTPpath + "/V000986.mxf") ;
		File file2 = new File(FTPpath + "/{}][.264.mxf");
		/** If folder contains file with mac character delete it.*/
		if(file2.exists())
		{
			file2.delete();
		}
		
		/** Rename copied file with mac characters.*/
		if(file.isFile()){
			file.renameTo(file2);
		}

		/** Schedule a file with FTP.*/
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getFTPLocation() + "WatchDump/watch_2/{}][.264.mxf", 
				"Material eXchange Format (MXF) Test Plan" ,"null");
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File name with MAC specific characters in Windows has been scheduled successfully..... ",1);
		
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		/** Open VR of file with MAC characters.*/
		Map<String, ArrayList<String>> data = VerificationReport.accessVerificationReport().openVRInNewWindow("{}][.264.mxf");
		
		int vr_open = 0;
		if(!(data.isEmpty()))
		{
			vr_open++;
		}
		
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Verification report has been opened successfully for file name with MAC specific characters in Windows. .. ",1,"EQ",vr_open, 1);
		
	}
	

	
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_I009.",1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
//		try{
//			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
//			}catch(Exception e){
//				e.printStackTrace();
//				}
//		/Delete The Local Content location
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation()+"/WatchDump/watch_1");
	}

}
