package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.json.JSONObject;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ParseObject;

public class VR_A_0397 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that if “Video → Video Preview” check box is disabled, then video preview are not displayed in the PDF/XLS");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0397");
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_A_0397(Browser browser) {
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
	    this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0397.", 1);	    
	    RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Detailed Report", "VR_A_0397ReportTemplate", "copy", null);	    
	    JSONObject json = new JSONObject();
	    Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "VR_A_0397");
	    String result = RestApiCaller.accessRestApiCaller().updateReportTemplateByRemovingSections("VR_A_0397ReportTemplate", List.of("Video Preview"));
	    
	    String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MXFStreams" + File.separator + "2232.mxf"   ;
	    HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "VR_A_0397");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);		
		
		RestApiCaller.accessRestApiCaller().configureReportDisplay("Detailed Report");		
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path,"Task","Detailed Report");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "XLS");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "PDF");
	        
        String pdfPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT" + File.separator + new File(Path).getName() + ".pdf";
	    TLM.accessTLM().addReport("Validation | Testcase | VR_A_0397 ] : PDF -- PDF File exists",
	            1, "EQ", new File(pdfPath).exists() ? 1 : 0, 1);
	   	
	    Map<String, List<Map<String, String>>> videoPreview = RMLParser.accessRMLParser().getVideoPreview(rml_filename);
        System.out.println("videoPreview Details : ");
        System.out.println(videoPreview);
        boolean firstFound = false;
        boolean secondFound = false;
     // Image value and timecode check for Video PReview data 
        for (List<Map<String, String>> previews : videoPreview.values()) {
            for (Map<String, String> p : previews) {
                String img = p.get("image");
                String timecode = p.get("timecode");
                if (img == null || timecode == null) continue;
                if (img.contains("0_05x06x18x133x04_s")
                        && "05:06:18:04".equals(timecode)
                        && new File(img).exists()) {
                    firstFound = true;
                }

                if (img.contains("149_05x06x23x100x03_s")
                        && "05:06:23:03".equals(timecode)
                        && new File(img).exists()) {
                    secondFound = true;
                }
            }
        }
        boolean exists = firstFound && secondFound;

        TLM.accessTLM().addReport("Validation | VR_A_0397 | Both Video Preview images & timecodes present",1, "EQ", exists ? 1 : 0, 1);

        String PDFFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "PDFREPORT";
        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(PDFFolderName);
        String XMLFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT";
        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(XMLFolderName);
        rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path,"Task","VR_A_0397ReportTemplate");
        
        VerificationReport.accessVerificationReport().configureReportDisplay("VR_A_0397ReportTemplate");
      
      	RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "PDF");
        TLM.accessTLM().addReport("Validation | Testcase | VR_A_0397| 4 ] : Video Preview disable but pdf exists",
      	            1, "EQ", new File(pdfPath).exists() ? 1 : 0,1 );
         videoPreview = RMLParser.accessRMLParser().getVideoPreview(rml_filename);
        System.out.println("videoPreview Details : ");
        System.out.println(videoPreview);
        boolean previewAbsent = videoPreview == null || videoPreview.isEmpty();

        TLM.accessTLM().addReport( "Validation | VR_A_0397 | Video Preview NOT displayed when disabled",  1, "EQ", previewAbsent ? 1 : 0, 1);
	}


	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0397 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("VR_A_0397", null);
			RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("VR_A_0397ReportTemplate", null);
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
