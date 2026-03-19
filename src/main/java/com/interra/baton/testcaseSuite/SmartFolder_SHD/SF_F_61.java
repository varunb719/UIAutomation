package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.guiDataBase.SmartFolderOR;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_F_61 {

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
		attributeMap.put("SCENARIO","Verify that the Users with Administrator rights has the authority to change the “Virtual Smart Folder” permissions of Any other user.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_F_61,SF_F_62");
		attributeMap.put("SVN_REVISION","72734");
		attributeMap.put("Edition", "NotStandard");
	}

	public SF_F_61(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_F_61 ..... ",
		
						1);
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Name",new String[]{"Virtual_SF_61"});
		map.put("Description",new String[]{ "Virtual Smart Folder"});
		
		SmartFolder.accessSmartFolder().CreateVirtualSmartFolder(map);
		
		
		Navigator.navigateTo("Users");
		Accounts.accessAccounts().openAccount("planner");
		Accounts.accessAccounts().NavigateToPermissionsinAccountSection();
		
		String xpath = "//span[text()='Virtual Smart Folders']";
		WebElement VSFElement = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		
		this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS :Clicked on Virtual Smart Folders tab in user permission section"
	  						 + " .. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(VSFElement) == 1 ? 1 : 0, 1);
		
		
		
		WebElement toggleSwitchList = SmartFolderOR.getDisplayedElement("TOGGGLESWITCH");
		
		this.objBrowser.objTLM.addReport(
  				" [ REPORT | Smart Folder ] :MESS :Toggle switch is avilable to change the permissions of user - planner by user - admin"
  						 + " .. ", 1, "EQ", toggleSwitchList.isDisplayed() == true? 1 : 0, 1);
		
		xpath = "//div[@data-dojo-attach-point='edit']";
		WebElement editButton = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		
		//int editButton = WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		this.objBrowser.objTLM.addReport(
  				" [ REPORT | Smart Folder ] :MESS :Edit button is also available to change the permissions of user - planner by user - admin"
  						 + " .. ", 1, "EQ", editButton.isDisplayed() == true ? 1 : 0, 1);
		
		/************************
		 *SF_F_62*
		 ************************/
		
		Home.accessHome().batonLogout(1);
		Browser.getBrowserInstance().delay(3);
		Home.accessHome().batonLogin("planner","planner", 1);
		
		Navigator.navigateTo("Users");
		Accounts.accessAccounts().openAccount("planner");
		Accounts.accessAccounts().NavigateToPermissionsinAccountSection();
		
		xpath = "//span[text()='Virtual Smart Folders']";
		VSFElement = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		
		this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS :Clicked on Virtual Smart Folders tab in user permission section"
	  						 + " .. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(VSFElement) == 1 ? 1 : 0, 1);
		
		toggleSwitchList = SmartFolderOR.getDisplayedElement("TOGGGLESWITCH");
		
		xpath = "//div[@data-dojo-attach-point='edit']";
		List<WebElement> editButtonList = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath));
		
		this.objBrowser.objTLM.addReport(
  				" [ REPORT | Smart Folder ] :MESS :Toggle switch is avilable on the view when planner is logged in but edit button is not present "
  						 + " .. ", 1, "EQ", (toggleSwitchList.isDisplayed() == true && editButtonList.size()==0)  ? 1 : 0, 1);
}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_F_61..... ",
						1);
		Home.accessHome().batonLogout(1);
		Browser.getBrowserInstance().delay(3);
		Home.accessHome().batonLogin("admin","admin", 1);
		
		
		SmartFolder.accessSmartFolder().deleteVirtualSmartFolder("Virtual_SF_61");
		
		
	}
}
