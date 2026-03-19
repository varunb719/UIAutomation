package com.interra.baton.testcaseSuite.GOTO_FOLDER;

import java.io.File;
import java.net.InetAddress;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_AF023 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String> map;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Explore a file for SAN content location.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AF023");
		attributeMap.put("SVN_REVISION","73964");	
	}
	public POS_GUI_AF023 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AF023",	1);
		String TestDirpath = SuiteUtility.accessSuiteUtility().getXSANaddress() + File.separator + "Test_AF023";
		File TestDir = new File(TestDirpath);
		// if the directory does not exist, create it
		try {
			if (!TestDir.exists()) {
				TestDir.mkdir();
				TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  Test_AF023 Folder is now created.", 1);
			} else {
				TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  Test Folder already created.", 1);
			}
		} catch (Exception error) {
			TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  Test Folder not created.", 1);
		}
		SuiteUtility.accessSuiteUtility().directorycontentcopy(SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator + "BatonDump"+File.separator+"TestStreams"+File.separator+"MXF", TestDirpath);
		/**
		 * Register the above created directory as Content Location
		 */
		map = new TreeMap<String, String>();
		map.put("Name *", "TestSANLocation");
		map.put("Location *", TestDirpath);
		if (ContentLoc.accessContentLoc().isContentLocationExists(TestDirpath, 1)) {
			TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Content location already exists", 1);
		} else {
			ContentLoc.accessContentLoc().registerContentLoaction("SAN", map, 1);
			Browser.getBrowserInstance().delay(5);
		}
		/**
		 * Navigate to Folders Page.
		 */
		Navigator.navigateTo("FOLDERS");
		Browser.getBrowserInstance().delay(2);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if (elem.getAttribute("title") != null
					&& elem.getAttribute("title").equalsIgnoreCase("Click to explore registered locations")) {
				elem.click();
				TLM.accessTLM().addReport("ALB [Folders::scheduleTask] : Clicked on explore registered locations", 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		for (WebElement web : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if (web.getAttribute("class") != null && web.getAttribute("class").equalsIgnoreCase("newexploreinput")) {
				web.sendKeys(TestDirpath + File.separator + "10 minutes.mxf");
				web.sendKeys(Keys.ENTER);
				TLM.accessTLM().addReport("ALB [Folders::scheduleTask] : The File or Folder path is set in " + "Search Box  on Right side in BreadCrum.", 1);
				break;
			}
		}

		Browser.getBrowserInstance().delay(2);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("SCHEDULE");
		WebElement wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wb, "Name", "CheckBox","ON","Backward");
		elementparser = ElementParser.accessParser().processElementAsForm("FOLDERBUTTON");
		wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().selectPopupFormButton(wb, "verifyBtnDom");
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		Folders.accessFolders().clickonRadioButtonTestPlan(webelementpop, "Video Test Plan");
		Folders.accessFolders().clickverifybutton(webelementpop);
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		WebUtility.accessWebUtility().refreshBrowser();
		int flag = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("td",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			if (elem.getAttribute("class") != null && elem.getAttribute("class").contains("field-FileName")) {
				if(elem.getText().contains("10 minutes.mxf")){
					flag = 1;
				}
			}
		}
	
		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_AF023 ] : Baton successfully explored the path from SAN location and file got scheduled...",1,"EQ", flag , 1);
		/**
		 * Delete the outer directory created.
		 */
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(TestDirpath);
		if (TestDir.exists()) {
			TestDir.delete();
		}
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AF023", 1);
		// Delete Content Location
		String hostname = "unknown";
		try {
			InetAddress addr;
			addr = InetAddress.getLocalHost();
			hostname = addr.getHostName();
		} catch (Exception error) {
			TLM.accessTLM().addReport(" [ MESS | cleanState ] :  Hostname cannot be resolved.", 1);
		}
		String outerDirpath = SuiteUtility.accessSuiteUtility().getXSANaddress() + File.separator + "Test_AF023";
		String[] contentLocArr = { outerDirpath + " on " + hostname };
		ContentLoc.accessContentLoc().deleteConLocation(contentLocArr, 1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}
}