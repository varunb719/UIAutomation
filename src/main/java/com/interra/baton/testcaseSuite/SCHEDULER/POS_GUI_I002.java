package com.interra.baton.testcaseSuite.SCHEDULER;

import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_I002 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private XmlRpcClient AdminBaton;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<'Verify that priority of a file or folder can be set as low, normal or high>");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I002");
		attributeMap.put("SVN_REVISION", "64389");
	}

	public POS_GUI_I002(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I002.",1);
		/** Getting the Size of the File from the Explore Page */
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath()+"/MP3/Err_Omkara.mp3","Audio Test Plan" ,"Normal");
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath()+"/MP3/Main Hoon Don.mp3","Audio Test Plan" ,"Low");
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath()+"/MP3/13033b03.mp3","Audio Test Plan" ,"High");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		int Name=0;
		int Priority=0;
		int flag=0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			Table objTable = new Table(elem);
			Name = objTable.getColIdxOfHeader("File");
			Priority=objTable.getColIdxOfHeader("Priority");
			flag = 1;
			if(flag == 1){
				break;
				}
			}
		System.out.println("The Column name is "+Name);
		System.out.println("The Size of the file is  "+Priority);
		for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			Table objTable = new Table(elemObj);
			if(objTable.getCellInstance(0, Name).getText().equalsIgnoreCase("Err_Omkara.mp3")){
				for(WebElement e:ElementParser.accessParser().getListOfElements("ALL",objTable.getCellInstance(0, Priority))){
					if(null!=e.getAttribute("src") && e.getAttribute("src").contains("priority_normal.svg")){
						flag+=1;
						break;
					}
				}
			}
		}
			for (WebElement elemObj1 : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
				Table objTable1 = new Table(elemObj1);
				if(objTable1.getCellInstance(0, Name).getText().equalsIgnoreCase("Main Hoon Don.mp3")){
					for(WebElement e:ElementParser.accessParser().getListOfElements("ALL",objTable1.getCellInstance(0, Priority))){
						if(null!=e.getAttribute("src") && e.getAttribute("src").contains("priority_low.svg")){
							flag+=1;
							break;
						}
					}
				}
				
			}
				for (WebElement elemObj2 : ElementParser.accessParser().getListOfElements("table",
						ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
					Table objTable2 = new Table(elemObj2);
					if(objTable2.getCellInstance(0, Name).getText().equalsIgnoreCase("Err_Omkara.mp3")){
						for(WebElement e:ElementParser.accessParser().getListOfElements("ALL",objTable2.getCellInstance(0, Priority))){
							if(null!=e.getAttribute("src") && e.getAttribute("src").contains("priority_high.svg")){
								flag+=1;
								break;
							}
						}
					}
			
			
				}
			
	
	if(flag==3){
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Scheduler ] : 'Verify that priority of a file or folder can be set as low, normal or high>..........."
						 + " .. ", 1, "EQ", 1, 1);
	 return;
	}
	this.objBrowser.objTLM.addReport(
			" [ REPORT | Scheduler ] : 'Verify that priority of a file or folder can be set as low, normal or high>..........."
					 + " .. ", 1, "EQ", 0, 1);

	
				}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for POS_GUI_I002 ..... ",
						1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();

	}

}
