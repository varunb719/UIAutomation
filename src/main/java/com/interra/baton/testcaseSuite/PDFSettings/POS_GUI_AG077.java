package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.io.IOException;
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

public class POS_GUI_AG077 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that complete PDF report is shown for \"Detailed Report Template\".");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG077");
	}

	public POS_GUI_AG077(Browser browser) {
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
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG077.", 1);
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/PDFREPORT";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
		
		String Path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + "\\Baton Regression\\Oliver_Data\\Data1\\TestStreams\\GXFStreams\\Fox\\afd_cc_test_30s.gxf";
		Folders.accessFolders().scheduleTask(Path, "Global Test Plan", "none");

		String taskID = RestApiCaller.accessRestApiCaller().getIdOftask(Path, null);
		try {
			SuiteUtility.accessSuiteUtility().waitforFinishTask(taskID);
		} catch (XmlRpcException | IOException e) {
			e.printStackTrace();
		}
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Detailed Report");
		Map<String, List<String>> tableOfContent = RMLParser.accessRMLParser().getTableOfContents(rml_filename);
		System.out.println(tableOfContent.toString());
		String contentSummary = "{1. Verification Summary=[], 2. Content Summary=[Container, Video, Audio, Data], 3. Content Hierarchy=[], 4. Compact Report=[], 5. Error Timeline=[], 6. Report Statistics=[], 7. GXF=[Information, Container Errors], 8. MPEG2 HD Video (MPEG2)=[Information, Video Description Errors, MPEG2 Video Errors, Video Preview], 9. LPCM Audio (ID=1)=[Information, Audio Description Errors], 10. LPCM Audio (ID=2)=[Information, Audio Description Errors], 11. Ancilliary Data (ANC Track) (ID=3)=[], 12. Closed Caption [Ancilliary Data (ANC Track) (ID=3) Closed Caption (ID=1)]=[], 13. SCTE=[]}";
		TLM.accessTLM().addReport(
				" [ REPORT | TESTCASE  ] : Clicked on < Configure Report Display > option  ..... ", 1,
				"EQ", tableOfContent.toString().equals(contentSummary)? 1 :0, 1);
		
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
	}

	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG077 ..... ",
				1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
	}

}
