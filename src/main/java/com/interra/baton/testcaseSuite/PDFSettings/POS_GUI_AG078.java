package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import org.apache.xmlrpc.XmlRpcException;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AG078 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that all type of Timecodes are shown in PDF report at same time.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG078");
	}

	public POS_GUI_AG078(Browser browser) {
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
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG078.", 1);
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/PDFREPORT";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
		RestApiCaller.accessRestApiCaller().importReportTemplate("AllTimeCodeEnabled_Detailed Report", true);
		
		String Path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + "\\Baton Regression\\Oliver_Data\\Data1\\TestStreams\\GXFStreams\\Fox\\afd_cc_test_30s.gxf";
		Folders.accessFolders().scheduleTask(Path, "Global Test Plan", "none");

		String taskID = RestApiCaller.accessRestApiCaller().getIdOftask(Path, null);
		try {
			SuiteUtility.accessSuiteUtility().waitforFinishTask(taskID);
		} catch (XmlRpcException | IOException e) {
			e.printStackTrace();
		}
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "AllTimeCodeEnabled_Detailed Report");
		
		Map<String, Object> contentDetails = RMLParser.accessRMLParser().getHeaderChildren(rml_filename, "Content Details");
		
	    if (contentDetails.get("8. MPEG2 HD Video (MPEG2)__MPEG2 Video Errors") instanceof ArrayList<?>) {
	        ArrayList<?> list = (ArrayList<?>) contentDetails.get("8. MPEG2 HD Video (MPEG2)__MPEG2 Video Errors");
	        for (Object item : list) {
	            if (item instanceof Map<?, ?> map) {
	            	TLM.accessTLM().addReport(
	        				" [ Settings | POS_GUI_S581 ] : error description should is showing  ...", 1, "EQ", map.keySet().contains("Start") ? 1: 0, 1);
	            	TLM.accessTLM().addReport(
	        				" [ Settings | POS_GUI_S581 ] : Start time is in[hh:mm:ss:msec , SMPTE hh:mm:ss:frame , Frame Index]   ...", 1, "EQ",map.get("Start").equals("00:00:00:000, 00:00:00:00, 0")? 1: 0 , 1);
	            	break;
	            }
	        }
	    }
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
	}

	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG078 ..... ",
				1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("AllTimeCodeEnabled_Detailed Report", null);
	}

}
