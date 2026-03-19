package com.interra.baton.testcaseSuite.Profiler;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_W294 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that node hierarchy is getting created properly after profiling given IMF stream.");
		attributeMap.put("JIRA_ID", "BTN-32154");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W294");
		attributeMap.put("SVN_REVISION","95678");
	}

	public POS_GUI_W294 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W294", 1);
		/***   To delete the ignored files.  ***/
		ArrayList<String> list=new ArrayList<String>();
		list.add("xml");
		Folders.accessFolders().deleteIgnoredFiles(list);
		/*** Delete Task. ***/
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		/*** Schedule file for Profiling. ***/
		String Path = SuiteUtility.accessSuiteUtility().get88Location();
//		Path = Path+File.separator+"Baton"+File.separator+"Baton Customer"+File.separator+"JIRA"+File.separator+"Interra-DMG"+File.separator+"BSP-771"+File.separator+"IMP6"+File.separator+"CPL_70ad0ea2-5ff8-4c02-8f3d-16f985867151.xml";
		Path = Path + "/JiraStreamArchive/BTN/2018/Interra-DMG/BTN-31595/HPA-IMF-UG/OwnZones/IMP6/CPL_70ad0ea2-5ff8-4c02-8f3d-16f985867151.xml";
		Profiler.accessProfiler().profileFileUsingAPI(Path);
//		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Profiler.accessProfiler().waitForTaskFinished();
		WebUtility.accessWebUtility().refreshBrowser();
//		SuiteUtility.accessSuiteUtility().waitForPageLoading();
//		Browser.getBrowserInstance().delay(5);
//		String parentwindow = Browser.getBrowserInstance().getDriverInstance().getWindowHandle();
		/**Open Verification Report**/
		Navigator.navigateTo("Profiles");
		Browser.getBrowserInstance().delay(2);
		VerificationReport.accessVerificationReport().openVRInNewWindow("Inside Out (2015)");
//		VerificationReport.accessVerificationReport().openVRInNewWindow("CPL_70ad0ea2-5ff8-4c02-8f3d-16f985867151.xml");
		Browser.getBrowserInstance().delay(5);
		for(String str : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(str);
		}
		Browser.getBrowserInstance().delay(5);
		/***  Click on Video on side container  ***/
		int flag = 0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("VR_PROFILE_TREE").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.isDisplayed() && elem.getAttribute("class").contains("dijitTreeLabel") && elem.getText().startsWith("urn:uuid") && elem.getText().trim().contains("urn:uuid:458e622c-a57b-4436-bff7-f0efe6e4e52a")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on urn:uuid:458e622c-a57b-4436-bff7-f0efe6e4e52a in side container", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				flag++;
			}
			else if(null != elem.getAttribute("class") && elem.isDisplayed() && elem.getAttribute("class").contains("dijitTreeLabel") && elem.getText().startsWith("urn:uuid") && elem.getText().trim().contains("urn:uuid:b86ccdd5-2739-4e13-9388-8bed7e0c1d3f")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on urn:uuid:b86ccdd5-2739-4e13-9388-8bed7e0c1d3f in side container", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				flag++;
			}
			else if(null != elem.getAttribute("class") && elem.isDisplayed() && elem.getAttribute("class").contains("dijitTreeLabel") && elem.getText().startsWith("urn:uuid") && elem.getText().trim().contains("urn:uuid:5af33df5-3a1e-4940-a1a5-35d6d10dedee")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on urn:uuid:5af33df5-3a1e-4940-a1a5-35d6d10dedee in side container", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				flag++;
			}
		}
		TLM.accessTLM().addReport("[Testcase | POS_GUI_W294] : hierarchy is getting created properly after profiling given IMF stream", 1, "EQ", flag, 3);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W294.", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
//		Folders.accessFolders().addPatternExtension("xml","Extension");
	}
}