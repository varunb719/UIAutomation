package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.xmlrpc.XmlRpcException;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AG063 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that the PDF report having large number of pages in it displays page numbers on each page");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG063");
	}

	public POS_GUI_AG063(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase Garima
	 * 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG063.", 1);
		
		String folderPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(folderPath);
		
		String adminPath = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + "/Baton Regression/BatonQA/StreamsforPriorityRegression/PackageFormat/AAF/BTN-1795/Metadata/6393d9b1-b622-46ba-9c8c-4690c70c8db0.aaf";
		Folders.accessFolders().scheduleTask(adminPath, "Allchecks_enabled_globaltestplan", "none");

		String taskID = RestApiCaller.accessRestApiCaller().getIdOftask(adminPath, null);
		try {
			SuiteUtility.accessSuiteUtility().waitforFinishTask(taskID);
		} catch (XmlRpcException | IOException e) {
			e.printStackTrace();
		}
		
		TLM.accessTLM().addReport("[POS_GUI_AG052]  PDF Reporttask displays page numbers on each page.", 1,	"EQ", checkpageinPDF(adminPath, "6393d9b1-b622-46ba-9c8c-4690c70c8db0.aaf.pdf")? 1 : 0, 1);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(folderPath);
	}

	private boolean checkpageinPDF(String path, String pdfFileName) {
		String folderPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(path, "PDF");
		File file = new File(folderPath+File.separator+pdfFileName);
		// File size in bytes
        long fileSize = file.length();
    	TLM.accessTLM().addReport(
				" [ POS_GUI_AG063 ] : PDF report is getting dummped with size grated than 1KB...", 1, "EQ",fileSize > 1024 ? 1 : 0 , 1);
    	
		HashMap<String, String> pdfData = SuiteUtility.accessSuiteUtility().readPdfToMap(folderPath+File.separator+pdfFileName);
		List<Integer> pageNumbers = new ArrayList<>();

		Pattern pattern = Pattern.compile("(?m)^\\s*(\\d+)\\s*$");
		Matcher matcher = pattern.matcher(pdfData.get("text"));

		while (matcher.find()) {
		    pageNumbers.add(Integer.parseInt(matcher.group(1)));
		}

		int pageCount = 0;
		try {
			PDDocument document = PDDocument.load(new File(folderPath+File.separator+pdfFileName));
			pageCount = document.getNumberOfPages();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if(pageNumbers.get(pageNumbers.size()-1) == pageCount) {
			return true;
		}else {
			return false;
		}
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG063 ..... ",
				1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
	}

}
