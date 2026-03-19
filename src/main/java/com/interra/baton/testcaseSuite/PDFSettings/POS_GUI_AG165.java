package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.xmlrpc.XmlRpcException;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AG165 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that PDF is generated correctly for Audio track layout.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG165");
	}

	public POS_GUI_AG165(Browser browser) {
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
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG165.", 1);
		ArrayList<String> tpList = new ArrayList<String>();
		String TPName = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+ "batonDump"+File.separator+"TestPlan"+File.separator+"POS_GUI_AG165.xml";
		tpList.add(TPName);
		RestApiCaller.accessRestApiCaller().importTestplan(tpList, null);
		
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() +File.separator+"PDFREPORT";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
		
		String Path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() +File.separator+"Baton Regression"+File.separator
				+"Oliver_Data"+File.separator+"Data1"+File.separator+"TestStreams"+File.separator+"MP4Streams"+File.separator+"MOV"+File.separator+"DV_in_MOV"+File.separator+"IMCH"+
				File.separator+"Dating G DVC Pro 480i.mov";
		Folders.accessFolders().scheduleTask(Path, "POS_GUI_AG165", "none");
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Detailed Report");
		
		Map<String, List<String>> contentDetails = RMLParser.accessRMLParser().getTableOfContents(rml_filename);
		System.out.println(contentDetails);
        
        Map<String, List<String>> expected = getExpectedContentDetails();
    	TLM.accessTLM().addReport(
				" [ POS_GUI_AG165 ] : PDF is showing Different items present under [Table of Contents] is Info reported under [LPCM Audio] Audio track layout "
				+ "[LPCM Audio node1], [LPCM Audio node2] ...."
				+ " ...", 1, "EQ", expected.equals(contentDetails)? 1: 0, 1);
	}
	
	
	public static Map<String, List<String>> getExpectedContentDetails() {
		Map<String, List<String>> reportMap = new LinkedHashMap<>();

        reportMap.put("1. Verification Summary", Collections.emptyList());

        reportMap.put("2. Content Summary",
                Arrays.asList("Container", "Video", "Audio"));

        reportMap.put("3. Content Hierarchy", Collections.emptyList());
        reportMap.put("4. Compact Report", Collections.emptyList());
        reportMap.put("5. Error Timeline", Collections.emptyList());
        reportMap.put("6. Report Statistics", Collections.emptyList());

        reportMap.put("7. MOV File",
                Arrays.asList("Information", "Container Errors"));

        reportMap.put("8. DV Video (ID=1)",
                Arrays.asList("Information", "Video Description Errors", "Video Preview"));

        reportMap.put("9. LPCM Audio (ID=2)",
                Arrays.asList("Information", "Audio Description Errors"));

        reportMap.put("10. LPCM Audio (ID=8)",
                Arrays.asList("Information"));

        reportMap.put("11. SCTE", Collections.emptyList());

        return reportMap;
    }
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG165 ..... ",
				1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("POS_GUI_AG165", null);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+"PDFREPORT");
	}

}
