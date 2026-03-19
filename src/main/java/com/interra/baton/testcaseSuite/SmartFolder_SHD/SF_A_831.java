package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
//TODO:NOT valid for the Standard Releases
public class SF_A_831 {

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
						"<Verify that �Delete all filters� option is present for delete all the  Existing filters of a Smart Folder when User log in Baton with Viewer role..........>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "SF_A_831");
		attributeMap
				.put("SVN_REVISION",
						"67181");
		attributeMap.put("Edition", "NotStandard");
	}

	public SF_A_831(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_831 ..... ",
		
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
		
		
		HashMap <String, String> LoginID = new HashMap <String, String>();
		LoginID.put("Login ID", "viewer");
		HashMap <String, String> Roles = new HashMap <String, String>();
		Roles.put("Baton Viewer", "yes");
		Roles.put("System Administrator", "yes");
		Roles.put("	User", "yes");
		HashMap <String, HashMap <String, String>> data = new HashMap <String, HashMap <String, String>>();
		data.put("Login ID", LoginID);
		data.put("Roles", Roles);
		Accounts.accessAccounts().editUserAccount(data, "Save");
		Home.accessHome().batonLogout(1);
		
		Home.accessHome().batonLogin("viewer","viewer", 1);
		
		
		
		
		
				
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
		  
		   //Go to SMart Folder Page
		   SmartFolder.accessSmartFolder().gotoSmartFolderPage();
		   //Now Click on More Option 
		   Browser.getBrowserInstance().delay(2);
		   
		   WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='upButton']")));
		   
		   String  pathDU = path;
			
			String xpath = "//td[text()='" + pathDU.replace("/", "\\") + "']//following-sibling::td//span[@class = 'threeverticaldots']";
			WebUtilityNew.accessWebUtilityNew()
					.clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));

//			for(WebElement elem:ElementParser.accessParser().getListOfElements("img", ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
//				if(null!= elem.getAttribute("src") && elem.getAttribute("src").contains("dots-three-vertical.png")){
//				elem.click();
//				break;
//				}
//			}
			
			Browser.getBrowserInstance().delay(2);
			int flag=0;
			for (WebElement elm : ElementParser.accessParser().getListOfElements("ALL",
					ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj())) {
				
				System.out.println("The text inside the value is   "+elm.getText());

				if(elm.getText().trim().equals("Delete all filters")){
			flag=1;
			break;
				}
				
			}
		   
		   
			this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS : . Delete all filters option should be present in �More Options.�....."
	  						 + " .. ", 1, "EQ", flag, 1);
	    
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_831 ..... ",
						1);
		try{
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
			
		}
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin",1);
		
		HashMap <String, String> LoginID = new HashMap <String, String>();
		LoginID.put("Login ID", "viewer");
		HashMap <String, String> Roles = new HashMap <String, String>();
		Roles.put("Baton Viewer", "yes");
		Roles.put("System Administrator", "no");
		Roles.put("	User", "yes");
		HashMap <String, HashMap <String, String>> data = new HashMap <String, HashMap <String, String>>();
		data.put("Login ID", LoginID);
		data.put("Roles", Roles);
		Accounts.accessAccounts().editUserAccount(data, "Save");
		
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
