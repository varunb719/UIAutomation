package com.interra.baton.testcaseSuite.Dashboard;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

import com.interra.baton.library.appSpecificLib.Dashboard;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AN164 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	int HTTP ;
	int TCP ;
	int UDP ;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify  URL added to Baton health page alerts:A smart folder is not accessible: folder page");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AN164");
		attributeMap.put("SVN_REVISION","73889");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_AN164(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AN164 ..... ",1);
		
		
		/**
		 * Register Smart Folder
		 *
		 */
	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
	    String dest = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1_1";
	    AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector SharedStream = new Vector();
		SharedStream.addElement(path);
		try {
			Object s = AdminBaton.execute("Planner.SmartFolders.register", SharedStream);

		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
			return;
		}

		// Getting the smart folder id
		TreeMap<String, String> smartfolderid = new TreeMap<String, String>();
		smartfolderid = SmartFolder.accessSmartFolder().smartFolderID();
		System.out.println("The value of the id id " + smartfolderid.get("id"));

		ArrayList<String> list = new ArrayList<String>();
		list.add("J2CVideo");
		JSONObject obj = new JSONObject();
		JSONObject array = new JSONObject();
		array.put("operator", "is_in");
		array.put("left", "video_format");
		array.put("right", list);

		JSONArray ja = new JSONArray();
		ja.add(array);

		JSONObject param1 = new JSONObject();
		param1.put("coresPerTask", "4");
		param1.put("priority", "high");
		param1.put("testplan",  "Global Test Plan");

		JSONObject action = new JSONObject();
		action.put("params", param1);
		action.put("type", "qc");

		JSONArray actionarray = new JSONArray();
		actionarray.add(action);

		JSONObject main = new JSONObject();

		main.put("name", "PreQC_J2C");
		main.put("match", "all");
		main.put("criteria", ja);
		main.put("actions", actionarray);
		main.put("alerts", new JSONArray());

		Vector<String> filteradd = new Vector<String>();
		filteradd.add(smartfolderid.get("id"));
		filteradd.add(main.toJSONString());
		try {
			AdminBaton.execute("Planner.SmartFolders.addPreQCFilter", filteradd);

		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}

		list = new ArrayList<String>();
		list.add("J2CVideo");
		obj = new JSONObject();
		array = new JSONObject();
		array.put("operator", "is_in");
		array.put("left", "video_format");
		array.put("right", list);

		ja = new JSONArray();
		ja.add(array);
		param1 = new JSONObject();
//		param1.put("convention", "%FileName%.%FileExt%");
//		param1.put("destination", path);
		action = new JSONObject();
		action.put("params", param1);
		action.put("type", "delete");
		// To add copy report action

		actionarray = new JSONArray();
		actionarray.add(action);
		main = new JSONObject();
		main.put("name", "PostQC_J2CVideo");
		main.put("match", "any");
		main.put("criteria", ja);
		main.put("actions", actionarray);
		main.put("alerts", new JSONArray());

		filteradd = new Vector<String>();
		filteradd.add(smartfolderid.get("id"));
		filteradd.add(main.toJSONString());

		try {
			AdminBaton.execute("Planner.SmartFolders.addPostQCFilter", filteradd);

		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
		
		/*
		 * Now resume watching
		 */
		
		Vector<Object> v= new Vector<Object>();
		v.add(smartfolderid.get("id"));
		v.add(true);
		try{
			AdminBaton.execute("Planner.SmartFolders.resumeWatchingByID",v );
					
		}catch(Exception e){
			System.out.println(e.getMessage());
				e.printStackTrace();
				}	
//	    --------------------------------
	    
	    
		
		Browser.getBrowserInstance().delay(60);
		/** Rename the file in unicode. **/
		File oldName = new File(path);
		File newName  = new File(dest);
		if(oldName.renameTo(newName)) {
			System.out.println("renamed");
			} else {
				System.out.println("Error");
				}
				
		
		//Verify the alert
		Browser.getBrowserInstance().delay(120);
		Dashboard.accessDashBoards().goToBatonHealthPage("Baton Alerts");
		int count = 0;
//		outer : for(int i = 0; i<=10;i++){
//			ElementParser parser = ElementParser.accessParser().processElementAsForm("BATONHEALTH_SYSTEMALERT");
//			WebElement elem = parser.getElementObj();
//			for(WebElement elements : ElementParser.accessParser().getListOfElements("div", elem)){
//				System.out.println(elements.getText());
//				if(elements.getText().contains("Smart Folder inaccessible") && elements.getAttribute("title")!=null && elements.getAttribute("title").contains("watch_1")){
//					count++;
//					break outer;
//				}
//			}
//			Browser.getBrowserInstance().delay(20);
//			WebUtility.accessWebUtility().refreshBrowser();
//		}
		Browser.getBrowserInstance().delay(2);
		ArrayList<String> list1 = Dashboard.accessDashBoards().gettextfromSystemHealthSummary("System Alerts");	
		Browser.getBrowserInstance().delay(3);
		for (String str : list1) {
			if (str.contains("Unable to scan") && str.contains("watch_1")&& str.contains("Click here to rectify the problem")) {
				count = 1;
				break;
			}
		}
		
		
		this.objBrowser.objTLM.addReport("System Alert is coming when smart folder is made inaccessible by changing name",1,"EQ", count, 1);
	
	}
		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for POS_GUI_AN164 ..... ",
						1);
		try{
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
			
		}
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
	    String dest = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1_1";
		File newName = new File(path);
		File oldName  = new File(dest);
		if(oldName.renameTo(newName)) {
			System.out.println("renamed");
			} else {
				System.out.println("Error");
				}
	}

}
