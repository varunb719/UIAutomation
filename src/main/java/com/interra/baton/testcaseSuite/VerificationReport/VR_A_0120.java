package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ParseObject;

public class VR_A_0120 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that when restriction is given in frames for Video Description, duration is reported in frames in PDF, HTML and Excel report");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0120");
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_A_0120(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * POS_GUI_S774
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0120.", 1);
		
//		Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "VR_A_0120");
//		Testplan.accessTestplan().openTestplan("VR_A_0120");
//		Testplan.accessTestplan().selectTestplanSection("Video Description");
//		TestplanNew.accessTestplanNew().setCheckForFeature("Duration");
//		
//		
//		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Duration", 3);
//		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("frame(s)");
//		
//		WebElement SC4 = TestplanNew.accessTestplanNew().getRestrictionInputByName("Duration", 1);
//		SC4.getAttribute("name");
//		WebUtility.accessWebUtility().setElementText(SC4, "20");	
//		TestplanNew.accessTestplanNew().clickOnSaveChanges();			
		Testplan.accessTestplan().importTestplan("VR_A_0120.xml");
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ File.separator + "GXFStreams" + File.separator + "Profile.gxf";
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "VR_A_0120");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Map<String, ArrayList<String>> windowdata =  VerificationReport.accessVerificationReport().openVRInNewWindow("Profile.gxf");		
		HashMap<String,HashMap<String,HashMap<String,String>>> Errorlist = VerificationReport.accessVerificationReport().getSpecificNodeErrors("MPEG2 Video"); 

		System.out.println("ERRORLIST :: " + Errorlist);		
		int result = 0;
		if(Errorlist.get("MPEG2 Video").get("32").get("description").contains("The video duration is 305 frames. Specified criteria: Report as Serious if  'Duration'  more than 20 frames.")){
			result = 1 ;
			}
		TLM.accessTLM().addReport("[REPORT | Testcase] : Video Error Showing.",1,"EQ",result, 1);
		
		Errorlist = VerificationReport.accessVerificationReport().getSpecificNodeErrors("LPCM Audio (ID=1)"); 

		System.out.println("ERRORLIST :: " + Errorlist);		
		result = 0;
		if(Errorlist.get("LPCM Audio (ID=1)").get("3").get("description").contains("The audio duration is 00:00:12:288. Specified criteria: Report as Serious if  'Duration'  more than 00:00:00:020")){
			result = 1 ;
			}
		TLM.accessTLM().addReport("[REPORT | Testcase] : Audio Error Showing.",1,"EQ",result, 1);
		
		
		TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>>> Data = 
				VerificationReport.accessVerificationReport().getVRInfoData();
 		TLM.accessTLM().addReport("Data : " + Data,1);
// 		Set<String> setofInfo = Data.get("AAC Audio (ID=1)").keySet();
//		if(setofInfo.contains("Applied Channel Configuration") && setofInfo.contains("Audio Channels") &&
//				setofInfo.contains("Bit Rate") && setofInfo.contains("Bits per sample") 
//				&& setofInfo.contains("Encoded Bitrate Mode") && setofInfo.contains("Duration") &&
//				setofInfo.contains("Sampling Frequency")) {
//			TLM.accessTLM().addReport("[REPORT | Testcase] : Baton analyze the ultravilot Stream from FTP location.",1,"EQ",1,1);
//			} else {
//				TLM.accessTLM().addReport("[REPORT | Testcase] : Baton analyze the ultravilot Stream from FTP location.",1,"EQ",1,0);
//				}
//		
 		
 		TLM.accessTLM().addReport("Validate MPEG2 Video Duration(Frames)=305 and LPCM Audio Duration=00:00:12:288", 1, "EQ",
 		        ("305".equals(Data.get("MPEG2 Video").get("Duration").get("Duration(Frames)").keySet().iterator().next())
 		        && "00:00:12:288".equals(Data.get("LPCM Audio (ID=1)").get("Duration").keySet().iterator().next())) ? 1 : 0, 1);

 		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path,"Task","Detailed Report");
		               
        Map<String, Object> contentDetails = RMLParser.accessRMLParser().getHeaderChildren(rml_filename, "Content Details");
        System.out.println("Content Details : ");
        System.out.println(contentDetails);
        String videoKey = contentDetails.keySet().stream()
                .filter(k -> k.contains("MPEG2 Video"))
                .findFirst()
                .orElse(null);

        String audioKey = contentDetails.keySet().stream()
                .filter(k -> k.contains("LPCM Audio (ID=1)"))
                .findFirst()
                .orElse(null);

        boolean exists = videoKey != null && audioKey != null
                && contentDetails.get(videoKey).toString().contains("Duration(Frames)=305")
                && contentDetails.get(audioKey).toString().contains("Duration=00:00:12:288");

        TLM.accessTLM().addReport("Validation | VR_A_0120 | Video Duration in Frames and Audio Duration reported correctly", 1, "EQ", exists ? 1 : 0, 1);

        RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "XLS");
        String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
        Map<String, Map<Integer, List<Object>>> xlsDataMap = SuiteUtility.accessSuiteUtility().readExcelAsMap(FolderName + File.separator + new File(Path).getName() + ".xls");
		

        List<String> keys = Arrays.asList(
                "305",
                "Duration(Frames)",
                "The video duration is 305 frames. Specified criteria: Report as Serious if  'Duration'  more than 20 frames."
        );
    
		String excelFileName = new File(Path).getName() + ".xls";

        // ----------------------
        // XLS VALIDATION LOGIC
        // ----------------------
		String sheetName = "MPEG2 Video";

		boolean xlsResult = ParseObject.validateExcelTextExistsInSheet( xlsDataMap,  sheetName,   keys  );
      
        TLM.accessTLM().addReport("Validation VR_A_0120  : " + new File(Path).getName() +".  Validation | VR_A_0120 |  Video Duration Info and Errors exists  in  EXCEL'", 1, "EQ",
                xlsResult ? 1 : 0,1);
        
        keys = Arrays.asList(
                "00:00:12:288",
                "Duration",
                "The audio duration is 00:00:12:288. Specified criteria: Report as Serious if  'Duration'  more than 00:00:00:020."
        );
    
         sheetName = "LPCM Audio(1)";

        xlsResult = ParseObject.validateExcelTextExistsInSheet( xlsDataMap,  sheetName,   keys  );
        
        TLM.accessTLM().addReport("Validation VR_A_0120 : " + new File(Path).getName() +".  Validation | VR_A_0120 |  Audio Duration Info and Errors exists  in  EXCEL'", 1, "EQ",
                xlsResult ? 1 : 0,1);
      
        
        
        
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0112 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("VR_A_0120", null);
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
