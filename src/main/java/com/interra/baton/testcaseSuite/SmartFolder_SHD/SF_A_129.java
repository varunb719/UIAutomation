package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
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
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class SF_A_129 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	int HTTP ;
	int TCP ;
	int UDP ;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO",
						"<Verify that user can link as many pre-QC filter.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_129");
		attributeMap
				.put("SVN_REVISION",
						"72091");
	}

	public SF_A_129(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_129 ..... ",
		
						1);
		
		
		/**
		 * Register Smart Folder
		 *
		 */
	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_3";
		String moveloaction= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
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
		  innemap.put("Filter Name", new String[]{"Test1"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("Content", new String[]{"Content Type","is in","Material eXchange Format"});	
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"Material eXchange Format (MXF) Test Plan"});
		  outermap.put("Perform this action", inneMap2);
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  
		  outermap= new TreeMap<String, TreeMap<String,String[]>>();
		   innemap= new TreeMap<String, String[]>();
		   inneMap1= new TreeMap<String, String[]>();
		   inneMap2= new TreeMap<String, String[]>();
		   innemap.put("Filter Name", new String[]{"Test2"});
		   outermap.put("Basic Information", innemap);
		   inneMap1.put("Content", new String[]{"Content Type","is in","General eXchange Format"});	
		   outermap.put("Criteria selection:", inneMap1);
		   inneMap2.put("QC", new String[]{"General eXchange Format (GXF) Test Plan"});
		   outermap.put("Perform this action", inneMap2);
		   SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  //Now Post QC
		   
		  
		   
		   outermap= new TreeMap<String, TreeMap<String,String[]>>();
		   innemap= new TreeMap<String, String[]>();
		   inneMap1= new TreeMap<String, String[]>();
		   inneMap2= new TreeMap<String, String[]>();
		   innemap.put("Filter Name", new String[]{"Test3"});
		   outermap.put("Basic Information", innemap);
		   inneMap1.put("Content", new String[]{"Content Type","is in","General eXchange Format"});	
		   outermap.put("Criteria selection:", inneMap1);
		   inneMap2.put("QC", new String[]{"General eXchange Format (GXF) Test Plan"});
		   outermap.put("Perform this action", inneMap2);
		   SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		   
		   
		   outermap= new TreeMap<String, TreeMap<String,String[]>>();
		   innemap= new TreeMap<String, String[]>();
		   inneMap1= new TreeMap<String, String[]>();
		   inneMap2= new TreeMap<String, String[]>();
		   innemap.put("Filter Name", new String[]{"Test4"});
		   outermap.put("Basic Information", innemap);
		   inneMap1.put("Content", new String[]{"Content Type","is in","General eXchange Format"});	
		   outermap.put("Criteria selection:", inneMap1);
		   inneMap2.put("QC", new String[]{"General eXchange Format (GXF) Test Plan"});
		   outermap.put("Perform this action", inneMap2);
		   SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		   
		   SmartFolder.accessSmartFolder().clickonAddFilter(path);
		    WebElement SuiteBatonPopUp= SuiteUtility.accessSuiteUtility().getBatonPopup();
			//For clicking on label
			SmartFolder.accessSmartFolder().clickonLabel(SuiteBatonPopUp, "Post QC");
			SuiteBatonPopUp=SuiteUtility.accessSuiteUtility().getBatonPopup();
			for(WebElement element:ElementParser.accessParser().getListOfElements("option",ElementParser.accessParser().processElementAsForm("SMARTFOLDERCRITERIA").getElementObj())){
		    	if(element.getText().equals("Link Filters")){
	              element.click();
	              break;
		    	}
		    }
			List<String> alloption=new ArrayList<String>();
			SuiteBatonPopUp= SuiteUtility.accessSuiteUtility().getBatonPopup();
			
			for (WebElement elem : ElementParser.accessParser().getListOfElements(
					"div", SuiteBatonPopUp)) {

				if (null != elem.getAttribute("class")
						&& elem.getAttribute("class").equals("overSelect")
						&& elem.isDisplayed()) {

					WebUtility.accessWebUtility()
							.clickElement(elem);
					for (WebElement e : ElementParser.accessParser()
							.getListOfElements(
									"label",
									ElementParser
											.accessParser()
											.processElementAsForm(
													"SELECTCRITERIA")
											.getElementObj())){
						alloption.add(e.getAttribute("title"));
					}
				}
			}
			
			System.out.println("The value of the alloption is   "+alloption);
			if(alloption.size()==4 && alloption.contains("Test1")&& alloption.contains("Test2")&& alloption.contains("Test3")&& alloption.contains("Test4")  ){
		    this.objBrowser.objTLM
			.addReport("MESS :User can see any  pre qc filters in link filters", 1,"EQ",1,1);
		    return;
			}
		
		    this.objBrowser.objTLM
				.addReport("MESS :User can see any  pre qc filters in link filters..", 1,"EQ",0,1);		   
		   
		   
		   
	
	}
		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_129 ..... ",
						1);
		try{
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
			
		}
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_3";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(moveLocation);
	}

}
