package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class SF_A_380 {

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
						"<Verify that Task Source column is available for stream scheudled through Smart folder in  Task in Queue page.''.....>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_380,SF_A_381");
		attributeMap
				.put("SVN_REVISION",
						"73054");
		attributeMap.put("Edition", "NotStandard");
	}

	public SF_A_380(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_380 ..... ",
		
						1);

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Setup.Checkers.removeAll", new Vector());
		}
		catch(Exception e){
			System.out.println("No checker is registered");
		}
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		
		
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
//		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		
		/**
		 * Change the Smart folder to Advance mode
		 */
//	    //SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);
	    /**
	     * Adding the Pre QC condition
	     */
		  TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
		  innemap.put("Filter Name", new String[]{"PREQC"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"Audio Test Plan"});
		  outermap.put("Perform this action", inneMap2);
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  
		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MXFStreams/2232.mxf", path);
		 ArrayList<String> list=new ArrayList<String>();
		  list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
	     list.clear();
	     list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	       if(list.size()==1  && list.contains("2232.mxf")){
	        	 this.objBrowser.objTLM
	     		.addReport("MESS :Baton schedule correct files from the Smart Folder. . ..", 1,"EQ",1,1);
	        	 
	        }
	       else{
	       this.objBrowser.objTLM
   		.addReport("MESS :Baton schedule correct files from the Smart Folder. .." + list, 1,"EQ",0,1);
	       
	       return;
	       }
	       
	       //Now move to Task in queue page
	       
	       MonitorTask.accessMonitorTask().selectoptionfromTaskDropDown("Tasks in Queue");
	       TreeMap<String, ArrayList<String>> AddRemove = new TreeMap<String, ArrayList<String>>();
	       ArrayList<String> ColumnsToAdd = new ArrayList<String>();
	       ColumnsToAdd.add("Task Source");
	       AddRemove.put("ADD", ColumnsToAdd);
	       MonitorTask.accessMonitorTask().AddRemoveColumns(AddRemove, "apply");
	       
	       int Cores = -1;
	       int FileCol=-1;
	       int reportflag=0;
	       for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
	       		ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
	       	Table objTable = new Table(elem);
	       	FileCol = objTable.getColIdxOfHeader("File");
	       	Cores = objTable.getColIdxOfHeader("Task Source");
	       	if (Cores > 0)
	       		break;
	       }

	       for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
	       		ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
	       	Table objTable = new Table(elemObj);
	       	try {
	       		if(objTable.getCellInstance(0, FileCol).getText().equals("2232.mxf") &&objTable.getCellInstance(0, Cores).getText().equals("Smart Folder") ){
	       			reportflag=1;
	       					break;
	       		}
	       		}catch(Exception e){}
	       }
	       
	       
	       this.objBrowser.objTLM
			.addReport(" [Report::MonitorTask] : The table shows the Smart folder as in Action task in the table .......", 1,"EQ",reportflag,1);  
	       
		
}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_380 ..... ",
						1);
		/**  Delete Task. */
		 
		
		try{
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
			
		}
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		Vector Checker = new Vector();
		Checker.addElement(SuiteUtility.accessSuiteUtility().localChecker());
		Checker.addElement(new Integer(SuiteUtility.accessSuiteUtility().getCheckerport()));
		try{
			AdminBaton.execute("Setup.Checkers.register", Checker);
			}catch(Exception e){
				e.printStackTrace();
				}
	
	}
}
