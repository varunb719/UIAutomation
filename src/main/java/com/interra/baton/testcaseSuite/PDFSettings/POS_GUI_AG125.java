package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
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

public class POS_GUI_AG125 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify different columns shown for errors."
				+ "Verify that \"Content Hierarchy\" is shown properly for Package formats.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG125, POS_GUI_AG126");
	}

	public POS_GUI_AG125(Browser browser) {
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
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG125.", 1);
		ArrayList<String> tpList = new ArrayList<String>();
		String TPName = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+ "batonDump"+File.separator+"TestPlan"+File.separator+"All_LogsAndChecksEnabled_Testplan.xml";
		tpList.add(TPName);
		RestApiCaller.accessRestApiCaller().importTestplan(tpList, null);
		
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() +File.separator+"PDFREPORT";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
		
		String Path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() +File.separator+"Baton Regression"+File.separator
				+"Oliver_Data"+File.separator+"Data1"+File.separator+"TestStreams"+File.separator+"GXFStreams"+File.separator+"Fox"+File.separator+"afd_cc_test_30s.gxf";
		Folders.accessFolders().scheduleTask(Path, "All_LogsAndChecksEnabled_Testplan", "none");
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Detailed Report");
		
		String [] Column_Array = {"#", "Severity", "Description", "Duration", "Start", "End", "EBU Code", "Item"};
		Map<String, Object> contentDetails = RMLParser.accessRMLParser().getHeaderChildren(rml_filename, "Content Details");
		if (contentDetails.get("9. MPEG2 HD Video (MPEG2)__Video Quality Errors") instanceof ArrayList<?>) {
	        ArrayList<?> list = (ArrayList<?>) contentDetails.get("9. MPEG2 HD Video (MPEG2)__Video Quality Errors");
	        for (Object item : list) {
	            if (item instanceof Map<?, ?> map) {
	            	for (String columnName : Column_Array) {
	            		TLM.accessTLM().addReport(
		        				" [ Settings | POS_GUI_S581 ] : PDF is showing columns ["+columnName+"] for errors. ...", 1, "EQ", map.keySet().contains(columnName) ? 1: 0, 1);
	            	}
	            	break;
	            }
	        }
	    }
		String [] arr = {"Format", "ID", "Errors", "Warnings", "Info"};
		Map<Integer, Map<String, String>> contentHirarchy_Data = RMLParser.accessRMLParser().parseContentHierarchy(rml_filename);
		for(String ch_col : arr) {
			TLM.accessTLM().addReport(
    				" [ Settings | POS_GUI_S581 ] : PDF is showing columns ["+ch_col+"] for content Hirarchy. ...", 1, "EQ", contentHirarchy_Data.get(1).keySet().contains(ch_col) ? 1: 0, 1);
		}
	}

	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG125 ..... ",
				1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("ALLTypeSeverityTP", null);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/PDFREPORT");
	}

}
