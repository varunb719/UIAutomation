package com.interra.baton.testcaseSuite.Alerts;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_F496 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Footer text, Logo enabled in Baton system settings should not be dispalyed in PDF");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F496");
	}

	public POS_GUI_F496(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_F496", 1);
		String filepath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+"batonDump"+ File.separator + "Bitmap"
				+ File.separator + "Tom_AllQualityErr64.jpg";
		RestApiCaller.accessRestApiCaller().updatePDFReportSetting("footerText", "COMPANY", filepath);
		
		/** Schedule file. **/
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ "/MXFStreams/10 minutes.mxf";
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "Material eXchange Format (MXF) Test Plan");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		/**  Wait for completion of file.  */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Color_Template");
        Map<String, Map<String, List<String>>> parseTemplatesData = RMLParser.accessRMLParser().parseTemplates(rml_filename);
        System.out.println(parseTemplatesData);
        
        TLM.accessTLM().addReport(
				" [ ALERTS | POS_GUI_F485 ] : After editing the Baton system settings Footer is not dispalyed in PDF...",
				1, "EQ",parseTemplatesData.get("coverPage").get("images").size() == 2 ? 1: 0, 1);
		TLM.accessTLM().addReport(
				" [ ALERTS | POS_GUI_F485 ] : After editing the Baton system settings Footer is not dispalyed in PDF...",
				1, "EQ",parseTemplatesData.get("normalPage").get("drawStrings").size() == 1 ? 1: 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_F496 ..... ", 1);
		RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("Color_Template", null);
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("ALLTypeSeverityTP", null);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		RestApiCaller.accessRestApiCaller().updatePDFReportSetting("", "", "");
	}
}
