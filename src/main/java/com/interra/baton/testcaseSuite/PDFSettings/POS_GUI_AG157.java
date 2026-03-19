package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcException;
import org.json.JSONObject;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_AG157 {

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
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG157");
	}

	public POS_GUI_AG157(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for POS_GUI_AG157. ", 1);
		String downloadFolderPath = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(downloadFolderPath);
		
		
		String Path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() +File.separator+"Baton Regression"+File.separator
				+"Oliver_Data"+File.separator+"Data1"+File.separator+"TestStreams"+File.separator+"MXFStreams"+File.separator+"10 minutes.mxf";
		String Path1 = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() +File.separator+"Baton Regression"+File.separator
				+"Oliver_Data"+File.separator+"Data1"+File.separator+"TestStreams"+File.separator+"MXFStreams"+File.separator+"example.mxf";
		String Path2 = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() +File.separator+"Baton Regression"+File.separator
				+"Oliver_Data"+File.separator+"Data1"+File.separator+"TestStreams"+File.separator+"MXFStreams"+File.separator+"2232.mxf";
		Folders.accessFolders().scheduleTask(Path, "Material eXchange Format (MXF) Test Plan", "none");
		Folders.accessFolders().scheduleTask(Path1, "Material eXchange Format (MXF) Test Plan", "none");
		Folders.accessFolders().scheduleTask(Path2, "Material eXchange Format (MXF) Test Plan", "none");
		
		JSONObject objConfig = new JSONObject();
		objConfig.put("displayLanguage", "French");
		RestApiCaller.accessRestApiCaller().updateMyPreferences(objConfig);
		
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(2);
		
		String taskID = RestApiCaller.accessRestApiCaller().getIdOftask(Path2, null);
		try {
			SuiteUtility.accessSuiteUtility().waitforFinishTask(taskID);
		} catch (XmlRpcException | IOException e) {
			e.printStackTrace();
		}
		
		String url = Browser.getBrowserInstance().getBrowserURL();
		Browser.getBrowserInstance().getDriverInstance().get(url+"#Tasks/Search");
		Browser.getBrowserInstance().delay(5);
		/**Click on search Button**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("searchbutton") && elem.getText().trim().contains("Rechercher")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Search Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(4);
		
		
		/**Check for Generate Compact Report PDF icon **/
		int flag =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
			if(elem.isDisplayed() && null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("geneartecompactreport") && null != elem.getAttribute("title") && elem.getAttribute("title").trim().contains("Générer un rapport compact PDF")) {
				flag =1;
				WebUtility.accessWebUtility().clickElement(elem);
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Generate Compact Report PDF icon appears successfully.", 1, "EQ", flag, 1);
	
		Browser.getBrowserInstance().delay(20);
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
				if(file.equals(Path) || file.equals(Path1) || file.equals(Path2)) {
					count++;
				}
				if(file.equals("Contenu vérifié")) {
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
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG157. ", 1);
		JSONObject objConfig = new JSONObject();
		objConfig.put("displayLanguage", "English");
		RestApiCaller.accessRestApiCaller().updateMyPreferences(objConfig);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		String downloadFolderPath = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(downloadFolderPath);
		
	}
}
