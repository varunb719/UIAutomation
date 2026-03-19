package com.interra.baton.testcaseSuite.Settings;

import java.io.File;
import java.util.HashMap;

import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S466 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that All images would be stored globally(Upload new logo) and can be accessed from all templates.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S466");
	}

	public POS_GUI_S466(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_S466", 1);

		RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Detailed Report", "Test_Template", "copy", null);
		String imagePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "batonDump"
				+ File.separator + "Bitmap" + File.separator + "Disney.jpg";
		
		String imagePath1 = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "batonDump"
				+ File.separator + "Bitmap" + File.separator + "Disney_88_50px.jpg";

		JSONObject jsonLogo = new JSONObject();
		jsonLogo.put("caption", "Disney");
		jsonLogo.put("logofilepath", imagePath);

		RestApiCaller.accessRestApiCaller().updateLogoImageInReportTemplate(jsonLogo);
		
		jsonLogo = new JSONObject();
		jsonLogo.put("caption", "Disney_88_50px");
		jsonLogo.put("logofilepath", imagePath1);

		RestApiCaller.accessRestApiCaller().updateLogoImageInReportTemplate(jsonLogo);

		JSONObject changeMap = new JSONObject();
		changeMap.put("logo_image_caption", "Disney");
		changeMap.put("footer_text", "Test_Template");
		RestApiCaller.accessRestApiCaller().updateReportTemplate("Test_Template", changeMap);
		
		Browser.getBrowserInstance().delay(1);
		ReportTemplates.accessReportTemplates().openReportTemplate("Baton Default Report");

		Browser.getBrowserInstance().delay(3);

		/** Navigate to PDF Settings. ***/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("TABLIST").getElementObj())) {
			if (null != elem.getAttribute("class") && elem.getAttribute("class").contains("tabLabel")
					&& elem.getText().trim().contains("PDF Options")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on PDF Options. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		/** Click on Edit button **/
		Browser.getBrowserInstance().delay(3);
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		Browser.getBrowserInstance().delay(1);
		int flag = 0;
		WebElement ManageLink = Browser.getBrowserInstance().getDriverInstance()
				.findElement(By.xpath("//a[normalize-space()='Manage']"));
		WebUtility.accessWebUtility().clickElement(ManageLink);
		WebElement popupElem = SuiteUtility.accessSuiteUtility().getBatonPopup();
		WebElement imageList_Elem = popupElem.findElement(By.xpath("//ul[@dojoattachpoint='imageList']"));
		for (WebElement divElem : ElementParser.accessParser().getListOfElements("div", imageList_Elem)) {
			if (divElem != null && divElem.getAttribute("caption") != null) {
				if (divElem.getAttribute("caption").equals("Disney")
						|| divElem.getAttribute("caption").equals("Disney_88_50px")) {
					flag += 1;
				}
			}
		}
		TLM.accessTLM().addReport(
				" [ TC | POS_GUI_S466 ] : All images would be stored globally(Upload new logo) and can be accessed from all templates...",
				1, "EQ", flag == 2 ? 1 : 0, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_S466 ..... ", 1);
		try {
			JSONObject json = new JSONObject();
			json.put("caption", "Disney");
			RestApiCaller.accessRestApiCaller().deleteUploadedLogo(json);
		} catch (Exception e){		}
		try {
			JSONObject json = new JSONObject();
			json.put("caption", "Disney_88_50px");
			RestApiCaller.accessRestApiCaller().deleteUploadedLogo(json);
		} catch (Exception e){}
		RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("Test_Template", null);
	}
}
