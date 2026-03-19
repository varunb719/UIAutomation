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

public class POS_GUI_AM26 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that PDF report of Profiled task display the watermark 'Baton License for development use only. Not for Production Use' if Baton Dev license is uploaded in Baton.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AM26, POS_GUI_AM30");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_AM26(Browser browser) {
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

		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_AM26", 1);
		
//		Upload Baton Partner License
		String licPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"doc//Licenses//devLicense.lic";
		RestApiCaller.accessRestApiCaller().uploadLicense(licPath, null);
		
		objBrowser.getDriverInstance().get(objBrowser.getDriverInstance().getCurrentUrl());
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ File.separator + "MXFStreams" + File.separator + "2232.mxf";		
		RestApiCaller.accessRestApiCaller().createProfiles(Path, null);
		
		Profiler.accessProfiler().waitForTaskFinished();
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Profile", "Baton Default Report");
		
		
		Map<String, Map<String, List<String>>> templateParseData = RMLParser.accessRMLParser().parseTemplates(rml_filename);
		List<String> watermarkPaths = new ArrayList<>();
		for (Map.Entry<String, Map<String, List<String>>> pageEntry : templateParseData.entrySet()) {

		    Map<String, List<String>> pageData = pageEntry.getValue();

		    List<String> images = pageData.get("images");
		    if (images == null) continue;

		    for (String path : images) {
		        if (path != null && path.contains("watermark_dev.png")) {
		            watermarkPaths.add(path);
		        }
		    }
		}
		
		
		TLM.accessTLM().addReport("Validation | Testcase | POS_GUI_AM26 ] : Baton Evalution License watermark is available in the Profiled stream Report when Baton Partner License is used.",
	            1, "EQ", (templateParseData != null && watermarkPaths.size()==4) ? 1 : 0, 1);
		
		
		Navigator.navigateTo("License");
		
		LinkedHashMap<String, String> map_vm = new LinkedHashMap<String, String>();
		map_vm = SuiteUtility.accessSuiteUtility().getLicenseInfo("vm", map_vm);
		int flag1 = 0;
		for (String str : map_vm.keySet()) {
			if (str.contains("BatonDEV")) {
				if (map_vm.get(str).contains("true")) {
					flag1++;
					break;
				}
			}
		}
		
		TLM.accessTLM().addReport("Validation | Testcase | POS_GUI_AM30 ] : Baton DEV feature is available on the VM license Page.",
	            1, "EQ", flag1==1 ? 1 : 0, 1);
		
		
		licPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"doc//interrad.lic";
		RestApiCaller.accessRestApiCaller().uploadLicense(licPath, null);
        
	}

	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AM26 ..... ",
				1);
		try {
			RestApiCaller.accessRestApiCaller().deleteProfiles(null);
	        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/PDFREPORT");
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

