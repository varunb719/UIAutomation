package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.SmartFolderOR;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_F_040 {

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
		attributeMap.put("SCENARIO","Verify that in orignal Smart Folder , Profile action can be combined only with Process");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_F_040");
		attributeMap.put("SVN_REVISION","72734");
	}

	public SF_F_040(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_F_040 ..... ",
		
						1);
		
		
			
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_3";
		String copylocation=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
		
		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
	    SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MP4Streams/Shakira.mp4", path);
		
		/**
	     * Adding the Pre QC condition
	     */
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map= new TreeMap<String, String[]>();
		map.put("Name",new String[]{"Virtual_SF_40"});
		map.put("Description",new String[]{ "Virtual Smart Folder"});
	    SmartFolder.accessSmartFolder().CreateVirtualSmartFolder(map);
		
		  TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> innemap4= new TreeMap<String, String[]>();
		
		  		innemap4.put("NameVirtualSF", new String[]{"Virtual_SF_40"});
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
				  innemap4.put("NameVirtualSF", new String[]{"Virtual_SF_40"});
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
					  inneMap2.put("Profile", new String[]{});
					  outermap.put("Perform this action", inneMap2);
					  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		 
//				    Again opening Post QC filter of the smart folder to verify plus button
				    
				Navigator.navigateTo("Smart Folders");
				SmartFolder.accessSmartFolder().openSmartFolder(path);
				    
				String xpath = "//a[text()='PREQC']";
				int report = WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));
				TLM.accessTLM().addReport("[ API | editSmartFolderAdvancemode ] : Clicking on the smartfolder filter PREQC",1, "EQ", report, 1);
				    
					
				SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("editFilterButton");
					
					
				WebUtilityNew.accessWebUtilityNew().clickElement(SmartFolderOR.getElement("PLUSICON_PERFORMTHESEACTION_ADVANCEMODE"));
				
				//td[text()='in virtual smart folder ']//preceding::select[1]//option

				if(Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//td[text()='in virtual smart folder ']//preceding::select[1]//option")).size()==1){
					
					TLM.accessTLM().addReport("[ API | editSmartFolderAdvancemode ] : Verify that in orignal Smart Folder , QC action can be combined only with Process",1, "EQ", 1, 1);
					
				}
				else{
					
					TLM.accessTLM().addReport("[ API | editSmartFolderAdvancemode ] : Verify that in orignal Smart Folder , QC action can be combined only with Process",1, "EQ", 0, 1);
					
				}
				
				WebUtility.accessWebUtility().clickElement(SmartFolderOR.getDisplayedElement("OVERSELECT"));
				
					
					xpath = "//div[@class='checkboxes']//label[text()='Virtual_SF_40']";
					report = WebUtility.accessWebUtility().clickElement(objBrowser.getDriverInstance().findElement(By.xpath(xpath)));
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on  label of Virtual_SF_40 ", 1, "EQ",report, 1);
				
					report = SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("updateFilterButton");
					TLM.accessTLM().addReport(
							" [ REPORT | Testcase ] : Clicking done on the Save button After Adding all the condition by the User.. ",1, "EQ", report, 1);		
					
					
					
					ArrayList<String> list=new ArrayList<String>();
					 list.add(path);
					SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
				   Browser.getBrowserInstance().delay(30);
				   list.clear();
					
					list=(ArrayList<String>) Profiler.accessProfiler().getAllProfileWithIncreasedTimeLimit();
			       if(list.size()==1 && list.get(0).equals("Shakira.mp4")){
			       	 this.objBrowser.objTLM
			    		.addReport(" [Report::MonitorTask] : Correct file is Profiled through Smart Folder .......", 1,"EQ",1,1);
			       	 
			       }
			       else{
			       	 this.objBrowser.objTLM
				     		.addReport(" [Report::MonitorTask] :Correct file is Profiled through Smart Folder.......", 1,"EQ",0,1);
			       	 return;
			       }
			       
			       
			       list.clear();
					Browser.getBrowserInstance().delay(10);
					list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
			        if(list.size()==1 && list.get(0).equals("Shakira.mp4")){
			        	 this.objBrowser.objTLM
			     		.addReport(" [Report::MonitorTask] : The File is Scheduled by Virtual Smart Folder .......", 1,"EQ",1,1);
			        	 
			        }
			        else{
			        	 this.objBrowser.objTLM
				     		.addReport(" [Report::MonitorTask] : The File is Scheduled by Virtual Smart Folder .......", 1,"EQ",0,1);
			        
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
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_F_040..... ",
						1);
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		
		try{
			AdminBaton.execute("Profiles.deleteAllProfiles", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		
		try{
		SmartFolder.accessSmartFolder().deleteSmartFolder();
			}
		catch(Exception e){
			
		}
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_3";
		String copylocation=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
		SmartFolder.accessSmartFolder().deleteVirtualSmartFolder("Virtual_SF_40");
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(copylocation);
	}
}
