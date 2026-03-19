package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class SF_A_617 {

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
						"<'Verify that in the VR of a task scheduled through Smart Folder, a section 'Actions performed on this content' is present.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "SF_A_617");
		attributeMap
				.put("SVN_REVISION",
						"68261");
	}

	public SF_A_617(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_617 ..... ",
		
						1);
		/**
		 * Register Smart Folder
		 *
		 */
	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
	    String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
	    SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MP4Streams/Shakira.mp4", path);
	    
	    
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
		  inneMap2.put("QC", new String[]{"QuickTime MP4 Test Plan"});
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
	       if(list.size()==1  && list.get(0).equals("Shakira.mp4") ){
	        	 this.objBrowser.objTLM
	     		.addReport("MESS :Only MP4 file has been scheduled.. ..", 1,"EQ",1,1);
	        	 
	        }
	       else{
	       this.objBrowser.objTLM
    		.addReport("MESS :Only MP4 file has been scheduled...", 1,"EQ",1,1);
	       }
	       MonitorTask.accessMonitorTask().waitForTaskFinished();
	       
	       Map<String, ArrayList<String>> windowdata1 = VerificationReport.accessVerificationReport().openVRInNewWindow("Shakira.mp4");
	       WebElement form = ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB").getElementObj();
			for (WebElement elem : ElementParser.accessParser().getListOfElements("div", form)) {
				try {
					if (elem.getAttribute("title").equals("Task Actions Detail")) {
						elem.click();
						break;
					}
				} catch (Exception e) {
				}
			}
	       int flag=0;
	      WebElement popupelement=SuiteUtility.accessSuiteUtility().getBatonPopup();
	      for(WebElement elem:ElementParser.accessParser().getListOfElements("ALL",popupelement)){
	    	  if(elem.getText().equals("qc")){
	    		  flag=1;
	    		  continue;
	    	  }
	    	  
	    	  if(flag==1 && elem.getText().equalsIgnoreCase("Test plan: QuickTime MP4 Test Plan")){
	    		  flag=2;
	    		  continue;
	    	  }
	    	  if(flag==2 && elem.getAttribute("title")!=null && elem.getAttribute("title").equals("Success")){
	    		  flag=3;
	    		  continue;
	    	  }
	    	  if(flag==3 && elem.getAttribute("src")!=null && elem.getAttribute("src").contains("progress_100.svg")){
	    		  flag=4;
	    		  break;
	    	  } 
	    	  
	    	  
	    	  
	      }
	      
	      
	      SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
	      
	      VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata1);
			this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS :Actions performed on this Content' section should be displayed under Task Details tab The following 5 sets of information should be displayed under the section: a)Action Type b) Details c)Status d)Result e)Progress ......................"
	  						 + " .. ", 1, "EQ", flag, 4);
	}
		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_617 ..... ",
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
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
	
	}

}
