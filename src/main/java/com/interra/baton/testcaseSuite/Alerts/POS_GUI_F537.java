package com.interra.baton.testcaseSuite.Alerts;

import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ParseObject;

public class POS_GUI_F537 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;


	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that if the setting “Show CC entries separately for line breaks” is disabled then no \r\n"
				+ "Multi line entries of cc date should be shown"
				+ "Verify that if the setting “Show CC entries separately for line breaks” is enabled then \r\n"
				+ "Multi line entries of cc date needs to be shown in multiple columns.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F537,POS_GUI_F538");
		attributeMap.put("SVN_REVISION", "NONE");
	}

	public POS_GUI_F537(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_F537", 1);
		RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Baton Default Report", "POS_GUI_F537", "copy", null);
		
		JSONObject changeMap = new JSONObject();
		JSONObject innerMap = new JSONObject();		
		changeMap.put("show_multiline_cc", true);
		RestApiCaller.accessRestApiCaller().updateReportTemplate("POS_GUI_F537", changeMap);
		
		Testplan.accessTestplan().importTestplan("POS_GUI_F538.xml");
		
		String Path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + File.separator + "Baton Customer" + File.separator + "JIRA" + File.separator + "Echostar technology" + File.separator + "BTN-38956" + File.separator + "MAGNOLIA_LOVE_GILDA_FEATURE_HD_Baton dump and no alarm_issue.ts";
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
		taskMap.put("priority", "Normal");
		taskMap.put("test_plan", "POS_GUI_F538");
		taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);	
		
		
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		String Path2 = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + File.separator + "Baton Regression" + File.separator + "Baton_Regression_AEArea" + File.separator + "temp" + File.separator + "issue streams" + File.separator + "BTN-20832-Globosat" + File.separator + "KUNG FU PANDA GSAT" + File.separator + "video files" + File.separator + "PR3_787309_SAIDA_VANTAGE ( Vantage Out).mxf";
	
		taskMap.put("media_file", Path2);
		taskMap.put("priority", "Normal");
		taskMap.put("test_plan", "POS_GUI_F538");
		taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);	

		MonitorTask.accessMonitorTask().waitForTaskFinished();
		VerificationReport.accessVerificationReport().configureReportDisplay("POS_GUI_F537");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "CAPTION_DATA");
        String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		Map<String, Map<Integer, List<Object>>> xlsDataMap = SuiteUtility.accessSuiteUtility().readExcelAsMap(FolderName + File.separator + new File(Path).getName() + ".xls");
		    
        String excelFileName = new File(Path).getName() + ".xls";
        
        List<String> keys = Arrays.asList(
                "man 1: Wow, there she is.  It's Gilda.",
                "- man 2:  Yeah. - men:  She's bad.  (chuckling)"                
                );

        boolean xlsResult = ParseObject.validateExcelTextExistsInSheet( xlsDataMap, "H264 Video (ID=4130)", keys );
        TLM.accessTLM().addReport("Validation POS_GUI_F538 | 5 : " + new File(Path).getName() +".  Validation | POS_GUI_F538 |   Multi line entries of cc date should be shown in Caption EXCEL when TP check is enabled '", 1, "EQ",
                xlsResult ? 1 : 0,0);
        
        keys = Arrays.asList( "man 1: Wow, there she is." );

        xlsResult = ParseObject.validateExcelTextExistsInSheet( xlsDataMap, "H264 Video (ID=4130)", keys );
        TLM.accessTLM().addReport("Validation POS_GUI_F538 | 5 : " + new File(Path).getName() +".  Validation | POS_GUI_F538 |   Multi line entries of cc date should not be shown in Caption EXCEL when Report template setting disable '", 1, "EQ",
                xlsResult ? 1 : 0,1);
        
        RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path2, "CAPTION_DATA");
        FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		xlsDataMap = SuiteUtility.accessSuiteUtility().readExcelAsMap(FolderName + File.separator + new File(Path2).getName() + ".xls");
		    
        excelFileName = new File(Path2).getName() + ".xls";
        
        keys = Arrays.asList(
                "[Noodles] é nossa vida. Em nossas veias, corre caldo!",
                "000447240112  -E por que ão fugiu?   -Porque era um sonho bobo."                
                );

        xlsResult = ParseObject.validateExcelTextExistsInSheet( xlsDataMap, "AncilliaryData(ANCTrack)(ID=...", keys );
        TLM.accessTLM().addReport("Validation POS_GUI_F538 |  : " + new File(Path2).getName() +".  Validation | POS_GUI_F538 |   Multi line entries of cc date should be shown in Caption EXCEL when TP check is enabled '", 1, "EQ",
                xlsResult ? 1 : 0,0);
        String XMLFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT";
        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(XMLFolderName);
        
        // POS_GUI_F537 
    	changeMap.put("show_multiline_cc", false);
		RestApiCaller.accessRestApiCaller().updateReportTemplate("POS_GUI_F537", changeMap);
		
		VerificationReport.accessVerificationReport().configureReportDisplay("POS_GUI_F537");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "CAPTION_DATA");
        FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		xlsDataMap = SuiteUtility.accessSuiteUtility().readExcelAsMap(FolderName + File.separator + new File(Path).getName() + ".xls");
		    
        excelFileName = new File(Path).getName() + ".xls";
        
        keys = Arrays.asList(
                "man 1: Wow, there she is.  It's Gilda.",
                "- man 2:  Yeah. - men:  She's bad.  (chuckling)"                
                );

        xlsResult = ParseObject.validateExcelTextExistsInSheet( xlsDataMap, "H264 Video (ID=4130)", keys );
        TLM.accessTLM().addReport("Validation POS_GUI_F538 | 5 : " + new File(Path).getName() +".  Validation | POS_GUI_F537 |   Multi line entries of cc date should not be shown in Caption EXCEL when Report template setting disable '", 1, "EQ",
                xlsResult ? 1 : 0,1);
        
        
        
        RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path2, "CAPTION_DATA");
        FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		xlsDataMap = SuiteUtility.accessSuiteUtility().readExcelAsMap(FolderName + File.separator + new File(Path2).getName() + ".xls");
		    
        excelFileName = new File(Path2).getName() + ".xls";
        
        keys = Arrays.asList(
                "[Noodles] é nossa vida. Em nossas veias, corre caldo!",
                "000447240112  -E por que ão fugiu?   -Porque era um sonho bobo."                
                );

        xlsResult = ParseObject.validateExcelTextExistsInSheet( xlsDataMap, "AncilliaryData(ANCTrack)(ID=...", keys );
        TLM.accessTLM().addReport("Validation POS_GUI_F538 |  : " + new File(Path2).getName() +".  Validation | POS_GUI_F538 |  Multi line entries of cc date should not be shown in Caption EXCEL when Report template setting disable '", 1, "EQ",
                xlsResult ? 1 : 0,1);
		
	}
	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_F537 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			RestApiCaller.accessRestApiCaller().deleteAlltask(null);
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("POS_GUI_F538", null);
			RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("POS_GUI_F537", null);
			String XMLFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT";
		    SuiteUtility.accessSuiteUtility().deleteFileAndFolder(XMLFolderName);
		    VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
			}
		catch(Exception e){
			e.printStackTrace();
		}
		
}
}
