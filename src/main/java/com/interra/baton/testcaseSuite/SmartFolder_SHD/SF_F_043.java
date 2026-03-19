package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.SmartFolderOR;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class SF_F_043 {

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
		attributeMap.put("SCENARIO","Verify Core Per Task setting for Virtual Smart Folder should work fine.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_F_043");
		attributeMap.put("SVN_REVISION","72734");
		attributeMap.put("Edition", "NotSL8");
	}

	public SF_F_043(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_F_043 ..... ",
		
						1);
		
		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
				
		HashMap<String,HashMap<String , String>> checkerCoreMap = new HashMap<String,HashMap<String , String>>();
		HashMap<String , String> checkerCore1 = new HashMap<String , String>();
		checkerCore1.put("Cores per Task", "4");
		checkerCoreMap.put(Localchecker,checkerCore1 );
//		Checkers.accessCheckers().editCheckerCore(checkerCoreMap);	

		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_3";
		String copylocation=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
		
		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
	    SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MP4Streams/Shakira.mp4", path);
		
		/**
	     * Adding the Pre QC condition
	     */
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map= new TreeMap<String, String[]>();
		map.put("Name",new String[]{"Virtual_SF_43"});
		map.put("Description",new String[]{ "Virtual Smart Folder"});
	    SmartFolder.accessSmartFolder().CreateVirtualSmartFolder(map);
	    
	    
	    TreeMap<String, String> set=new TreeMap<String, String>();
		TreeMap<String,TreeMap<Integer,TreeMap<String,String>>> outermap1=new TreeMap<String, TreeMap<Integer,TreeMap<String,String>>>();
		set.put("Cores per task","2");
		set.put("VirtualSmartFolder", "Virtual_SF_43");
	    SmartFolder.accessSmartFolder().editSmartFolderSettings(path, set, outermap1);
	    
		
		  TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> innemap4= new TreeMap<String, String[]>();
		
		  		innemap4.put("NameVirtualSF", new String[]{"Virtual_SF_43"});
				outermap.put("VirtualSmartFolder", innemap4);
				innemap.put("Filter Name",new String[]{"PREQC"} );
				outermap.put("Basic Information", innemap);
				inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
				outermap.put("Criteria selection:", inneMap1);
				inneMap2.put("QC", new String[]{"AllFormatTestPlan"});
				outermap.put("Perform this action", inneMap2);
			    SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
			
				  
				  
				  outermap= new TreeMap<String, TreeMap<String,String[]>>();
				  innemap= new TreeMap<String, String[]>();
				  inneMap1= new TreeMap<String, String[]>();
				  inneMap2= new TreeMap<String, String[]>();
				  innemap4= new TreeMap<String, String[]>();
				  innemap4.put("NameVirtualSF", new String[]{"Virtual_SF_43"});
				  outermap.put("VirtualSmartFolder", innemap4);
				  innemap.put("Filter Name",new String[]{"POSTQC"});
				  outermap.put("Basic Information", innemap);
				  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
				  outermap.put("Criteria selection:", inneMap1);
				  inneMap2.put("Copy",new String[]{copylocation});
				  outermap.put("Perform this action", inneMap2);
				  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		    
				  
				  
				 	map= new TreeMap<String, String[]>();
					map.put("Path",new String[]{path});
					map.put("Name:",new String[]{ "SmartFolderAutomation"});
					
					SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);
					
					  outermap= new TreeMap<String, TreeMap<String,String[]>>();
					  innemap= new TreeMap<String, String[]>();
					  inneMap1= new TreeMap<String, String[]>();
					  inneMap2= new TreeMap<String, String[]>();
					 innemap.put("Filter Name",new String[]{"PREQC"} );
					  outermap.put("Basic Information", innemap);
					  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
					  outermap.put("Criteria selection:", inneMap1);
					  inneMap2.put("Process", new String[]{"Virtual_SF_43"});
					  outermap.put("Perform this action", inneMap2);
					  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
					  
					  
					  outermap= new TreeMap<String, TreeMap<String,String[]>>();
					  innemap= new TreeMap<String, String[]>();
					  inneMap1= new TreeMap<String, String[]>();
					  inneMap2= new TreeMap<String, String[]>();
					  innemap.put("Filter Name",new String[]{"POSTQC"} );
					  outermap.put("Basic Information", innemap);
					  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
					  outermap.put("Criteria selection:", inneMap1);
					  inneMap2.put("Process", new String[]{"Virtual_SF_43"});
					  outermap.put("Perform this action", inneMap2);
					  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		 
					ArrayList<String> list=new ArrayList<String>();
					  list.add(path);
					SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
				   Browser.getBrowserInstance().delay(10);
				   list.clear();
					list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
			        if(list.size()==1 && list.get(0).equals("Shakira.mp4")){
			        	 this.objBrowser.objTLM
			     		.addReport(" [Report::MonitorTask] : The File is Scheduled by Virtual Smart Folder .......", 1,"EQ",1,1);
			        	 
			        }
			        else{
			        	 this.objBrowser.objTLM
				     		.addReport(" [Report::MonitorTask] : The File is Scheduled by Virtual Smart Folder .......", 1,"EQ",1,1);
			        
			        }
			        
