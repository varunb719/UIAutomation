package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_713 {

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
		attributeMap
				.put("SCENARIO",
						"Verify on one content location: Verify that error when Path of smart folder provided while copying is same as the smart folder being copied.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_713");
		attributeMap
				.put("SVN_REVISION",
						"76602");
	}

	public SF_A_713(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_713 ..... ",
		
						1);
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/quar_2";
		AdminBaton=SuiteUtility.accessSuiteUtility().GetBatonObject("admin","admin");
		Vector vecot= new Vector();
		vecot.add(path);
		try{
			AdminBaton.execute("Planner.SmartFolders.register", vecot);	
			}
			catch(Exception e){
			}
		
		//Now clone the the first Smart folder 
		TreeMap<String,String> map= new TreeMap<String,String>();
		map.put("Description:","This is the value under ");
		map.put("Select folder:",path);
		map.put("Name:","Testing");
		SmartFolder.accessSmartFolder().cloneSmartFolder(map, path);
		int flag;
		
		flag = SuiteUtility.accessSuiteUtility().verifyToastContent("Folder already registered as Smart Folder");
		
			 this.objBrowser.objTLM
				.addReport(" [Report::SmartFolder] :MESS: Error should be displayed in toaster as: 'Folder already registered as Smart Folder'................", 1,"EQ",flag,1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_713 ..... ",
						1);
		try{
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
			
		}
	}
}
