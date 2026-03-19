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
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_I372 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that user can give relative path in \"DCP/IMF Package Settings\" and supplement package is being picked automatically from there.");
		attributeMap.put("JIRA_ID", "BTN-36309_36379");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I372,POS_GUI_I375");
		attributeMap.put("SVN_REVISION","95678");
	}

	public POS_GUI_I372 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I372", 1);
		SuiteUtility.accessSuiteUtility().restoreRelativePath();
		String Path = SuiteUtility.accessSuiteUtility().get88Location();
		Path = Path+"\\JiraStreamArchive\\BTN\\Upto_2018\\20th Century Fox LA\\BTN-30865\\Recursive_Scan\\IMF_VF_Demo_Generic"
				+ "\\IndependenceDay_FTR_C_FR-XX_US-NR_51_QHD_20180126_VF2\\PKL_13723521-0021-44aa-8375-ac600c5bad5d.xml";
		
		List<String>RelativePaths = new ArrayList<>();
		RelativePaths.add("../");
		SuiteUtility.accessSuiteUtility().addRelativePath(RelativePaths);
		Browser.getBrowserInstance().delay(5);
		scheduleTaskusingAPI(Path, "Material eXchange Format (MXF) Test Plan");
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
		int flag1 = 0, flag2 = 0, flag = 0;;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("VR_PROFILE_TREE").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.isDisplayed() && elem.getAttribute("class").contains("dijitTreeLabel") && elem.getText().startsWith("urn:uuid") && elem.getText().trim().contains("urn:uuid:0ba666ed-8b00-4c51-bf91-2542031b467a")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on urn:uuid:0ba666ed-8b00-4c51-bf91-2542031b467a in side container", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				flag1++;
			}
			else if(null != elem.getAttribute("class") && elem.isDisplayed() && elem.getAttribute("class").contains("dijitTreeLabel") && elem.getText().startsWith("urn:uuid") && elem.getText().trim().contains("urn:uuid:e9dbf5ab-a010-4336-a161-6eaf8b285ec4")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on urn:uuid:e9dbf5ab-a010-4336-a161-6eaf8b285ec4 in side container", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				flag1++;
			}
			else if(null != elem.getAttribute("class") && elem.isDisplayed() && elem.getAttribute("class").contains("dijitTreeLabel") && elem.getText().startsWith("urn:uuid") && elem.getText().trim().contains("urn:uuid:c583ffec-1d62-4c8e-b1b0-b1f26c945289")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on urn:uuid:c583ffec-1d62-4c8e-b1b0-b1f26c945289 in side container", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				flag1++;
			}
			else if(null != elem.getAttribute("class") && elem.isDisplayed() && elem.getAttribute("class").contains("dijitTreeLabel") && elem.getText().startsWith("urn:uuid") && elem.getText().trim().contains("urn:uuid:751abd92-fc04-4f88-836c-3735b4df2c61")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on urn:uuid:751abd92-fc04-4f88-836c-3735b4df2c61 in side container", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				flag1++;
			}
			
			
			else if(null != elem.getAttribute("class") && elem.isDisplayed() && elem.getAttribute("class").contains("dijitTreeLabel") && elem.getText().trim().contains("Interoperable Master Format")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Interoperable Master Format is created", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				flag++;
			}
			
			
			else if(null != elem.getAttribute("class") && elem.isDisplayed() && elem.getAttribute("class").contains("dijitTreeLabel") && elem.getText().trim().contains("Motion JPEG2000 Video")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : SubNode Motion JPEG2000 Video is created", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				flag2++;
			}
			else if(null != elem.getAttribute("class") && elem.isDisplayed() && elem.getAttribute("class").contains("dijitTreeLabel") &&  elem.getText().trim().contains("BWF Audio (ID=2) urn:uuid:e9dbf5ab-a010-4336-a161-6eaf8b285ec4")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : SubNode BWF Audio (ID=2)  is created ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				flag2++;
			}
			else if(null != elem.getAttribute("class") && elem.isDisplayed() && elem.getAttribute("class").contains("dijitTreeLabel") &&  elem.getText().trim().contains("BWF Audio (ID=2) urn:uuid:c583ffec-1d62-4c8e-b1b0-b1f26c945289")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : SubNode BWF Audio (ID=2)  is created", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				flag2++;
			}
			else if(null != elem.getAttribute("class") && elem.isDisplayed() && elem.getAttribute("class").contains("dijitTreeLabel") && elem.getText().trim().contains("IMSC1 Subtitle")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Subnode IMSC1 Subtitle is created ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				flag2++;
			}
		}
		TLM.accessTLM().addReport("[Testcase | POS_GUI_W372] : 4 UUID node and corresponding subnodes created properly after Scheduling given IMF stream", 1, "EQ", flag1+flag2+flag, 9);
		
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		String[] TaskName = {"IndependenceDay_FTR_C_FR-XX_US-NR_51_QHD_20180126_VF2"};
		WebElement wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for(String Task:TaskName){
			WebUtility.accessWebUtility().editFormElementForLabel(wb, Task, "CheckBox", "ON", "Backward");
		}
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Rescheduling File ", 1, "EQ",WebUtility.accessWebUtility().selectPopupFormButton(wb,"reschedulebtn") == 1 ? 1 : 0, 1);
		Browser.getBrowserInstance().delay(5);
		/*** Wait for completion of file. ***/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
