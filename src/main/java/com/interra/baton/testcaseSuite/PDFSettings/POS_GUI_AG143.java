package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AG143 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that PDF report generated properly for Image format.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG143");
	}

	public POS_GUI_AG143(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_AG143", 1);
		/** Navigate to Ignored Files in Folder */
		ArrayList<String> list= new ArrayList<String>();
		list.add("gif");
		Folders.accessFolders().deleteIgnoredFiles(list);
		/** Schedule file. **/
		ArrayList<String> tpList = new ArrayList<String>();
		String TPName = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+ "batonDump\\TestPlan\\AllCheckEnabled_Image_TP.xml";
		tpList.add(TPName);
		RestApiCaller.accessRestApiCaller().importTestplan(tpList, null);
		
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/PDFREPORT";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
		
		String Path =SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + File.separator+"Baton Regression"+ 
		File.separator+"BatonQA"+ File.separator+"StreamsforPriorityRegression"+ File.separator+"v6.0"+ File.separator+"Images"+ File.separator+"Contrast"+ File.separator+"Contrast_1.gif";
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "AllCheckEnabled_Image_TP");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Baton Default Report");
		int flag = 0;
		Map<String, List<String>> TableOfContent = RMLParser.accessRMLParser().getTableOfContents(rml_filename);
		System.out.println(TableOfContent);
		for (String key : TableOfContent.keySet()) {
			
			if(key.contains("Verification Summary")) {
				TLM.accessTLM().addReport(
						" [ ALERTS | POS_GUI_AG143 ] : ["+key+"] in PDF reports...", 1);
				flag ++;
			}
			if(key.contains("Content Hierarchy")) {
				flag ++;
				TLM.accessTLM().addReport(
						" [ ALERTS | POS_GUI_AG143 ] : ["+key+"] in PDF reports...", 1);
			}
			if(key.contains("Compact Report")) {
				flag ++;
				TLM.accessTLM().addReport(
						" [ ALERTS | POS_GUI_AG143 ] : ["+key+"] in PDF reports...", 1);
			}
			if(key.contains("Elementary File")) {
				flag ++;
				TLM.accessTLM().addReport(
						" [ ALERTS | POS_GUI_AG143 ] : ["+key+"] in PDF reports...", 1);
			}
			if(key.contains("Gif Image")) {
				for (String value : TableOfContent.get(key)) {
					if(value.equals("Information") || value.equals("Image Description Errors") || value.equals("Image Quality Errors")) {
						flag++;
					}
				}
				flag ++;
			}
		}
		TLM.accessTLM().addReport(
				" [ ALERTS | POS_GUI_AG143 ] : Verify that Stream thumbnail on cover page is displayed in PDF reports...",
				1, "EQ",flag , 8);
		
	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG143 ..... ", 1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/PDFREPORT";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
		Folders.accessFolders().addPatternExtension("gif","Extension");
	}
}
