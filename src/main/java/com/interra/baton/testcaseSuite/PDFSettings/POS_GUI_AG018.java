package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_AG018 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that the footer selected from PDF settings page is shown in the following reports.\r\n"
				+ "1. Recent tasks PDF \r\n"
				+ "2. Running tasks PDF \r\n"
				+ "3. Ready tasks PDF\r\n"
				+ "5. Search PDF \r\n"
				+ "6. Profile report PDF");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG018");
	}

	public POS_GUI_AG018(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase Garima
	 * 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG018.", 1);
		
		String folderPath = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(folderPath);
		RestApiCaller.accessRestApiCaller().updatePDFReportSetting("ÚªÝªÔªãªÔ", "", null);
		
		/** Schedule file. **/
		String Path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() +"/BatonDump/TestStreams/GXFStreams";
		String Path1 = SuiteUtility.accessSuiteUtility().getSharedLocationPath() +"/BatonDump/TestStreams/LargeStream";
		String Path2 = SuiteUtility.accessSuiteUtility().getSharedLocationPath() +"/BatonDump/TestStreams/Frame Rate";
		Folders.accessFolders().scheduleTask(Path, "Global Test Plan", "none");
		Folders.accessFolders().scheduleTask(Path1, "Global Test Plan", "none");
		Folders.accessFolders().scheduleTask(Path2, "Global Test Plan", "none");
		Folders.accessFolders().scheduleTask(Path1, "Global Test Plan", "none");

		Navigator.navigateTo("Tasks in Queue");
		// clear folder
		Browser.getBrowserInstance().delay(2);
		/** Click on configure Columns **/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
			if (null != elem.getAttribute("title") && elem.getAttribute("title").contains("Export as PDF")) {
				TLM.accessTLM().addReport("[REPORT | POS_GUI_Y051] : Clicked on Export as PDF. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(20);
		String pdfPath = folderPath + File.separator + "Tasks-In-Queue-Report.pdf";
		HashMap<String, String> pdfData = SuiteUtility.accessSuiteUtility().readPdfToMap(pdfPath);
		System.out.println(pdfData);
		if(pdfData.get("text").contains("ÚªÝªÔªãªÔ")) {
			TLM.accessTLM().addReport("[POS_GUI_AG018] PDF documents is showing Footer text name in unicode.", 1,
					"EQ", 1, 1);
		}else {
			TLM.accessTLM().addReport("[POS_GUI_AG018] PDF documents is showing Footer text in unicode.", 1,
					"EQ", 0, 1);
		}
		
		
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(folderPath);
		Navigator.navigateTo("Tasks in Progress");
		// clear folder
		Browser.getBrowserInstance().delay(5);
		/** Click on configure Columns **/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
			if (null != elem.getAttribute("title") && elem.getAttribute("title").contains("Export as PDF")) {
				TLM.accessTLM().addReport("[REPORT | POS_GUI_Y051] : Clicked on Export as PDF. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(20);
		pdfPath = folderPath + File.separator + "Running-Tasks-Report.pdf";
		pdfData = new HashMap<String, String> ();
		pdfData = SuiteUtility.accessSuiteUtility().readPdfToMap(pdfPath);
		System.out.println(pdfData);
		if(pdfData.get("text").contains("ÚªÝªÔªãªÔ")) {
			TLM.accessTLM().addReport("[POS_GUI_AG018] PDF documents is showing Footer text name in unicode.", 1,
					"EQ", 1, 1);
		}else {
			TLM.accessTLM().addReport("[POS_GUI_AG018] PDF documents is showing Footer text in unicode.", 1,
					"EQ", 0, 1);
		}
		
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(folderPath);
		Path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() +"/BatonDump/TestStreams/GXFStreams";
		Path2 = SuiteUtility.accessSuiteUtility().getSharedLocationPath() +"/BatonDump/TestStreams/Frame Rate";
		Folders.accessFolders().scheduleTask(Path, "Global Test Plan", "none");
		Folders.accessFolders().scheduleTask(Path2, "Global Test Plan", "none");
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		// clear folder
		Browser.getBrowserInstance().delay(5);
		/** Click on configure Columns **/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
			if (null != elem.getAttribute("title") && elem.getAttribute("title").contains("Export as PDF")) {
				TLM.accessTLM().addReport("[REPORT | POS_GUI_Y051] : Clicked on Export as PDF. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(20);
		pdfPath = folderPath + File.separator + "Recent-Tasks-Report.pdf";
		pdfData = new HashMap<String, String> ();
		pdfData = SuiteUtility.accessSuiteUtility().readPdfToMap(pdfPath);
		System.out.println(pdfData);
		if(pdfData.get("text").contains("ÚªÝªÔªãªÔ")) {
			TLM.accessTLM().addReport("[POS_GUI_AG018] PDF documents is showing Footer text name in unicode.", 1,
					"EQ", 1, 1);
		}else {
			TLM.accessTLM().addReport("[POS_GUI_AG018] PDF documents is showing Footer text in unicode.", 1,
					"EQ", 0, 1);
		}
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(folderPath);
	}

	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG018 ..... ",
				1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		RestApiCaller.accessRestApiCaller().updatePDFReportSetting("", "", "");
	}

}
