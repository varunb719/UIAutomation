package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_A_0720 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<VR_A_0720 : Verify for pkl files File name should be shown in Tab.>");
		attributeMap.put("JIRA_ID", "BTN-29348");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0720");
		attributeMap.put("SVN_REVISION", "73563");
	}

	public VR_A_0720(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_A_0720", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		/**
		 * Delete all tasks present initially.
		 */
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**
		 * Navigate to Folders Tab and remove xml from Ignored Files.
		 */
		Navigator.navigateTo("FOLDERS");
		Folders.accessFolders().selectoptionfromAccountsDropDown("Folders/Explorer/IgnoredFiles");
		Browser.getBrowserInstance().delay(3);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("button", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("editIgnoredSettingsButton") && elem.getText().equals("Edit")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Edit Button . ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("label", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(null != elem.getAttribute("for") && elem.getAttribute("for").contains("edit_xml_ext") && elem.getAttribute("title").equals("xml")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on XML Checkbox . ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/**
		 * Click on Delete Button.
		 */
		Browser.getBrowserInstance().delay(3);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("button", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("deleteIgnoredSettingsButton") && elem.getText().equals("Delete")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Delete Button . ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		Navigator.navigateTo("TASKS");
		/**
		 * Schedule a File.
		 */
		String Path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + File.separator + "Baton Regression" + File.separator + "BatonQA" + File.separator + "StreamsforPriorityRegression" + File.separator + "PackageFormat" + File.separator + "CPL" + File.separator + "Bolt" + File.separator + "PKL_9b354964-0b6d-4720-8d5d-d79a629bd6f2.xml";
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Audio Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(Path);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		/**
		 * Wait for task to be finished.
		 */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**
		 * Open VR.
		 */
		VerificationReport.accessVerificationReport().openVRInNewWindow("BOLT_TSR-2R-2D_F_EN-XX_US-GB_51_2K_DI_20080925_TDC");
		/**
		 * Verify the Title on this window.
		 */
		String title = Browser.getBrowserInstance().getDriverInstance().getTitle();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : File name is dispalyed in Tab. ", 1, "EQ", (title.contains("BOLT_TSR-2R-2D_F_EN-XX_US-GB_51_2K_DI_20080925_TDC"))?1:0, 1);
		/**
		 * Navigate to Folders Tab and add xml from Ignored Files.
		 */
		Navigator.navigateTo("FOLDERS");
		Folders.accessFolders().selectoptionfromAccountsDropDown("Folders/Explorer/IgnoredFiles");
		Browser.getBrowserInstance().delay(3);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("button", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("addExtensionButton") && elem.getText().equals("Add Extension")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Add Extension Button . ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		/**
		 * Enter xml in the popup.
		 */
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		if(popup != null) {
			outer: for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
				if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("newextension")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Textbox. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					Browser.getBrowserInstance().delay(1);
					elem.sendKeys("xml");
					for(WebElement ele : ElementParser.accessParser().getListOfElements("input", popup)) {
						if(null != ele.getAttribute("data-dojo-attach-point") && ele.getAttribute("data-dojo-attach-point").equals("addBtn") && ele.getAttribute("value").equals("Add")) {
							TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Add. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(ele), 1);
							Browser.getBrowserInstance().delay(2);
							break outer;
						}
					}
					break;
				}
			}
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup  not found. Xml format not added in the ignored file extension.", 1);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0720.", 1);
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
