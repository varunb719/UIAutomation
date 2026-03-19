package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class SF_A_746 {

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
						"<Verify that Smart Folders with Unicode name can be deleted>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_746");
		attributeMap
				.put("SVN_REVISION",
						"76602");
	}

	public SF_A_746(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_746 ..... ",
		
						1);
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin",
				"admin");
		
//		try{
//			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
//			}catch(Exception e){}
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/뮻호뮻호";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
		SmartFolder.accessSmartFolder().registerSmartFolder(map);

		/**
		 * Delete one Smart Folder form the Front End 
		 */
		
		int flag=1;
		String smartfolderpath[]={path};
		SmartFolder.accessSmartFolder().deleteSmartFolder(smartfolderpath, 1);
		SmartFolder.accessSmartFolder().gotoSmartFolderPage();
		Browser.getBrowserInstance().delay(5);
//		for (WebElement element : ElementParser.accessParser()
//				.getListOfElements(
//						"div",
//						ElementParser.accessParser()
//								.processElementAsForm("CENTER_FORM")
//								.getElementObj())) {
//			if (element.getText().equals("No Smart Folder registered.")) {
//               flag=0;
//               break;
//			}
//		}
		Boolean display = objBrowser.getDriverInstance().findElement(By.xpath("//div[text()='No Smart Folder registered.']")).isDisplayed();
			 this.objBrowser.objTLM
				.addReport(" [Report::SmartFolder] :MESS: Smart Folder with Unicode name has beeen deleted successfully...............", 1,"EQ",display==true?1:0,1);
	
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_746 ..... ",
						1);
		
	}
}
