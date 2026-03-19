package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.google.common.util.concurrent.Monitor;
import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.apiSpecificLib.SmartFolder_RestAPIs;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ParseObject;

import io.restassured.response.Response;

public class SF_A_1003 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	  Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Language in Smart Folder PDF is according to the Report template.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_1003");
		attributeMap.put("SVN_REVISION", "");
	}

	public SF_A_1003(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	  Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_1003.", 1);
		
		
		String spanishWord = "Informe compacto";
		RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Detailed Report", "Detail_Report_Copy", "copy", null);
		JSONObject changeMap = new JSONObject();
		changeMap.put("report_language" , "Spanish");
		RestApiCaller.accessRestApiCaller().updateReportTemplate("Detail_Report_Copy", changeMap);
		
		
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_1003");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		String copyReportLocation = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_1003_copyReport");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(copyReportLocation);
		

		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/MP4Streams/Shakira.mp4", path);

		String SFId = new JSONObject(RestApiCaller.accessRestApiCaller()
				.registerSmartFolder(path, "SF_A_1003", "SmartFolder REST API", null).getBody().asString())
						.optString("id", null);
		if (SFId == null) {
			TLM.accessTLM().addReport("Exiting the Test Case as Smart Folder is Not Registered.", 1);
			return;
		}

		Response response_Filters = null;

		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innermap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> innerMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
		innermap.put("Filter Name", new String[] { "Test" });
		outermap.put("Basic Information", innermap);
		innerMap1.put("File Properties", new String[] { "file_name", "matches", "*.*" });
		outermap.put("Criteria selection:", innerMap1);
		innerMap2.put("qc", new String[] { "Global Test Plan", "normal", "", "" });
		outermap.put("Perform this action", innerMap2);
		response_Filters = SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().addPrePostFilters_RESTAPI(outermap, SFId,
				"Pre QC", null);
		if (response_Filters.getStatusCode() != 200) {
			TLM.accessTLM().addReport(
					"[ SmartFolder REST ] Unable To Add Filter in Smart Folder. Hence Exiting The Test Case. >> Response Is >> "
							+ response_Filters.getBody().asString(),
					1, "EQ", 0, 1);
			return;
		}

		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innermap = new TreeMap<String, String[]>();
		innerMap1 = new TreeMap<String, String[]>();
		innerMap2 = new TreeMap<String, String[]>();
		innermap.put("Filter Name", new String[] { "POSTQC" });
		outermap.put("Basic Information", innermap);
		innerMap1.put("File Properties", new String[] { "file_name", "matches", "*.*" });
		outermap.put("Criteria selection:", innerMap1);
		innerMap2.put("Copy Report", new String[] { "PDF", copyReportLocation, "Detail_Report_Copy" });
		outermap.put("Perform this action", innerMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Post QC");
		
		outermap= new TreeMap<String, TreeMap<String,String[]>>();
	    TreeMap<String, String[]> inneMap5= new TreeMap<String, String[]>();
		inneMap5.put("XLS", new String[]{copyReportLocation,"Detail_Report_Copy"});
		outermap.put("Copy Report", inneMap5);
		SmartFolder.accessSmartFolder().editSmartFolderAdvancemode(outermap,path,"POSTQC");
		
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,
				"Pick up files which have been added in meantime");

		list.clear();
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if (list.size() == 1 && list.get(0).contains("Shakira.mp4")) {
			this.objBrowser.objTLM.addReport("MESS :file has been scheduled.. ..", 1, "EQ", 1, 1);

		} else {
			this.objBrowser.objTLM.addReport("MESS :file has been scheduled...", 1, "EQ", 0, 1);
			return;
		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();

		list.clear();
		int count = 0;
		int flag = 0;
		while (count < 10) {
			List<String> originalist = new ArrayList<String>();
			originalist = SuiteUtility.accessSuiteUtility().searchFiles(new File(path), "(.*)", "pattern");
			List<String> copyReportlist = new ArrayList<String>();
			copyReportlist = SuiteUtility.accessSuiteUtility().searchFiles(new File(copyReportLocation), "(.*)",
					"pattern");
			if (copyReportlist.size() == 2 && originalist.size() == 1) {
				flag = 1;
				break;
			} else {
				count += 1;
				Browser.getBrowserInstance().delay(10);
			}
		}
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Smart Folder ] :MESS :Copy Report Operation is working fine ....." + " .. ", 1, "EQ",
				flag == 1 ? 1 : 0, 1);
		
		
		
	    HashMap<String, String> pdfData = SuiteUtility.accessSuiteUtility().readPdfToMap(copyReportLocation+"/Shakira.pdf");
		System.out.println(pdfData.get("text").contains(spanishWord));
		flag=0;
		if(pdfData.get("text").contains("Nombre de archivo:") 
				&& pdfData.get("text").contains("Sumario de verificación")
				&& pdfData.get("text").contains("Resumen de contenido")
				&& pdfData.get("text").contains("Informe compacto")
				&& pdfData.get("text").contains("Detalles del contenido")) {
			flag = 1;
		}
		
		
		TLM.accessTLM().addReport(
				" [ REPORT | SF_A_1003 ] : PDF is created with spanish language....",
				1, "EQ", flag==1 ? 1 : 0, 1);
		
		
		
		Map<String, Map<Integer, List<Object>>> xlsDataMap = SuiteUtility.accessSuiteUtility().readExcelAsMap(copyReportLocation + File.separator + "Shakira" + ".xls");
		
		flag=0;
		if(xlsDataMap.keySet().contains("Estadísticas del Informe") 
				&& xlsDataMap.keySet().contains("Error de Línea de tiempo")
				&& xlsDataMap.keySet().contains("Comentarios y calificación")
				&& xlsDataMap.keySet().contains("Informe compacto")){
			flag = 1;
		}
		
        // ----------------------
        // XLS VALIDATION LOGIC
        // ----------------------
		System.out.println(xlsDataMap.keySet());
		TLM.accessTLM().addReport(
				" [ REPORT | SmartFolder ] : XLS is created with spanish language....",
				1, "EQ", flag==1 ? 1 : 0, 1);
	}

	/*******************
	  Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_1003", 1);
		
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
			SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
			RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("Detail_Report_Copy", null);
		} catch (Exception e){

		}

		SuiteUtility.accessSuiteUtility().deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_1003"));
		SuiteUtility.accessSuiteUtility()
				.deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_1003_copyReport"));
	}
}
