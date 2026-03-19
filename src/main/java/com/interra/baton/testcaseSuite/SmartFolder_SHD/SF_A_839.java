package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
//TODO:NOT valid for the Standard Releases
public class SF_A_839 {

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
						"<Verify that user with Viewer rights will not be able to Export any Smart Folder. ..........>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_839");
		attributeMap.put("SVN_REVISION","67181");
		attributeMap.put("Edition", "NotStandard");
	}

	public SF_A_839(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_839 ..... ",
		
						1);
		
		
		
		Home.accessHome().batonLogout(1);
		
		Home.accessHome().batonLogin("admin","admin", 1);
		TreeMap<String,String> usermap;
        usermap = new TreeMap<String, String>();
		usermap.put("Name *", "viewer");
		usermap.put("Login ID *", "viewer");
		usermap.put("Password *", "viewer");
		usermap.put("Confirm Password *", "viewer");
		Accounts.accessAccounts().registerUser(usermap, 1);
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
		
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		
		/**
		 * Change the Smart folder to Advance mode
		 */
	    //SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);
	    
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
		  inneMap2.put("QC", new String[]{"Global Test Plan"});
		  outermap.put("Perform this action", inneMap2);
		  
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		 
		 
		  outermap= new TreeMap<String, TreeMap<String,String[]>>();
		   innemap= new TreeMap<String, String[]>();
		   inneMap1= new TreeMap<String, String[]>();
		   inneMap2= new TreeMap<String, String[]>();
		   innemap.put("Filter Name", new String[]{"POSTQC"});
		   outermap.put("Basic Information", innemap);
		   inneMap1.put("Audio", new String[]{"Number of Audio tracks","is","4"});
		   outermap.put("Criteria selection:", inneMap1);
		   inneMap2.put("Copy", new String[]{moveLocation});
		   outermap.put("Perform this action", inneMap2);
		   SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
			Home.accessHome().batonLogout(1);
			
			Home.accessHome().batonLogin("viewer","viewer", 1);
		   //Go to SMart Folder Page
		   SmartFolder.accessSmartFolder().gotoSmartFolderPage();
		   //Now Click on More Option 
		   int flag=0;
		   Browser.getBrowserInstance().delay(5);
			for(WebElement elem:ElementParser.accessParser().getListOfElements("img", ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
				if(null!= elem.getAttribute("src") && elem.getAttribute("src").contains("/@@/batonimage/new_image/testplan/rowIcons/dots-three-vertical.png")){
				flag=1;
				break;
				}
			}
			
//		   try{
//			for(WebElement elem:ElementParser.accessParser().getListOfElements("ALL", ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())){
//				if(null!= elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("importSmartFolderButton")){
//				flag=2;
//				break;
//				}
//			}
//		   }
//		   catch(Exception e){
//			   
//		   }
			this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS : The Flag value is   ....."+ flag,1);
			this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS : .The complete Actions icon will not be there with which the user can perform actions like Exporting the Smart Folder and also the Import button will not be there on the Smart Folders page......"
	  						 + " .. ", 1, "EQ", flag, 0);
	    
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_839 ..... ",
						1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin",1);
		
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
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";  
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(moveLocation);
//		String [] account={"viewer"};
//		Accounts.accessAccounts().deleteAccounts(account,"Users", 1);
	}
}
