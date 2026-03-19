package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.ccil.cowan.tagsoup.Parser;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.ParseObject;

public class VR_A_0386 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that if “content layout” check box is disabled, then it is not displayed in the VR/PDF");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0386");
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_A_0386(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * Garima
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
	    this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0386.", 1);	    
	    RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Detailed Report", "VR_A_0386ReportTemplate", "copy", null);	    
	    JSONObject json = new JSONObject();

	    String result = RestApiCaller.accessRestApiCaller()
	            .updateReportTemplateByRemovingSections(
	                "VR_A_0386ReportTemplate",
	                List.of("Container")	            );

	    System.out.println(result);

	    
	    Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "VR_A_0386");
	    Navigator.navigateTo("PLANNER");
	    Testplan.accessTestplan().openTestplan("VR_A_0386");
	    Testplan.accessTestplan().selectTestplanSection("Container Description");

		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Check");
		map.put("File Size", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);

		if (VerifyValuesInsideDropdown())
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  All the bytes option are present", 1, "EQ", 1, 1);
		else
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  All the bytes option are present", 1, "EQ", 0, 1);

		ElementParser eleparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		WebElement elem = eleparser.getElementObj();

		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "File Size", "Edit", "1024", "Forward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "File Size", "DropDown", "Kilo Bytes",
				"Forward", 2);
		
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
	    String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath()
        + File.separator + "MXFStreams"
        + File.separator + "10 minutes.mxf"
       ;
	    HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "VR_A_0386");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);		
		
		RestApiCaller.accessRestApiCaller().configureReportDisplay("Detailed Report");		
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path,"Task","Detailed Report");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "XLS");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "PDF");
	        
        String pdfPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT" + File.separator + new File(Path).getName() + ".pdf";
	    TLM.accessTLM().addReport("Validation | Testcase | VR_A_0386 | 4 ] : PDF -- PDF File exists",
	            1, "EQ", new File(pdfPath).exists() ? 1 : 0, 1);
	   
	
	    Map<String, Object> contentDetails = RMLParser.accessRMLParser().getHeaderChildren(rml_filename, "Content Details");
        System.out.println("Content Details : ");
        System.out.println(contentDetails);
        String containerKey = contentDetails.keySet().stream()
                .filter(k -> k.contains("Container - MXF__Container Errors"))
                .findFirst()
                .orElse(null);

        boolean exists = containerKey != null
                && contentDetails.get(containerKey).toString().contains("The file size is 3.07 MB.Specified criteria: Report as Serious if 'File Size' more than 1 MB");
        TLM.accessTLM().addReport( "Validation | VR_A_0386 | Container Errors | File Size error exists",
        	    1, "EQ",exists?1:0 ,1);
        
        
        RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "XLS");
        String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		Map<String, Map<Integer, List<Object>>> xlsDataMap = SuiteUtility.accessSuiteUtility().readExcelAsMap(FolderName + File.separator + new File(Path).getName() + ".xls");
		
		List<String> keys = Arrays.asList("The file size does not match the specified criteria.");
    
        String excelFileName = new File(Path).getName() + ".xls";

        // ----------------------
        // XLS VALIDATION LOGIC
        // ----------------------
        String sheetName = "MXF";

        boolean xlsResult = ParseObject.validateExcelColumnsInSheet(xlsDataMap, sheetName, keys);

        TLM.accessTLM().addReport(
                "Validation VR_B_0021 | 5 : " + new File(Path).getName() +
                        ".  Validation | VR_A_0386 | Container Errors | File Size error exists  in  EXCEL'",
                1, "EQ",
                xlsResult ? 1 : 0,
                1
        );
        rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path,"Task","VR_A_0386ReportTemplate");
        
        VerificationReport.accessVerificationReport().configureReportDisplay("VR_A_0386ReportTemplate");
        
        TLM.accessTLM().addReport("Validation | Testcase | VR_A_0386 | 4 ] : PDF Validation after Report template enable check for container -- PDF - error  exists",
	            1, "EQ", exists ? 1 : 0,1 );
        contentDetails = RMLParser.accessRMLParser().getHeaderChildren(rml_filename, "Content Details");
        System.out.println("Content Details : ");
        System.out.println(contentDetails);
        TLM.accessTLM().addReport( "Validation | VR_A_0386 | Container Errors | File Size error exists",
        	    1, "EQ",contentDetails.isEmpty() ? 1:0 ,1);
    

        RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "XLS");
        FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		xlsDataMap = SuiteUtility.accessSuiteUtility().readExcelAsMap(FolderName + File.separator + new File(Path).getName() + ".xls");
		
		 keys = Arrays.asList("The file size does not match the specified criteria.");
    
        excelFileName = new File(Path).getName() + ".xls";

        // ----------------------
        // XLS VALIDATION LOGIC
        // ----------------------
        sheetName = "MXF";

        xlsResult = ParseObject.validateExcelColumnsInSheet(xlsDataMap, sheetName, keys);

        TLM.accessTLM().addReport(
                "Validation VR_B_0021 | 5 : " + new File(Path).getName() +
                        ".  Validation | VR_A_0386 | Container Errors | File Size error exists  in  EXCEL'",
                1, "EQ",
                xlsResult ? 1 : 0,
                0
        );
        
	}


	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0386, VR_A_0386 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("VR_A_0386", null);
			RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("VR_A_0386ReportTemplate", null);
			RestApiCaller.accessRestApiCaller().deleteAlltask(null);
			String PDFFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "PDFREPORT";
	        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(PDFFolderName);
	        String XMLFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT";
	        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(XMLFolderName);
			} catch (Exception e) {
				e.printStackTrace();
		}
	}

	private boolean VerifyValuesInsideDropdown() {
		// Verify different Values in dropdwon
		Boolean option = false;
		ElementParser eleparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		WebElement elem = eleparser.getElementObj();
		for (WebElement ele : ElementParser.accessParser().getListOfElements("td", elem)) {
			if (ele.getText() != null && ele.getText().trim().equals("Bytes")) {
				WebUtility.accessWebUtility().clickElement(ele);
				break;
			}
		}
		// step 2 :Click to select override option
		ElementParser DropDown = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
		List<WebElement> list1 = new ArrayList<WebElement>();
		list1 = ElementParser.accessParser().getListOfElements("table", DropDown.getElementObj());
		for (WebElement elem1 : list1) {
			if (elem1.getText().contains("Bytes") && elem1.getText().contains("Kilo Bytes")
					&& elem1.getText().contains("Mega Bytes") && elem1.getText().contains("Giga Bytes")) {
				option = true;
				break;

			}
		}
		return option;

	}
}
