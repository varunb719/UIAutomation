package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_F_003 {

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
		attributeMap.put("SCENARIO","Verify that user can not register Virtual Smart Folder.-through Viewer login.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "SF_F_003");
		attributeMap.put("SVN_REVISION","72734");
	}

	public SF_F_003(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_F_003 ..... ",
		
						1);
	
		
		HashMap <String, String> LoginID = new HashMap <String, String>();
		LoginID.put("Login ID", "viewer");
		HashMap <String, String> Roles = new HashMap <String, String>();
		Roles.put("Baton Viewer", "yes");
		Roles.put("System Administrator", "no");
		Roles.put("User", "no");
		HashMap <String, HashMap <String, String>> data = new HashMap <String, HashMap <String, String>>();
		data.put("Login ID", LoginID);
		data.put("Roles", Roles);
		Accounts.accessAccounts().editUserAccount(data, "Save");
		
		
		
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Name",new String[]{"Virtual_SF_VIEWER"});
		map.put("Description",new String[]{ "Virtual Smart Folder"});
	    SmartFolder.accessSmartFolder().CreateVirtualSmartFolder(map);
	    
	    
	    Home.accessHome().batonLogout(1);
	    Browser.getBrowserInstance().delay(5);
		Home.accessHome().batonLogin("viewer", "viewer", 1);
	    
	    Navigator.navigateTo("Virtual Smart Folders");
	    
	    SuiteUtility.accessSuiteUtility().waitForPageLoading();
		
	    Boolean status = Browser.getBrowserInstance().getDriverInstance().findElement(By.cssSelector("button[data-dojo-attach-point='registerVirtualSfButton']")).isDisplayed();
		
	    this.objBrowser.objTLM.addReport(" [ REPORT | Smart Folder ] :MESS : Viewer is not able to add virtual smart folder" + " .. ", 1, "EQ", status==true?0:1, 1);
	    
	    SmartFolder.accessSmartFolder().openVirtualSmartFolder("Virtual_SF_VIEWER");
	    
	    
	    status = Browser.getBrowserInstance().getDriverInstance().findElement(By.cssSelector("button[data-dojo-attach-point='addFilterButton']")).isDisplayed();
	    
	    this.objBrowser.objTLM.addReport(" [ REPORT | Smart Folder ] :MESS : Viewer is not able to edit virtual smart folder" + " .. ", 1, "EQ", status==true?0:1, 1);
	    
	  
	    	  
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_F_003..... ",
						1);
		/**  Delete Task. */
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		try{
			SmartFolder.accessSmartFolder().deleteVirtualSmartFolder("Virtual_SF_VIEWER");
		}
		catch(Exception e){
			
		}
	}
		
	}