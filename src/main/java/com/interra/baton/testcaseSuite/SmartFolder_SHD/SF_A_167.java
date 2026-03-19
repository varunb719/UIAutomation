package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_167 {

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
						"<Verify that move operation for QT reference streams are working fine when set in pre-qc filter>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_167");
		attributeMap
				.put("SVN_REVISION",
						"67879");
	}

	public SF_A_167(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_167 ..... ",
		
						1);
//		Home.accessHome().batonLogin("admin","admin", 1);
		/**
		 * Register Smart Folder
		 *
		 */
	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";   
		
		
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
			   innemap.put("Filter Name", new String[]{"MovePreQC"});
			   outermap.put("Basic Information", innemap);
			   inneMap1.put("File Properties", new String[]{"External Essence","is","true"});	
			   outermap.put("Criteria selection:", inneMap1);
			   inneMap2.put("Move", new String[]{moveLocation});
			   outermap.put("Perform this action", inneMap2);
			   SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  
		  
		  
		  /**
		   * Now Click on Resume watching 
		   */
		  ArrayList<String> list=new ArrayList<String>();
		  list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MPEG2VideoStreams/Innotech/HP@HL1920x1088_VBR.m2v",path);
		SuiteUtility.accessSuiteUtility().directorycontentcopy(filePath+"/QTReferenceStreams/SunUp",path);
	     list.clear();
	       Browser.getBrowserInstance().delay(15);
	       int count = 0;
			while(count<30){
				List<String> originlist= new ArrayList<String>();
				List<String> movelist= new ArrayList<String>();
				originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
				movelist=SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation),"(.*)", "pattern");
				if(movelist.size()==6 && movelist.contains("O-SD-A-30SEC.m2v")&& movelist.contains("O-SD-A-30SEC_1.aiff")&& movelist.contains("O-SD-A-30SEC_2.aiff")&& movelist.contains("O-SD-A-30SEC_3.aiff")&& movelist.contains("O-SD-A-30SEC_4.aiff")&& movelist.contains("O-SD-A-30SEC.mov")){
			    	if(originlist.contains("HP@HL1920x1088_VBR.m2v")){
			    		this.objBrowser.objTLM.addReport(
			      				" [ REPORT | Smart Folder ] :MESS : move operation for QT reference files are working fine when set in pre-qc filter....."
			      						 + " .. ", 1, "EQ", 1, 1);
			    		return;
			    	}
			    	else{
			    		
			    		this.objBrowser.objTLM.addReport(
			      				" [ REPORT | Smart Folder ] :MESS : move operation for QT reference files are working fine when set in pre-qc filter....."
			      						 + " .. ", 1, "EQ", 0, 1);
			    		return;
			    	}
			    	
			    	
			    	}
				else{
		    		count+=1;
		    		Browser.getBrowserInstance().delay(10);
		    	}
			    }
			
			this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS : move operation for QT reference files are working fine when set in pre-qc filter....."
	  						 + " .. ", 1, "EQ", 0, 1);
		
	}
		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_167 ..... ",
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
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";  
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(moveLocation);
	
	}

}
