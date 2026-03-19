package com.interra.baton.testcaseSuite.Settings;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_S462 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that Logo and Footer can be set separate for all the report template and verified pdf should be displayed Logo/Footer for the selected templates for the streams.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S462");
	}

	public POS_GUI_S462(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_S462", 1);
		
		RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Detailed Report", "Test_Template", "copy", null);
		String imagePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "batonDump"
				+ File.separator + "Bitmap" + File.separator + "Disney.jpg";

		JSONObject jsonLogo = new JSONObject();
		jsonLogo.put("caption", "Disney");
		jsonLogo.put("logofilepath", imagePath);

		RestApiCaller.accessRestApiCaller().updateLogoImageInReportTemplate(jsonLogo);

		JSONObject changeMap = new JSONObject();
		changeMap.put("logo_image_caption", "Disney");
		changeMap.put("footer_text", "Test_Template");
		RestApiCaller.accessRestApiCaller().updateReportTemplate("Test_Template", changeMap);
		
		
		RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Detailed Report", "Copy_Template", "copy", null);
		imagePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "batonDump"
				+ File.separator + "Bitmap" + File.separator + "Disney_88_50px.jpg";

		jsonLogo = new JSONObject();
		jsonLogo.put("caption", "Disney_88_50px");
		jsonLogo.put("logofilepath", imagePath);

		RestApiCaller.accessRestApiCaller().updateLogoImageInReportTemplate(jsonLogo);

		changeMap = new JSONObject();
		changeMap.put("logo_image_caption", "Disney_88_50px");
		changeMap.put("footer_text", "Copy_Template");
		RestApiCaller.accessRestApiCaller().updateReportTemplate("Copy_Template", changeMap);

		ArrayList<String> TP = new ArrayList<>();
		String TPName = SuiteUtility.accessSuiteUtility().getLocalDumpPath()
				+ "batonDump\\TestPlan\\ALLTypeSeverityTP.xml";
		TP.add(TPName);
		RestApiCaller.accessRestApiCaller().importTestplan(TP, null);
		/** Schedule file. **/
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath()
				+ "/Mpeg2TPTStreams/CSM_MultitaskingKids.mpg";
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
		taskMap.put("priority", "Normal");
		taskMap.put("test_plan", "ALLTypeSeverityTP");
		taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Test_Template");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "PDF");
		File file = new File(
				SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT/CSM_MultitaskingKids.mpg.pdf");
		// File size in bytes
		long fileSize = file.length();
		TLM.accessTLM().addReport(
				" [ ALERTS | POS_GUI_F491 ] : PDF report is getting dummped with size grated than 1KB...", 1, "EQ",
				fileSize > 1024 ? 1 : 0, 1);

		Map<String, Map<String, List<String>>> parseTemplatesData = RMLParser.accessRMLParser()
				.parseTemplates(rml_filename);
		System.out.println(parseTemplatesData);

		TLM.accessTLM().addReport(" [ SmartFolders | POS_GUI_S462 ] : Footer is  dispalyed in PDF...", 1, "EQ",
				parseTemplatesData.get("coverPage").get("images").size() == 3 ? 1 : 0, 1);
		TLM.accessTLM()
				.addReport(" [ ALERTS | POS_GUI_S462 ] : Logo is displayed in PDF...", 1, "EQ",
						parseTemplatesData.get("normalPage").get("drawStrings").size() == 2
								&& parseTemplatesData.get("normalPage").get("drawStrings").contains("Test_Template") ? 1
										: 0, 1);
		
		/*CHANGE TEMPLATE*/
		rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Copy_Template");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "PDF");
		parseTemplatesData = RMLParser.accessRMLParser()
				.parseTemplates(rml_filename);
		System.out.println(parseTemplatesData);

		TLM.accessTLM().addReport(" [ SmartFolders | POS_GUI_S462 ] : Footer is  dispalyed in PDF...", 1, "EQ",
				parseTemplatesData.get("coverPage").get("images").size() == 3 ? 1 : 0, 1);
		TLM.accessTLM()
				.addReport(" [ ALERTS | POS_GUI_S462 ] : Logo is displayed in PDF...", 1, "EQ",
						parseTemplatesData.get("normalPage").get("drawStrings").size() == 2
								&& parseTemplatesData.get("normalPage").get("drawStrings").contains("Copy_Template") ? 1
										: 0, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_S462 ..... ", 1);
		RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("Copy_Template", null);
		RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("Test_Template", null);
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("ALLTypeSeverityTP", null);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
	}
}
