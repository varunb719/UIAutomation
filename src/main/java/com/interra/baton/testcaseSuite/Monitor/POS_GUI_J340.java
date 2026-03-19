package com.interra.baton.testcaseSuite.Monitor;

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
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J340 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that able to save xml with master check.");
		attributeMap.put("JIRA_ID", "BTN-25965");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J340");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public POS_GUI_J340(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_J340.", 1);
		String firstFile = "10 minutes.mxf";
		String secondFile = "abc.mp3";
		String srcpath = SuiteUtility.accessSuiteUtility().getSharedLocationPath();
		String firstFilePath = srcpath + File.separator + "BatonDump"+File.separator+"TestStreams"+File.separator+"MXF"+File.separator+ firstFile ;
		String secondFilePath = srcpath + File.separator + "BatonDump"+File.separator+"TestStreams"+File.separator+"smallStream"+File.separator+ secondFile ;
		
		//Select each file above and schedule the same.
		Folders.accessFolders().scheduleTask(firstFilePath,"AllFormatTestPlan" ,"none");
		Browser.getBrowserInstance().delay(2);
		Folders.accessFolders().scheduleTask(secondFilePath,"AllFormatTestPlan" ,"none");
		Browser.getBrowserInstance().delay(2);
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**
		 * Navigate to Search Under Tasks.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if(elem.isDisplayed() && elem.getAttribute("href").contains("#Tasks/Search") && elem.getText().contains("Search")) {
				TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Clicked on Search under Tasks.", 1 ,"EQ", 
						WebUtility.accessWebUtility().clickElement(elem),1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		/**
		 * Click on Search Button
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(elem.isDisplayed() && elem.getAttribute("data-dojo-attach-point").contains("searchbutton") && elem.getText().contains("Search")) {
				TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Clicked on Search Button Under Search.", 1 ,"EQ", 
						WebUtility.accessWebUtility().clickElement(elem),1);
					break;
			}
		}
		/**
		 * Select each File that we have scheduled and click on Save Reports.
		 */
		Browser.getBrowserInstance().delay(2);
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Clicked on Master Checkbox.", 1 ,"EQ", 
				WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("File")),1);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(elem.isEnabled() && elem.getText().equals("Save Reports")){
				TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Clicked on Save Reports.", 1 ,"EQ", 
						WebUtility.accessWebUtility().clickElement(elem),1);
				break;
			}
		}
		/**
		 * Select XML Format to save the reports.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(elem.getAttribute("data-dojo-attach-point")!= null && elem.getAttribute("data-dojo-attach-point").equals("ddButtonXML") && elem.getText().equals("XML")){
				TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Clicked on XML Dropdown Option.", 1 ,"EQ", 
						WebUtility.accessWebUtility().clickElement(elem),1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		/**
		 * Select the Content Location to save the reports on the popup.
		 */
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		List<WebElement> List = new ArrayList<WebElement>();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span",webelementpop)){
			if(elem.getText().equals(srcpath)) {
				TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Clicked on Path Location on Popup First Time.", 1 ,"EQ", 
						WebUtility.accessWebUtility().clickElement(elem),1);
				TestplanNew.accessTestplanNew().expandSectionTemplate(srcpath);
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		/**
		 * Click on the Folder to save the reports.
		 */
		int bit = 0 ;
		 for(WebElement elem:ElementParser.accessParser().getListOfElements("span",webelementpop)){
			if(elem.getText().equals("BatonDump") && elem.isDisplayed()  && bit == 1){
				Browser.getBrowserInstance().delay(2);
				TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Clicked on Baton Dump Location on Popup.", 1 ,"EQ", 
						WebUtility.accessWebUtility().clickElement(elem),1);
				if(!elem.isSelected()) {
					Browser.getBrowserInstance().delay(2);
					TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Clicked again on Baton Dump Location on Popup.", 1 ,"EQ", 
							WebUtility.accessWebUtility().clickElement(elem),1);
				}
				Browser.getBrowserInstance().delay(5);
				break;
			} 
			if(elem.getText().equals(srcpath) && bit == 0){
				bit = 1;
			}
		}
		 /**
		  * Click on OK button
		  */
		 List=ElementParser.accessParser().getListOfElements("button",webelementpop);
		 for(WebElement elem:List){
			if(elem.getAttribute("data-dojo-attach-point")!= null && elem.getAttribute("data-dojo-attach-point").equals("OkButton") && elem.getText().equals("OK")){
				TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Clicked on OK Button on Popup.", 1 ,"EQ", 
						WebUtility.accessWebUtility().clickElement(elem),1);
				break;
			}
		}
		 /**
		  * Verify the saved files.
		  */
		 Browser.getBrowserInstance().delay(12);
		String desDirPath = srcpath + File.separator + "BatonDump";
		File desDir = new File(desDirPath);
		File[] listdesFiles = desDir.listFiles();
		int flag =0;
		for (File xmlfile: listdesFiles) {
			String filename = xmlfile.getName();
			if((filename.endsWith(".xml")||filename.endsWith(".XML")) && (filename.contains("10 minutes") || filename.contains("abc"))) {
				flag ++;
			}
		}
		System.out.println(flag);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  All the xml files are present.", 1,
				"EQ",flag , 2);
		/**
		 * Delete the xml files saved after verification.
		 */
		for (File xmlfile: listdesFiles) {
			String filename = xmlfile.getName();
			if((filename.endsWith(".xml")||filename.endsWith(".XML")) && (filename.contains("10 minutes") || filename.contains("abc"))) {
				xmlfile.delete();
			}
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_J340 ..... ", 1);
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}
	}
}