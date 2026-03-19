package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_O_0033 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that new conformance check is added for cross check for Container Duration and essence duration (Check ID : 4043)");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID",	"TP_O_0033,TP_O_0034,TP_O_0035,TP_O_0038,TP_O_0039,TP_O_0042,TP_O_0043,TP_O_0045");
		attributeMap.put("SVN_REVISION", "74997");
	}

	public TP_O_0033(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/

	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_O_0033", 1);
		/* Goto the conformance checks */
	   /** Testcase TP_O_33,34,35 **/
		String check = "4043";
		WebElement popup = editConf(check);
		int flag = 0;
		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("tr", popup)) {
			if (elem.getText().contains("Format") && elem.getText().contains("MXF") && elem.isDisplayed()) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Check is present in MXF format", 1);
				flag++;
			}
			// Check that it is in disabled state
			if (elem.getText().equals("Enabled")) {
				for (WebElement ele : ElementParser.accessParser().getListOfElements("input", elem)) {
					if (ele.getAttribute("type").equals("checkbox") && ele.isSelected() == false) {
						flag++;
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Check is present in disabled mode", 1);
						WebUtility.accessWebUtility().clickElement(ele); // Change  it to enabled
																			
						break outer;
					}
				}
			}
		}

		for (WebElement elem : ElementParser.accessParser().getListOfElements("a", popup)) {
			if (elem.getText().equals("Save")) {
				TLM.accessTLM().addReport("[Report| Testcase]:Clicked on save button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}

		TLM.accessTLM().addReport("[Report| Testcase]: Check 4043 present in MXF format and disabled mode validated", 1,
				"EQ", flag, 2);
		/** Testcase TP_O_34 starts **/
		popup = editConf(check);
		flag = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
			if (elem.getAttribute("type").equals("checkbox") && elem.isSelected() == true) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : User can enable the check", 1,"EQ",
						WebUtility.accessWebUtility().clickElement(elem) ==1 ? 1: 0,1); // Change it to disabled
				flag++;													
				break;
			}
		}
		TLM.accessTLM().addReport("[Report| Testcase]: User is able to enable/disable the check", 1, "EQ", flag, 1);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a", popup)) {
			if (elem.getText().equals("Save")) {
				TLM.accessTLM().addReport("[Report| Testcase]:Save button clicked", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}

		/** Testcase TP_O_38,TP_O_39 starts **/
		check = "13658";
		popup = editConf(check);
     	 for (WebElement elem : ElementParser.accessParser().getListOfElements("tr", popup)) {
				if (elem.getText().contains("Format") && elem.getText().contains(" MPEG2 Video ") && elem.isDisplayed()) {
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Check is present in MPEG 2 Video format", 1);
					break;
				}
		 }
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
			if (elem.getAttribute("type").equals("checkbox") && elem.isSelected() == false) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : User can enable the check", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1); // Change it to enabled
			break;
			}
		}
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a", popup)) {
			if (elem.getText().equals("Save")) {
				TLM.accessTLM().addReport("[Report| Testcase]:Save clicked", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		popup = editConf(check);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
			if (elem.getAttribute("type").equals("checkbox") && elem.isSelected() == true) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : User can disable the check", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1); // Change it to disabled															
				break;
			}
		}
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a", popup)) {
			if (elem.getText().equals("Save")) {
				TLM.accessTLM().addReport("[Report| Testcase] Clicked on save button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}

		/** Testcase TP_O_42,43 starts **/
		check = "4041";
		flag=0;
		popup = editConf(check);
		loop:for (WebElement elem : ElementParser.accessParser().getListOfElements("tr", popup)) {
			if (elem.getText().contains("Format") && elem.getText().contains("MXF") && elem.isDisplayed()) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Check is present in MXF format", 1);
				flag++;
			}
			// Check that it is in enabled state
			if (elem.getText().equals("Enabled")) {
		for (WebElement elem2 : ElementParser.accessParser().getListOfElements("input", popup)) {
			if (elem2.getAttribute("type").equals("checkbox") && elem2.isSelected() == true) {
				flag++;
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Check 4041 is present in enable mode", 1,"EQ",flag,2);
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : User can disable the check", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem2) == 1 ? 1 : 0, 1); // Change to disabled												
					break loop;
			}
		}
	}
	}
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a", popup)) {
			if (elem.getText().equals("Save")) {
				TLM.accessTLM().addReport("[Report| Testcase]:Clicked on save button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		check = "4042";
		popup = editConf(check);
		flag=0;
		loop2:for (WebElement elem : ElementParser.accessParser().getListOfElements("tr", popup)) {
			if (elem.getText().contains("Format") && elem.getText().contains("MXF") && elem.isDisplayed()) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Check is present in MXF format", 1);
				flag++;
			}
			// Check that it is in enabled state
			if (elem.getText().equals("Enabled")) {
		for (WebElement elem2 : ElementParser.accessParser().getListOfElements("input", popup)) {
			if (elem2.getAttribute("type").equals("checkbox") && elem2.isSelected() == true) {
				flag++;
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Check 4041 is present in enable mode", 1,"EQ",flag,2);
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : User can disable the check", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem2) == 1 ? 1 : 0, 1); // Change to disabled												
					break loop2;
			}
		}
	}
	}
	for (WebElement elem : ElementParser.accessParser().getListOfElements("a", popup)) {
			if (elem.getText().equals("Save")) {
				TLM.accessTLM().addReport("[Report| Testcase]:Changes saved", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		/** TP_O_45 */
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		String path = SuiteUtility.accessSuiteUtility().get_SATA_StorageLocation() + File.separator + "Baton"
				+ File.separator + "Baton Customer" + File.separator + "JIRA" 
				+ File.separator + "VideoMenthe France" + File.separator + "BTN-28542" + File.separator
				+ "xdcamhd-50mbps-1080i50.mxf";
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(path);
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);

		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not  scheduled." + e2.getMessage(), 1, "EQ", 0, 1);
		}

		MonitorTask.accessMonitorTask().waitForTaskFinished();
		// Access VR
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("xdcamhd-50mbps-1080i50.mxf");
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		flag = 0;
		// Click expand all
		for (WebElement wb : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if (wb.getAttribute("data-dojo-attach-point") != null
					&& wb.getAttribute("data-dojo-attach-point").equals("expandAll") && wb.isDisplayed()) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Expand All button of VR.", 1,
						"EQ", WebUtility.accessWebUtility().clickElement(wb) == 1 ? 1 : 0, 1);
				break;
			}
		}
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("VR_ALL_ERROR_PANE");
		WebElement wb = elementparser.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("td", wb)) {
			if (elem.getText().equals("Inconsistent Slice Count value in Index Table segments.")
					|| elem.getText().equals("Inconsistent Body SID value in Index Table segments.")) {
				TLM.accessTLM().addReport("Report|Testcase]: Error  reported " + elem.getText(), 1, "EQ", 0, 1);
				flag++;
			}
			if (flag == 2)
				break;
		}
		TLM.accessTLM().addReport("Report|Testcase]: Errors not reported", 1, "EQ", flag, 0);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		/************************************************/
		/********** End of TP_O_45 **//////
          //Validate check 4042 is saved in disabled mode and enable it
		popup = editConf(check);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
			if (elem.getAttribute("type").equals("checkbox") && elem.isSelected() == false) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Check 4042 is saved in disabled mode", 1);
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : User can enable the check", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1); // Change to enabled
			break;
			}
		}
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a", popup)) {
			if (elem.getText().equals("Save")) {
				TLM.accessTLM().addReport("[Report| Testcase]:Clicked on save button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
	//Enable check 4041 
		check = "4041";
		popup = editConf(check);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
			if (elem.getAttribute("type").equals("checkbox") && elem.isSelected() == false) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Check 4041 is saved in disabled mode", 1);
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : User can enable the check", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1); // Change to  enabled												
				break;
			}
		}
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a", popup)) {
			if (elem.getText().equals("Save")) {
				TLM.accessTLM().addReport("[Report| Testcase]:Clicked on save button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		Home.accessHome().batonLogin("admin", "admin", 1);
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_O_0333 ..... ", 1);
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	WebElement editConf(String checkid) {
		Testplan.accessTestplan().gotoConformanceChecks();
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		WebElement wb = elementparser.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", wb)) {
			if (elem.getText().equals("Quick Edit") && elem.isDisplayed()) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on QuickEdit Button.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		Browser.getBrowserInstance().delay(2);
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		/* Select check to edit */
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(popup, "Check ID", "Edit", checkid, "Forward",
				1);
		
		Browser.getBrowserInstance().delay(5);

		for (WebElement elem : ElementParser.accessParser().getListOfElements("a", popup)) {
			if (elem.getText() != null && elem.getText().equals("Next")) {
				TLM.accessTLM().addReport("[Report| Testcase]:Checked for check id " + checkid, 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		return popup;
	}
}