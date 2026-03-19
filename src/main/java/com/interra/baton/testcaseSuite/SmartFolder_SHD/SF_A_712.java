package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_712 {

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
						"<Verify the error when the name of smart folder spcified while copying as already registered as Smart folder....>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_712");
		attributeMap
				.put("SVN_REVISION",
						"76602");
	}

	public SF_A_712(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_712 ..... ",
		
						1);
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/quar_2";
		String path1=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
		AdminBaton=SuiteUtility.accessSuiteUtility().GetBatonObject("admin","admin");
		Vector vecot= new Vector();
		vecot.add(path);
		try{
			AdminBaton.execute("Planner.SmartFolders.register", vecot);	
			}
			catch(Exception e){
			}
		
		vecot= new Vector();
		vecot.add(path1);
		try{
			AdminBaton.execute("Planner.SmartFolders.register", vecot);	
			}
			catch(Exception e){
			}

		//Now clone the the first Smart folder 
		TreeMap<String,String> map= new TreeMap<String,String>();
		map.put("Description:","This is the value under ");
		map.put("Select folder:",path1);
		map.put("Name:","quar_2");
		SmartFolder.accessSmartFolder().cloneSmartFolder(map, path);
		String s= SuiteUtility.accessSuiteUtility().getToasterMessage();
		int flag=0;
		System.out.println("The Value of the string is   "+s);
		if(s.equals("Folder already registered as Smart Folder")){
        flag=1;			
		}
		
		
			 this.objBrowser.objTLM
				.addReport(" [Report::SmartFolder] :MESS: Error should be displayed in toaster as:'Smart Folder with same name already exists'.................", 1,"EQ",flag,1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_712 ..... ",
						1);
		try{
		SmartFolder.accessSmartFolder().deleteSmartFolder();
		}
		catch(Exception e){
			
		}
	}
}
