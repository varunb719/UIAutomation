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
import org.w3c.dom.Document;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ParseObject;
import com.interra.baton.library.sustainableLib.XmlUtils;

public class VR_C_0292 {


	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that if \"SHA1 Value\" logs enable testplan to run given file then vr page reported proper log information for the same");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_C_0292");
		attributeMap.put("SVN_REVISION","BTN-33514");	
	}
	public VR_C_0292 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_C_0292", 1);
		Testplan.accessTestplan().importTestplan("DisableAllLogandCheck_Testplan.xml");
		Testplan.accessTestplan().copyTestPlanUsingAPI("DisableAllLogandCheck_Testplan","VR_C_0292");
		Navigator.navigateTo("PLANNER");
		WebUtility.accessWebUtility().refreshBrowser();
		
		TestplanNew.accessTestplanNew().openTestplan("VR_C_0292");
		Testplan.accessTestplan().selectTestplanSection("Container Description");
		ArrayList<String> FeatureList = new ArrayList<String>();
		FeatureList.add("SHA1 Value");
		HashMap<String, HashMap<String, String>> data = Testplan.accessTestplan().getFeturesLogAndCheck(FeatureList);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Data : . " + data, 1);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : SHA1 Value Log and Check features . ", 1, "EQ",
				(data.get("SHA1 Value").get("Log").equals("OFF") &&  data.get("SHA1 Value").get("Check").equals("---")) ? 1:0 ,1);			
		int SHA1LogVal = TestplanNew.accessTestplanNew().setLogForFeature("SHA1");	
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MP4Streams" +
                File.separator + "financial.mp4" ;		
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/PDFREPORT";
		
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
		taskMap.put("priority", "Normal");
		taskMap.put("test_plan", "VR_C_0292");
		taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		MonitorTask.accessMonitorTask().waitForTaskFinished();	
		Navigator.navigateTo("TASKS");
		Map<String, ArrayList<String>> windowdata =  VerificationReport.accessVerificationReport().openVRInNewWindow("financial.mp4");
		TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>>> Data = 
				VerificationReport.accessVerificationReport().getVRInfoData();
 		System.out.println(Data.get("MP4 File").get("SHA1"));
 		TLM.accessTLM().addReport("Validate SHA1 Value ", 1, "EQ", ((Data.get("MP4 File").get("SHA1").containsKey("u4odYecBHxYWPRl6huYyZ+6ULAk="))) ? 1 : 0, 1);
// 		
// 		MP4 File
// 		 <field name="SHA1" value="u4odYecBHxYWPRl6huYyZ+6ULAk=" />
 		
 		String key = "SHA1";
 		String sha1Val = "u4odYecBHxYWPRl6huYyZ+6ULAk=";
 		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "XLS");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "PDF");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "JSON");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "BVR");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "XML");
		String jsonPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT" + File.separator + new File(Path).getName() + ".json";

		String SHA1KeyWithJSON = ParseObject.validateJsonFileKeyExists(jsonPath, key);		
		System.out.println("JSON = " +  SHA1KeyWithJSON);
		String SHA1ValWithJSON = ParseObject.getKeyValueFromJson(jsonPath, "SHA1");
		System.out.println("JSON Value  = " + SHA1ValWithJSON);
		
	    TLM.accessTLM().addReport(" [ VerificationReport | Testcase | VR_C_0292 | 1 ] :JSON -- Visible SHA1 Value with option .",1,"EQ",SHA1ValWithJSON.contains(sha1Val) ? 1:0, 1);
//	    	    
	    String BVRPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT" + File.separator + new File(Path).getName() + ".bvr";
	    Document doc = null;
		try {
			doc = XmlUtils.loadXml(BVRPath);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		HashMap<String, String> attr = new HashMap<>();
		attr.put("name", "SHA1");
		attr.put("value", "u4odYecBHxYWPRl6huYyZ+6ULAk=");
	    boolean SHA1ValWithBVR = XmlUtils.containsTagWithAttributes(doc, "field", attr);
	    		
	    TLM.accessTLM().addReport("Validation  | Testcase | VR_C_0292 | 2 ] : BVR -- BVR should contains key  SHA1", 1, "EQ",
	    		SHA1ValWithBVR ? 1 : 0,1 );
	    
    
	    String XMLPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT" + File.separator + new File(Path).getName() + ".xml";
	    try {
			doc = XmlUtils.loadXml(XMLPath);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	    boolean SHA1ValWithXML = XmlUtils.containsTagWithAttributes(doc, "field", attr);
	    TLM.accessTLM().addReport("Validation  | Testcase | VR_C_0292  | 3 ] : XML -- XML should  contains key SHA1", 1, "EQ",
	    		SHA1ValWithXML ? 1 : 0,1 );
 

	    String pdfPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT" + File.separator + new File(Path).getName() + ".pdf";
	    TLM.accessTLM().addReport("Validation | Testcase | VR_C_0292 | 4 ] : PDF -- PDF File exists",
	            1, "EQ", new File(pdfPath).exists() ? 1 : 0, 1);
	    File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Detailed Report");
	
		System.out.println(rml_filename.getAbsolutePath());
        
		
        FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		Map<String, Map<Integer, List<Object>>> xlsDataMap = SuiteUtility.accessSuiteUtility().readExcelAsMap(FolderName + File.separator + new File(Path).getName() + ".xls");
		
		List<String> keys = Arrays.asList("SHA1",sha1Val);
		
    
        String excelFileName = new File(Path).getName() + ".xls";

        // ----------------------
        // XLS VALIDATION LOGIC
        // ----------------------
        String sheetName = "MP4 File";

        boolean xlsResult = ParseObject.validateExcelColumnsInSheet(xlsDataMap, sheetName, keys);

        TLM.accessTLM().addReport(
                "Validation VR_B_0021 | 5 : " + new File(Path).getName() +
                        ".  SHA1 option visible in  EXCEL'",
                1, "EQ",
                xlsResult ? 1 : 0,
                1
        );
 	     

		
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for VR_C_0292.",1);	
		try{
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("VR_C_0292", null);
			RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		}catch(Exception e){
			e.printStackTrace();
		}
		
	
	}
}