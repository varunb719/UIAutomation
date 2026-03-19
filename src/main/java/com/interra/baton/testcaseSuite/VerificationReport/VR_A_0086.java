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
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ParseObject;
import com.interra.baton.library.sustainableLib.XmlUtils;

public class VR_A_0086 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	// As 3 tc merged - manual sheet has mentioned 0,1 so minimal priority is using  
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that “XML Report\" button present in Verification Report works properly for unicode named stream.");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", ",VR_A_0086");
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_A_0086(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0086.", 1);

		
		String sourcePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath()
	            + File.separator + "MP4Streams" + File.separator + "Shakira.mp4";
	    String destFolder = SuiteUtility.accessSuiteUtility().getSharedLocationPath()
	            + "/BatonDump/WatchDump/watch_1";

	    SuiteUtility.accessSuiteUtility().filecopy(sourcePath, destFolder);
	    File copied = new File(destFolder + File.separator + "Shakira.mp4");
	    File renamed = new File(destFolder + File.separator + "結果結果.mp4");
	   
	    if (copied.renameTo(renamed)) {
	        TLM.accessTLM().addReport("[REPORT] File renamed successfully: Shakira.mp4 → 結果結果.mp4", 1);
	    } else {
	        TLM.accessTLM().addReport("[ERROR] File rename failed!", 1);
	    }


	    String Path = renamed.getAbsolutePath();
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "AllFormatTestPlan");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path,"Task","Detailed Report");		
		
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "XLS");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "PDF");	
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "XML");
		Document doc = null;
		
		
		String pdfPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT" + File.separator + new File(Path).getName() + ".pdf";
		String XMLPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT" + File.separator + new File(Path).getName() + ".xml";
		String XLSPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT" + File.separator + new File(Path).getName() + ".xls";
		
		// PDF
		TLM.accessTLM().addReport("Validation | VR_A_0086 : PDF exists and size > 0", 1, "EQ", (new File(pdfPath).exists() && new File(pdfPath).length() > 0) ? 1 : 0, 1);
		// XML
		TLM.accessTLM().addReport("Validation | VR_A_0086 : XML exists and size > 0", 1, "EQ", (new File(XMLPath).exists() && new File(XMLPath).length() > 0) ? 1 : 0, 1);
		// XLS
		TLM.accessTLM().addReport("Validation | VR_A_0086 : XLS exists and size > 0", 1, "EQ", (new File(XLSPath).exists() && new File(XLSPath).length() > 0) ? 1 : 0, 1);
	

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0086 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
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
