package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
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

public class SF_A_037 {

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
		attributeMap.put("SCENARIO","<Verify that by default the smart folder is set as Idle..>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_037");
		attributeMap.put("SVN_REVISION","71973");
	}

	public SF_A_037(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_037.",	1);
		/** Register Smart Folder  */
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator + "BatonDump" + File.separator + "WatchDump" 
				+ File.separator + "watch_2";
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		SmartFolder.accessSmartFolder().selectoptionfromTaskDropDown("Folders/SmartFolders/List");
		Browser.getBrowserInstance().delay(10);
		for (WebElement element:ElementParser.accessParser().getListOfElements(
				"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
			if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
				element.click();
				this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);   
			}
		}
		//To Check in Master need to do it as 
		for (WebElement element:ElementParser.accessParser().getListOfElements(
				"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
			if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("upButton")){
				element.click();
				this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Up button in header Section", 1);   
			}
		}

		int fileName = -1;
		int pathName=-1;
		int Status=-1;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
			Table objTable = new Table(elem);
			fileName = objTable.getColIdxOfHeader("Name");
			pathName=objTable.getColIdxOfHeader("Folder Path");
			Status=objTable.getColIdxOfHeader("Status");
			if (fileName > 0 && pathName>0 && Status>0)

				break;
		}
		List<WebElement> l= new ArrayList<WebElement>();
		l=ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj());
		l.remove(0);
		for (WebElement elem : l){
			Table objTable = new Table(elem);
			if(objTable.getTextOfCell(0, pathName).equals(path)){
				for(WebElement element:ElementParser.accessParser().getListOfElements("span",objTable.getCellInstance(0, Status))){
					System.out.println("The Value under that is   "+element.getAttribute("class"));
					if(null!=element.getAttribute("class") && element.getAttribute("class").equals("notwatchedicon")){
						this.objBrowser.objTLM.addReport(" [Report |SmartFolder] : By default smartfolder is in idle state...... ", 1, "EQ", 1, 1); 	   
						return;
					}
				}

			}

		}
		this.objBrowser.objTLM.addReport(" [Report |SmartFolder] : By default smartfolder is in idle state...... ", 1, "EQ", 0, 1); 	    
	}
		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_037 ..... ",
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
			}
		catch(Exception e){
				e.printStackTrace();
				}
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
	
	}

}
