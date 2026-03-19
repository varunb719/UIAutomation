package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class SF_A_742 {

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
						"<Verify that a user can delete a single Smart Folder..>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_A_742");
		attributeMap
				.put("SVN_REVISION",
						"76602");
	}

	public SF_A_742(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_742 ..... ",
		
						1);
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/quar_2";
		String path1=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
		String path2=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		AdminBaton=SuiteUtility.accessSuiteUtility().GetBatonObject("admin","admin");
		Vector vecot= new Vector();
		vecot.add(path);
		try{
			AdminBaton.execute("Planner.SmartFolders.register", vecot);	
			}
			catch(Exception e){
			}
		
		vecot= new Vector();
		vecot.add(path1);
		try{
			AdminBaton.execute("Planner.SmartFolders.register", vecot);	
			}
			catch(Exception e){
			}

		vecot= new Vector();
		vecot.add(path2);
		try{
			AdminBaton.execute("Planner.SmartFolders.register", vecot);	
			}
			catch(Exception e){
			}

		
		/**
		 * Delete one Smart Folder form the Front End 
		 */
		
		int flag=1;
		String smartfolderpath[]={path1};
		SmartFolder.accessSmartFolder().deleteSmartFolder(smartfolderpath, 1);
		SmartFolder.accessSmartFolder().gotoSmartFolderPage();
		Browser.getBrowserInstance().delay(5);
//		for (WebElement element : ElementParser.accessParser()
//				.getListOfElements(
//						"div",
//						ElementParser.accessParser()
//								.processElementAsForm("HEADER_SETTING")
//								.getElementObj())) {
//			if (null != element.getAttribute("data-dojo-attach-point")
//					&& element.getAttribute("data-dojo-attach-point").equals(
//							"dropDownButton")) {
//				element.click();
//				this.objBrowser.objTLM
//						.addReport(
//								"MESS : Home | Click on Right Side Drop Down button in header Section",
//								1);
//			}
//		}
		int fileName = -1;
		int pathName = -1;
		for (WebElement elem : ElementParser.accessParser().getListOfElements(
				"table",
				ElementParser.accessParser()
						.processElementAsForm("SEARCHTABLE").getElementObj())) {
			Table objTable = new Table(elem);
			fileName = objTable.getColIdxOfHeader("Name");
			pathName = objTable.getColIdxOfHeader("Folder Path");
			if (fileName > 0 && pathName > 0)
				break;
		}
		List<WebElement> l = new ArrayList<WebElement>();
		l = ElementParser.accessParser().getListOfElements(
				"table",
				ElementParser.accessParser()
						.processElementAsForm("SEARCHTABLE").getElementObj());
		l.remove(0);
		for (WebElement elem : l) {
			Table objTable = new Table(elem);
			System.out.println("The value of the Test cases object is   "+objTable.getTextOfCell(0, pathName));
			if (objTable.getTextOfCell(0, pathName).equalsIgnoreCase(path1)) {
			flag=0;
			
			break;
			}
			
			}
		
			 this.objBrowser.objTLM
				.addReport(" [Report::SmartFolder] :MESS: The Selected Smart Folder has beeen deleted successfully...............", 1,"EQ",flag,1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_742 ..... ",
						1);
		SmartFolder.accessSmartFolder().deleteSmartFolder();
		
	}
}
