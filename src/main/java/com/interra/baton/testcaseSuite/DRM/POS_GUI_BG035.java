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
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_BG035 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that info and errors are not displayed if DRM Playready server is registered and setting is disable");
		attributeMap.put("JIRA_ID", "BTN-28904 & BTN-30063 & BTN-30847");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BG035");
		attributeMap.put("SVN_REVISION", "92826");
	}

	public POS_GUI_BG035(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BG035", 1);
		/*** Delete all previous files on the tasks page.**/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		Navigator.navigateTo("DRM");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/**Navigate to Playready**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("CONF_LEFTBAR").getElementObj())) {
			if(null != elem.getAttribute("title") && elem.getAttribute("title").trim().equals("PlayReady")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on PlayReady icon. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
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
		/**Enter the value 'f5ebad0ccc6e661fa950e171ad7757f8dd2ef89ea723e5de6c4ace0064df' in the 'Key seed' textbox.**/
		int setText = SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabel("Key Seed *", "f5ebad0ccc6e661fa950e171ad7757f8dd2ef89ea723e5de6c4ace0064df");
		if(setText ==1 ){
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Value is set in the textbox. ", 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Value is not set in the textbox. ", 1);
		}
		/**Disable the Settings**/
		Browser.getBrowserInstance().delay(3);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("sliderbutton")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on the slider element to disable the setting.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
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
		/**Import the test plan**/
		try {
			Testplan.accessTestplan().importTestplan("DRM_TestPlan.xml");
		} catch (Exception e) {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : TestPlan cannot be imported. ", 1, "EQ", 1, 1);
		}
		Browser.getBrowserInstance().delay(10);
		/**Now Schedule file with the test plan imported. **/
		String Path = SuiteUtility.accessSuiteUtility().get_SATA_StorageLocation() + File.separator + "Baton" + File.separator + "Baton Customer" + File.separator +"JIRA" + File.separator + "Interra-DMG" +
					  File.separator +"BTN-28904" + File.separator +"Playready" + File.separator +"QACreated" +File.separator +"Bento4_PlayreadyEncrypted_UsingKeySeed_30Bytes"+ File.separator +"stream.mpd";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("DRM_TestPlan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path);	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 
		/***Wait for task to be finished.**/
		Browser.getBrowserInstance().delay(30);
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**Refresh the browser.**/
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		String parent = Browser.getBrowserInstance().getDriverInstance().getWindowHandle();
		/**Now Open the VR.**/
		Map<String, ArrayList<String>> windowData = new HashMap<String, ArrayList<String>>();
		windowData = VerificationReport.accessVerificationReport().openVRInNewWindow("stream.mpd");
		for (String str : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			if(parent!= str) {
				Browser.getBrowserInstance().getDriverInstance().switchTo().window(str);
			}
		}
		/**Navigate to Info Section.***/
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(10);
		VerificationReport.accessVerificationReport().clickRightSectionTab("Info");
		Browser.getBrowserInstance().delay(5);
		TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>>> newmap = VerificationReport.accessVerificationReport().getVRInfoDataforSingleNode("stream.mpd", "H264 Video (ID=1) avc1");
		if(newmap.get("H264 Video (ID=1) avc1").get("Color Gamut").containsKey("Info not found")) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Info not found is displayed in INFO tab.",1,"EQ",1, 1);
		}else{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Info should not be displayed in INFO tab as settings are being disabled.",1,"EQ",1, 0);
		}
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowData);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BG035", 1);
		/*** Delete all previous files on the tasks page.**/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**Delete the imported Test plan**/
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("DRM_TestPlan", null);
		
		Navigator.navigateTo("DRM");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/**Navigate to Playready**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("CONF_LEFTBAR").getElementObj())) {
			if(null != elem.getAttribute("title") && elem.getAttribute("title").trim().equals("PlayReady")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on PlayReady icon. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		/**Click on Edit Button**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").trim().contains("containerNode") && elem.getText().trim().equals("Edit")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Edit Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		} 
		Browser.getBrowserInstance().delay(5);
		/**Enable the Settings (Default)**/
		Browser.getBrowserInstance().delay(3);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("sliderbutton")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on the slider element to disable the setting.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		/**Click on Save Button.**/
		Browser.getBrowserInstance().delay(2);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").trim().contains("containerNode") && elem.getText().trim().equals("Save")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		} 
		Browser.getBrowserInstance().delay(5);
	}
}