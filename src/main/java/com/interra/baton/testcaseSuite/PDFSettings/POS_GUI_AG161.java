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

public class POS_GUI_AG161 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Flashiness report is shown correctly in PDF."
				+ "Verify that [Bookmark in ToC] works fine in PDF.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG161, POS_GUI_AG162");
	}

	public POS_GUI_AG161(Browser browser) {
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
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG161.", 1);
		ArrayList<String> tpList = new ArrayList<String>();
		String TPName = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+ "batonDump"+File.separator+"TestPlan"+File.separator+"DefaultTestPlan"+File.separator+"Allchecks_enabled_globaltestplan.xml";
		tpList.add(TPName);
		RestApiCaller.accessRestApiCaller().importTestplan(tpList, null);
		
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() +File.separator+"PDFREPORT";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
		
		String Path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() +File.separator+"Baton Regression"+File.separator
				+"Oliver_Data"+File.separator+"Data1"+File.separator+"TestStreams"+File.separator+"StreamsForQualityChecks"+File.separator+"InternallyGenerated"+File.separator+"VideoQualityChecks"+File.separator+"Flashiness"+
				File.separator+"Jay-Z & Kanye West - Ni__as In Paris (Explicit).mp4";
		Folders.accessFolders().scheduleTask(Path, "Allchecks_enabled_globaltestplan", "none");
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Detailed Report");
		
		Map<String, List<String>> contentDetails = RMLParser.accessRMLParser().getTableOfContents(rml_filename);
		System.out.println(contentDetails);
        TLM.accessTLM().addReport(
				" [ POS_GUI_AG161 ] : PDF is showing Flashiness report, result should be given only according to [Flashy video]"
				+ " ...", 1, "EQ", contentDetails.keySet().contains("11. PSE Video Flash Report")? 1: 0, 1);
        
        //POS_GUI_AG162
        Map<String, List<String>> expected = getExpectedContentDetails();
    	TLM.accessTLM().addReport(
				" [ POS_GUI_AG162 ] : PDF is showing Different items present under [Table of Contents] is clickable"
				+ " ...", 1, "EQ", expected.equals(contentDetails)? 1: 0, 1);
	}
	
	
	public static Map<String, List<String>> getExpectedContentDetails() {

        Map<String, List<String>> expected = new LinkedHashMap<>();

        expected.put("1. Verification Summary", Collections.emptyList());
        expected.put("2. Content Summary", Arrays.asList("Container", "Video", "Audio"));
        expected.put("3. Content Hierarchy", Collections.emptyList());
        expected.put("4. Compact Report", Collections.emptyList());
        expected.put("5. Error Timeline", Collections.emptyList());
        expected.put("6. Report Statistics", Collections.emptyList());
        expected.put("7. MP4 File", Arrays.asList("Information", "Container Errors", "MP4 File Errors"));
        expected.put("8. H264 Video (ID=1)", Arrays.asList(
                "Information",
                "Video Description Errors",
                "H264 Video Errors",
                "Burnt-in Subtitles Errors",
                "Video Quality Errors",
                "Video Preview"
        ));
        expected.put("9. AAC Audio (ID=2)", Arrays.asList(
                "Information",
                "Audio Description Errors",
                "AAC Audio Errors",
                "Audio Quality Errors"
        ));
        expected.put("10. SCTE", Collections.emptyList());
        expected.put("11. PSE Video Flash Report", Collections.emptyList());
        return expected;
    }
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG161 ..... ",
				1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("Allchecks_enabled_globaltestplan", null);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getLocalDumpPath() +File.separator+ "PDFREPORT");
	}

}
