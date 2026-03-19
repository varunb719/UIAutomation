package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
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

public class POS_GUI_AG055 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that the PDF Report generated on 'All Tasks' page for the Tasks list displays page numbers on each page");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG055");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_AG055(Browser browser) {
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
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG055.", 1);
		
		String folderPath = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(folderPath);
		/** Schedule file. **/
		String mediaFilePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MXFStreams/10 minutes.mxf";
		Folders.accessFolders().scheduleTask(mediaFilePath,"Global Test Plan","Normal");
		String Path =SuiteUtility.accessSuiteUtility().getSharedStreamPath() +"/Mpeg2TPTStreams/CSM_MultitaskingKids.mpg";	
		Folders.accessFolders().scheduleTask(Path,"Global Test Plan","Normal");
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		ArrayList<String> list = new ArrayList<String>();
		TreeMap<String, String> map = new TreeMap<String, String>();
		List<String> internalList = new ArrayList<String>();
		TreeMap<String, ArrayList<String>> map1 = new TreeMap<String, ArrayList<String>>();
		list.add("Administrator");
		map1.put("User Name", list); 
		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		Browser.getBrowserInstance().delay(10);


		//clear folder
		Browser.getBrowserInstance().delay(5);
		/**Click on configure Columns**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
			if(null != elem.getAttribute("title") && elem.getAttribute("title").contains("Export as PDF")) {
				TLM.accessTLM().addReport("[REPORT | POS_GUI_Y051] : Clicked on Export as PDF. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(20);
		String pdfPath = folderPath + File.separator + "Search-Tasks-Report.pdf";
		
		HashMap<String, String> pdfData = SuiteUtility.accessSuiteUtility().readPdfToMap(pdfPath);
		List<Integer> pageNumbers = new ArrayList<>();

		Pattern pattern = Pattern.compile("(?m)^\\s*(\\d+)\\s*$");
		Matcher matcher = pattern.matcher(pdfData.get("text"));

		while (matcher.find()) {
		    pageNumbers.add(Integer.parseInt(matcher.group(1)));
		}

		int pageCount = 0;
		try {
			PDDocument document = PDDocument.load(new File(pdfPath));
			pageCount = document.getNumberOfPages();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println(pageNumbers.get(pageNumbers.size()-1) +"            "+ pageCount);
		TLM.accessTLM().addReport("[POS_GUI_AG055]: PDF documents of all the Test Plans display page numbers on each page.", 1,
				"EQ", pageNumbers.get(pageNumbers.size()-1), pageCount);
		
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(folderPath);
	}

	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG055 ..... ",
				1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
	}

}
