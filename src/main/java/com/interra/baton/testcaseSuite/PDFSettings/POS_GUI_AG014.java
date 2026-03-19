package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_AG014 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that PDF Verification report shows the company logo, Company name and footer information correctly for Unicode Characters.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG014");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_AG014(Browser browser) {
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
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG014.", 1);
		
		String folderPath = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(folderPath);
		
		String filepath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "batonDump"
				+ File.separator + "Bitmap" + File.separator + "ªÆªÈªÁªãªã«ß.jpg";
		RestApiCaller.accessRestApiCaller().updatePDFReportSetting("ÚªÝªÔªãªÔ", "¥«¹«§", filepath);
		
		/** Schedule file. **/
		String Path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() +"/BatonDump/TestStreams/UniCodeMP3/¥«¹«§.mxf";
		Folders.accessFolders().scheduleTask(Path, "Global Test Plan", "none");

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
		Browser.getBrowserInstance().delay(15);
		String pdfPath = folderPath + File.separator + "Recent-Tasks-Report.pdf";

		HashMap<String, String> pdfData = SuiteUtility.accessSuiteUtility().readPdfToMap(pdfPath);
		System.out.println(pdfData);
		if(pdfData.get("text").contains("¥«¹«§")) {
			TLM.accessTLM().addReport("[POS_GUI_AG014] PDF documents is showing company name in unicode.", 1,
					"EQ", 1, 1);
		}else {
			TLM.accessTLM().addReport("[POS_GUI_AG014] PDF documents is showing company name in unicode.", 1,
					"EQ", 0, 1);
		}
		
		if(pdfData.get("text").contains("ÚªÝªÔªãªÔ")) {
			TLM.accessTLM().addReport("[POS_GUI_AG014] PDF documents is showing Footer text name in unicode.", 1,
					"EQ", 1, 1);
		}else {
			TLM.accessTLM().addReport("[POS_GUI_AG014] PDF documents is showing Footer text in unicode.", 1,
					"EQ", 0, 1);
		}
		
		if(pdfData.get("text").contains("¥«¹«§.mxf")) {
			TLM.accessTLM().addReport("[POS_GUI_AG014] PDF documents is showing File name in unicode.", 1,
					"EQ", 1, 1);
		}else {
			TLM.accessTLM().addReport("[POS_GUI_AG014] PDF documents is showing File name in unicode.", 1,
					"EQ", 0, 1);
		}
		
	}

	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG014 ..... ",
				1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		RestApiCaller.accessRestApiCaller().updatePDFReportSetting("", "", "");
	}

}
