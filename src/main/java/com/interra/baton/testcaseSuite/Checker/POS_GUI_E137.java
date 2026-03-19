package com.interra.baton.testcaseSuite.Checker;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_E137 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that, on scheduling the stream overFTP location, "
				+ "a file transfer time is logged inside monitorlog.txt>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_E137");
		attributeMap.put("SVN_REVISION", "64587");
	}

	public POS_GUI_E137 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_E137.",1);
		// Clean Project Directory.
		String oldDir = "C:" + File.separator + "Baton"  + File.separator + "projects";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(oldDir);
		String schedulepath = SuiteUtility.accessSuiteUtility().getFTPLocation()+"WatchDump" + "/watch_1";
        String watchpath1 = SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation()+ File.separator + "WatchDump" + File.separator + "watch_1";
		String source = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() +
		File.separator + "Baton Regression" + File.separator + "Oliver_Data" 
		+ File.separator + "Data2" + File.separator + "LargeStreams" + File.separator 
		+ "Audio" + File.separator + "300Movie_48k_stereo_61mins.wav";
		SuiteUtility.accessSuiteUtility().filecopy(source, watchpath1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(schedulepath + File.separator +"300Movie_48k_stereo_61mins.wav");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		/** Wait for task finished.**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/** Get file name and call.*/
		int result = 0;
		String path = "";
		File file1 = new File(oldDir);
		if(file1.isDirectory()){
			outer: for(String name : file1.list()){
				if(name.contains("300Movie_48k_stereo_61mins")){
					path = oldDir + File.separator + name;
					BufferedReader br = null;
					try{
						String sCurrentLine;
						br = new BufferedReader(new FileReader(path + File.separator +"monitorlog.txt" ));
						while ((sCurrentLine = br.readLine()) != null) { 
							System.out.println(sCurrentLine);
							if(sCurrentLine.contains("Progress: 100") || 
									sCurrentLine.contains("transfer amount:")){  
								result ++;
								if(result >2)
									break outer;
							}
						}
					} catch (IOException e) {
						e.printStackTrace();
					}
				}
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : a file transfer time is logged inside monitorlog.txt. Result  : " + result,1,"EQ",result>2?1:0, 1);
		
		}		
		
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_E137.", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		String path = SuiteUtility.accessSuiteUtility().getFTPLocation()+"WatchDump"  + "/watch_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		
	}

}
