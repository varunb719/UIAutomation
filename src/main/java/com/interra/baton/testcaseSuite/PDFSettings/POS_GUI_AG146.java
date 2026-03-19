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

public class POS_GUI_AG146 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that a column is removed when no data present.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG146");
	}

	public POS_GUI_AG146(Browser browser) {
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
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG146.", 1);
		ArrayList<String> tpList = new ArrayList<String>();
		String TPName = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+ "batonDump"+File.separator+"TestPlan"+File.separator+"GXF Test Plan_VQEnabled.xml";
		tpList.add(TPName);
		RestApiCaller.accessRestApiCaller().importTestplan(tpList, null);
		
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() +File.separator+"PDFREPORT";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
		
		String Path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() +File.separator+"Baton Regression"+File.separator
				+"Oliver_Data"+File.separator+"Data1"+File.separator+"TestStreams"+File.separator+"GXFStreams"+File.separator+"Cartoon_GXF.gxf";
		Folders.accessFolders().scheduleTask(Path, "GXF Test Plan_VQEnabled", "none");
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Detailed Report");
		
		String [] Column_Array = {"#", "Severity", "Description", "Duration", "Start", "End", "Item"};
		Map<String, Object> contentDetails = RMLParser.accessRMLParser().getHeaderChildren(rml_filename, "Content Details");
		System.out.println(contentDetails);
		int flag = 0;
		if (contentDetails.get("8. MPEG2 Video__Video Quality Errors") instanceof ArrayList<?>) {
	        ArrayList<?> list = (ArrayList<?>) contentDetails.get("8. MPEG2 Video__Video Quality Errors");
	        for (Object item : list) {
	            if (item instanceof Map<?, ?> map) {
	            	for (String columnName : Column_Array) {
	            		TLM.accessTLM().addReport(
		        				" [ POS_GUI_AG146 ] : PDF is showing columns ["+columnName+"] for errors. ...", 1, "EQ", map.keySet().contains(columnName) ? 1: 0, 1);
	            		flag ++;
	            	}
	            	break;
	            }
	        }
	        TLM.accessTLM().addReport(
    				" [ POS_GUI_AG146 ] : PDF is showing columns like Video Quality Errors [EBU Code] column is not shown since no data is present for[EBU Code]"
    				+ " ...", 1, "EQ", flag, 7);
	    }
	}

	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG146 ..... ",
				1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("GXF Test Plan_VQEnabled", null);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/PDFREPORT");
	}

}
