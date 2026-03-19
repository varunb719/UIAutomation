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

public class POS_GUI_BG031_1 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that file is profiled properly if DRM Widevine server is registered and setting is enable");
		attributeMap.put("JIRA_ID", "BTN-28904 & BTN-30063 & BTN-30847");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BG031");
		attributeMap.put("SVN_REVISION", "92826");
	}

	public POS_GUI_BG031_1(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BG031_1", 1);
		/*** Delete all previous files on the Profiles page.**/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Profiles.deleteAllProfiles", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		Navigator.navigateTo("DRM");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/**Navigate to Widevine**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("CONF_LEFTBAR").getElementObj())) {
			if(null != elem.getAttribute("title") && elem.getAttribute("title").trim().equals("Widevine")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Widevine icon. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		/**Click on Edit Button**/
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
//				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
//			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").trim().contains("containerNode") && elem.getText().trim().equals("Edit")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Edit Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
//				Browser.getBrowserInstance().delay(3);
//				break;
//			}
//		} 
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		Browser.getBrowserInstance().delay(5);
		/**Enter the value 'https://license.uat.widevine.com' in the 'License Server URL' textbox.**/
		int setText = SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabel("License Server URL *", "https://license.uat.widevine.com");
		if(setText ==1 ){
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Value is set in the textbox. ", 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Value is not set in the textbox. ", 1);
		}
		/**Enter the value 'widevine_test' in the 'Provider Name' textbox.**/
		Browser.getBrowserInstance().delay(2);
		setText =0;
		setText = SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabel("Provider Name *", "widevine_test");
		if(setText ==1 ){
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Value is set in the textbox. ", 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Value is not set in the textbox. ", 1);
		}
		/**Enter the value '1ae8ccd0e7985cc0b6203a55855a1034afc252980e970ca90e5202689f947ab9' in the 'Signing Key' textbox.**/
		Browser.getBrowserInstance().delay(2);
		setText =0;
		setText = SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabel("Signing Key *", "1ae8ccd0e7985cc0b6203a55855a1034afc252980e970ca90e5202689f947ab9");
		if(setText ==1 ){
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Value is set in the textbox. ", 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Value is not set in the textbox. ", 1);
		}
		/**Enter the value 'd58ce954203b7c9a9a9d467f59839249' in the 'Signing IV' textbox.**/
		Browser.getBrowserInstance().delay(2);
		setText =0;
		setText = SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabel("Signing IV *", "d58ce954203b7c9a9a9d467f59839249");
		if(setText ==1 ){
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Value is set in the textbox. ", 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Value is not set in the textbox. ", 1);
		}
		/**Click on Save Button.**/
		Browser.getBrowserInstance().delay(2);
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
//				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
//			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").trim().contains("containerNode") && elem.getText().trim().equals("Save")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
//				Browser.getBrowserInstance().delay(3);
//				break;
//			}
//		} 
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		Browser.getBrowserInstance().delay(5);
		/**Now Profile file. **/
		String Path = SuiteUtility.accessSuiteUtility().get_SATA_StorageLocation() + File.separator + "Baton" + File.separator + "Baton Customer" + File.separator +"JIRA" + File.separator + "Interra-DMG" +
				  File.separator +"BTN-28904" + File.separator +"Widevine" + File.separator +"BPR01625701-dog.mp4" + File.separator +"stream.mpd";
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
		if(newmap.get("H264 Video (ID=1) 1").get("Bit Depth").containsKey("Luma")) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Info is displayed in INFO tab.",1,"EQ",1, 1);
		}else{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Info not found is displayed in INFO tab.",1,"EQ",1, 0);
		}
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowData);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BG031_1", 1);
		/*** Delete all previous files on the Profiles page.**/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Profiles.deleteAllProfiles", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}

