package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.simple.JSONObject;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class SF_A_745 {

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
						"<Verify that inaccessible, Smart Folder with no filter and suspended Smart Folders can be deleted>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_A_745");
		attributeMap
				.put("SVN_REVISION",
						"76602");
	}

	public SF_A_745(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_745 ..... ",
		
						1);
		
		/**
		 * Registered a  Location 
		 */
		String location = SuiteUtility.accessSuiteUtility().getSecondFTPIPAddress();
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin",
				"admin");
		//  \\192.168.4.47\BackwardCompatibility\WatchDump\play_1
		
		File contentDirectory= new File(SuiteUtility.accessSuiteUtility().getSharedStreamPath());
		Vector SharedStream = new Vector();
		JSONObject obj = new JSONObject();
		obj.put("locName", "SF_A_745_SharedLocation");
		obj.put("login", "media".toString());
		obj.put("password", "CMmzG^t6HUhw".toString());
		obj.put("location", "\\\\"+location+"\\BatonGuiAutomation_SHARED\\BatonDump\\WatchDump\\watch_3");
		SharedStream = new Vector();
		SharedStream.addElement("unc");
		SharedStream.addElement(obj.toJSONString());
		try{
			AdminBaton.execute("Setup.ContentLocations.registerContentLocation",SharedStream );
		}catch(Exception e){
				e.printStackTrace();
				}
		
		String path="\\\\"+location+"\\BatonGuiAutomation_SHARED\\BatonDump\\WatchDump\\watch_3";
		String path1=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
		String path2=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		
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

		vecot= new Vector();
		vecot.add(path2);
		try{
			AdminBaton.execute("Planner.SmartFolders.register", vecot);	
			}
			catch(Exception e){
			}

		/**
		 * Delete the Content Locatoion
		 */
		
		String[] contentLocArr={path};
		ContentLoc.accessContentLoc().disableConLocation(contentLocArr, 1);
		
		/**
		 * Delete one Smart Folder form the Front End 
		 */
		
		int flag=1;
		String smartfolderpath[]={path,path1,path2};
		SmartFolder.accessSmartFolder().deleteSmartFolder(smartfolderpath, 1);
		SmartFolder.accessSmartFolder().gotoSmartFolderPage();
		Browser.getBrowserInstance().delay(5);
		for (WebElement element : ElementParser.accessParser()
				.getListOfElements(
						"div",
						ElementParser.accessParser()
								.processElementAsForm("CENTER_FORM")
								.getElementObj())) {
			if (element.getText().trim().equals("No Smart Folder registered.")) {
               flag=0;
               break;
			}
		}
		
			 this.objBrowser.objTLM
				.addReport(" [Report::SmartFolder] :MESS: The inaccessible, Smart Folder with no filter and suspended Smart Folders has beeen deleted successfully...............", 1,"EQ",flag,0);
	
				ContentLoc.accessContentLoc().deleteConLocation(contentLocArr, 1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_745 ..... ", 1);	
	}
}
