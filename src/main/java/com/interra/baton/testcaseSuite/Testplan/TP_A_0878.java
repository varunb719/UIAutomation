package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_A_0878 {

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
						"<Verify that in a Registered Smart Folder a Search Test Plan text box is there in the test plan selector dialog to search the test plans.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_0878");
		attributeMap.put("SVN_REVISION","77807");
	}

	public TP_A_0878(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for TP_A_0878 ..... ", 1);
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		 TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		
		/**
		 * Change the Smart folder to Advance mode
		 */
	    //SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);
	    this.objBrowser.setAPIStepMark(1);
	    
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
						"ALB [SmartFolder::addPrePostQC] : This Api is used to Add Pre qc or post QC in Advance Mode ....",
						1);

		SmartFolder.accessSmartFolder().clickonAddFilter(path);
		this.objBrowser.setAPIStepMark(1);
		SmartFolder.accessSmartFolder().addingCondition(outermap, "Pre QC");

		  WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup("Choose Test Plan");
		for (WebElement e : ElementParser.accessParser().getListOfElements("input", webelementpop)) {
			if (null != e.getAttribute("data-dojo-attach-point")
					&& e.getAttribute("data-dojo-attach-point").contains("searchTP")) {
		
				e.clear();
				e.click();
				e.sendKeys("Advanced");
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup("Choose Test Plan");
		for (WebElement element : ElementParser.accessParser().getListOfElements("option", webelementpop)) {
			if (element.getText().equals("50")) {
				TLM.accessTLM().addReport(" [ Folders | Click on Row Page ] : " + "Row per page 50 selected " + " .. ",
						1, "EQ", WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
				break;
			}
		}
		List<String> testPlanName = new ArrayList<String>();
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup("Choose Test Plan");
		try {
			for (WebElement tab : ElementParser.accessParser().getListOfElements("table", webelementpop)) {
				Table objTable = new Table(tab);
				try {
					for (WebElement ele : objTable.getElementObjListOfCell(0, 1)) {
						System.out.println("The Element in the " + ele.getText());
						testPlanName.add(ele.getText());
					}
				} catch (Exception e) {}
			}
		} catch (Exception e) {
		}
		System.out.println("The Test Plan for the testplan is  " + testPlanName);
		if (testPlanName.contains("Advanced Systems Format (ASF) Test Plan")) {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Testcase ] :  whenever user enter any text in the Search Test Plan text box, then test plans containing those words/letters will be displayed for selection",
					1, "EQ", 1, 1);
		
		} else {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Testcase ] : whenever user enter any text in the Search Test Plan text box, then test plans containing those words/letters will be displayed for selection ",
					1, "EQ", 0, 1);
		}

	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_GUI_1422 ..... ",
						1);
		/**  Delete Task. */
		
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
	}
}
