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

public class POS_GUI_J338_2 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user is able to save xml reports(Shared).");
		attributeMap.put("JIRA_ID", "BTN-25965");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J338");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public POS_GUI_J338_2(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_J338.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		String firstFile = "10 minutes.mxf";
		String secondFile = "abc.mp3";
		String srcpath = SuiteUtility.accessSuiteUtility().getSharedLocationPath();
		String firstFilePath = srcpath + File.separator + "BatonDump"+File.separator+"TestStreams"+File.separator+"MXF"+File.separator+ firstFile ;
		String secondFilePath = srcpath + File.separator + "BatonDump"+File.separator+"TestStreams"+File.separator+"smallStream"+File.separator+ secondFile ;
		
		//Select each file above and schedule the same.
		/** Schedule some files. **/
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("AllFormatTestPlan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(firstFilePath);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :First File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		
		Vector verifyFileParams1 = new Vector();
		verifyFileParams1.addElement("AllFormatTestPlan");
		verifyFileParams1.addElement("");
		verifyFileParams1.addElement("Normal");
		verifyFileParams1.addElement(secondFilePath);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Second File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
//		Folders.accessFolders().scheduleTask(firstFilePath,"AllFormatTestPlan" ,"none");
//		Browser.getBrowserInstance().delay(2);
//		Folders.accessFolders().scheduleTask(secondFilePath,"AllFormatTestPlan" ,"none");
//		Browser.getBrowserInstance().delay(2);
//		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**
		 * Select each File that we have scheduled
		 */
		Browser.getBrowserInstance().delay(2);
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Clicked on First File.", 1 ,"EQ", 
				WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText(firstFile)),1);
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Clicked on Second File.", 1 ,"EQ", 
				WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText(secondFile)),1);
		/**
		 * Click on Save Reports.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(elem.isEnabled() && elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Save Reports"))){
				TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Clicked on Save Reports.", 1 ,"EQ", 
						WebUtility.accessWebUtility().clickElement(elem),1);
				break;
			}
		}
		/**
		 * Select XML From the dropdown.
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
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		List<WebElement> List = new ArrayList<WebElement>();
		/**
		 * Click on the PAth of Content Location.
		 */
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
		  * Click on OK Button.
		  */
		 
		 SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("OK");
//		 List=ElementParser.accessParser().getListOfElements("button",webelementpop);
//		 for(WebElement elem:List){
//			if(elem.getAttribute("data-dojo-attach-point")!= null && elem.getAttribute("data-dojo-attach-point").equals("OkButton") && elem.getText().equals("OK")){
//				TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Clicked on OK Button on Popup.", 1 ,"EQ", 
//						WebUtility.accessWebUtility().clickElement(elem),1);
//				break;
//			}
//		}
		 /**
		  * Verification of XML Files.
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
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  All the xml files are present.", 1,
				"EQ",flag , 2);
		/**
		 * Delete the saved xml Files.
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
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_J189 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Task not deleted. Error : " + e.toString(),1);
			}
	}
}