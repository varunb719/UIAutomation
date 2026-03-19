package com.interra.baton.testcaseSuite.Monitor;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J341 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that able to save XML if location is in Unicode.");
		attributeMap.put("JIRA_ID", "BTN-25955");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J341");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public POS_GUI_J341(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_J341.", 1);
		String firstFile = "10 minutes.mxf";
		String secondFile = "abc.mp3";
		String srcpath = SuiteUtility.accessSuiteUtility().getSharedLocationPath();
		String firstFilePath = srcpath + File.separator + "BatonDump"+File.separator+"TestStreams"+File.separator+"MXF"+File.separator+ firstFile ;
		String secondFilePath = srcpath + File.separator + "BatonDump"+File.separator+"TestStreams"+File.separator+"smallStream"+File.separator+ secondFile ;
		File LocalDir = new File(srcpath + File.separator + "unicode_341_뮻호뮻호1");
		try {
			if (!LocalDir.exists()) {
				LocalDir.mkdir();
				TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  Unicode Folder is now created.", 1);
			} else {
				TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  Unicode already created.", 1);
			}
		} catch (Exception error) {
			TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  Unicode not created.", 1);
		}
		//Select each file above and schedule the same.
		Folders.accessFolders().scheduleTask(firstFilePath,"AllFormatTestPlan" ,"none");
		Browser.getBrowserInstance().delay(2);
		Folders.accessFolders().scheduleTask(secondFilePath,"AllFormatTestPlan" ,"none");
		Browser.getBrowserInstance().delay(2);
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**
		 * Navigated back to Explorer and navigate to Baton Dump Content Location in order to refresh content location on popup
		 */
		Navigator.navigateTo("FOLDERS");
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getAttribute("href").contains("#Folders/Explorer/Browse")) {
				TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Navigated to Explorer.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		for (WebElement web : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if (web.getAttribute("title") != null
					&& web.getAttribute("title").equalsIgnoreCase("Click to explore registered locations")) {
				web.click();
				TLM.accessTLM().addReport("ALB [Folders::scheduleTask] : Clicked on explore registered locations", 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		for (WebElement web : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if (web.getAttribute("class") != null && web.getAttribute("class").equalsIgnoreCase("newexploreinput")) {
				web.sendKeys(srcpath);
				web.sendKeys(Keys.ENTER);
				TLM.accessTLM().addReport("ALB [Folders::scheduleTask] : The File or Folder path is set in "
						+ "Search Box  on Right side in BreadCrum.", 1);
				break;
			}
		}
		/**
		 * Click on Refresh Button
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("button",
				ElementParser.accessParser().processElementAsForm("SCHEDULE").getElementObj())) {
			if (elem.getText().contains("Refresh")) {
				TLM.accessTLM().addReport(
						" [ Testcase | executeTestcase ] : Refresh Button is clicked after selecting Content Location.",
						1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		/**
		 * Select each File through Master checkbox that we have scheduled
		 */
		Navigator.navigateTo("TASKS");
		Browser.getBrowserInstance().delay(2);
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Clicked on Master Checkbox.", 1 ,"EQ", 
				WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("File")),1);
		/**
		 * Click On Save Reports 
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(elem.isEnabled() && elem.getText().equals("Save Reports")){
				TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Clicked on Save Reports.", 1 ,"EQ", 
						WebUtility.accessWebUtility().clickElement(elem),1);
				break;
			}
		}
		/**
		 * Select XML Option from the dropdown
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
		 * Select the path location on the Popup.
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
		 * Select the Folder in which the above xml files to be saved.
		 */
		int bit = 0 ;
		 for(WebElement elem:ElementParser.accessParser().getListOfElements("span",webelementpop)){
			if(elem.getText().equals("unicode_341_뮻호뮻호1") && elem.isDisplayed()  && bit == 1){
				Browser.getBrowserInstance().delay(2);
				TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Clicked on Unicode Location on Popup.", 1 ,"EQ", 
						WebUtility.accessWebUtility().clickElement(elem),1);
				Browser.getBrowserInstance().delay(2);
				if(!elem.isSelected()) {
					TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Clicked on Unicode Location on Popup.", 1 ,"EQ", 
							WebUtility.accessWebUtility().clickElement(elem),1);
					Browser.getBrowserInstance().delay(2);
				}
				break;
			} 
			if(elem.getText().equals(srcpath) && bit == 0){
				bit = 1;
			}
		}
		 /**
		  * Click on OK Button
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
		  * Verify the xml files at the destination.
		  */
		Browser.getBrowserInstance().delay(20);
		String desDirPath = srcpath + File.separator + "unicode_341_뮻호뮻호1";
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
		 * After verification, delete the verification folder.
		 */
		for (File xmlfile: listdesFiles) {
			String filename = xmlfile.getName();
			if((filename.endsWith(".xml")||filename.endsWith(".XML")) && (filename.contains("10 minutes") || filename.contains("abc"))) {
				xmlfile.delete();
			}
		}
		/**
		 * Deleting the created directory.
		 */
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(desDirPath);
		if(desDir.exists()){
			desDir.delete();
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_J189.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Task not deleted. Error : " + e.toString(),1);
			}
		/**
		 * Navigated back to Explorer and navigate to Baton Dump Content Location in order to refresh content location on popup
		 */
		Navigator.navigateTo("FOLDERS");
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getAttribute("href").contains("#Folders/Explorer/Browse")) {
				TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Navigated to Explorer.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		for (WebElement web : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if (web.getAttribute("title") != null
					&& web.getAttribute("title").equalsIgnoreCase("Click to explore registered locations")) {
				web.click();
				TLM.accessTLM().addReport("ALB [Folders::scheduleTask] : Clicked on explore registered locations", 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		for (WebElement web : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if (web.getAttribute("class") != null && web.getAttribute("class").equalsIgnoreCase("newexploreinput")) {
				web.sendKeys(SuiteUtility.accessSuiteUtility().getSharedLocationPath());
				web.sendKeys(Keys.ENTER);
				TLM.accessTLM().addReport("ALB [Folders::scheduleTask] : The File or Folder path is set in "
						+ "Search Box  on Right side in BreadCrum.", 1);
				break;
			}
		}
		/**
		 * Click on Refresh Button
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("button",
				ElementParser.accessParser().processElementAsForm("SCHEDULE").getElementObj())) {
			if (elem.getText().contains("Refresh")) {
				TLM.accessTLM().addReport(
						" [ Testcase | executeTestcase ] : Refresh Button is clicked after selecting Content Location.",
						1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
	}
}