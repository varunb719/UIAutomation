package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_AG020 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that in the PDF the default template used is “Baton default template” on fresh install");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG020");
	}

	public POS_GUI_AG020(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_AG020", 1);
		String Path =SuiteUtility.accessSuiteUtility().getSharedStreamPath() +"/Mpeg2TPTStreams/CSM_MultitaskingKids.mpg";
		Folders.accessFolders().scheduleTask(Path,"Global Test Plan","null");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/** Open VR. **/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("CSM_MultitaskingKids.mpg");
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB");
		WebElement wb = elementparser.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", wb)) {
			try {
				if (elem.getAttribute("data-dojo-attach-point").equals("configReport")) {
					TLM.accessTLM().addReport(
							" [ REPORT | TESTCASE  ] : Clicked on < Configure Report Display > option  ..... ", 1,
							"EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					Browser.getBrowserInstance().delay(2);
					break;
				}
			} catch (Exception e) {
			}
		}
		WebElement webpopup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		WebElement dropdown = webpopup.findElement(By.name("reporttemplate"));
		Select select = new Select(dropdown);

		String selectedText = select.getFirstSelectedOption().getText();
		
		System.out.println(selectedText);
		TLM.accessTLM().addReport(
				" [ REPORT | TESTCASE  ] : Configure Report Display is showing Baton Default Report as default option  ..... ", 1,
				"EQ", selectedText.equals("Baton Default Report") ? 1: 0,  1);
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", selectedText);
		Map<String, List<String>> tableOfContent  = RMLParser.accessRMLParser().getTableOfContents(rml_filename);
		System.out.println(tableOfContent.keySet().size());
		TLM.accessTLM().addReport(
				" [ REPORT | TESTCASE  ] : Clicked on < Configure Report Display > option  ..... ", 1,
				"EQ", tableOfContent.keySet().size(), 6);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG020 ..... ", 1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
	}
}
