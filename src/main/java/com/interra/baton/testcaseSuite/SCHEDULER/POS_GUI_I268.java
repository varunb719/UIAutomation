package com.interra.baton.testcaseSuite.SCHEDULER;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_I268 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<'Verify that the log for NAES2HF is not dumped in the checker project folder if it is ignored.>");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I268");
		attributeMap.put("SVN_REVISION","70947");
	}

	public POS_GUI_I268(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I268.",1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
//		/ Clean Project Directory. 
		String oldDir = "C:/Baton/projects";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(oldDir);
		/** Import Testplan. **/
		String Path = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "batonDump" 
		+ File.separator + "TestPlan" + File.separator + "POS_GUI_I268 Testplan for Nielsen Watermarks ignore NAES2HF.xml";
		try{
			SuiteUtility.accessSuiteUtility().importSingleTestPlan(Path);
			}catch(Exception e){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Testplan not get import. Reason : " + e.getMessage(),1,"EQ",0, 1);
				return;
			}
		Browser.getBrowserInstance().delay(10);
		/*** Getting the Size of the File from the Explore Page  */
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedBackupCustomerStreamPath() 
				+ "/Baton/Baton Customer/JIRA/Extreme Reach/BTN-16571/ERTESTNWMSD1291ER.mpg","POS_GUI_I268 Testplan for Nielsen Watermarks ignore NAES2HF" ,"Normal");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		File file1 = new File(oldDir);
		if(file1.isDirectory()){
			for(String name : file1.list()){
				if(name.contains("ERTESTNWMSD1291ER")){
					File innerfile = new File(oldDir +"/" +name);
					if(innerfile.isDirectory()){
						for(String Iname : innerfile.list()){
							if(Iname.contains("192_0")){
								File reqfile = new File(oldDir +"/" +name + "/" + Iname);
								if(reqfile.isDirectory()){
									for(String rname : reqfile.list()){
										if(rname.equals("ch0.N2F.txt")){
											this.objBrowser.objTLM.addReport(" [ REPORT | Scheduler ] : NAES2HF is dumped in the checker project folder", 1, "EQ", 0, 1);
											return;
											}
										}
									}
								}
							}
						}
					}
				}
			}
		this.objBrowser.objTLM.addReport(" [ REPORT | Scheduler ] : NAES2HF is dumped in the checker project folder", 1, "EQ", 1, 1);
		}
	
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_I268.",1);
		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("POS_GUI_I268 Testplan for Nielsen Watermarks ignore NAES2HF");
	}	
}
