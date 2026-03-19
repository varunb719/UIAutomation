package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_AG156 {

	private Browser objBrowser;
	public HashMap<String, String> attributeMap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Generate consolidated compact reports from search task page for multiple task.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG156");
	}

	public POS_GUI_AG156(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for POS_GUI_AG156. ", 1);
		String downloadFolderPath = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(downloadFolderPath);
		
		TestplanNew.accessTestplanNew().copyTestplan("Material eXchange Format (MXF) Test Plan", "Testplan!@#$%^&", "okButton");
		/** Schedule file. **/
		
		String Path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() +File.separator+"Baton Regression"+File.separator
				+"Oliver_Data"+File.separator+"Data1"+File.separator+"TestStreams"+File.separator+"MXFStreams"+File.separator+"10 minutes.mxf";
		String outPath = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+File.separator+"BatonDump"+File.separator+"WatchDump"+File.separator+"watch_1"+File.separator+"Stream!@#$%^&.mxf";
		try (InputStream in = new FileInputStream(Path);
			     OutputStream out = new FileOutputStream(outPath)) {
		    in.transferTo(out);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		String Path1 = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() +File.separator+"Baton Regression"+File.separator
				+"Oliver_Data"+File.separator+"Data1"+File.separator+"TestStreams"+File.separator+"MXFStreams"+File.separator+"example.mxf";
		String Path2 = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() +File.separator+"Baton Regression"+File.separator
				+"Oliver_Data"+File.separator+"Data1"+File.separator+"TestStreams"+File.separator+"MXFStreams"+File.separator+"2232.mxf";
		Folders.accessFolders().scheduleTask(outPath, "Testplan!@#$%^&", "none");
		Folders.accessFolders().scheduleTask(Path1, "Testplan!@#$%^&", "none");
		Folders.accessFolders().scheduleTask(Path2, "Testplan!@#$%^&", "none");
		
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Navigator.navigateTo("TASKS");
		ArrayList<String> list=new ArrayList<String>();
		TreeMap<String , String> map= new TreeMap<String, String>();
		TreeMap<String, ArrayList<String>> map1=new TreeMap<String, ArrayList<String>>();
		list.add("Finished");
		map1.put("Status", list);
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		
		Browser.getBrowserInstance().delay(10);
		/**Check for Generate Compact Report PDF icon **/
		int flag =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
			if(elem.isDisplayed() && null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("geneartecompactreport") && null != elem.getAttribute("title") && elem.getAttribute("title").trim().contains("Generate Compact Report PDF")) {
				flag =1;
				WebUtility.accessWebUtility().clickElement(elem);
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Generate Compact Report PDF icon appears successfully.", 1, "EQ", flag, 1);
		/**Click on configure Columns**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
			if(null != elem.getAttribute("title") && elem.getAttribute("title").contains("Export as PDF")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Export as PDF. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(30);
		Map<String, List<List<String>>> data = new TreeMap<String, List<List<String>>>();
		String pdfFilePath = downloadFolderPath + File.separator + "Compact-Reports.pdf";
		try {
			data = SuiteUtility.accessSuiteUtility().extractTablesToJson(pdfFilePath);
		} catch (Exception e) {
			e.printStackTrace();
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : PDF file is not exists... ", 1, "EQ", 0, 1);
		}
		int count = 0;
		for (String key : data.keySet()) {
			for (String file: data.get(key).get(0)) {
				if(file.equals(outPath) || file.equals(Path1) || file.equals(Path2)) {
					count++;
				}
				if(file.equals("example.mxf") || file.equals("Stream!@#$%^&.mxf") || file.equals("2232.mxf")) {
					count++;
				}
			}
		}
		System.out.println(count);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : After applying PDF is showing with all the data .. ",
				1, "EQ", data.keySet().size() > 1 ? 1: 0, 1);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : PDF is showing file path in first table .. ",
				1, "EQ", count , 6);
	}

	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG156. ", 1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("Testplan!@#$%^&", null);
		String downloadFolderPath = Browser.getBrowserInstance().getDownloadFolderPath();
		String outPath = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+File.separator+"BatonDump"+File.separator+"WatchDump"+File.separator+"watch_1"+File.separator+"Stream!@#$%^&.gxf";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(downloadFolderPath);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(outPath);
		
	}
}
