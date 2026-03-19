package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_F_007 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify user is not able to provide Move/Delete action in post qc default action of smart folder if Process action is already provided in pre-qc filter.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_F_007");
		attributeMap.put("SVN_REVISION", "72734");
	}

	public SF_F_007(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_F_007 ..... ",

				1);

		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_2";
		String movelocation = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/play_1";

		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Name", new String[] { "Virtual_SF_07" });
		map.put("Description", new String[] { "Virtual Smart Folder" });
		SmartFolder.accessSmartFolder().CreateVirtualSmartFolder(map);
		

		map = new TreeMap<String, String[]>();
		map.put("Path", new String[] { path });
		map.put("Name:", new String[] { "SmartFolderAutomation" });
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);

		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innemap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> innemap4 = new TreeMap<String, String[]>();

		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap1.put("Process", new String[] { "Virtual_SF_07" });
		outermap.put("Perform these actions:", inneMap1);
		SmartFolder.accessSmartFolder().addPrePostDefaultAction(outermap, path, "Pre QC");

		outermap = new TreeMap<String, TreeMap<String, String[]>>();

		inneMap1 = new TreeMap<String, String[]>();
	
		inneMap1.put("Move", new String[] { movelocation });
		outermap.put("Perform these actions:", inneMap1);
		SmartFolder.accessSmartFolder().addPrePostDefaultAction(outermap, path, "Post QC");
		
		int flag =0;
		
		flag = SuiteUtility.accessSuiteUtility().verifyToastContent("Could not add default actions.");
		
		
		
		inneMap1 = new TreeMap<String, String[]>();
		
		inneMap1.put("Delete", new String[] {  });
		outermap.put("Perform these actions:", inneMap1);
		SmartFolder.accessSmartFolder().addPrePostDefaultAction(outermap, path, "Post QC");
		
		
		if(SuiteUtility.accessSuiteUtility().verifyToastContent("Could not add default actions.")==1){
			flag++;	
			}
		this.objBrowser.objTLM.addReport(
  				" [ REPORT | Smart Folder ] :MESS :user is not able to provide Move/Delete action in post qc default action of smart folder if Process action is already provided in pre-qc filter..."
  						 + " .. ", 1, "EQ", flag, 2);
		}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_F_007..... ", 1);
		/** Delete Task. */

		try {
			SmartFolder.accessSmartFolder().DeleteAllSmartFolder();

		} catch (Exception e) {

		}
		SmartFolder.accessSmartFolder().deleteVirtualSmartFolder("Virtual_SF_07");
	}
}
