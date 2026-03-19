package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.json.JSONObject;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_C_0111 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that if “timeline” check box is disabled, then it is not displayed in the VR/PDF/XLS");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_C_0111");
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_C_0111(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 * *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Detailed Report", "VR_C_0111", "copy", null);	    
	    JSONObject json = new JSONObject();
	    String result = RestApiCaller.accessRestApiCaller().updateReportTemplateByRemovingSections("VR_C_0111", List.of("Timeline"));  		
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "StreamsForQualityChecks" + File.separator + 
		"InternallyGenerated" + File.separator + "VideoQualityChecks" + File.separator + "FreezeFrameStreams" + File.separator + 
		"CustomerStreams" + File.separator + "AMV-HOME317-010.m2v";
		
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "AllFormatTestPlan");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
	    Navigator.navigateTo("TASKS");
		String parentwindow = Browser.getBrowserInstance().getDriverInstance().getWindowHandle();
		/**Open Verification Report**/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("AMV-HOME317-010.m2v");
		Browser.getBrowserInstance().delay(5);
		for(String str : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(str);
		}
		Browser.getBrowserInstance().delay(5);
		VerificationReport.accessVerificationReport().configureReportDisplay("VR_C_0111");
		Browser.getBrowserInstance().delay(3);
		WebElement Timeline = SuiteUtility.accessSuiteUtility().getDivElementText("Timeline");
		System.out.println(Timeline.isDisplayed());
		TLM.accessTLM().addReport("[VR | VR_C_0111 ] : Timeline is not showing in VR page.....", 1, "EQ",Timeline.isDisplayed() ? 1 : 0 , 0);	
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "VR_C_0111");		
		Map<String, List<String>> toc = RMLParser.accessRMLParser().getTableOfContents(rml_filename);		
		boolean errorTimelineInPdf =  toc.keySet().stream().anyMatch(k -> k.contains("Error Timeline"));
		TLM.accessTLM().addReport( " VR_C_0111 | as Timeline is disable 'Error Timeline' NOT exist in PDF ",1,"EQ", errorTimelineInPdf ? 1 : 0,   0   );
				
		Map<String, Object> contentDetails = RMLParser.accessRMLParser().getHeaderChildren(rml_filename, "Content Details");
		System.out.println("Content Details : ");
		System.out.println(contentDetails);
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "xls");	
		String xmlFolder = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		String excelPath = xmlFolder + File.separator + new File(Path).getName() + ".xls";
		Map<String, Map<Integer, List<Object>>> xlsDataMap =   SuiteUtility.accessSuiteUtility().readExcelAsMap(excelPath);
		System.out.println(xlsDataMap);
		System.out.println();
		boolean errorTimelineSheetPresent =    xlsDataMap.keySet().stream().anyMatch(sheet -> sheet.equalsIgnoreCase("Error Timeline"));		
		TLM.accessTLM().addReport( " VR_C_0111 | 'Error Timeline' sheet must NOT exist in Excel", 1,  "EQ",errorTimelineSheetPresent ? 1 : 0, 0);

		}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_C_0111 ..... ", 1);
		
		try{
			RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("VR_C_0111", null);
			RestApiCaller.accessRestApiCaller().configureReportDisplay("Detailed Report");
			RestApiCaller.accessRestApiCaller().deleteAlltask(null);
			String PDFFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "PDFREPORT";
	        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(PDFFolderName);
	        String XMLFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT";
	        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(XMLFolderName);
			}catch(Exception e){
				e.printStackTrace();
				}
	}
}
