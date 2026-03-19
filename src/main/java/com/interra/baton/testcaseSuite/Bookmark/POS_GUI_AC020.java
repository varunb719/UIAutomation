package com.interra.baton.testcaseSuite.Bookmark;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.commons.io.FileUtils;
import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_AC020 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify the scenario when the file to be scheduled from a bookmarked folder is deleted from its physical location  before selecting the testplan");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AC020");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public POS_GUI_AC020(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_AC020.", 1);
		String srcpath = SuiteUtility.accessSuiteUtility().getSharedLocationPath();
		String srcfolderPath = srcpath + File.separator + "BatonDump"+File.separator+"TestStreams"+File.separator+"MP3";
		String destfolderPath = srcpath + File.separator +"BatonDump"+ File.separator +"WatchDump"+ File.separator +"TestingBookmark";
		File desDir = new File(destfolderPath);
	    // if the directory does not exist, create it
		try{
			if (!desDir.exists()) {
				desDir.mkdir();
				} else{
					TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  Folder already created.", 1);
				}
		}catch(Exception error ){
			TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  Folder not created.", 1);
		}
		SuiteUtility.accessSuiteUtility().directorycontentcopy(srcfolderPath, destfolderPath);
		Folders.accessFolders().addBookMark(destfolderPath);
		Browser.getBrowserInstance().delay(5);
		List<String> internalList = new ArrayList<String>();
		internalList = Folders.accessFolders().VerifyFolderIsBookMarked();
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  Folder is book marked.", 1,"EQ", internalList.contains("TestingBookmark")?1:0, 1);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if (elem.getAttribute("class").contains("normalLink") && elem.getText().contains(destfolderPath)) {
				TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Path selected from the bookmarked folder.", 1 ,"EQ", 
						WebUtility.accessWebUtility().clickElement(elem),1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Click on Checkbox to select all FIles.", 1 ,"EQ", 
				WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Name")),1);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("EXPLORER_ACTIONS").getElementObj())) {
			if (elem.getText().contains("Verify")) {
				TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Clicked on Verify Button", 1 ,"EQ", 
						WebUtility.accessWebUtility().clickElement(elem),1);
				break;
			}
		}
		/**   **/
		Browser.getBrowserInstance().delay(4);
		File[] listdesFiles = desDir.listFiles();
		String deletedFile = listdesFiles[1].getName();
	    listdesFiles[1].delete();
		
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		/** Select the radio button for TestPlan **/
		WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Material eXchange Format (MXF) Test Plan", "RadioButton", "ON", "Backward");
		Browser.getBrowserInstance().delay(3);
        //Click verify button
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		Folders.accessFolders().clickverifybutton(webelementpop);
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		Browser.getBrowserInstance().delay(5);
		
		ArrayList<String> taskList=new ArrayList<String>();
		taskList=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit();
		HashMap<String, HashMap<String, String>> map1 = MonitorTask.accessMonitorTask().getSummarizeResult();
		HashMap<String, String> s = map1.get("Task Status Summary");
		int flag1 = 0;
		if(s.toString().contains(SuiteUtility.accessSuiteUtility().getValue("Cancelled"))) {
			flag1 = 1;
		}
		TLM.accessTLM().addReport(
				" [ REPORT | TestCase ] :  Task is cancelled.",1, "EQ", flag1, 1);
		int correcttasklist = 1;
		for(File file : listdesFiles){
			if(!taskList.contains(file.getName()) && (!file.getName().equals(deletedFile))){
				correcttasklist = 0;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  All other except deleted Task are present. ", 1, "EQ", correcttasklist, 1);
		File delete = new File(SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator +"BatonDump"+ File.separator +"WatchDump"+ File.separator +"TestingBookmark");
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator +"BatonDump"+ File.separator +"WatchDump"+ File.separator +"TestingBookmark");
		if(delete.exists()){
			delete.delete();
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_AC020 ..... ", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		try{
			AdminBaton.execute("System.UserSettings.BookmarkFolders.removeAllBookmarks", new Vector());
			}catch(Exception e){
				TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  Bookmarks not removed. Error : " + e.toString(),1);
			}
	}
}