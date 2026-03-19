package com.interra.baton.testcaseSuite.Monitor;

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J294_1 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that if the user selects more then 1 “Task in Queue”   in SEARCH Page along with the Completed tasks  (<=5 of total task) then the “Save Reports” button should appear and on Clicking “Save Reports”  Dropdown for pdf/xls/xml , A content location widget appears to select the destination location for reports to be copied and  the reports will be Copied individually excluding for the files which were in Queue..");
		attributeMap.put("JIRA_ID", "BTN-21014");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J294_1");
		attributeMap.put("SVN_REVISION", "63128");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_J294_1(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J294_1.", 1);
		/**
		 * Delete all previous files on the tasks page.
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		String Path1 = SuiteUtility.accessSuiteUtility().getFTPLocation() + "TestStreams/MP3/ABC.mxf";
		String Path2 = SuiteUtility.accessSuiteUtility().getFTPLocation() + "TestStreams/MP3/abc.h264";
		/**
		 * Check for the number of files present in folder initially.
		 */
		String destPath = SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation() +File.separator+ "WatchDump"+File.separator+"play_1";
		File folder = new File(destPath);
		/**
		 * Delete all the files initially.
		 */
		File[] listOfFiles = folder.listFiles();
		for (File file : listOfFiles) {
			String filename = file.getName();
			if (filename.endsWith(".pdf") || filename.endsWith(".PDF")) {
				file.delete();
			}
		}
		listOfFiles = folder.listFiles();
		int listofFilesinitial = listOfFiles.length;
		/**
		 * Schedule one file.
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path1);
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} 
		catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		/**
		 * Wait for the tasks to get complete.
		 */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**
		 * Change the priority of checker server to 'Secondary' so that the task remains in queue.
		 */
		Navigator.navigateTo("SETUP");
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		HashMap<String, String> variable = new HashMap<String, String>();
		variable.put(Localchecker, "Secondary");
		Checkers.accessCheckers().changesCheckerPriority(variable);
		/**
		 * Schedule another file.
		 */
		Navigator.navigateTo("TASKS");
		Vector verifyFileParams1 = new Vector();
		verifyFileParams1.addElement("Global Test Plan");
		verifyFileParams1.addElement("");
		verifyFileParams1.addElement("High");
		verifyFileParams1.addElement(Path2);
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
		} 
		catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Second File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		/**
		 * Refresh the browser.
		 */
		WebUtility.accessWebUtility().refreshBrowser();
		/**
		 * Navigate to search Column.
		 */
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if(null != elem.getAttribute("href") && elem.getAttribute("href").contains("#Tasks/Search") && elem.getText().contains(SuiteUtility.accessSuiteUtility().getValue("Search"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on Search menu item.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/**
		 * Click on Search Button.
		 */
		Browser.getBrowserInstance().delay(4);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("searchbutton") && elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Search"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked Search Button on Bottom panel.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/**
		 * Click on Master Checkbox to select both the files.
		 */
		Browser.getBrowserInstance().delay(3);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Master checkbox to select both the files. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("File")),1);
		/**
		 * Click on Save Reports Button.
		 */
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("saveReportsText") && elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Save Reports"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on Save Reports Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/**
		 * Click on PDF Reports option from the list.
		 */
		Browser.getBrowserInstance().delay(2);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("ddButtonPDF") && elem.getText().equals("PDF")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on PDF option . ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/**
		 * Select Location on Popup.
		 */
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		if(popup == null ){
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup not Found. Test execution stop.", 1, "EQ", 0, 1);
			return;
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup Found Correctly. ", 1, "EQ", 1,1);
			List <WebElement> ftpList = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[contains(text(),'ftp://btngui')]//preceding::span[@data-dojo-attach-point='expandoNode'][1]"));
			if(ftpList.size() >= 1) {
				Iterator<WebElement> ftpit = ftpList.iterator();
				while(ftpit.hasNext()) {
					WebElement FTPele = ftpit.next();
					if(FTPele.isDisplayed() && null != FTPele.getAttribute("class") && FTPele.getAttribute("class").contains("dijitTreeExpandoClosed")) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on expand icon for FTP Location ", 1, "EQ", WebUtility.accessWebUtility().clickElement(FTPele), 1);
					}
					else {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Already open ftp location ",1);
						
					}
				}
			}
			Browser.getBrowserInstance().delay(2);
			List <WebElement> eleList = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[text()='BatonDump']//preceding::span[@data-dojo-attach-point='expandoNode'][1]"));
			if(eleList.size() >= 1) {
				Iterator<WebElement> it = eleList.iterator();
				while(it.hasNext()) {
					WebElement ele = it.next();
					if(ele.isDisplayed() && null != ele.getAttribute("class") && ele.getAttribute("class").contains("dijitTreeExpandoClosed")) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on expand icon for BatonDump ", 1, "EQ", WebUtility.accessWebUtility().clickElement(ele), 1);
					}
				}
			}
			Browser.getBrowserInstance().delay(2);
			/**
			 * Click on Watch Dump Folder expando.
			 */
			WebElement ele1 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[text()='WatchDump']//preceding::span[@data-dojo-attach-point='expandoNode'][1]"));
			if(ele1 != null && ele1.getAttribute("class").contains("dijitTreeExpandoClosed")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on expand icon for BatonDump ", 1, "EQ", WebUtility.accessWebUtility().clickElement(ele1), 1);
			}
			Browser.getBrowserInstance().delay(2);
			/**
			 * Click on play_1 label to select that location.
			 */
			for(WebElement elem : ElementParser.accessParser().getListOfElements("span", popup)) {
				if(elem.getText().equals("play_1")) {
					Browser.getBrowserInstance().delay(2);
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on play_1 Folder.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					Browser.getBrowserInstance().delay(5);
					break;
				}
			}
			/**
			 * Click on OK Button.
			 */
			popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
			for(WebElement elem : ElementParser.accessParser().getListOfElements("button", popup)) {
				if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("OkButton")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on OK Button on popup. ", 1, "EQ", WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
					break;
				}
			}
		}
		/**
		 * Click on OK on Popup.
		 */
		Browser.getBrowserInstance().delay(1);
		WebElement popup1 = null;
		try{
			for(WebElement el : CommonUtility.getListOfElements("BATON_POPUP"))
			{	
				if(el.isDisplayed())
				{	popup1 = el;
					break;
				}
			}	
		}catch(Exception e) {
			e.printStackTrace();
		}
		if(popup1 == null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Request Confirmation Popup not Found. Test execution stop.", 1);
		} else {
			for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popup1)) {
				System.out.println(popup1.getText());
				if(null != elem.getAttribute("type") && elem.getAttribute("type").equals("button") && elem.getAttribute("value").equals(SuiteUtility.accessSuiteUtility().getValue("OK"))) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on OK button on Confirmation Popup.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					break;
				}
			}
		}
		/**
		 * Check for the reports saved at the location. [In play_1 folder.]
		 */
		System.out.println("Initial Files: "+listofFilesinitial);
		Browser.getBrowserInstance().delay(8);
		int count=0,time=0;
		for (time =0 ; time<30 ; time++) {
			listOfFiles = folder.listFiles();
			if(listOfFiles.length > listofFilesinitial) {
				System.out.println("One File added...inside iff");
				break;
			}
		}
		int correctfile =0;
		for (int i = 0; i < listOfFiles.length; i++) {
			String filename = listOfFiles[i].getName();
			if (filename.endsWith(".pdf") || filename.endsWith(".PDF") && (filename.contains("ABC") || filename.contains("abc"))) {
				System.out.println("Count is added...");
				count ++;
				if(filename.contains("ABC")) {
					correctfile =1;
				}
			}
		}
		System.out.println("Final Count is : "+count);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : One of the Files are present in the location. ", 1, "EQ", (count ==1 && correctfile ==1)?1:0, 1);
		/**
		 * Delete all the files.
		 */
		for (File file : listOfFiles) {
			String filename = file.getName();
			if (filename.endsWith(".pdf") || filename.endsWith(".PDF") && (filename.contains("ABC") || filename.contains("abc"))) {
				file.delete();
			}
		}
		/**
		 * Make Checker Server 'Primary'
		 */
		HashMap<String, String> variable1 = new HashMap<String, String>();
		variable1.put(Localchecker, "Primary");
		Checkers.accessCheckers().changesCheckerPriority(variable1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J294_1", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		/**
		 * Make Checker Server as 'Primary' in case Exception occurs.
		 */
		Navigator.navigateTo("SETUP");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		HashMap<String, String> variable = new HashMap<String, String>();
		variable.put(Localchecker, "Primary");
		Checkers.accessCheckers().changesCheckerPriority(variable);
	}
}