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
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_BG028_1 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that info and errors are not displayed for cens and cbcs encryption files  for Profiling if not get the DRM keys");
		attributeMap.put("JIRA_ID", "BTN-28904 & BTN-30063 & BTN-30847");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BG028");
		attributeMap.put("SVN_REVISION", "92826");
	}

	public POS_GUI_BG028_1(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BG028_1", 1);
		/*** Delete all previous files on the Profiles page.**/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Profiles.deleteAllProfiles", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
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
		/**Navigate to Info Section.***/
		VerificationReport.accessVerificationReport().clickRightSectionTab("Info");
		Browser.getBrowserInstance().delay(5);
		TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>>> newmap = VerificationReport.accessVerificationReport().getVRInfoDataforSingleNode("stream.mpd", "H264 Video (ID=1) 1");
		if(newmap.get("H264 Video (ID=1) 1").get("Average Bitrate").containsKey("Info not found") && newmap.get("H264 Video (ID=1) 1").get("Bit Depth").containsKey("Info not found")) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Info not found is displayed in INFO tab for cens and cbcs encryption files if not get the DRM keys.",1,"EQ",1, 1);
		}else{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Info and errors is not displayed in INFO tab for cens and cbcs encryption files if not get the DRM keys.",1,"EQ",1, 0);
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
		/**Navigate to Info Section.***/
		VerificationReport.accessVerificationReport().clickRightSectionTab("Info");
		Browser.getBrowserInstance().delay(5);
		newmap.clear();
		newmap = VerificationReport.accessVerificationReport().getVRInfoDataforSingleNode("stream.mpd", "H264 Video (ID=1) 1");
		if(newmap.get("H264 Video (ID=1) 1").get("Average Bitrate").containsKey("Info not found") && newmap.get("H264 Video (ID=1) 1").get("Bit Depth").containsKey("Info not found")) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Info not found is displayed in INFO tab for cens and cbcs encryption files if not get the DRM keys.",1,"EQ",1, 1);
		}else{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Info and errors is not displayed in INFO tab for cens and cbcs encryption files if not get the DRM keys.",1,"EQ",1, 0);
		}
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowData);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BG028_1", 1);
		/*** Delete all previous files on the Profiles page.**/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Profiles.deleteAllProfiles", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}

