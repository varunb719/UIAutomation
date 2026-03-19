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
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AG051 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that the PDF Report generated on 'All Tasks' page for a task displays page numbers on each page, if the file name is in unicode");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG051");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_AG051(Browser browser) {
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
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG051.", 1);
		
		String folderPath = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(folderPath);
		/** Schedule file. **/
		String Path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() +"/BatonDump/TestStreams/UniCodeMP3/¥«¹«§.mxf";
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "Global Test Plan");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);

		String id = RestApiCaller.accessRestApiCaller().getIdOftask(Path, null);
		
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		try {
			SuiteUtility.accessSuiteUtility().waitforFinishTask(id);
		} catch (XmlRpcException | IOException e) {
			e.printStackTrace();
		}
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		WebUtility.accessWebUtility().refreshBrowser();
		//clear folder
		Browser.getBrowserInstance().delay(5);
		MonitorTask.accessMonitorTask().clickOnMoreOptionsActionForTask("1", "PDF Report");
		Browser.getBrowserInstance().delay(20);
		String pdfPath = folderPath + File.separator + "¥«¹«§_mxf.pdf";
		
		HashMap<String, String> pdfData = SuiteUtility.accessSuiteUtility().readPdfToMap(pdfPath);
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
		System.out.println(pageNumbers.get(pageNumbers.size()-1) +"            "+ pageCount);
		TLM.accessTLM().addReport("[POS_GUI_AG051] : PDF documents of all the Test Plans display page numbers on each page.", 1,
				"EQ", pageNumbers.get(pageNumbers.size()-1), pageCount);
		
		
	}

	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG051 ..... ",
				1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(Browser.getBrowserInstance().getDownloadFolderPath());
	}

}
