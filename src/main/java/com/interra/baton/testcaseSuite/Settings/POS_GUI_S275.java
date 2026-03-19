package com.interra.baton.testcaseSuite.Settings;
import java.util.HashMap;

import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S275 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that if these Two option are Enabled then it Should be Reflected in Report Preview Snapshot");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S275");
	}

	public POS_GUI_S275(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_S275", 1);
		RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Baton Compact Report", "Copy_Template", "copy", null);
		JSONObject changeMap = new JSONObject();
		changeMap.put("show_toc", true);
		changeMap.put("show_cover_page", true);
		RestApiCaller.accessRestApiCaller().updateReportTemplate("Copy_Template", changeMap);
		
		
		ReportTemplates.accessReportTemplates().openReportTemplate("Copy_Template");
		Browser.getBrowserInstance().delay(4);
		Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[normalize-space() = 'Preview']")).click();
		Browser.getBrowserInstance().delay(2);
		WebElement popupElem = SuiteUtility.accessSuiteUtility().getBatonPopup();
		int flag = 0;
		for (WebElement imgElem : ElementParser.accessParser().getListOfElements("img", popupElem.findElement(By.xpath("//div[@data-dojo-attach-point='PreviewPane']")))){
			System.out.println(imgElem.getAttribute("src"));
			if(imgElem.getAttribute("src").contains("report.jpg") || imgElem.getAttribute("src").contains("showToc.jpg") || imgElem.getAttribute("src").contains("compactReport.jpg")) {
				flag +=1 ;
			}
		}
		TLM.accessTLM().addReport(
				" [ ALERTS | POS_GUI_S269 ] : Snapshot for Table of Content And Cover page Should be Added in Report Preview Section...",
				1, "EQ",flag == 3 ? 1 : 0 , 1);
		SuiteUtility.accessSuiteUtility().closeBatonPopup();
		
		//now check for not selected
		changeMap = new JSONObject();
		changeMap.put("show_toc", false);
		changeMap.put("show_cover_page", false);
		RestApiCaller.accessRestApiCaller().updateReportTemplate("Copy_Template", changeMap);
		
		
		ReportTemplates.accessReportTemplates().openReportTemplate("Copy_Template");
		Browser.getBrowserInstance().delay(4);
		Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[normalize-space() = 'Preview']")).click();
		Browser.getBrowserInstance().delay(2);
		popupElem = SuiteUtility.accessSuiteUtility().getBatonPopup();
		flag = 0;
		for (WebElement imgElem : ElementParser.accessParser().getListOfElements("img", popupElem.findElement(By.xpath("//div[@data-dojo-attach-point='PreviewPane']")))){
			System.out.println(imgElem.getAttribute("src"));
			if(imgElem.getAttribute("src").contains("report.jpg") || imgElem.getAttribute("src").contains("showToc.jpg") || imgElem.getAttribute("src").contains("compactReport.jpg")) {
				flag +=1 ;
			}
		}
		TLM.accessTLM().addReport(
				" [ ALERTS | POS_GUI_S269 ] : Snapshot for Table of Content And Cover page Should be Added in Report Preview Section...",
				1, "EQ",flag == 1 ? 1 : 0 , 1);
	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_S275 ..... ", 1);
		RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("Copy_Template", null);
	}
}
