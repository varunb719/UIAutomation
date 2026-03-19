package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.util.HashMap;

import org.json.JSONObject;
import org.openqa.selenium.WebDriver;

import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AG009 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	WebDriver driver = null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that “Save” button is working fine.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG009");
		attributeMap.put("SVN_REVISION", "84604");
	}

	public POS_GUI_AG009(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG009", 1);

		RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Detailed Report", "Copy_Template", "copy", null);
		String imagePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "batonDump"
				+ File.separator + "Bitmap" + File.separator + "Disney.jpg";

		JSONObject jsonLogo = new JSONObject();
		jsonLogo.put("caption", "Tom_AllQualityErr64");
		jsonLogo.put("logofilepath", imagePath);

		RestApiCaller.accessRestApiCaller().updateLogoImageInReportTemplate(jsonLogo);

		JSONObject changeMap = new JSONObject();
		changeMap.put("logo_image_caption", "Tom_AllQualityErr64");
		changeMap.put("footer_text", "Interra_PDF");
		RestApiCaller.accessRestApiCaller().updateReportTemplate("Copy_Template", changeMap);
		
		Navigator.navigateTo("Baton System Settings");
		int editBtn = WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Clicked on Edit Button ", 1, "EQ", editBtn,1);
		
		SuiteUtility.accessSuiteUtility().getInputElementAfterText("Company name").clear();		
		SuiteUtility.accessSuiteUtility().getInputElementAfterText("Company name").sendKeys("Interra Noida");
		
		//WebElement SaveBtn = SuiteUtility.accessSuiteUtility().getDivElement("save");
		int SaveBtn = WebUtility.accessWebUtility().selectFormButton(null, "Save");
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Clicked on SAVE Button and saved successfully ",1, "EQ",SaveBtn, 1);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_AG009 ..... ", 1);
		RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("Copy_Template", null);
		RestApiCaller.accessRestApiCaller().updatePDFReportSetting("", "", "");
	}

}
