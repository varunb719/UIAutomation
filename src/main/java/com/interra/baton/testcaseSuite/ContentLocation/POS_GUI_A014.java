package com.interra.baton.testcaseSuite.ContentLocation;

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

public class POS_GUI_A014 {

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
		attributeMap.put("SCENARIO","<Verify that that Baton schedule one task if allowed core limit=1 is set even "
				+ "if Task Limit is more than 1 for registered content location.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_A014 , POS_GUI_A018 , POS_GUI_C011");
		attributeMap.put("SVN_REVISION","66567");
		attributeMap.put("Edition", "NotSL8");
	}

	public POS_GUI_A014 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTetcase ] : Execution initiated for POS_GUI_A014.",1);
		
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		if(true)
			return;
		/**  Register a location with 4 as Task Limit.  */
		String Path = SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath();
		map = new TreeMap<String, String>();
		map.put("Location *", Path + "\\GXF");
		map.put("Login", "batonQA");
		map.put("Password", "B@70nQ@D#c17");
		map.put("Task Limit", "5");
		ContentLoc.accessContentLoc().registerContentLoaction("UNC/CIFS/Samba",map, 1);
		Browser.getBrowserInstance().delay(5);
		
		/** Edit Content Location. */
		TreeMap<String,TreeMap<String,String>> outermap= new TreeMap<String, TreeMap<String,String>>();
        TreeMap < String, String> innermap =new TreeMap<String,String>();
        innermap.put("Task Limit", "4");
        innermap.put("Password", "B@70nQ@D#c17");
		outermap.put(map.get("Location *"), innermap);
		ContentLoc.accessContentLoc().editContentLocationDetails(outermap);
		
		String msgDeleteALLTemplate = null;
	    msgDeleteALLTemplate = SuiteUtility.accessSuiteUtility().getToasterMessage();
	    if(msgDeleteALLTemplate.contains("Location data updated successfully."))
	    	TLM.accessTLM().addReport("[REPORT | Testcase] : user can change the task limit of already registered content location.",1,"EQ",1, 1);
	    else
	    	TLM.accessTLM().addReport("[REPORT | Testcase] : user can change the task limit of already registered content location." 
	    + msgDeleteALLTemplate,1,"EQ",0, 1);
		
		/**  Change checker Allowed cores to 1. */
		HashMap<String,HashMap<String , String>> checkerCoreMap = new HashMap<String,HashMap<String , String>>();
		HashMap<String , String> checkerCore1 = new HashMap<String , String>();
		checkerCore1.put("Allocated Cores", "1");
		checkerCore1.put("Cores per Task", "1");
		checkerCoreMap.put(Localchecker,checkerCore1 );
		Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
		
		/**  Schedule a folder. */
		Folders.accessFolders().scheduleTask( Path + "\\GXF\\Foxtel","General eXchange Format (GXF) Test Plan" ,"null");
		
		/**  Validation : Go progress page and check number of files. */
		Browser.getBrowserInstance().delay(20);
		MonitorTask.accessMonitorTask().gotoSelectedTaskPages("Tasks in Progress");
		
		Browser.getBrowserInstance().delay(2);
		
		int FileCol = -1;
		List<String> list = new ArrayList<String>();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			Table objTable = new Table(elem);
			FileCol = objTable.getColIdxOfHeader("File");
			if (FileCol > 0)
				break;
		}
		
		for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			Table objTable = new Table(elemObj);
			try {
				list.add(objTable.getCellInstance(0, FileCol).getText()); 
				}catch(Exception e){}
		}
		
		list.remove(0);
		
		System.out.println(list.size());
		if(list.size() == 1){
			TLM.accessTLM().addReport("[REPORT | Testcase] : Baton schedule only one task.",1,"EQ",1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | Testcase] : Baton schedule only one task.",1,"EQ",0, 1);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_A014.",1);
		// Delete The Local Content location
		String [] contentLoc={map.get("Location *")};
		ContentLoc.accessContentLoc().deleteConLocation(contentLoc, 1);
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
	}

}
