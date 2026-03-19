package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.SmartFolderOR;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_F_041 {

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
				"Verify that a virtual smart folder cannot  refer to itself through Process operation.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "SF_F_041");
		attributeMap.put("SVN_REVISION", "72734");
	}

	public SF_F_041(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_F_041 ..... ",

				1);

		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_3";

		/**
		 * Adding the Pre QC condition
		 */
		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map = new TreeMap<String, String[]>();
		map.put("Name", new String[] { "Virtual1" });
		map.put("Description", new String[] { "Virtual Smart Folder" });
		SmartFolder.accessSmartFolder().CreateVirtualSmartFolder(map);

		map = new TreeMap<String, String[]>();
		map.put("Name", new String[] { "Virtual2" });
		map.put("Description", new String[] { "Virtual Smart Folder" });
		SmartFolder.accessSmartFolder().CreateVirtualSmartFolder(map);

		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innemap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> innemap4 = new TreeMap<String, String[]>();

		this.objBrowser.setAPIStepMark(41);

		innemap4.put("NameVirtualSF", new String[] { "Virtual1" });
		outermap.put("VirtualSmartFolder", innemap4);
		innemap.put("Filter Name", new String[] { "PREQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] { "File Name", "matches", "*.*" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Process", new String[] { "Virtual2" });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");

		
		WebUtility.accessWebUtility().clickElement(SmartFolderOR.getDisplayedElement("OVERSELECT"));
		
		String xpath1 = "//div[@class='checkboxes']//label[text()='Virtual2']";
		String xpath2 = "//div[@class='checkboxes']//label[text()='Virtual1']";
		
		if(objBrowser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath1)).isDisplayed()==true && objBrowser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath2)).size()==0){
			
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : virtual smart folder cannot refer to its own", 1, "EQ",1, 1);
			
		}
		
		else{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : vritual smart folder cannot refer to its own", 1, "EQ",0, 1);
		}
		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_F_041..... ", 1);
		/** Delete Task. */

		SmartFolder.accessSmartFolder().deleteVirtualSmartFolder("Virtual1");
		SmartFolder.accessSmartFolder().deleteVirtualSmartFolder("Virtual2");
	}
}
