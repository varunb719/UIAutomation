package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class SF_A_108 {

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
						"<Verify that user can give three different priority of tasks in three different filters of a single smart folder.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_108");
		attributeMap
				.put("SVN_REVISION",
						"73889");
	}

	public SF_A_108(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_108 ..... ",
		
						1);
		/**
		 * Register Smart Folder
		 *
		 */
	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
	    String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
	    SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MP3/13033b03.mp3",path);
	    SuiteUtility.accessSuiteUtility().filecopy(filePath+"/WB_12bit-Ionly_QP21_1920x1088.264",path);
	    SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MP4Streams/button.mp4",path);
	    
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
		  innemap.put("Filter Name", new String[]{"Test"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("Content", new String[]{"Content Type","is in","MP4 File"});		
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"QuickTime MP4 Test Plan","Normal"});
		  outermap.put("Perform this action", inneMap2);
		  
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  /**
		     * Adding the Pre QC condition
		     */
			  outermap= new TreeMap<String, TreeMap<String,String[]>>();
			  innemap= new TreeMap<String, String[]>();
			   inneMap1= new TreeMap<String, String[]>();
			   inneMap2= new TreeMap<String, String[]>();
			  innemap.put("Filter Name", new String[]{"Test1"});
			  outermap.put("Basic Information", innemap);
			  inneMap1.put("Video", new String[]{"Video Format","is in","H.264 Video"});		
			  outermap.put("Criteria selection:", inneMap1);
			  inneMap2.put("QC", new String[]{"Video Test Plan","Low"});
			  outermap.put("Perform this action", inneMap2);
			  
			  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
			  /**
			     * Adding the Pre QC condition
			     */
				 outermap= new TreeMap<String, TreeMap<String,String[]>>();
				 innemap= new TreeMap<String, String[]>();
				 inneMap1= new TreeMap<String, String[]>();
				 inneMap2= new TreeMap<String, String[]>();
				  innemap.put("Filter Name", new String[]{"Test2"});
				  outermap.put("Basic Information", innemap);
				  inneMap1.put("Content", new String[]{"Content Type","is not in","MPEG-2 Transport Stream"});		
				  outermap.put("Criteria selection:", inneMap1);
				  inneMap2.put("QC", new String[]{"Audio Test Plan","High"});
				  outermap.put("Perform this action", inneMap2);
				  
				  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		 
		  /**
		   * Now Click on Resume watching 
		   */
		  
		  ArrayList<String> list=new ArrayList<String>();
		  list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
	     list.clear();
	     list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	       if(list.size()!=3  ){
	        	 this.objBrowser.objTLM
	     		.addReport("MESS :Correct file has been scheduled.. ..", 1,"EQ",0,1);
	        	 return;
	        }
	       this.objBrowser.objTLM
    		.addReport("MESS :Correct file has been scheduled...", 1,"EQ",1,1);
	        
	       MonitorTask.accessMonitorTask().waitForTaskFinished();
	      
	       int flag=0;
	       int priority = -1;
	       int filename=-1;
	       for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
			  Table objTable = new Table(elem);
			  priority = objTable.getColIdxOfHeader("Priority");
			  filename=objTable.getColIdxOfHeader("File");
				if (priority > 0 && filename>0 )
					break;
		  }
	      	  List<WebElement> l= new ArrayList<WebElement>();
	      	  l=ElementParser.accessParser().getListOfElements("table",
						ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj());
	      	  outerloop:
		  for (WebElement elem : l){
     Table objTable = new Table(elem);
     for(WebElement ele : ElementParser.accessParser().getListOfElements("a",objTable.getCellInstance(0, filename))){
          if(ele.getText().equals("13033b03.mp3")){
        	  for(WebElement element : ElementParser.accessParser().getListOfElements("img",objTable.getCellInstance(0, priority))){
        		  System.out.println("The value of the priority is   "+element.getAttribute("src"));
        		  if(null!=element.getAttribute("src") && element.getAttribute("src").contains("priority_high.svg")){
//        			  batonimage/new_image/priority_high.svg  
//        			  /resource/image/base/priority_high.svg
        			  
	                	flag=1;
        		  break outerloop;
        		  }
        	  }
          }
     }
		  
		  }
	      	  
	      	  outerloop:
	    		  for (WebElement elem : l){
	         Table objTable = new Table(elem);
	         for(WebElement ele : ElementParser.accessParser().getListOfElements("a",objTable.getCellInstance(0, filename))){
	              if(ele.getText().equals("WB_12bit-Ionly_QP21_1920x1088.264")){
	            	  for(WebElement element : ElementParser.accessParser().getListOfElements("img",objTable.getCellInstance(0, priority))){
	            		  System.out.println("The value of the priority is   "+element.getAttribute("src"));
	            		  if(null!=element.getAttribute("src") && element.getAttribute("src").contains("priority_low.svg")){
	            			  
	    	                	flag=2;
	            		  break outerloop;
	            		  }
	            	  }
	              }
	         }
	    		  
	    		  }
		  
		  
		  
	  	  outerloop:
			  for (WebElement elem : l){
	     Table objTable = new Table(elem);
	     for(WebElement ele : ElementParser.accessParser().getListOfElements("a",objTable.getCellInstance(0, filename))){
	          if(ele.getText().equals("button.mp4")){
	        	  for(WebElement element : ElementParser.accessParser().getListOfElements("img",objTable.getCellInstance(0, priority))){
	        		  System.out.println("The value of the priority is   "+element.getAttribute("src"));
	        		  if(null!=element.getAttribute("src") && element.getAttribute("src").contains("priority_normal.svg")){
	        			  
		                	flag=3;
	        		  break outerloop;
	        		  }
	        	  }
	          }
	     }
			  
			  }
	      	  
	      	  
	      	  
	      	  
	      	  
		  this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS : user can set the priority of tasks scheduled from any filter......"
	  						 + " .. ", 1, "EQ", flag, 3);
      	return;   
	}
		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_108 ..... ",
						1);
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
	
	}

}
