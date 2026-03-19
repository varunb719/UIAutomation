package com.interra.baton.testcaseSuite.SCHEDULER;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import javax.tools.Tool;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_I324 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String> map;
	TreeMap<String, String> User1;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that user should not select the same folder in source and destination "
				+ "folder in post qc manual submission page ");
		attributeMap.put("JIRA_ID", "none");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I324");
		attributeMap.put("SVN_REVISION", "70947");
	}

	public POS_GUI_I324(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I324.", 1);
		String Path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+File.separator+"BatonDump"+File.separator+"WatchDump";
		/** Copy file in watch folder.**/
		SuiteUtility.accessSuiteUtility().filecopy(SuiteUtility.accessSuiteUtility().getSharedLocationPath()
				+File.separator+"BatonDump"+File.separator+"TestStreams"+File.separator+"MXF"+File.separator+"10 minutes.mxf", Path +File.separator+"watch_1");
		HashMap<String, String> Details = new HashMap<String, String>();
		Details.put("Path", Path + File.separator+"watch_1"+File.separator+"10 minutes.mxf");
		Details.put("TestPlan", "Material eXchange Format (MXF) Test Plan");
		Details.put("Priority", "null");  
		String Action = "With file" ; 
		HashMap<String, String> Actionmap = new HashMap<String, String>(); 
		Actionmap.put("QOperation", "ON");
		Actionmap.put("QWarning", "OFF");
		Actionmap.put("QAction", "Move file to");
		Actionmap.put("QFileLocation", Path + File.separator+"watch_1");
		Actionmap.put("POperation", "ON");
		Actionmap.put("PWarning", "OFF");
		Actionmap.put("PAction", "Move file to");
		Actionmap.put("PFileLocation",Path + File.separator+"watch_1");
		
		HashMap<String, HashMap<String, String>> Alertmap = new HashMap<String, HashMap<String, String>>();
		
		Folders.accessFolders().schedulerWithPostAction(Details, Action, Actionmap, Alertmap);
		String Xpath = "//label[text()='Include files with warning(s)']//following::span[1]";
		WebElement wb = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		wb.click();
		WebElement elm = SuiteUtility.accessSuiteUtility().getDivElement("quarantineerrors");
		String Tooltip = elm.getText();
//		String Tooltip = SuiteUtility.accessSuiteUtility().getToolTipMessage(wb);
//		wb = null;
//		wb = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
//		Tooltip = SuiteUtility.accessSuiteUtility().getToolTipMessage(wb);
		this.objBrowser.objTLM.addReport(" [ Mess | TestCase ] : Message : " + Tooltip,1);
        if(Tooltip.equals("Destination cannot be same as current folder location.")){
        	this.objBrowser.objTLM.addReport(" [ Mess | TestCase ] : user should not select the same folder in source and destination "
				+ "folder in post qc manual submission page",1,"EQ",1,1);
        }
        else{
        	this.objBrowser.objTLM.addReport(" [ Mess | TestCase ] : user should not select the same folder in source and destination "
				+ "folder in post qc manual submission page",1,"EQ",0,1);
        }

		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_I324.", 1);
		String Path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/";
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(Path + "quar_1");
	}
}