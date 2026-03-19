package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.guiDataBase.SmartFolderOR;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class SF_F_038 {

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
						"Verify on disabling virtual smart folder, then its related  smart folder will not be disabled.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_F_038");
		attributeMap
				.put("SVN_REVISION",
						"68261");
	}

	public SF_F_038(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase 
	 * @throws IOException 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException, IOException {
		
		
		
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | executeTestcase ] : Execution initiated for SF_F_038 ..... ",
		
						1);
		/**
		 * Register Smart Folder
		 *
		 */
		
	
	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
	    String copylocation=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_2";
	    String movelocation_virtual=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/quar_2";
	    String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
	    
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/GXFStreams/sample_GXF_PAL_MPEG.gxf",path);
	    
	    TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Name",new String[]{"Virtual_SF_38"});
		map.put("Description",new String[]{ "Virtual Smart Folder"});
	    SmartFolder.accessSmartFolder().CreateVirtualSmartFolder(map);
	    
	    /**
	     * Adding the Pre QC condition
	     */
		  TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> innemap4= new TreeMap<String, String[]>();
		  
		  
		  innemap4.put("NameVirtualSF", new String[]{"Virtual_SF_38"});
		  outermap.put("VirtualSmartFolder", innemap4);
		  innemap.put("Filter Name",new String[]{"PREQC"} );
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("Content", new String[]{"Content Type","is in","General eXchange Format"});	
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"AllFormatTestPlan"});
		  outermap.put("Perform this action", inneMap2);
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  
		  

		   outermap= new TreeMap<String, TreeMap<String,String[]>>();
		   innemap= new TreeMap<String, String[]>();
		   inneMap1= new TreeMap<String, String[]>();
		   inneMap2= new TreeMap<String, String[]>();
		   innemap4 = new TreeMap<String, String[]>();
		   
		   innemap4.put("NameVirtualSF", new String[]{"Virtual_SF_38"});
		   outermap.put("VirtualSmartFolder", innemap4);
		   
		   innemap.put("Filter Name", new String[]{"POSTQC"});
		   outermap.put("Basic Information", innemap);
		   inneMap1.put("Content", new String[]{"Content Type","is in","General eXchange Format"});	
		   outermap.put("Criteria selection:", inneMap1);
		   inneMap2.put("Copy", new String[]{movelocation_virtual});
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
		  inneMap2.put("Process", new String[]{"Virtual_SF_38"});
		  outermap.put("Perform this action", inneMap2);
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  
		  outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  TreeMap<String, String[]> inneMap5= new TreeMap<String, String[]>();
		  inneMap5.put("QC", new String[]{"General eXchange Format (GXF) Test Plan"});
		  outermap.put("Perform these actions", inneMap5);
			
		  SmartFolder.accessSmartFolder().editSmartFolderAdvancemode(outermap,path,"PREQC");
		  
		   outermap= new TreeMap<String, TreeMap<String,String[]>>();
		   innemap= new TreeMap<String, String[]>();
		   inneMap1= new TreeMap<String, String[]>();
		   inneMap2= new TreeMap<String, String[]>();
		   innemap.put("Filter Name", new String[]{"POSTQC"});
		   outermap.put("Basic Information", innemap);
		   inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		   outermap.put("Criteria selection:", inneMap1);
		   inneMap2.put("Copy", new String[]{copylocation});
		   outermap.put("Perform this action", inneMap2);
		   SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		  
		   /**enable the setting**/
		   //
		   
		   	TreeMap<String, String> set=new TreeMap<String, String>();
			TreeMap<String,TreeMap<Integer,TreeMap<String,String>>> outermap1=new TreeMap<String, TreeMap<Integer,TreeMap<String,String>>>();
			set.put("Perform remaining actions, if any action fails","ON");
		    SmartFolder.accessSmartFolder().editSmartFolderSettings(path, set, outermap1);
		   
		    /**disable the virtual smart folder**/
		    
		    
		    ArrayList<String> listtodisable = new ArrayList<>();
		    listtodisable.add("Virtual_SF_38");
		    SmartFolder.accessSmartFolder().disableVirtualSmartFolder(listtodisable);
		    
		   
		  /** * Now Click on Resume watching */
		  
		  ArrayList<String> list=new ArrayList<String>();
		  list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
	     list.clear();
	     list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	       if(list.size()==1  && list.get(0).equals("sample_GXF_PAL_MPEG.gxf") ){
	        	 this.objBrowser.objTLM
	     		.addReport("MESS :Correct GXF file has been scheduled.. ..", 1,"EQ",1,1);
	        	 
	        }
	       else{
	       this.objBrowser.objTLM
    		.addReport("MESS :Correct GXF file has been scheduled...", 1,"EQ",0,1);
	       
	       }
	       MonitorTask.accessMonitorTask().waitForTaskFinished();
	       
	       
	       int count = 0;
		     int flag=0;
				while(count<30){
					List<String> originlist2= new ArrayList<String>();
					originlist2=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
					List<String> originlist= new ArrayList<String>();
					originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(copylocation),"(.*)", "pattern");
					List<String> originlist_virtual= new ArrayList<String>();
					originlist_virtual=SuiteUtility.accessSuiteUtility().searchFiles(new File(movelocation_virtual),"(.*)", "pattern");
					if( originlist.size()==1 && originlist2.size()==1 && originlist.contains("sample_GXF_PAL_MPEG.gxf")
							&& originlist2.contains("sample_GXF_PAL_MPEG.gxf")&& originlist_virtual.size()==0){
				    	
				    		flag=1;
				    		break;
				    	}
				    	
					
					else{
			    		count+=1;
			    		Browser.getBrowserInstance().delay(10);
			    	}
				    }
				this.objBrowser.objTLM.addReport(
		  				" [ REPORT | Smart Folder ] :MESS : On disabling virtual smart folder, its related smart folder will not be disabled", 1, "EQ", flag, 1);
	    	  
	}
	
		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_F_038 ..... ",
						1);
		try{
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}catch(Exception e){
			
		}
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		String move=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_2";
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
		
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(move);
		
		SmartFolder.accessSmartFolder().deleteVirtualSmartFolder("Virtual_SF_38");
	
	}

}
