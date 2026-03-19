package com.interra.baton.testcaseSuite.SCHEDULER;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_I047 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO",
						"<'Verify that baton reports the file size delilmited>");
		attributeMap.put("JIRA_ID", "BTN-23197");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I047");
		attributeMap
				.put("SVN_REVISION",
						"64389");
	}

	public POS_GUI_I047(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I047.",	1);
		/** Getting the Size of the File from the Explore Page  **/
		int Name=-1,Size =-1;
		String getSize=null;
		Folders.accessFolders().gotoFoldersPage();
		Browser.getBrowserInstance().delay(10);
//		List<WebElement> list = new ArrayList<WebElement>();
//		list = ElementParser.accessParser().getListOfElements("input",ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj());
//		for (WebElement web : list) {
//			if(web.getAttribute("class")!=null && web.getAttribute("class").equalsIgnoreCase("exploreinput")){
////				web.clear();
//				web.sendKeys(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
//						+ "/StreamsForQualityChecks/InternallyGenerated/VideoQualityChecks/BlackBars/blackbar.m2v");
//                web.sendKeys(Keys.ENTER);
//                this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : The File or Folder "
//                		+ "path is set in Search Box  on Right side in BreadCrum.......", 1);
//                }
//			}
		/** According to 7.2 **/
		for (WebElement web : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if(web.getAttribute("title")!=null && web.getAttribute("title").equalsIgnoreCase("Click to explore registered locations")){
                web.click();
                this.objBrowser.objTLM.addReport("ALB [Folders:: scheduleTaskWithVersion] : Clicked on explore registered locations", 1);
                break;
                }
			}
		
		Browser.getBrowserInstance().delay(2);
		for (WebElement web : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if(web.getAttribute("class")!=null && web.getAttribute("class").equalsIgnoreCase("newexploreinput")){
//				web.clear();
				web.sendKeys(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
						+ "/StreamsForQualityChecks/InternallyGenerated/VideoQualityChecks/BlackBars/blackbar.m2v");
                web.sendKeys(Keys.ENTER);
                this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : The File or Folder path is set in "
                		+ "Search Box  on Right side in BreadCrum.", 1);
                break;
			}
			
		}
		Browser.getBrowserInstance().delay(10);
		int flag=0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			Table objTable = new Table(elem);
			Name = objTable.getColIdxOfHeader("Name");
			Size=objTable.getColIdxOfHeader("Size");
			flag = 1;
		
		if(flag == 1){
			break;
			}
		}
		System.out.println("The Column name is "+Name);
		System.out.println("The Size of the file is  "+Size);
		for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			Table objTable = new Table(elemObj);
			if(objTable.getCellInstance(0, Name).getText().equalsIgnoreCase("blackbar.m2v")){
				getSize=objTable.getCellInstance(0, Size).getText();
			}
		}
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		/** Now Schedule File */
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath()+"/StreamsForQualityChecks/InternallyGenerated/VideoQualityChecks/BlackBars/blackbar.m2v", "Video Test Plan" ,"null");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		flag=0;
		TreeMap<String, TreeMap<String,String>> map = new TreeMap<String, TreeMap<String,String>>();
		map=MonitorTask.accessMonitorTask().getReportPreviewInfo("blackbar.m2v", "File Info");
		System.out.println("The value of the map is   "+map);
		if( map.get("File Info").get(SuiteUtility.accessSuiteUtility().getValue("File Size")).equals("220.55 KB (225,842 bytes)") || 
				map.get("File Info").get(SuiteUtility.accessSuiteUtility().getValue("File Size")).equals("220.55 KB (2,25,842 bytes)")){
			flag = 1;
			}
	this.objBrowser.objTLM.addReport(" [ REPORT | SCHEDULER ] :   Baton reports the file size delilmited.",1,"EQ",flag, 1);
	}
			
	
	
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for POS_GUI_I047 ..... ",
						1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();

	}

}
