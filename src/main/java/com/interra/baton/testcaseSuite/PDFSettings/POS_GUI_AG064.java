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
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_AG064 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that when 2 verification reports are compared, then the PDF comparison report generated  displays page numbers on each page");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG064");
	}

	public POS_GUI_AG064(Browser browser) {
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
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG064.", 1);
		
		String folderPath = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(folderPath);
		
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MP3" + File.separator + "Err_Omkara.mp3";
		String adminPath = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MP3"+ File.separator + "Err_Omkara.mp3";
		Folders.accessFolders().scheduleTask(Path, "Audio Test Plan", "none");
		Folders.accessFolders().scheduleTask(adminPath, "Audio Test Plan", "none");
		Browser.getBrowserInstance().delay(20);
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		String winHandleBefore = objBrowser.getDriverInstance().getWindowHandle();
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("File");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Master Checkbox on Tasks Page. ", 1, "EQ",
				WebUtility.accessWebUtility()
						.clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("File")),
				1);
		/***  Click On Compare Button   ***/
		Browser.getBrowserInstance().delay(2);
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Compare");
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		WebElement wb = elementparser.getElementObj();
		for (WebElement e : ElementParser.accessParser().getListOfElements("a", wb)) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Text on Element is : " + e.getText().trim(), 1);
			if (e.getText().trim().equals("Compare Reports")) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking on " + e.getText() + " button for Compare Reports Files", 1,
						"EQ", WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		for (String winHandle : objBrowser.getDriverInstance().getWindowHandles()) {
			objBrowser.getDriverInstance().switchTo().window(winHandle);
		}
		Browser.getBrowserInstance().delay(5);
		
		WebElement exportElm = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[@class='tabLabel' and normalize-space()='Export']"));
		WebUtility.accessWebUtility().clickElement(exportElm);
		
		Browser.getBrowserInstance().delay(2);
		WebElement pdfElm = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@title='Save comparison as PDF file']"));
		WebUtility.accessWebUtility().clickElement(pdfElm);
		
		Browser.getBrowserInstance().delay(5);
		TLM.accessTLM().addReport("[POS_GUI_AG052]  PDF Reporttask displays page numbers on each page.", 1,	"EQ", checkpageinPDF(adminPath, "vrcomparison.pdf")? 1 : 0, 1);
		
		if(!winHandleBefore.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle())){
			objBrowser.getDriverInstance().close();
			objBrowser.getDriverInstance().switchTo().window(winHandleBefore);
		}
	}

	private boolean checkpageinPDF(String path, String pdfFileName) {
		String folderPath = Browser.getBrowserInstance().getDownloadFolderPath();
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(path, "PDF");
		Browser.getBrowserInstance().delay(15);
		File file = new File(folderPath+File.separator+pdfFileName);
		// File size in bytes
        long fileSize = file.length();
    	TLM.accessTLM().addReport(
				" [ POS_GUI_AG064 ] : PDF report is getting dummped with size grated than 1KB...", 1, "EQ",fileSize > 1024 ? 1 : 0 , 1);
    	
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
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG064 ..... ",
				1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		String folderPath = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(folderPath);
	}

}
