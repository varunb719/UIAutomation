package com.interra.baton.testcaseSuite.SCHEDULER;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.google.common.collect.Multimap;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_I018 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	/**
	 * TODO Case for this test case
	 */
	
	
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<'Verify that Baton remove the project file once the file has" + " been aborted in Baton which was schedule from FTP content location.>");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I018");
		attributeMap.put("SVN_REVISION","64587");
	}

	public POS_GUI_I018(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I018.",	1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		/** Clean Project Directory. */
        String oldDir = "C:/Baton/projects";
        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(oldDir); 
        
		List<String> list= new ArrayList<String>();
		File first = new File("C:/Baton/projects");
		System.out.println(first);
		list = SuiteUtility.accessSuiteUtility().searchFiles(new File("C:/Baton/projects"), "(.*)", "pattern");
		System.out.println(list);
		/** Now Schedule File */
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getFTPLocation()
				+"TestStreams/LargeStream/296163103.gxf","General eXchange Format (GXF) Test Plan" ,"null");
		Browser.getBrowserInstance().delay(60);
		/**Checking for Project File */
		list = SuiteUtility.accessSuiteUtility().searchFiles(new File("C:/Baton/projects"), "(.*)", "pattern");
		this.objBrowser.objTLM.addReport(
  				" [ REPORT | Testcase ] :MESS : Baton remove the project file once the file has been aborted in Baton which was schedule from FTP content location......................"
  						 + " .. ", 1);
		MonitorTask.accessMonitorTask().adminAction("Abort All Running Tasks");
		Browser.getBrowserInstance().delay(120);
		int count = 0;
		int flag=0;
		while(count<30){
			List<String> scriptpath= new ArrayList<String>();
			scriptpath=SuiteUtility.accessSuiteUtility().searchFiles(new File(oldDir),"(.*)", "pattern");
			this.objBrowser.objTLM.addReport("[ REPORT | Testcase] : Files Present : " + scriptpath , 1);
			if(!scriptpath.toString().contains("296163103.gxf")){
				this.objBrowser.objTLM.addReport("[ REPORT | Testcase] :MESS : Baton remove the project file once the file has been "
						+ "aborted in Baton which was schedule from FTP content location.", 1, "EQ", 1, 1);
				flag=1;
				break;
				}
			else{
				count+=1;
				Browser.getBrowserInstance().delay(10);
				}
			}
		this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] :MESS : Baton remove the project file once the file has "
				+ "been aborted in Baton which was schedule from FTP content location.", 1, "EQ", flag, 1);
	}

	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_I018",1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}

}
