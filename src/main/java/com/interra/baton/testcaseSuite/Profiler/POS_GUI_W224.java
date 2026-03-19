package com.interra.baton.testcaseSuite.Profiler;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_W224 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	private String name=null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Check that MVC files are profiled properly and used 64 bit exe.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W224");
		attributeMap.put("SVN_REVISION","68324");
	}

	public POS_GUI_W224 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W224.",1);
		// Clean Project Directory. 
		String oldDir = null;
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform()=="Win"){
			oldDir = "C:\\Baton\\projects";
		}else{
			oldDir = "/Applications/Baton/batonSites/CheckerServer/projects";
		}
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(oldDir);
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		/************* Profile a file. *******************/
		Folders.accessFolders().profileTask(Path + "/MVCBitstreams/MVC_Inside_TPT/Panasonic/00001.MTS",new String []{"ALL"});
		Profiler.accessProfiler().gotoProfiler();
		Profiler.accessProfiler().waitForTaskFinished();
		int result = 0;
		String path = "";
		File file1 = new File(oldDir);
		if(file1.isDirectory()){
			for(String name : file1.list()){
				if(name.contains("00001_MTS")){
					path = oldDir + "/" + name;
					BufferedReader br = null;
					try{
						String sCurrentLine;
						br = new BufferedReader(new FileReader(path + "/log.txt" ));
						while ((sCurrentLine = br.readLine()) != null) { 
							if(sCurrentLine.contains("C:\\Baton\\Bin\\Win64\\CheckerApplication.exe")||
									sCurrentLine.contains("Applications/Baton/batonSites/Bin/Win64/CheckerApplication.exe")){  
								result = 1;
								break;
							}
						}
					} catch (IOException e) {
						e.printStackTrace();
					}
				}
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : MVC files are profiled properly and used 64 bit exe.",1,"EQ",result, 1);
		Profiler.accessProfiler().gotoProfiler();
		ArrayList<String> list= new ArrayList<String>();
		list.add("00001.MTS");
		Profiler.accessProfiler().generateProfiledTestPlan(list,"Testplan224");
		/************* Open TestPlan. *******************/
		Testplan.accessTestplan().openTestplan("Testplan224");
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W224.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Testplan224");
	}
}
