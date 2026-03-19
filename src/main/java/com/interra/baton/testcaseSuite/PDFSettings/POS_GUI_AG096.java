package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

import org.apache.xmlrpc.XmlRpcException;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AG096 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check different type of data structures under Information.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG096");
	}

	public POS_GUI_AG096(Browser browser) {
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
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG096.", 1);
		ArrayList<String> tpList = new ArrayList<String>();
		String TPName = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+ "batonDump"+File.separator+"TestPlan"+File.separator+"All_LogsAndChecksEnabled_Testplan.xml";
		tpList.add(TPName);
		RestApiCaller.accessRestApiCaller().importTestplan(tpList, null);
		
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/PDFREPORT";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
		
		String Path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + "\\Baton Regression\\Oliver_Data\\Data1\\TestStreams\\MP4Streams\\whenever.mp4";
		Folders.accessFolders().scheduleTask(Path, "All_LogsAndChecksEnabled_Testplan", "none");
		/** Wait for task finished.**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Baton Default Report");
		
		Map<String, Object> contentDetails = RMLParser.accessRMLParser().getHeaderChildren(rml_filename, "Content Details");
		System.out.println(contentDetails);
		int flag = 0;
		ArrayList<String> arr = new ArrayList<String>();
		arr.add("Program Loudness(CALM Act)");arr.add("Average Loudness");arr.add("EBU Loudness"); 
		arr.add("Repetitive Pattern");arr.add("Stereo Pair Detection");arr.add("OP59 Loudness"); 
		arr.add("True Peak Level(OP-59)"); arr.add("True Peak Level(EBU)");arr.add("True Peak Level(ITU)");
		if (contentDetails.get("6. AAC Audio (ID=2)__Information") instanceof LinkedHashMap<?,?>) {
	    	LinkedHashMap<?, ?> map = (LinkedHashMap<?, ?>) contentDetails.get("6. AAC Audio (ID=2)__Information");
	        for (Object key : map.keySet()) {
        		if(arr.contains(key)) {
        			flag ++;
        		}
            	
            }
	    }
		TLM.accessTLM().addReport(
				" [ Settings | POS_GUI_S581 ] : Following Information is displayed properly under Audio Information :-\r\n"
				+ "a)Program Loudness(CALM Act)\r\n"
				+ "b)Average Loudness\r\n"
				+ "c)EBU Loudness\r\n"
				+ "d)OP59 Loudness\r\n"
				+ "e)Stereo Pair Detection\r\n"
				+ "f)Repetitive Pattern\r\n"
				+ "g)True Peak Level(CALM Act)\r\n"
				+ "h)True Peak Level(OP-59)\r\n"
				+ "i)True Peak Level(EBU)  ...", 1, "EQ", flag, 9);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
	}

	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG096 ..... ",
				1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("All_LogsAndChecksEnabled_Testplan", null);
	}

}
