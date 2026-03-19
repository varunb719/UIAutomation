package com.interra.baton.testcaseSuite.Monitor;

import java.io.File;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J338_3 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user is able to save xml reports(Local).");
		attributeMap.put("JIRA_ID", "BTN-25965");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J338");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public POS_GUI_J338_3(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_J338.", 1);
		String firstFile = "10 minutes.mxf";
		String secondFile = "abc.mp3";
		String LocalDirpath = "D:\\" ;
		File LocalDir = new File(LocalDirpath + File.separator + "Local_338_3_test");
		try {
			if (!LocalDir.exists()) {
				LocalDir.mkdir();
				TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  Test Local Folder is now created.", 1);
			} else {
				TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  Test Folders already created.", 1);
			}
		} catch (Exception error) {
			TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  Test Folders not created.", 1);
		}
		SuiteUtility.accessSuiteUtility().directorycontentcopy(SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator + "BatonDump"+File.separator+"TestStreams"+File.separator+"MXF", LocalDirpath  + File.separator + "Local_338_3_test");
		SuiteUtility.accessSuiteUtility().directorycontentcopy(SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator + "BatonDump"+File.separator+"TestStreams"+File.separator+"smallStream", LocalDirpath  + File.separator + "Local_338_3_test");
		String firstFilePath = LocalDirpath  + File.separator + "Local_338_3_test" + File.separator+ firstFile ;
		String secondFilePath = LocalDirpath  + File.separator + "Local_338_3_test" + File.separator+ secondFile ;
		/**
		 * Register the above created directory as Content Location
		 */
		map = new TreeMap<String, String>();
		map.put("Name *", "TestLocation");
		map.put("Location *", "D:");
		if (ContentLoc.accessContentLoc().isContentLocationExists(LocalDirpath, 1)) {
			TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Content location already exists", 1);
		} else {
			ContentLoc.accessContentLoc().registerContentLoaction("san", map, 1);
			Browser.getBrowserInstance().delay(5);
		}
//		ContentLoc.accessContentLoc().registerlocalContentLoactionAPI();
		//Select each file above and schedule the same.
		Folders.accessFolders().scheduleTask(firstFilePath,"AllFormatTestPlan" ,"none");
		Browser.getBrowserInstance().delay(2);
		Folders.accessFolders().scheduleTask(secondFilePath,"AllFormatTestPlan" ,"none");
		Browser.getBrowserInstance().delay(2);
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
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
				web.sendKeys(LocalDirpath);
				web.sendKeys(Keys.ENTER);
				TLM.accessTLM().addReport("ALB [Folders::scheduleTask] : The File or Folder path is set in "
						+ "Search Box  on Right side in BreadCrum.", 1);
				break;
			}
		}
		
		Browser.getBrowserInstance().delay(15);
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
		 * Select each File that we have scheduled
		 */
		Navigator.navigateTo("TASKS");
		Browser.getBrowserInstance().delay(2);
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Clicked on First File.", 1 ,"EQ", 
				WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText(firstFile)),1);
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Clicked on Second File.", 1 ,"EQ", 
				WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText(secondFile)),1);
		/**
		 * Click on Save REports button
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(elem.isEnabled() && elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Save Reports"))){
				TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Clicked on Save Reports.", 1 ,"EQ", 
						WebUtility.accessWebUtility().clickElement(elem),1);
			}
		}
		/**
		 * Select XML Format from the dropdown
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(elem.getAttribute("data-dojo-attach-point")!= null && elem.getAttribute("data-dojo-attach-point").equals("ddButtonXML") && elem.getText().equals("XML")){
				TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Clicked on XML Dropdown Option.", 1 ,"EQ", 
						WebUtility.accessWebUtility().clickElement(elem),1);
			}
		}
		Browser.getBrowserInstance().delay(2);
		/**
		 * Select the content location on Popup
		 */
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		String hostname = "unknown";
		try {
			InetAddress addr;
			addr = InetAddress.getLocalHost();
			hostname = addr.getHostName();
			System.out.println(LocalDirpath + " on "+hostname);
		} catch (Exception error) {
			TLM.accessTLM().addReport(" [ MESS | cleanState ] :  Hostname cannot be resolved.", 1);
		}
		List<WebElement> List = new ArrayList<WebElement>();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span",webelementpop)){
			if(elem.getText().equals(LocalDirpath + " on "+hostname)) {
				TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Clicked on Path Location on Popup First Time.", 1 ,"EQ", 
						WebUtility.accessWebUtility().clickElement(elem),1);
				TestplanNew.accessTestplanNew().expandSectionTemplate(LocalDirpath + " on "+hostname);
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		/**
		 * Click on the Created Folder to save the xml Files 
		 */
		int bit = 0 ;
		 for(WebElement elem:ElementParser.accessParser().getListOfElements("span",webelementpop)){
			if(elem.getText().equals("Local_338_3_test") && elem.isDisplayed()  && bit == 1){
				Browser.getBrowserInstance().delay(2);
				TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Clicked on Created Folder on Content Location on Popup.", 1 ,"EQ", 
						WebUtility.accessWebUtility().clickElement(elem),1);
				break;
			} 
			if(elem.getText().equals(LocalDirpath + " on "+hostname) && bit == 0){
				bit = 1;
			}
		}
		 /**
		  * Clicked on Ok button
		  * 
		  * 
		  */
		 SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("OK");
		 
//		 List=ElementParser.accessParser().getListOfElements("button",webelementpop);
//		 for(WebElement elem:List){
//			if(elem.getAttribute("data-dojo-attach-point")!= null && elem.getAttribute("data-dojo-attach-point").equals("OkButton") && elem.getText().equals("OK")){
//				TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Clicked on OK Button on Popup.", 1 ,"EQ", 
//						WebUtility.accessWebUtility().clickElement(elem),1);
//			}
//		}
		 /**
		  * Verify xml files saved in the folder created.
		  */
		 Browser.getBrowserInstance().delay(180);
		File desDir = new File(LocalDirpath  + File.separator + "Local_338_3_test");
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
		 * Deleting the xml Files.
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
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(LocalDirpath + File.separator+ "Local_338_3_test");
		if(LocalDir.exists()){
			LocalDir.delete();
		}
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_J338 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		// Delete Content Location
		String LocalDirpath = SuiteUtility.accessSuiteUtility().getLocalDumpPath();
		String hostname = "unknown";
		try {
			InetAddress addr;
			addr = InetAddress.getLocalHost();
			hostname = addr.getHostName();
		} catch (Exception error) {
			TLM.accessTLM().addReport(" [ MESS | cleanState ] :  Hostname cannot be resolved.", 1);
		}
		String[] contentLocArr = { LocalDirpath + " on " + hostname };
		ContentLoc.accessContentLoc().deleteConLocation(contentLocArr, 1);
		TLM.accessTLM().addReport(" [ REPORT | cleanState ] : Content Location Removed. Successfully : ", 1);
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				TLM.accessTLM().addReport(" [ MESS | cleanState ] : Task not deleted. Error : " + e.toString(),1);
			}
	}
}