//		String Xpath = "//th[text()='Scheduled At']";
//		
//		WebElement el = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
//		el.click();el.click();
		
		Browser.getBrowserInstance().delay(2);
		windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("IndependenceDay_FTR_C_FR-XX_US-NR_51_QHD_20180126_VF2");
		Browser.getBrowserInstance().delay(5);
		for(String str : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(str);
		}
		Browser.getBrowserInstance().delay(5);
		flag1 = 0; flag2 = 0; flag = 0;;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("VR_PROFILE_TREE").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.isDisplayed() && elem.getAttribute("class").contains("dijitTreeLabel") && elem.getText().startsWith("urn:uuid") && elem.getText().trim().contains("urn:uuid:0ba666ed-8b00-4c51-bf91-2542031b467a")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on urn:uuid:0ba666ed-8b00-4c51-bf91-2542031b467a in side container", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				flag1++;
			}
			else if(null != elem.getAttribute("class") && elem.isDisplayed() && elem.getAttribute("class").contains("dijitTreeLabel") && elem.getText().startsWith("urn:uuid") && elem.getText().trim().contains("urn:uuid:e9dbf5ab-a010-4336-a161-6eaf8b285ec4")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on urn:uuid:e9dbf5ab-a010-4336-a161-6eaf8b285ec4 in side container", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				flag1++;
			}
			else if(null != elem.getAttribute("class") && elem.isDisplayed() && elem.getAttribute("class").contains("dijitTreeLabel") && elem.getText().startsWith("urn:uuid") && elem.getText().trim().contains("urn:uuid:c583ffec-1d62-4c8e-b1b0-b1f26c945289")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on urn:uuid:c583ffec-1d62-4c8e-b1b0-b1f26c945289 in side container", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				flag1++;
			}
			else if(null != elem.getAttribute("class") && elem.isDisplayed() && elem.getAttribute("class").contains("dijitTreeLabel") && elem.getText().startsWith("urn:uuid") && elem.getText().trim().contains("urn:uuid:751abd92-fc04-4f88-836c-3735b4df2c61")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on urn:uuid:751abd92-fc04-4f88-836c-3735b4df2c61 in side container", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				flag1++;
			}
			
			
			else if(null != elem.getAttribute("class") && elem.isDisplayed() && elem.getAttribute("class").contains("dijitTreeLabel") && elem.getText().trim().contains("Interoperable Master Format")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Interoperable Master Format is created", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				flag++;
			}
			
			
			else if(null != elem.getAttribute("class") && elem.isDisplayed() && elem.getAttribute("class").contains("dijitTreeLabel") && elem.getText().trim().contains("Motion JPEG2000 Video")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : SubNode Motion JPEG2000 Video is created", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				flag2++;
			}
			else if(null != elem.getAttribute("class") && elem.isDisplayed() && elem.getAttribute("class").contains("dijitTreeLabel") &&  elem.getText().trim().contains("BWF Audio (ID=2) urn:uuid:e9dbf5ab-a010-4336-a161-6eaf8b285ec4")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : SubNode BWF Audio (ID=2)  is created ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				flag2++;
			}
			else if(null != elem.getAttribute("class") && elem.isDisplayed() && elem.getAttribute("class").contains("dijitTreeLabel") &&  elem.getText().trim().contains("BWF Audio (ID=2) urn:uuid:c583ffec-1d62-4c8e-b1b0-b1f26c945289")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : SubNode BWF Audio (ID=2)  is created", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				flag2++;
			}
			else if(null != elem.getAttribute("class") && elem.isDisplayed() && elem.getAttribute("class").contains("dijitTreeLabel") && elem.getText().trim().contains("IMSC1 Subtitle")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Subnode IMSC1 Subtitle is created ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				flag2++;
			}
		}
		TLM.accessTLM().addReport("[Testcase | POS_GUI_W375] : 4 UUID node and corresponding subnodes created properly after Rescheduling", 1, "EQ", flag1+flag2+flag, 9);
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_I372.", 1);
		SuiteUtility.accessSuiteUtility().restoreRelativePath();
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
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
