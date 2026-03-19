package com.interra.baton.testcaseSuite.Settings;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S592 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify if content layout is enabled in report sections of a report template and disabled in PDF/XLS ,then the behaviour is as desired");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S592");
	}

	public POS_GUI_S592(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_S592", 1);
		RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Baton Default Report", "Copy_Template", "copy", null);
		
		JSONObject changeMap = new JSONObject();
		JSONObject innerMap = new JSONObject();
		innerMap.put("Content Layout", true);
		changeMap.put("exclude_from_pdf_and_xls", innerMap);
		RestApiCaller.accessRestApiCaller().updateReportTemplate("Copy_Template", changeMap);
		
		Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "POS_GUI_S592");
		Navigator.navigateTo("PLANNER");
		Testplan.accessTestplan().openTestplan("POS_GUI_S592");
		TestplanNew.accessTestplanNew().selectTestplanSection("Container Description");
		TLM.accessTLM().addReport("Setting check for content layout", 1, "EQ", 1, 
		TestplanNew.accessTestplanNew().setCheckForFeature("ContentLayout"));
		TLM.accessTLM().addReport("Setting log for content layout", 1, "EQ", 1, 
		TestplanNew.accessTestplanNew().setLogForFeature("ContentLayout"));
		
		TLM.accessTLM().addReport("Clicking on add button", 1, "EQ", 1,
		WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[@class='addActionButtonSpan']"))));
		TLM.accessTLM().addReport("Clicking to expland dropdown for selecting TRack Ids in dropdown", 1, "EQ", 1,
		TestplanNew.accessTestplanNew().expandDropdownAfterTextInThirdPane("For Track IDs", 1));
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("Living Hold");
		WebUtilityNew.accessWebUtilityNew().setElementText(TestplanNew.accessTestplanNew().getTestPlanCheckFields("HHr").get(0),"00");
		WebUtilityNew.accessWebUtilityNew().setElementText(TestplanNew.accessTestplanNew().getTestPlanCheckFields("MMr").get(0),"02");
		WebUtilityNew.accessWebUtilityNew().setElementText(TestplanNew.accessTestplanNew().getTestPlanCheckFields("SSr").get(0),"00");
		WebUtilityNew.accessWebUtilityNew().setElementText(TestplanNew.accessTestplanNew().getTestPlanCheckFields("MSECr").get(0),"000");
		WebUtilityNew.accessWebUtilityNew().setElementText(TestplanNew.accessTestplanNew().getTestPlanCheckFields("Tolerancer").get(0),"0");
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		
		String mediaFilePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath() +"/MXFStreams/10 minutes.mxf";
		Folders.accessFolders().scheduleTask(mediaFilePath,"POS_GUI_S592","Normal");
		Navigator.navigateTo("TASKS");
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(mediaFilePath, "Task", "Copy_Template");
		
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		Browser.getBrowserInstance().delay(2);

		VerificationReport.accessVerificationReport().clickRightSectionTab("Content Layout");
		WebElement layoutElem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='layoutMain']"));
		TLM.accessTLM().addReport(
				" [ SETTINGS | POS_GUI_S592 ] : Content Layout is showing in VR page.....", 1, "EQ",ElementParser.accessParser().getListOfChildElements(layoutElem).size() > 0 ? 1 : 0 , 1);
	
		Map<String, List<String>> tableOfContents = RMLParser.accessRMLParser().getTableOfContents(rml_filename);
		System.out.println(tableOfContents);
		int flag = 0;
		for (String key : tableOfContents.keySet()) {
			if(key.contains("Content Layout"))
				flag = 1;
		}
		TLM.accessTLM().addReport(
				" [ SETTINGS | POS_GUI_S592 ] : PDF is not showing [Content Layout].....", 1, "EQ",flag, 0);
		
	    RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(mediaFilePath, "XLS");
        String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		Map<String, Map<Integer, List<Object>>> xlsDataMap = SuiteUtility.accessSuiteUtility().readExcelAsMap(FolderName + File.separator + new File(mediaFilePath).getName() + ".xls");
		System.out.println(xlsDataMap.keySet().contains("Content Layout"));
		TLM.accessTLM().addReport(
				" [ SETTINGS | POS_GUI_S592 ] : XLS is not showing  [Content Layout].....", 1, "EQ",xlsDataMap.keySet().contains("Content Layout") ? 1 : 0 , 0);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	
	}
	

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_S592 ..... ", 1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("Copy_Template", null); 	 
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("POS_GUI_S592", null);
	}
}
