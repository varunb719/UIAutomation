package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ParseObject;

public class VR_B_0010 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Task ID displayed in the verification Summary of the PDF report is in sync with the Task ID displayed in XLS and BVR reports");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_B_0010");
		attributeMap.put("SVN_REVISION","");	
	}
	public VR_B_0010 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_B_0010.",1);
		
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MP4Streams" + File.separator + "bodyguard.mp4";
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
		taskMap.put("priority", "Normal");
		taskMap.put("test_plan", "MP4 Test Plan");
		taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);	
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		Navigator.navigateTo("TASKS");
		VerificationReport.accessVerificationReport().openVRInNewWindow("bodyguard.mp4");
		TreeMap<String, String> Summarydetails = VerificationReport.accessVerificationReport().getVRSumarryData("bodyguard.mp4");
		System.out.println(Summarydetails);
		
		String TaskID = Summarydetails.get("Task Id");
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Summary Data : " + Summarydetails  + TaskID, 1);
//		if (Summarydetails.get("Task ID").equals(ProfileID)) {
//			
//			
//		}
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Baton Default Report");
		
		Map<String, String> data = RMLParser.accessRMLParser().parseVerificationSummary(rml_filename);
        System.out.println("Verification Summary : ");
        System.out.println(data);
               
        String PDFTaskID = data.get("Task Id");
        
        RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "BVR");
        File bvrFile = new File(SuiteUtility.accessSuiteUtility().getLocalDumpPath()+ File.separator + "XMLREPORT" + File.separator + new File(Path).getName() + ".bvr");


        if (!bvrFile.exists()) {     TLM.accessTLM().addReport("[ ERROR | Testcase ] : BVR file not found at : " + bvrFile.getAbsolutePath(), 1   );
            return;
        }


        String bvrTaskId = null;
        try {
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document doc = db.parse(bvrFile);
            doc.getDocumentElement().normalize();

            Node taskInfoNode = doc.getElementsByTagName("taskinfo").item(0);

            if (taskInfoNode != null && taskInfoNode.getAttributes().getNamedItem("taskId") != null) {
                bvrTaskId = taskInfoNode.getAttributes().getNamedItem("taskId").getNodeValue();

            } else {
                TLM.accessTLM().addReport( "[ ERROR | Testcase ] : taskinfo or taskId attribute not found in BVR", 1);
            }

        } catch (Exception e) {
            TLM.accessTLM().addReport("[ ERROR | Testcase ] : Exception while parsing BVR file : " + e.getMessage(), 1);
            e.printStackTrace();
        }

        
        RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "XLS");
        String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		Map<String, Map<Integer, List<Object>>> xlsDataMap = SuiteUtility.accessSuiteUtility().readExcelAsMap(FolderName + File.separator + new File(Path).getName() + ".xls");
		    
		String sheetName = "MXF";

		List<String> keys = Arrays.asList(
				"Task Id",
				TaskID
        );
		boolean xlsResult = ParseObject.validateExcelTextExistsInSheet( xlsDataMap,  sheetName,   keys  );
      
        TLM.accessTLM().addReport("Validation VR_B_0010 : " + new File(Path).getName() +".  Validation | VR_B_0010 |  TASK ID exists  in  EXCEL'", 1, "EQ",
                xlsResult ? 1 : 0,0);
        
        boolean allIdsPresent =
        		TaskID != null &&
        		PDFTaskID != null &&
        		bvrTaskId != null;
        		
        boolean allIdsSame = allIdsPresent &&   TaskID.trim().equals(PDFTaskID.trim()) &&	TaskID.trim().equals(bvrTaskId.trim()) ;
        
        TLM.accessTLM().addReport( "Validation VR_B_0010 : Task ID must be same in UI, PDF, BVR and XLS", 1,"EQ",allIdsSame ? 1 : 0,1);

        
		
        
	}
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_B_0010.",1); 
	
		try {
			RestApiCaller.accessRestApiCaller().deleteAlltask(null);
			String PDFFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "PDFREPORT";
	        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(PDFFolderName);
	        String XMLFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT";
	        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(XMLFolderName);
		
		} catch (Exception e) {
			e.printStackTrace();
		}
     }
}
