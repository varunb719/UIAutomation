package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class SF_A_616 {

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
						"<'Verify that if a file is scheduled manually, then 'N/A' is displayed for Smart folder Actions on recent Tasks page>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_616");
		attributeMap
				.put("SVN_REVISION",
						"68261");
	}

	public SF_A_616(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase 
	 * @throws IOException *
	 ************************/
	public final void executeTestcase() throws IOException {
		
		
		
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_616 ..... ",
		
						1);
		/**
		 * Schedule a File 
		 *
		 */
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/MXFStreams/Disney_Israel","Material eXchange Format (MXF) Test Plan" ,"null");
		
		
	       MonitorTask.accessMonitorTask().waitForTaskFinished();
	     /**
	      * Changing the setting of the configure column
	      * 
	      */
	       
	       TreeMap<String, ArrayList<String>> AddRemove = new TreeMap<String, ArrayList<String>>();
		     ArrayList<String> ColumnsToAdd = new ArrayList<String>();
		     ColumnsToAdd.add("Task Source");
		     AddRemove.put("ADD", ColumnsToAdd);
		     MonitorTask.accessMonitorTask().AddRemoveColumns(AddRemove, "apply");
		     
		     
		     int taskSource = -1;
			  for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
						ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
				  Table objTable = new Table(elem);
				  taskSource = objTable.getColIdxOfHeader("Task Source");
					if (taskSource > 0 )
						break;
			  }
			  List<String> list1= new ArrayList<String>();
		      	  List<WebElement> l= new ArrayList<WebElement>();
		      	  l=ElementParser.accessParser().getListOfElements("table",
							ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj());
			  for (WebElement elem : l){
	        Table objTable = new Table(elem);  
		        	for(WebElement ele : ElementParser.accessParser().getListOfElements("div",objTable.getCellInstance(0, taskSource))){
		        		if( ele.getText().equals("Manual")){
	                	this.objBrowser.objTLM.addReport(
	        	  				" [ REPORT | Smart Folder ] :'N/A' should be displayed for the file scheduled in the 'Actions' column......"
	        	  						 + " .. ", 1, "EQ", 1, 1);
	                	return;
	                }
			  }
			  }
	       
	       
	       
	     
			this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS :'N/A' should be displayed for the file scheduled in the 'Actions' column ......................"
	  						 + " .. ", 1, "EQ", 0, 1);
	}
		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_616 ..... ",
						1);
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
	
	}

}
