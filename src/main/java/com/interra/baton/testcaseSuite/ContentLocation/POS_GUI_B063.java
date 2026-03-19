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
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_B063 {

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
		attributeMap.put("SCENARIO","<Verify that when FTP content location is registered as Seachange BML server with "
				+ "Backward Slash in login then inside folders of this FTP content location can be accessed>");
		attributeMap.put("JIRA_ID", "BTN-25015");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_B063");
		attributeMap.put("SVN_REVISION","66567");
	}

	public POS_GUI_B063 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_B063.",1);
		
		/**  Update a FTP location to Seachange BML*/
		String IP = SuiteUtility.accessSuiteUtility().getFTPIPAddress();
		map = new TreeMap<String, String>();
		map.put("Address *", "ftp://btngui@" +IP);
		Browser.getBrowserInstance().delay(5);
		
		/** Edit Content Location. */
		TreeMap<String,TreeMap<String,String>> outermap= new TreeMap<String, TreeMap<String,String>>();
        TreeMap < String, String> innermap =new TreeMap<String,String>();
        innermap.put("Server Type *", "SeachangeBML");
        innermap.put("Location Name *", "FTP seachange");
		outermap.put(map.get("Address *"), innermap);
		ContentLoc.accessContentLoc().editContentLocationDetails(outermap);
		
		/**  Profile a file FTP location. */
		String Path = SuiteUtility.accessSuiteUtility().getFTPLocation();
		Folders.accessFolders().profileTask(Path + "TestStreams/MP3" ,new String []{"abc.h264"});
		
		
		Profiler.accessProfiler().gotoProfiler();
		Browser.getBrowserInstance().delay(10);
		int fileName = -1;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
			Table objTable = new Table(elem);
			fileName = objTable.getColIdxOfHeader("File");
			if (fileName > 0 )
				break;
		}
		List<String> list1= new ArrayList<String>();
		List<WebElement> l= new ArrayList<WebElement>();
		l=ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj());
		for (WebElement elem : l){
			Table objTable = new Table(elem);  

			for(WebElement ele : objTable.getElementObjListOfCell(0, fileName) ){
				list1.add(ele.getText());
			}
		}

		list1.remove(0);
		list1 = SuiteUtility.accessSuiteUtility().removeDuplicates(list1);
		TLM.accessTLM().addReport(":LIST CONTENTS>>>>  " + list1.toString(), 1);

		if(list1.contains("abc.h264")){
			this.objBrowser.objTLM.addReport("STEP : streams should get scheduled properly...",0,"EQ",1,1);
		} else {
			this.objBrowser.objTLM.addReport("STEP : streams should get scheduled properly...",0,"EQ",0,1);
		}

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_B063.",1);
		
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}	
		
		/**  Update a FTP location to Standard*/
		String IP = SuiteUtility.accessSuiteUtility().getFTPIPAddress();
		map = new TreeMap<String, String>();
		map.put("Address *", IP);
		Browser.getBrowserInstance().delay(5);
		
		/** Edit Content Location. */
		TreeMap<String,TreeMap<String,String>> outermap= new TreeMap<String, TreeMap<String,String>>();
        TreeMap < String, String> innermap =new TreeMap<String,String>();
        innermap.put("Server Type *", "Standard");
        innermap.put("Location Name *", "FTP");
		outermap.put(map.get("Address *"), innermap);
		ContentLoc.accessContentLoc().editContentLocationDetails(outermap);
	}

}

