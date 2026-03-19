package com.interra.baton.testcaseSuite.Settings;

import java.io.File;
import java.util.HashMap;

import org.json.JSONObject;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_S465 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that User can upload logo images from template.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S465");
	}

	public POS_GUI_S465(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_S465", 1);
		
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
		
		Object data = RestApiCaller.accessRestApiCaller().GetGivenReportTemplateData("Test_Template");
		
		ObjectMapper mapper = new ObjectMapper();
        JsonNode rootNode = null;
		try {
			rootNode = mapper.readTree(data.toString());
		} catch (JsonProcessingException e) {
			e.printStackTrace();
		}
        // Navigate to "message"
        JsonNode messageNode = rootNode.get("message");
        String footerText = messageNode.get("footer_text").asText();
        String logoImageCaption = messageNode.get("logo_image_caption").asText();
		
		TLM.accessTLM().addReport(" [ SmartFolders | POS_GUI_S465 ] : Footer is  dispalyed in PDF...", 1, "EQ",
				footerText.equals("Test_Template") ? 1 : 0, 1);
		
		TLM.accessTLM().addReport(" [ SmartFolders | POS_GUI_S465 ] : Image is  dispalyed in PDF...", 1, "EQ",
				logoImageCaption.equals("Disney") ? 1 : 0, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_S465 ..... ", 1);
		RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("Test_Template", null);
	}
}
