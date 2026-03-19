package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.guiDataBase.SmartFolderOR;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class SF_F_029 {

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
						"Verify in Action Details of smart folder , name of 'virtual smartfolder' should be  mentioned for Process operation."
						+ "Verify that for virtual smart folder , parameters like isVirtualSf , smartFolderName are present in BVR.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_F_27, SF_F_029");
		attributeMap
				.put("SVN_REVISION",
						"68261");
	}

	public SF_F_029(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_F_27, SF_F_029 ..... ",
		
						1);
		/**
		 * Register Smart Folder
		 *
		 */
	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_3";
	    String movelocation=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_2";
	    String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
	    SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MP4Streams/Shakira.mp4", path);
	    
	    
	    TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Name",new String[]{"Virtual_SF_29"});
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
		  
		  
		  innemap4.put("NameVirtualSF", new String[]{"Virtual_SF_29"});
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
		   innemap4 = new TreeMap<String, String[]>();
		   
		   innemap4.put("NameVirtualSF", new String[]{"Virtual_SF_29"});
		   outermap.put("VirtualSmartFolder", innemap4);
		   
		   innemap.put("Filter Name", new String[]{"POSTQC"});
		   outermap.put("Basic Information", innemap);
		   inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		   outermap.put("Criteria selection:", inneMap1);
		   inneMap2.put("Copy", new String[]{movelocation});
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
		  inneMap2.put("Process", new String[]{"Virtual_SF_29"});
		  outermap.put("Perform this action", inneMap2);
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		   
		  /** * Now Click on Resume watching */
		  
		  ArrayList<String> list=new ArrayList<String>();
		  list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
	     list.clear();
	     list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	       if(list.size()==1  && list.get(0).equals("Shakira.mp4") ){
	        	 this.objBrowser.objTLM
	     		.addReport("MESS :Only MP4 file has been scheduled.. ..", 1,"EQ",1,1);
	        	 
	        }
	       else{
	       this.objBrowser.objTLM
    		.addReport("MESS :Only MP4 file has been scheduled...", 1,"EQ",0,1);
	       
	       }
	       MonitorTask.accessMonitorTask().waitForTaskFinished();
	       
	           
	       MonitorTask.accessMonitorTask().getReportPreviewClick("Shakira.mp4");
	       int flag=0;
		      WebElement popupelement=SuiteUtility.accessSuiteUtility().getBatonPopup();
		      for(WebElement e:ElementParser.accessParser().getListOfElements("span",popupelement)){
		    	  if(e.getText().equals("Action Details")){
		    		  this.objBrowser.objTLM.addReport(
		  	  				" [ REPORT | Smart Folder ] :MESS :Click on Action Details Page of the Api of the Review Action ...................."
		  	  						 + " .. ", 1, "EQ",WebUtility.accessWebUtility().clickElement(e) , 1);
		    		  break;
		    	  }
		      }
	       
		      String xpath = "//td[text()='copy']/following-sibling::td[contains(text(), 'WatchDump/play_2')]";
		      
		      if(objBrowser.getDriverInstance().findElement(By.xpath(xpath)).isDisplayed()){
	    		  flag++;
	    		 
	    	  }
		      
		      this.objBrowser.objTLM.addReport(
	  	  				" [ REPORT | Smart Folder ] :MESS :Virtual Smart Folder path is getting displayed on the action detial in File report preview"
	  	  						 + " .. ", 1, "EQ",flag , 1);
		      
		      SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		      
		     AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		 	 Object AllTask = null;
		 	 String[] finalids = null;
		 	 Object taskInfo = null;
		 	 Vector TaskID = new Vector();
		 	 Vector<String> list1 = new Vector<String>();
		 	 ArrayList<String> names = new ArrayList<String>();
		 	 Map<String, String > info = null;
		 			try {
		 				list1 = (Vector<String>) AdminBaton.execute("Tasks.allTasks", new Vector());
		 			
		 			} catch (Exception error) {
		 				System.out.println(error.toString());
		 			}
		 			
		 			finalids = list1.toArray(new String[list.size()]);
		    
		 			
		 		
				
				/* 	Need to login ion th GCS**/
				
				Object TaskReport = null;
				AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
				Vector verifyFileParams = new Vector();
				verifyFileParams.addElement(finalids[0]);
				TaskReport = AdminBaton.execute("Tasks.reportInBVR", verifyFileParams);
				String report = TaskReport.toString();
				System.out.println(report);
				if(report.contains("smartFolderPath=\"\"") && report.contains("smartFolderName=\"Virtual_SF_29\"") && report.contains("isVirtualSf=\"True\""))
				{
					this.objBrowser.objTLM.addReport(
			  				" [ REPORT | Smart Folder ] :MESS : Verify that for virtual smart folder , parameters likeisVirtualSf , smartFolderName are present in BVR."
			  						 + " .. ", 1, "EQ", 1, 1);
				}
				else{
					this.objBrowser.objTLM.addReport(
			  				" [ REPORT | Smart Folder ] :MESS : Verify that for virtual smart folder , parameters likeisVirtualSf , smartFolderName are present in BVR."
			  						 + " .. ", 1, "EQ", 0, 1);
				}
		      
	    	  
	}
	
		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_F_029 ..... ",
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
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_3";
		
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(move);
		
		SmartFolder.accessSmartFolder().deleteVirtualSmartFolder("Virtual_SF_29");
	
	}

}
