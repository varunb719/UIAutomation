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
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S593 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify if content layout is enabled in report sections of a report template and disabled in PDF/XLS ,then the behaviour is as desired"
				+"Verify if statistics is enabled in report sections of a report template and disabled in PDF/XLS ,then the behaviour is as desired");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S593, POS_GUI_S594");
	}

	public POS_GUI_S593(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_S593", 1);
		ArrayList<String> TPNameArr = new ArrayList<>();
		String TPName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "batonDump\\TestPlan\\POS_GUI_S593.xml";
		TPNameArr.add(TPName);
		RestApiCaller.accessRestApiCaller().importTestplan(TPNameArr, null);
		RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Baton Default Report", "Copy_Template", "copy", null);
		
		JSONObject changeMap = new JSONObject();
		JSONObject innerMap = new JSONObject();
		innerMap.put("Timeline", true);
		innerMap.put("Statistics", true);
		changeMap.put("exclude_from_pdf_and_xls", innerMap);
		RestApiCaller.accessRestApiCaller().updateReportTemplate("Copy_Template", changeMap);
		
		String mediaFilePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath() +"/MXFStreams/2232.mxf";
		Folders.accessFolders().scheduleTask(mediaFilePath,"POS_GUI_S593","Normal");
		Navigator.navigateTo("TASKS");
		WebUtility.accessWebUtility().refreshBrowser();
		Navigator.navigateTo("TASKS");
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(mediaFilePath, "Task", "Copy_Template");
		
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("2232.mxf");
		Browser.getBrowserInstance().delay(2);

		VerificationReport.accessVerificationReport().clickRightSectionTab("Statistics");
		WebElement StatisticsElem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='statistics_container']"));
		TLM.accessTLM().addReport(
				" [ SETTINGS | POS_GUI_S593 ] : Statistics is showing in VR page.....", 1, "EQ",ElementParser.accessParser().getListOfChildElements(StatisticsElem).size() > 0 ? 1 : 0 , 1);
		
		VerificationReport.accessVerificationReport().clickRightSectionTab("Audio Timeline");
		WebElement timeLineElem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='audioTimelineContainer']"));
		TLM.accessTLM().addReport(
				" [ SETTINGS | POS_GUI_S593 ] : Timeline is showing in VR page.....", 1, "EQ",ElementParser.accessParser().getListOfChildElements(timeLineElem).size() > 0 ? 1 : 0 , 1);
	
		Map<String, List<String>> tableOfContents = RMLParser.accessRMLParser().getTableOfContents(rml_filename);
		System.out.println(tableOfContents);
		int flag = 0;
		for (String key : tableOfContents.keySet()) {
			if(key.contains("Statistics") || key.contains("Timeline"))
				flag += 1;
		}
		TLM.accessTLM().addReport(
				" [ SETTINGS | POS_GUI_S593 ] : PDF is not showing [Statistics, Timeline].....", 1, "EQ",flag, 0);
		
	    RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(mediaFilePath, "XLS");
        String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		Map<String, Map<Integer, List<Object>>> xlsDataMap = SuiteUtility.accessSuiteUtility().readExcelAsMap(FolderName + File.separator + new File(mediaFilePath).getName() + ".xls");
		System.out.println(xlsDataMap.keySet());
		TLM.accessTLM().addReport(
				" [ SETTINGS | POS_GUI_S593 ] : XLS is not showing  [Statistics].....", 1, "EQ",xlsDataMap.keySet().contains("Statistics") ? 1 : 0 , 0);
		TLM.accessTLM().addReport(
				" [ SETTINGS | POS_GUI_S593 ] : XLS is not showing  [Timeline].....", 1, "EQ",xlsDataMap.keySet().contains("Timeline") ? 1 : 0 , 0);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	
	}
	

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_S593 ..... ", 1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("Copy_Template", null); 	 
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("POS_GUI_S593", null);
	}
}
