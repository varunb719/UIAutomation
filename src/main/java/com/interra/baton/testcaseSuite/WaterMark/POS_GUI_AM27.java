package com.interra.baton.testcaseSuite.WaterMark;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_AM27 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Verification report display the message at the top of the page Baton 'License for development use only. Not for Production Use'  if Baton Dev license is uploaded in Baton.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AM27");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_AM27(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws IOException
	 * @throws XmlRpcException
	 ************************/
	public final void executeTestcase() throws IOException {

		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_AM27", 1);
		
//		Upload Baton Partner License
		String licPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"doc//Licenses//devLicense.lic";
		RestApiCaller.accessRestApiCaller().uploadLicense(licPath, null);
		
		
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator +"MP4Streams"+ File.separator+"Shakira.mp4";
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "AllFormatTestPlan");
        taskMap.put("needed_cores", "1");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		String folderPath = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(folderPath);
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		WebUtility.accessWebUtility().refreshBrowser();
		//clear folder
		Browser.getBrowserInstance().delay(5);
		MonitorTask.accessMonitorTask().clickOnMoreOptionsActionForTask("1", "PDF Report");
		Browser.getBrowserInstance().delay(15);
		String pdfPath = folderPath + File.separator + "Shakira_mp4.pdf";
		
		HashMap<String, String> pdfData = SuiteUtility.accessSuiteUtility().readPdfToMap(pdfPath);
		System.out.println(pdfData);
		
		
		String text = pdfData.get("text");

		String start = "File Size";
		String target = "Licensed for development use only. Not for production use.";
		String end = "Shakira.mp4";

		int startIndex = text.indexOf(start);
		int endIndex = text.indexOf(end, startIndex);  // search after start
		int targetIndex = text.indexOf(target, startIndex);

		boolean foundBetween = false;

		if (startIndex != -1 && endIndex != -1 && targetIndex != -1) {
		    if (targetIndex > startIndex && targetIndex < endIndex) {
		        foundBetween = true;
		    }
		}
		
		
        TLM.accessTLM().addReport(
				" [ ALERTS | POS_GUI_AM27 ] : Baton DEV License is coming in the Verification Report Cover Page.",
				1, "EQ",foundBetween ? 1: 0, 1);
		
		
		
		licPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"doc//interrad.lic";
		RestApiCaller.accessRestApiCaller().uploadLicense(licPath, null);
        
	}

	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AM27 ..... ",
				1);
		try {
			RestApiCaller.accessRestApiCaller().deleteAlltask(null);
	        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(Browser.getBrowserInstance().getDownloadFolderPath());
			} catch (Exception e) {
				e.printStackTrace();
		}
		
		try {
			String licPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"doc//interrad.lic";
			RestApiCaller.accessRestApiCaller().uploadLicense(licPath, null);
			} catch (Exception e) {
				e.printStackTrace();
		}
		
	}

}

