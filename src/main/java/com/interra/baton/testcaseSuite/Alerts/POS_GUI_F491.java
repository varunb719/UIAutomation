package com.interra.baton.testcaseSuite.Alerts;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.controller.master;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_F491 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that the comments added in the error and specified criteria color is not updated in the PDF report.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F491");
	}

	public POS_GUI_F491(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_F491", 1);
		ReportTemplates.accessReportTemplates().ImportReportTemplate("Color_Template", true);
		ArrayList<String> TP = new ArrayList<>();
		String TPName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "batonDump\\TestPlan\\ALLTypeSeverityTP.xml";
		TP.add(TPName);
		RestApiCaller.accessRestApiCaller().importTestplan(TP, null);
		/** Schedule file. **/
		String Path =SuiteUtility.accessSuiteUtility().getSharedStreamPath() +"/Mpeg2TPTStreams/CSM_MultitaskingKids.mpg";
		Folders.accessFolders().scheduleTask(Path,"ALLTypeSeverityTP","null");
		MonitorTask.accessMonitorTask().waitForTaskFinished();		
		VerificationReport.accessVerificationReport().openVRInNewWindow("CSM_MultitaskingKids.mpg");
		Browser.getBrowserInstance().delay(2);
		master.UI_REST = "UI";
		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		VerificationReport.accessVerificationReport().AddCommentAtErrorLevel("CSM_MultitaskingKids.mpg", "The width x height of the video is 528x480. Show specified criteria", "POS_GUI_F491_COMMENT");

		VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		master.UI_REST = "API";
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "PDF");
		File file = new File(SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT/CSM_MultitaskingKids.mpg.pdf");

        // File size in bytes
        long fileSize = file.length();
    	TLM.accessTLM().addReport(
				" [ ALERTS | POS_GUI_F491 ] : PDF report is getting dummped with size grated than 1KB...", 1, "EQ",fileSize > 1024 ? 1 : 0 , 1);
    	
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Color_Template");
        List<Map<String, String>> colorInfoList = RMLParser.accessRMLParser().getParaTextAndColor(rml_filename);
        HashMap<String, Integer> colorMatchMap = new HashMap<>();
        System.out.println(colorInfoList);
        for (Map<String, String> m : colorInfoList) {
            if(m.get("text").equals("'Administrator' : POS_GUI_F491_COMMENT") && m.get("textColor").equals("#48484E")) 
            	colorMatchMap.put(m.get("text"), 1);
        }
		TLM.accessTLM().addReport(
				" [ ALERTS | POS_GUI_F491 ] : After editing the color of different severity and it is reflected properly in PDF reports...",
				1, "EQ",colorMatchMap.keySet().size() , 1);
	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_F491 ..... ", 1);
		RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("Color_Template", null);
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("ALLTypeSeverityTP", null);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
	}
}
