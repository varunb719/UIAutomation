package com.interra.baton.testcaseSuite.Profiler;
import java.io.File;
import java.util.HashMap;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_W296 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that user can download JSON report for profiled task.");
		attributeMap.put("JIRA_ID", "BTN-32834");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W296");
		attributeMap.put("SVN_REVISION","95678");
	}

	public POS_GUI_W296 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W294", 1);
		/*** Delete Task. ***/
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		/*** Schedule file for Profiling. ***/
	//	String dlocation = "C:"+File.separator+"Users"+File.separator+System.getProperty("user.name")+ File.separator +"Downloads"+File.separator+"TP_Exports";
		
		String dlocation = Browser.getBrowserInstance().getDownloadFolderPath();
		File directory = new File(dlocation);
		if (! directory.exists())
    	{	System.out.println("Folder didnt exist but has been created.");
    		directory.mkdir();
    	}else
    		System.out.println("Folder exists.");
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(dlocation);
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/GXFStreams/Astral/C2614501.gxf";
		//Profiler.accessProfiler().profileFileUsingAPI(Path);		
		RestApiCaller.accessRestApiCaller().createProfiles(Path, null);
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		String parentwindow = Browser.getBrowserInstance().getDriverInstance().getWindowHandle();
		/**Open Verification Report**/
		Navigator.navigateTo("Profiles");
		Browser.getBrowserInstance().delay(2);
		VerificationReport.accessVerificationReport().openVRInNewWindow("C2614501.gxf");
		Browser.getBrowserInstance().delay(5);
		for(String str : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(str);
		}
		Browser.getBrowserInstance().delay(5);
		/**Now navigate to download reports option**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("exportReportBtn") && elem.getAttribute("class") != null && elem.getAttribute("class").contains("exportReporticon")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Download Report Icon. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		/**Click on PDF in the dropdown.**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if(elem.getText().trim().equals("JSON Report")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on JSON REPORT option in dropdown. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		/**Check for the downloaded report in TP_Exports Folder in Downloads.**/
		Browser.getBrowserInstance().delay(10);
		String downloadname = null;
		File dir = new File(dlocation);
		int flag = 0;
		for (File f : dir.listFiles()) {
			downloadname = f.getName();
			TLM.accessTLM().addReport("Name of file obtained is : " + downloadname.toString(), 1);
			if (downloadname != null && downloadname.contains("C2614501_gxf.json")) {
				flag++;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] Json Report has been downloaded. ",1, "EQ", flag, 1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W296.", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
	}
}