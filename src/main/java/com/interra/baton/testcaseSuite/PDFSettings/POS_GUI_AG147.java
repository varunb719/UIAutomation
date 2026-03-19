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

public class POS_GUI_AG147 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","if only one of synopsis and description column is shown. synopsis is shown only if description is unavailable");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG147");
	}

	public POS_GUI_AG147(Browser browser) {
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
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG147.", 1);
		ArrayList<String> tpList = new ArrayList<String>();
		String TPName = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+ "batonDump"+File.separator+"TestPlan"+File.separator+"All_LogsAndChecksEnabled_Testplan.xml";
		tpList.add(TPName);
		RestApiCaller.accessRestApiCaller().importTestplan(tpList, null);
		
		RestApiCaller.accessRestApiCaller().importReportTemplate("Deatail_TemplateWODesc", true);
		
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() +File.separator+"PDFREPORT";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
		
		String Path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() +File.separator+"Baton Regression"+File.separator
				+"Oliver_Data"+File.separator+"Data1"+File.separator+"TestStreams"+File.separator+"MXFStreams"+File.separator+"10 minutes.mxf";
		Folders.accessFolders().scheduleTask(Path, "All_LogsAndChecksEnabled_Testplan", "none");
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Detailed Report");
		
		String [] Column_Array = {"#", "Severity", "Description", "Duration", "Start", "End", "EBU Code", "Item"};
		Map<String, Object> contentDetails = RMLParser.accessRMLParser().getHeaderChildren(rml_filename, "Content Details");
		System.out.println(contentDetails);
		int flag = 0;
		if (contentDetails.get("9. MPEG2 Video (ID=2,Parent=2)__Video Quality Errors") instanceof ArrayList<?>) {
	        ArrayList<?> list = (ArrayList<?>) contentDetails.get("9. MPEG2 Video (ID=2,Parent=2)__Video Quality Errors");
	        for (Object item : list) {
	            if (item instanceof Map<?, ?> map) {
	            	for (String columnName : Column_Array) {
	            		TLM.accessTLM().addReport(
		        				" [ POS_GUI_AG147 ] : PDF is showing columns ["+columnName+"] for errors. ...", 1, "EQ", map.keySet().contains(columnName) ? 1: 0, 1);
	            		flag ++;
	            	}
	            	break;
	            }
	        }
	    }
		TLM.accessTLM().addReport(
				" [ POS_GUI_AG147 ] : PDF is s not showing synopsis only if description is available  ...", 1, "EQ", flag, 8);
		
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+"PDFREPORT");
		rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Deatail_TemplateWODesc");
		String [] Column_Array1 = {"#", "Severity", "Synopsis", "Duration", "Start", "End", "EBU Code", "Item"};
		contentDetails = RMLParser.accessRMLParser().getHeaderChildren(rml_filename, "Content Details");
		System.out.println(contentDetails);
		int flag1 = 0;
		if (contentDetails.get("9. MPEG2 Video (ID=2,Parent=2)__Video Quality Errors") instanceof ArrayList<?>) {
	        ArrayList<?> list = (ArrayList<?>) contentDetails.get("9. MPEG2 Video (ID=2,Parent=2)__Video Quality Errors");
	        for (Object item : list) {
	            if (item instanceof Map<?, ?> map) {
	            	for (String columnName : Column_Array1) {
	            		TLM.accessTLM().addReport(
		        				" [ POS_GUI_AG147 ] : PDF is showing columns ["+columnName+"] for errors. ...", 1, "EQ", map.keySet().contains(columnName) ? 1: 0, 1);
	            		flag1 ++;
	            	}
	            	break;
	            }
	        }
	    }	
		TLM.accessTLM().addReport(
				" [ POS_GUI_AG147 ] : PDF is showing synopsis only if description is unavailable......", 1, "EQ", flag1, 8);
	}

	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG147 ..... ",
				1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("All_LogsAndChecksEnabled_Testplan ", null);
		RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("Deatail_TemplateWODesc", null);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+"PDFREPORT");
	}

}
