package com.interra.baton.testcaseSuite.ContentLocation;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver.SystemProperty;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_B047 {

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
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that user is able to add Solaris FTP Server as "
				+ "SeaChange BML FTP Server as FTP content location.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_B047");
		attributeMap.put("SVN_REVISION","66567");
	}
	/**  Checker stopped testcases. **/
	public POS_GUI_B047 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_B047.",1);
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_B022.",1);
//		if (SuiteUtility.accessSuiteUtility().executeCommand("net stop \"Baton Checker Server\"", "successfully"))
//			objBrowser.objTLM.addReport("STEP: Checker Server Stopped Successfully.", 0,"EQ",1,1);
//		else {
//			objBrowser.objTLM.addReport("STEP: Checker Server Stopped Successfully.", 0,"EQ",0,1);
//			return;
//		}
		
		String oldDir = "C:\\Baton\\projects";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(oldDir);
		Browser.getBrowserInstance().delay(40);
		
//		if (SuiteUtility.accessSuiteUtility().executeCommand("net start \"Baton Checker Server\"", "successfully")){
//			objBrowser.objTLM.addReport("STEP: Checker Server Started Successfully.", 0,"EQ",1,1);
//		}
//		else {
//			objBrowser.objTLM.addReport("STEP: Checker Server Started Successfully.", 0,"EQ",0,1);
//			return;
//		}
//		Browser.getBrowserInstance().delay(120);
		
		/**  Edit location .**/
		String IP = SuiteUtility.accessSuiteUtility().getFTPIPAddress();
		map = new TreeMap<String, String>();
		map.put("Address *", "ftp://btngui@"+IP);
		Browser.getBrowserInstance().delay(5);
		
		/** Edit Content Location. */
		TreeMap<String,TreeMap<String,String>> outermap= new TreeMap<String, TreeMap<String,String>>();
        TreeMap < String, String> innermap =new TreeMap<String,String>();
        innermap.put("Location Name *", "FTP Location");
        innermap.put("Server Type *", "SeachangeBML");
		outermap.put(map.get("Address *"), innermap);
		ContentLoc.accessContentLoc().editContentLocationDetails(outermap);
		
		
		Browser.getBrowserInstance().delay(5);
		// Clean Project Directory. 
		
		/**  Profile a file FTP location. */
		String Path = SuiteUtility.accessSuiteUtility().getFTPLocation();
		Folders.accessFolders().scheduleTask(Path + "TestStreams/LargeStream/LargeStream.264","General eXchange Format (GXF) Test Plan" ,"null");
		
		Browser.getBrowserInstance().delay(30);
		
		/** Validation : Check file in project folder. */  /**  Check Profile file on     ***/
		int flag = 0;
		File file1 = new File(oldDir);

		if (file1.isDirectory()) {
			for (String name : file1.list()) {
				System.out.println(name);
				if (name.contains("LargeStream")) {
					flag++;
				}
			}
		}
		this.objBrowser.objTLM.addReport(" [ REPORT | TestCases ] : Current default project folder working properly.", 1, "EQ",flag, 1);
	
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_B047.",1);
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		
	}

}
