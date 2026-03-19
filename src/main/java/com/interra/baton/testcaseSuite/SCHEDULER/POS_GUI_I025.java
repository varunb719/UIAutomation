package com.interra.baton.testcaseSuite.SCHEDULER;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.simple.JSONObject;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_I025 {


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
		attributeMap.put("SCENARIO","<Verify that Tasks get Cancelled which were in Queue "
				+ "when we delete the Registered Content Location.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I025");
		attributeMap.put("SVN_REVISION","63360");
	}

	public POS_GUI_I025(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I025.",	1);
		int exit = 0 ;
		if(exit == 0){
			return ;
		}
//		/ TODO : Check the do while loop.
		/** Scheduling a Task from Shared Location. */
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/MXFStreams/Disney_Israel","Material eXchange Format (MXF) Test Plan" ,"null");
		/** Delete the Content location */
		String [] contentLoc={SuiteUtility.accessSuiteUtility().getSharedStreamPath()};
		ContentLoc.accessContentLoc().deleteConLocation(contentLoc, 1);
		int flag=0;
		int index = 0;
		List<String> list = new ArrayList<String>();
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		Browser.getBrowserInstance().delay(5);
		MonitorTask.accessMonitorTask().adminAction("Delete All Completed Tasks");
		MonitorTask.accessMonitorTask().adminAction("Abort All Running Tasks");
		Browser.getBrowserInstance().delay(5);
		 list = new ArrayList<String>();
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		/*************************************/
		do{
			Browser.getBrowserInstance().delay(5);
			for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
				list.add(elem.getText());
				}
			/*************************************/
			int fileCount=0 ;
			int filecount1=0;
			index = 0;
			do{
				fileCount = 0 ;
				for (WebElement elem : ElementParser.accessParser().getListOfElements("img",
						ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
					try{
						 if(elem.getAttribute("src").contains("status_cancelled")){
									fileCount += 1 ;
									}
						 if(elem.getAttribute("src").contains("status_aborted")){
								filecount1 += 1 ;
								}
						}catch(Exception e){
							}
					}
				if((fileCount+filecount1) == list.size()){
					TLM.accessTLM().addReport("[Report:POS_GUI_I025] The Cancel Task in Recent Page is "+fileCount, 1, "EQ", 1,1);
					
				}else{
						TLM.accessTLM().addReport("[Report:POS_GUI_I025] The Cancel Task in Recent Page is "+fileCount, 1, "EQ", 0,1);
						}
				}while(fileCount != list.size());
			/***************************************************/
			SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
			for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
				try{
					if(elem.getAttribute("aria-label").equals("Go to next page")){
						if(elem.getAttribute("tabindex").equals("-1")){
							index= -1;
						}else{
							WebUtility.accessWebUtility().clickElement(elem);
							}
						}
					}catch(Exception e){
						}
				}
			}while(index >=0);
            
		
	}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_I025.",1);
		/** Register Shared Stream Content Location.   */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		File contentDirectory= new File(SuiteUtility.accessSuiteUtility().getSharedStreamPath());
		Vector SharedStream = new Vector();
		JSONObject obj = new JSONObject();
		obj.put("locName", "POS_GUI_I025_SharedLocation");
		obj.put("login", "batonQA".toString());
		obj.put("password", "B@70nQ@D#c17".toString());
		obj.put("location", contentDirectory.toString());
		SharedStream = new Vector();
		SharedStream.addElement("unc");
		SharedStream.addElement(obj.toJSONString());
		try{
			AdminBaton.execute("Setup.ContentLocations.registerContentLocation",SharedStream );
		}catch(Exception e){
				e.printStackTrace();
				}
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();

	}

}
