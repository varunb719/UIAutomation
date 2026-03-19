package com.interra.baton.testcaseSuite.DRM;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_BG027_1 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that cens and cbcs encryption files are schduled properly in both scheduling and profilng if get the DRM keys");
		attributeMap.put("JIRA_ID", "BTN-28904 & BTN-30063 & BTN-30847");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BG027");
		attributeMap.put("SVN_REVISION", "92826");
	}

	public POS_GUI_BG027_1(Browser browser) {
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
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BG027_1", 1);
		/*** Delete all previous files on the Profiles page.**/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Profiles.deleteAllProfiles", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
//		Navigator.navigateTo("DRM");
//		SuiteUtility.accessSuiteUtility().waitForPageLoading();
//		Browser.getBrowserInstance().delay(5);
//		/**Click on Upload CSV button.**/
//		Browser.getBrowserInstance().delay(5);
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
//				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
//			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").trim().contains("containerNode") && elem.getText().trim().equals("Upload CSV File")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Upload CSV File Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
//				Browser.getBrowserInstance().delay(3);
//				break;
//			}
//		} 
//		Browser.getBrowserInstance().delay(5);
//		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
//			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("drmFile") && elem.getAttribute("name").contains("drmFile")) {
//				Browser.getBrowserInstance().delay(2);
//				elem.sendKeys("\\\\192.168.4.66\\sata\\Baton\\Baton Customer\\JIRA\\Interra-DMG\\BTN-28904\\censandcbcsencryption\\EncryptedMPD_MP4Box\\sample_cbcs_X\\keys.csv");
//				Browser.getBrowserInstance().delay(2);
//			}
//		}
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", popup)) {
//			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("upload") && elem.getText().trim().contains("Upload")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Upload on popup. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
//				Browser.getBrowserInstance().delay(2);
//				break;
//			}
//		}
//		/**Upload another file.***/
//		WebUtility.accessWebUtility().refreshBrowser();
//		SuiteUtility.accessSuiteUtility().waitForPageLoading();
//		Browser.getBrowserInstance().delay(5);
//		/**Click on Upload CSV button.**/
//		Browser.getBrowserInstance().delay(5);
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
//				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
//			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").trim().contains("containerNode") && elem.getText().trim().equals("Upload CSV File")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Upload CSV File Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
//				Browser.getBrowserInstance().delay(3);
//				break;
//			}
//		} 
//		Browser.getBrowserInstance().delay(5);
//		popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
//			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("drmFile") && elem.getAttribute("name").contains("drmFile")) {
//				Browser.getBrowserInstance().delay(2);
//				elem.sendKeys("\\\\192.168.4.66\\sata\\Baton\\Baton Customer\\JIRA\\Interra-DMG\\BTN-28904\\censandcbcsencryption\\EncryptedMPD_MP4Box\\sample_cenc_CTRPattern_rap\\keys.csv");
//				Browser.getBrowserInstance().delay(2);
//			}
//		}
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", popup)) {
//			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("upload") && elem.getText().trim().contains("Upload")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Upload on popup. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
//				Browser.getBrowserInstance().delay(2);
//				break;
//			}
//		}
		/**Now Profile file. **/
		String Path = SuiteUtility.accessSuiteUtility().get_SATA_StorageLocation() + File.separator + "Baton" + File.separator + "Baton Customer" + File.separator +"JIRA" + File.separator + "Interra-DMG" +
					  File.separator +"BTN-28904" + File.separator +"censandcbcsencryption" + File.separator +"EncryptedMPD_MP4Box" + File.separator +"sample_cbcs_X" + File.separator + "stream.mpd";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector parameters = new Vector();
		parameters.addElement(Path);
		try {
			AdminBaton.execute("Profiles.profileFile", parameters);
		} catch (Exception e) {
			e.printStackTrace();
		}
		Browser.getBrowserInstance().delay(15);
		Profiler.accessProfiler().gotoProfiler();
		/***Wait for task to be finished.**/
		Browser.getBrowserInstance().delay(30);
		Profiler.accessProfiler().waitForTaskFinished();
		/**Refresh the browser.**/
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		String parent = Browser.getBrowserInstance().getDriverInstance().getWindowHandle();
		/**Now Open the VR of both the files.**/
		Map<String, ArrayList<String>> windowData = new HashMap<String, ArrayList<String>>();
		windowData = VerificationReport.accessVerificationReport().openVRInNewWindow("stream.mpd");
		for (String str : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			if(parent!= str) {
				Browser.getBrowserInstance().getDriverInstance().switchTo().window(str);
			}
		}
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(10);
		TreeMap<String, String> data2 = new TreeMap<String, String>();
		data2 = VerificationReport.accessVerificationReport().getVRSumarryData("stream.mpd");
		if(data2.get("Profile Result").contains("Success")){
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Profiling is done properly.",1,"EQ",1, 1);
		}else{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  Profiling is done properly.",1,"EQ",0, 1);
		}
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowData);
		/***Profile another file.**/
		/*** Delete all previous files on the Profiles page.**/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Profiles.deleteAllProfiles", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		Path = SuiteUtility.accessSuiteUtility().get_SATA_StorageLocation() + File.separator + "Baton" + File.separator + "Baton Customer" + File.separator +"JIRA" + File.separator + "Interra-DMG" +
				  File.separator +"BTN-28904" + File.separator +"censandcbcsencryption" + File.separator +"EncryptedMPD_MP4Box" + File.separator +"sample_cenc_CTRPattern_rap" + File.separator + "stream.mpd";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		parameters.clear();
		parameters.addElement(Path);
		try {
			AdminBaton.execute("Profiles.profileFile", parameters);
		} catch (Exception e) {
			e.printStackTrace();
		}
		Browser.getBrowserInstance().delay(15);
		Profiler.accessProfiler().gotoProfiler();
		/***Wait for task to be finished.**/
		Browser.getBrowserInstance().delay(30);
		Profiler.accessProfiler().waitForTaskFinished();
		/**Refresh the browser.**/
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		parent = Browser.getBrowserInstance().getDriverInstance().getWindowHandle();
		/**Now Open the VR of both the files.**/
		windowData = new HashMap<String, ArrayList<String>>();
		windowData = VerificationReport.accessVerificationReport().openVRInNewWindow("stream.mpd");
		for (String str : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			if(parent!= str) {
				Browser.getBrowserInstance().getDriverInstance().switchTo().window(str);
			}
		}
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(10);
		data2.clear();
		data2 = VerificationReport.accessVerificationReport().getVRSumarryData("stream.mpd");
		if(data2.get("Profile Result").contains("Success")){
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Profiling is done properly.",1,"EQ",1, 1);
		}else{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  Profiling is done properly.",1,"EQ",0, 1);
		}
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowData);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BG027_1", 1);
		/*** Delete all previous files on the Profiles page.**/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Profiles.deleteAllProfiles", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**Delete the imported CSVs**/
		Navigator.navigateTo("DRM");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/**Select the checkboox before **/
		WebElement chkbox = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("KeyId");
		if(chkbox != null) {
			TLM.accessTLM().addReport("[REPORT | clean State] : Checkbox is clicked. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(chkbox), 1);
			Browser.getBrowserInstance().delay(3);
			if(!chkbox.isSelected()) {
				TLM.accessTLM().addReport("[REPORT | clean State] : Checkbox is clicked ONCE AGAIN. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(chkbox), 1);
				Browser.getBrowserInstance().delay(3);
			}
		} else {
			TLM.accessTLM().addReport("[MESS | cleanState] : checkbox is not found inorder to delete the imported CSVs. ", 1);
		}
		/**Click on Delete Button in the Bottom.**/
		boolean deleteClicked = false;
		Browser.getBrowserInstance().delay(5);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(elem.getText().trim().equals("Delete")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Delete Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				deleteClicked= true;
				break;
			}
		} 
		Browser.getBrowserInstance().delay(5);
		if(deleteClicked) {
			WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
				if(null != elem.getAttribute("type") && elem.getAttribute("type").equals("button") && elem.getAttribute("value").trim().equals("OK")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on OK button on popup. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					Browser.getBrowserInstance().delay(3);
					break;
				}
			}
			Browser.getBrowserInstance().delay(3);
		}
	}
}

