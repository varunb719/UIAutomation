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
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AG049 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that the PDF documents of all the Test Plans display page numbers on each page");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG049");
	}

	public POS_GUI_AG049(Browser browser) {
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
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG049.", 1);
		
		String folderPath = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(folderPath);
		RestApiCaller.accessRestApiCaller().getpdfOfTestplan("Audio Test Plan", folderPath, null);
		String pdfPath = folderPath + File.separator + "Audio Test Plan.pdf";
		File f = new File(pdfPath);
		int flag = 0;
		if(f.exists())
			flag ++;
			
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :The verification passed for exported file in json", 1, "EQ", 1, flag);
		HashMap<String, String> pdfData = SuiteUtility.accessSuiteUtility().readPdfToMap(folderPath + File.separator + "Audio Test Plan.pdf");
		List<Integer> pageNumbers = new ArrayList<>();

		Pattern pattern = Pattern.compile("(?m)^\\s*(\\d+)\\s*$");
		Matcher matcher = pattern.matcher(pdfData.get("text"));

		while (matcher.find()) {
		    pageNumbers.add(Integer.parseInt(matcher.group(1)));
		}

		int pageCount = 0;
		try {
			PDDocument document = PDDocument.load(new File(pdfPath));
			pageCount = document.getNumberOfPages();
		} catch (IOException e) {
			e.printStackTrace();
		}
		TLM.accessTLM().addReport("[Validation : POS_GUI_AG049]: PDF documents of all the Test Plans display page numbers on each page.", 1,
				"EQ", pageNumbers.get(pageNumbers.size()-1), pageCount);
	}

	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG049 ..... ",
				1);
	}

}
