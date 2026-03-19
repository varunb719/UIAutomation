package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.xmlrpc.XmlRpcException;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AG084 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that all type of Timecodes are shown in PDF report at same time.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG084");
	}

	public POS_GUI_AG084(Browser browser) {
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
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG084.", 1);
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/PDFREPORT";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
		/*Import Testplan*/
		ArrayList<String> tpList = new ArrayList<String>();
		String TPName = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+ "batonDump\\TestPlan\\L1 testplan.xml";
		tpList.add(TPName);
		RestApiCaller.accessRestApiCaller().importTestplan(tpList, null);
		
		String Path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + "\\Baton Regression\\Oliver_Data\\Data1\\TestStreams\\MP4Streams\\Shakira.mp4";
		Folders.accessFolders().scheduleTask(Path, "L1 testplan", "none");

		
		String taskID = RestApiCaller.accessRestApiCaller().getIdOftask(Path, null);
		try {
			SuiteUtility.accessSuiteUtility().waitforFinishTask(taskID);
		} catch (XmlRpcException | IOException e) {
			e.printStackTrace();
		}
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Detailed Report");
		Map<String, List<String>> tableOfContent = RMLParser.accessRMLParser().getTableOfContents(rml_filename);
		System.out.println(tableOfContent.toString());
		String contentSummary = "{1. Verification Summary=[], 2. Content Summary=[Container, Video, Audio], 3. Content Hierarchy=[], 4. Compact Report=[], 5. Report Statistics=[], 6. MP4 File=[Information], 7. MPEG4 Video (ID=1)=[Information], 8. AAC Audio (ID=2)=[Information], 9. SCTE=[]}";
		TLM.accessTLM().addReport(
				" [ REPORT | TESTCASE  ] : L1 testplan is showing expected data  ..... ", 1,
				"EQ", tableOfContent.toString().equals(contentSummary)? 1 :0, 1);
		
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
	}

	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG084 ..... ",
				1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("L1 testplan", null);
	}

}
