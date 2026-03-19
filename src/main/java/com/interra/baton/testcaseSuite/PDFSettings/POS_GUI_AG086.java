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

public class POS_GUI_AG086 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify Errors/Info are shown in PDF  for \"Ancillary Data/Closed Caption\" node.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG086");
	}

	public POS_GUI_AG086(Browser browser) {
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
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG086.", 1);
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/PDFREPORT";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
		
		/*Import Testplan*/
		ArrayList<String> tpList = new ArrayList<String>();
		String TPName = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+ "batonDump"+File.separator+"TestPlan"+File.separator+"All_LogsAndChecksEnabled_Testplan.xml";
		tpList.add(TPName);
		RestApiCaller.accessRestApiCaller().importTestplan(tpList, null);
		
		String Path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + "\\Baton Regression\\Oliver_Data\\Data1\\TestStreams\\GXFStreams\\Fox\\afd_cc_test_30s.gxf";
		Folders.accessFolders().scheduleTask(Path, "All_LogsAndChecksEnabled_Testplan", "none");

		String taskID = RestApiCaller.accessRestApiCaller().getIdOftask(Path, null);
		try {
			SuiteUtility.accessSuiteUtility().waitforFinishTask(taskID);
		} catch (XmlRpcException | IOException e) {
			e.printStackTrace();
		}
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Detailed Report");
		
		Map<String, Object> contentDetails = RMLParser.accessRMLParser().getHeaderChildren(rml_filename, "Content Details");
		int flag = 0;
		System.out.println(contentDetails);
		System.out.println(contentDetails.keySet());
		if(contentDetails.containsKey("13. Closed Caption [Ancilliary Data (ANC Track) (ID=3) ...__Closed Caption Errors") && 
				contentDetails.containsKey("13. Closed Caption [Ancilliary Data (ANC Track) (ID=3) ...__Information")) {
			flag = 1;
			
		}
		TLM.accessTLM().addReport(
				" [ Settings | POS_GUI_S581 ] :  Errors/Info are shown in PDF  for [Ancillary Data/Closed Caption] ...", 1, "EQ", flag, 1);
		
	    if (contentDetails.get("13. Closed Caption [Ancilliary Data (ANC Track) (ID=3) ...__Closed Caption Errors") instanceof ArrayList<?>) {
	        ArrayList<?> list = (ArrayList<?>) contentDetails.get("13. Closed Caption [Ancilliary Data (ANC Track) (ID=3) ...__Closed Caption Errors");
	        for (Object item : list) {
	            if (item instanceof Map<?, ?> map) {
	            	TLM.accessTLM().addReport(
	        				" [ Settings | POS_GUI_S581 ] : error description should is showing  ...", 1, "EQ", map.keySet().contains("Start") ? 1: 0, 1);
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
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG086 ..... ",
				1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("All_LogsAndChecksEnabled_Testplan", null);
	}

}
