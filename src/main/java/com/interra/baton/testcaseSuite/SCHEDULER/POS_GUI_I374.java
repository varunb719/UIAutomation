package com.interra.baton.testcaseSuite.SCHEDULER;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_I374 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that user can enter multiple relative paths for supplimental packages and supplemental packages are scheduled successfully.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I374");
		attributeMap.put("SVN_REVISION","95678");
	}

	public POS_GUI_I374 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I374", 1);
		ArrayList<String> list = new ArrayList<String>();
		list.add("xml");
		Folders.accessFolders().deleteIgnoredFiles(list);
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("POS_GUI_I374");
		/***  Prerequisite :
              Make sure that the VF1 and OV folders are placed at different locations in respective of the VF2 folder.(Put VF1 in parallel to VF2 folder and OV one folder behind the VF2 folder)
        ***/
		List<String>RelativePaths = new ArrayList<>();
		RelativePaths.add("../");
		RelativePaths.add("../..");
		SuiteUtility.accessSuiteUtility().addRelativePath(RelativePaths);
		
		String Sata = SuiteUtility.accessSuiteUtility().get88Location();
		String Filepath1 = Sata+"\\JiraStreamArchive\\BTN\\Upto_2018\\20th Century Fox LA\\BTN-30865\\Recursive_Scan\\IMF_VF_Demo_Generic\\IndependenceDay_FTR_C_EN-XX_US-NR_51_QHD_20180126_OV";
		SuiteUtility.accessSuiteUtility().directorycontentcopy(Filepath1, path+File.separator+"IndependenceDay_FTR_C_EN-XX_US-NR_51_QHD_20180126_OV");
		String Filepath2 = Sata+"\\JiraStreamArchive\\BTN\\Upto_2018\\20th Century Fox LA\\BTN-30865\\Recursive_Scan\\IMF_VF_Demo_Generic\\IndependenceDay_FTR_C_FR-XX_US-NR_51_QHD_20180126_VF1";
		SuiteUtility.accessSuiteUtility().directorycontentcopy(Filepath2, path+File.separator+"Temp"+File.separator+"IndependenceDay_FTR_C_FR-XX_US-NR_51_QHD_20180126_VF1");
		String Filepath3 = Sata+"\\JiraStreamArchive\\BTN\\Upto_2018\\20th Century Fox LA\\BTN-30865\\Recursive_Scan\\IMF_VF_Demo_Generic\\IndependenceDay_FTR_C_FR-XX_US-NR_51_QHD_20180126_VF2";
		SuiteUtility.accessSuiteUtility().directorycontentcopy(Filepath3, path+File.separator+"Temp"+File.separator+"IndependenceDay_FTR_C_FR-XX_US-NR_51_QHD_20180126_VF2");
		String SharedLocation = SuiteUtility.accessSuiteUtility().getSharedLocationPath();
		String file = SharedLocation+File.separator+"BatonDump"+File.separator+"WatchDump"+File.separator+"POS_GUI_I374"+File.separator+"Temp"+File.separator+"IndependenceDay_FTR_C_FR-XX_US-NR_51_QHD_20180126_VF2"+File.separator+"PKL_13723521-0021-44aa-8375-ac600c5bad5d.xml";
		scheduleTaskusingAPI(file, "Material eXchange Format (MXF) Test Plan");
		Browser.getBrowserInstance().delay(4);
		/** Wait for task finished.*/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**Open Verification Report**/
		Navigator.navigateTo("TASKS");
		Browser.getBrowserInstance().delay(2);
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("IndependenceDay_FTR_C_FR-XX_US-NR_51_QHD_20180126_VF2");
		Browser.getBrowserInstance().delay(5);
		for(String str : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(str);
		}
		Browser.getBrowserInstance().delay(5);
		int flag = 0;;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("VR_PROFILE_TREE").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.isDisplayed() && elem.getAttribute("class").contains("dijitTreeLabel") && elem.getText().trim().contains("Motion JPEG2000 Video")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : SubNode Motion JPEG2000 Video is created", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				flag++;
			}
			else if(null != elem.getAttribute("class") && elem.isDisplayed() && elem.getAttribute("class").contains("dijitTreeLabel") &&  elem.getText().trim().contains("BWF Audio (ID=2) urn:uuid:e9dbf5ab-a010-4336-a161-6eaf8b285ec4")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : SubNode BWF Audio (ID=2)  is created ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				flag++;
			}
			else if(null != elem.getAttribute("class") && elem.isDisplayed() && elem.getAttribute("class").contains("dijitTreeLabel") &&  elem.getText().trim().contains("BWF Audio (ID=2) urn:uuid:c583ffec-1d62-4c8e-b1b0-b1f26c945289")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : SubNode BWF Audio (ID=2)  is created", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				flag++;
			}
			else if(null != elem.getAttribute("class") && elem.isDisplayed() && elem.getAttribute("class").contains("dijitTreeLabel") && elem.getText().trim().contains("IMSC1 Subtitle")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Subnode IMSC1 Subtitle is created ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				flag++;
			}
		}
		TLM.accessTLM().addReport("[Testcase | POS_GUI_W374] : 4  node and corresponding subnodes created properly after Scheduling given IMF stream", 1, "EQ", flag, 4);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_I374.", 1);
		SuiteUtility.accessSuiteUtility().restoreRelativePath();
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("POS_GUI_I374");
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(path);
	}
	
	public void scheduleTaskusingAPI(String path, String testplan) {
		/*** Schedule a task. ***/
		Object TaskReport = null;
		XmlRpcClient AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector<String> verifyFileParams = new Vector<String>();
		verifyFileParams.addElement(testplan);
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(path);
		/*******************************************************************/
		try {
			TaskReport = AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,1);
			return;
		}
	}
}