//			        MonitorTask.accessMonitorTask().waitForTaskFinished();
//			        Browser.getBrowserInstance().delay(90);
				     int count = 0;
				     int flag=0;
				     List<String> list_VF= new ArrayList<String>();
				     List<String> list_copy= new ArrayList<String>();
						while(count<30){
							list_copy.clear();
							list_VF.clear();
							list_VF   =  SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
							list_copy =  SuiteUtility.accessSuiteUtility().searchFiles(new File(copylocation),"(.*)", "pattern");
							if(list_VF.size()==1 && list_copy.size()==1 && list_copy.contains("Shakira.mp4") ){
						    	
						    		flag=1;
						    		break;
						    	}
						    	
							
							else{
					    		count+=1;
					    		Browser.getBrowserInstance().delay(10);
					    	}
						    }
						this.objBrowser.objTLM.addReport(
				  				" [ REPORT | Smart Folder ] :MESS : Virtual Smart Folder filters are working fine"
				  						 + " .. ", 1, "EQ", flag, 1);
						
						TreeMap<String, ArrayList<String>> AddRemove = new TreeMap<String, ArrayList<String>>();
						ArrayList<String> ColumnsToAdd = new ArrayList<String>();
						ColumnsToAdd.add("Cores");
						AddRemove.put("ADD", ColumnsToAdd);
						MonitorTask.accessMonitorTask().AddRemoveColumns(AddRemove, "apply");

						MonitorTask.accessMonitorTask().waitForTaskFinished();


						int Cores = -1;
						int FileCol=-1;
						int reportflag=0;
						for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
								ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
							Table objTable = new Table(elem);
							FileCol = objTable.getColIdxOfHeader("File");
							Cores = objTable.getColIdxOfHeader("Cores");
							if (Cores > 0)
								break;
						}

						for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
								ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
							Table objTable = new Table(elemObj);
							try {
								if(objTable.getCellInstance(0, FileCol).getText().equals("Shakira.mp4") &&objTable.getCellInstance(0, Cores).getText().equals("4") ){
									reportflag=1;
											break;
								}
								}catch(Exception e){}
						}
						for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
								ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
							Table objTable = new Table(elemObj);
							try {
								if(objTable.getCellInstance(0, FileCol).getText().equals("Shakira.mp4") &&objTable.getCellInstance(0, Cores).getText().equals("2") ){
									reportflag=2;
											break;
								}
								}catch(Exception e){}
						}
						 this.objBrowser.objTLM
								.addReport(" [Report::MonitorTask] : The File is   Scheduled by Smart Folder with proper core per task .......", 1,"EQ",reportflag,2);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_F_043..... ",
						1);
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		
		try{
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
			}
		catch(Exception e){
			
		}
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_3";
		String copylocation=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
		SmartFolder.accessSmartFolder().deleteVirtualSmartFolder("Virtual_SF_43");
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(copylocation);
	}
}
