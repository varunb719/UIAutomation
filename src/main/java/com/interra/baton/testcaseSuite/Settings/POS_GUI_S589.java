package com.interra.baton.testcaseSuite.Settings;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S589 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that for the Default Report Template, desired fields are coming in the VR, pdf/xls reports");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S589");
	}

	public POS_GUI_S589(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_S589", 1);
		String mediaFilePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath() +"/MXFStreams/10 minutes.mxf";
		Folders.accessFolders().scheduleTask(mediaFilePath,"Material eXchange Format (MXF) Test Plan","Normal");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Navigator.navigateTo("TASKS");
		
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		VerificationReport.accessVerificationReport().configureReportDisplay("Baton Default Report");
		Browser.getBrowserInstance().delay(2);
		String[] tablist1 = {"Summary", "Errors", "Info", "Content Layout", "Audio Timeline", "Statistics", "Comments", "Audit Trail"};
		ArrayList<String> tabList = new ArrayList<>(Arrays.asList(tablist1));
		int flag = 0;
		ElementParser Elemantparse = ElementParser.accessParser().processElementAsForm("VR_RIGHT_TAB");
		WebElement wb = Elemantparse.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("li", wb)) {
			try {
				if (tabList.contains(elem.getAttribute("name"))) {
					flag += 1;
				}
			} catch (Exception e) {}
		}
		TLM.accessTLM().addReport(
				" [ SETTINGS | POS_GUI_S589 ] : VR is showing  [\"Summary\", \"Errors\", \"Info\", \"Content Layout\", \"Audio Timeline\", \"Statistics\", \"Comments\", \"Audit Trail\"].....",
				1, "EQ",flag == 8 ? 1 : 0 , 1);
        
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(mediaFilePath, "PDF");
        
        String pdfPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT" + File.separator + new File(mediaFilePath).getName() + ".pdf";
	    TLM.accessTLM().addReport("Testcase | POS_GUI_S589 | 4 ] : PDF -- PDF File exists",
	            1, "EQ", new File(pdfPath).exists() ? 1 : 0, 1);
	    HashMap<String, String>  pdfData = SuiteUtility.accessSuiteUtility().readPdfToMap(pdfPath);
	    System.out.println(pdfData);
	    String [] CheckList = {"Content Layout", "Audio Timeline", "Statistics", "Audit Trail"};
		for (String check_tab : CheckList) {
			TLM.accessTLM().addReport(
					" [ SETTINGS | POS_GUI_S589 ] : PDF is not showing "+check_tab+".....", 1, "EQ",pdfData.get("text").contains(check_tab) ? 1 : 0 , 0);
		}
	    
	    RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(mediaFilePath, "XLS");
        String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		Map<String, Map<Integer, List<Object>>> xlsDataMap = SuiteUtility.accessSuiteUtility().readExcelAsMap(FolderName + File.separator + new File(mediaFilePath).getName() + ".xls");
		for (String check_tab : CheckList) {
			TLM.accessTLM().addReport(
					" [ SETTINGS | POS_GUI_S589 ] : XLS is not showing "+check_tab+".....", 1, "EQ",xlsDataMap.keySet().contains(check_tab) ? 1 : 0 , 0);
		}
        System.out.println(xlsDataMap.keySet());
        VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}
	
	

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_S589 ..... ", 1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
	}
}
