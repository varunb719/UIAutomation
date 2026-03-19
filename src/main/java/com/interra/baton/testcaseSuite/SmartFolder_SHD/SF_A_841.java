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
public class SF_A_841 {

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
						"<Verify that the User should not be able to Add Pre and Post QC Filters in a Smart Folder using the on Enabling the Advanced Mode when user log in with viewer  role.. ..........>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "SF_A_841");
		attributeMap
				.put("SVN_REVISION",
						"67181");
		attributeMap.put("Edition", "NotStandard");
	}

	public SF_A_841(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_841 ..... ",
		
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
			Home.accessHome().batonLogout(1);
			
			Home.accessHome().batonLogin("viewer","viewer", 1);
		   //Go to SMart Folder Page
			if(path.startsWith("ftp://btngui@")){
				System.out.println("Running Smart Folder Test cases is of FTP location");
			}
			else{
				if(SuiteUtility.accessSuiteUtility().getMachinePlatform()=="Win"){
					path=path.replaceAll("/", "\\\\");
				System.out.println("The smart Folder Path is    "+path);
				}
				else{
					System.out.println("Code is running in Mac");
				}
			}
			this.objBrowser.objTLM
					.addReport(
							"ALB [SmartFolder::clickonAddFilter] : Click on Add Filter ....",
							1);

			// SmartFolder.accessSmartFolder().gotoSmartFolderPage();
			SmartFolder.accessSmartFolder().selectoptionfromTaskDropDown("Folders/SmartFolders/List");

			Browser.getBrowserInstance().delay(10);
			for (WebElement element : ElementParser.accessParser()
					.getListOfElements(
							"div",
							ElementParser.accessParser()
									.processElementAsForm("HEADER_SETTING")
									.getElementObj())) {
				if (null != element.getAttribute("data-dojo-attach-point")
						&& element.getAttribute("data-dojo-attach-point").equals(
								"dropDownButton")) {
					element.click();
					this.objBrowser.objTLM
							.addReport(
									"MESS : Home | Click on Right Side Drop Down button in header Section",
									1);
				}
			}
			// TODO: Check in Master need to do it as
			for (WebElement element : ElementParser.accessParser()
					.getListOfElements(
							"div",
							ElementParser.accessParser()
									.processElementAsForm("HEADER_SETTING")
									.getElementObj())) {
				if (null != element.getAttribute("data-dojo-attach-point")
						&& element.getAttribute("data-dojo-attach-point").equals(
								"upButton")) {
					element.click();
					this.objBrowser.objTLM
							.addReport(
									"MESS : Home | Click on Right Side Up button in header Section",
									1);
				}
			}
			Browser.getBrowserInstance().delay(2);
			SmartFolder.accessSmartFolder().openSmartFolder(path);
			Browser.getBrowserInstance().delay(5);
			for (WebElement element : ElementParser.accessParser()
					.getListOfElements(
							"span",
							ElementParser.accessParser()
									.processElementAsForm("CENTER_FORM")
									.getElementObj())) {
				if (element.getText().equals(
						"Post QC Filters (Applied in the order shown)")) {
					element.click();
					break;
				}
			}
			int flag=0;
			WebElement element = ElementParser.accessParser()
					.processElementAsForm("CENTER_FORM").getElementObj();
			for(WebElement e:ElementParser.accessParser().getListOfElements("ALL",element)){
				if(null!=e.getAttribute("data-dojo-attach-point") && e.getAttribute("data-dojo-attach-point").equals("addFilterButton") && e.isDisplayed()){
					flag=1;
					break;
				}
			}
			
			
			
			this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS : User should not be able to add the Pre and Post QC filters using the Add Filter button as the Add Filter button itself should not be present when user log in with viewer role......."
	  						 + " .. ", 1, "EQ", flag, 0);
	    
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_841 ..... ",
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
