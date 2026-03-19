package com.interra.baton.testcaseSuite.Monitor;

import java.io.File;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J345 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user is able to search long stream name thorough search box present in Tasks page");
		attributeMap.put("JIRA_ID", "BTN-30621");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J345");
		attributeMap.put("SVN_REVISION", "63128");
	}

	public POS_GUI_J345(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J345.", 1);
		/**
		 * Delete all previous files on the tasks page.
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		String Path1 = SuiteUtility.accessSuiteUtility().getFTPLocation() + "TestStreams/MP3/ABC.mxf";
		String Path2 = SuiteUtility.accessSuiteUtility().getFTPLocation() + "TestStreams/MP3/abc.h264";
		String Path3 = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation()+File.separator+"Baton Regression" +File.separator+"Oliver_Data"+File.separator+"Data1"+File.separator+"TestStreams"+File.separator+"Mpeg2TPTStreams"+File.separator+"Microsoft"+File.separator+"PuppetryArts_TCon_AVC_720x480i2997_5400(ES3500)kbps_Interlaced(BFF)_CBR_(1)Video_(2)Audio_5_12_2009_CC(F1)(3secFRWD_ADJST)_SPTS_7min42sec_v1.ts";
		/**
		 * Schedule one file.
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path1);
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} 
		catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		/**
		 * Schedule second file.
		 */
		Vector verifyFileParams1 = new Vector();
		verifyFileParams1.addElement("Global Test Plan");
		verifyFileParams1.addElement("");
		verifyFileParams1.addElement("High");
		verifyFileParams1.addElement(Path2);
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
		} 
		catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Second File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		/**
		 * Schedule third file.
		 */
		Vector verifyFileParams2 = new Vector();
		verifyFileParams2.addElement("Global Test Plan");
		verifyFileParams2.addElement("");
		verifyFileParams2.addElement("High");
		verifyFileParams2.addElement(Path3);
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams2);
		} 
		catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Second File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		/**
		 * Wait for the tasks to get complete.
		 */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**
		 * Check for Files present initially. 
		 */
		int count =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("FileNameLink") && (elem.getText().contains("ABC.mxf") || elem.getText().contains("abc.h264") || elem.getText().contains("PuppetryArts_TCon_AVC_720x480i2997_5400(ES3500)kbps_Interlaced(BFF)_CBR_(1)Video_(2)Audio_5_12_2009_CC(F1)(3secFRWD_ADJST)_SPTS_7min42sec_v1.ts"))) {
				count ++;
			}
			if(count ==3) {
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : 3 Files are present initially. ", 1, "EQ", count, 3);
		/**
		 * Click on Search Box on TASKS Page.
		 */
		String initialwidth = null;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", 
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("searchinput") && elem.getAttribute("data-dojo-attach-point").contains("search")) {
				initialwidth = elem.getCssValue("width");
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on search box", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/**
		 * Send the file name to searchbox.
		 */
		String finalwidth = null;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if(null != elem.getAttribute("placeholder") && elem.getAttribute("placeholder").contains("search") && elem.getAttribute("data-dojo-attach-point").contains("search")) {
				elem.click();
				elem.sendKeys("PuppetryArts_TCon_AVC_720x480i2997_5400(ES3500)kbps_Interlaced(BFF)_CBR_(1)Video_(2)Audio_5_12_2009_CC(F1)(3secFRWD_ADJST)_SPTS_7min42sec_v1.ts");
				Browser.getBrowserInstance().delay(2);
				elem.click();
				finalwidth = elem.getCssValue("width");
				Browser.getBrowserInstance().delay(2);
				elem.sendKeys(Keys.ENTER);
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Sent the file name on search box. ", 1);
				break;
			}
		}
		int widthflag=0;
		if(Integer.parseInt(finalwidth.split("px")[0]) > (2*Integer.parseInt(initialwidth.split("px")[0]))) {
			widthflag=1;
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Width Increases after click. ", 1, "EQ", widthflag, 1);
		/**
		 * Check for the same count now and the searched file should be present. 
		 */
		count =0;
		int correctflag=0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("FileNameLink") && (elem.getText().contains("ABC.mxf") || elem.getText().contains("abc.h264") || elem.getText().contains("PuppetryArts_TCon_AVC_720x480i2997_5400(ES3500)kbps_Interlaced(BFF)_CBR_(1)Video_(2)Audio_5_12_2009_CC(F1)(3secFRWD_ADJST)_SPTS_7min42sec_v1.ts"))) {
				count ++;
			}
			if(count == 1) {
				if(elem.getText().contains("PuppetryArts_TCon_AVC_720x480i2997_5400(ES3500)kbps_Interlaced(BFF)_CBR_(1)Video_(2)Audio_5_12_2009_CC(F1)(3secFRWD_ADJST)_SPTS_7min42sec_v1.ts")) {
					correctflag=1;
				}
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Correct File is present after searching. ", 1, "EQ", (count==1 && correctflag==1)?1:0, 1);
		Browser.getBrowserInstance().delay(3);
		String tooltip = null;
		String filename= "PuppetryArts_TCon_AVC_720x480i2997_5400(ES3500)kbps_Interlaced(BFF)_CBR_(1)Video_(2)Audio_5_12_2009_CC(F1)(3secFRWD_ADJST)_SPTS_7min42sec_v1.ts";
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if(null != elem.getAttribute("placeholder") && elem.getAttribute("placeholder").contains("search") && elem.getAttribute("data-dojo-attach-point").contains("search")) {
//				elem.clear();
				elem.click();
				elem.sendKeys("PuppetryArts_TCon_AVC_720x480i2997_5400(ES3500)kbps_Interlaced(BFF)_CBR_(1)Video_(2)Audio_5_12_2009_CC(F1)(3secFRWD_ADJST)_SPTS_7min42sec_v1.ts");
				Browser.getBrowserInstance().delay(5);
				Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
				actions.moveToElement(elem).perform();
				Browser.getBrowserInstance().delay(5);
				WebElement toolElem = TestplanOR.getDisplayedElement("TOOLTIP");
				tooltip = toolElem.getText().trim();
				Browser.getBrowserInstance().delay(4);
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Sent the file name on search box. ", 1);
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Tooltip comes out to be : "+tooltip ,1);
		int tool =0;
		if(tooltip.equals(filename)) {
			tool=1;
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Tooltip of search box is correct. ", 1, "EQ", tool, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J345", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}