package com.interra.baton.testcaseSuite.DRM;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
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

public class POS_GUI_BG040 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that envelope protected TS File is schduled properly with partial verification and get the DRM keys");
		attributeMap.put("JIRA_ID", "BTN-28904 & BTN-30063 & BTN-30847");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BG040");
		attributeMap.put("SVN_REVISION", "92826");
	}

	public POS_GUI_BG040(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BG040", 1);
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
		/**Click on Upload CSV button.**/
		Browser.getBrowserInstance().delay(5);
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
//				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
//			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").trim().contains("containerNode") && elem.getText().trim().equals("Upload CSV File")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Upload CSV File Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
//				Browser.getBrowserInstance().delay(3);
//				break;
//			}
//		} 
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("register");
		Browser.getBrowserInstance().delay(5);
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
//			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("drmFile") && elem.getAttribute("name").contains("drmFile")) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("drmFile") && elem.getAttribute("name").contains("locationFormTextBox")) {
				Browser.getBrowserInstance().delay(4);
				elem.sendKeys(SuiteUtility.accessSuiteUtility().get_SATA_StorageLocation()+"\\Baton\\Baton Customer\\JIRA\\Interra-DMG\\BTN-28904\\envelopeprotectedTS\\all_encrypted asset keys\\HBO_PlayReady_HLS_CENC.csv");
				Browser.getBrowserInstance().delay(3);
			}
		}
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", popup)) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("upload") && elem.getText().trim().contains("Upload")) {
				Browser.getBrowserInstance().delay(3);
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Upload on popup. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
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
		int setText =0;
		setText = SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabel("Key Seed *", "f5ebad0ccc6e661fa950e171ad7757f8dd2ef89ea723e5de6c4ace0064df");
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
		/**Import the test plan**/
		try {
			Testplan.accessTestplan().importTestplan("DRM_TestPlan_BG039_playready.xml");
		} catch (Exception e) {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : TestPlan cannot be imported. ", 1, "EQ", 1, 1);
		}
		Browser.getBrowserInstance().delay(10);
		String Path = SuiteUtility.accessSuiteUtility().get_SATA_StorageLocation() + File.separator + "Baton" + File.separator + "Baton Customer" + File.separator +"JIRA" + File.separator + "Interra-DMG" +
				  File.separator +"BTN-28904" + File.separator +"envelopeprotectedTS" + File.separator +"HIO042192_11EPRHS10C_w8.m3u8" + File.separator +"HIO042192_11EPRHS10C_w8.m3u8";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("DRM_TestPlan_BG039_playready");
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
		windowData = VerificationReport.accessVerificationReport().openVRInNewWindow("HIO042192_11EPRHS10C_w8.m3u8");
		for (String str : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			if(parent!= str) {
				Browser.getBrowserInstance().getDriverInstance().switchTo().window(str);
			}
		}
		/**Navigate to Info Section.***/
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(10);
		HashMap<String,HashMap<String,HashMap<String,String>>> data2 = VerificationReport.accessVerificationReport().getSpecificNodeErrors("H264 Video (ID=33) HIO042192_11EPRHS10C_v7");
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Data 2 : " + data2,1); 
		int result = 0;
		if (data2.get("H264 Video (ID=33) HIO042192_11EPRHS10C_v7").get("1").get("synopsis")
				.equals("Some pixels are Out-of-Gamut.")) {
			result = 1;
		}
		TLM.accessTLM().addReport("[REPORT | Testcase] : Error is reported for Playready when partial verification is enabled.",1,"EQ",result, 1);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowData);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BG040", 1);
		/*** Delete all previous files on the tasks page.**/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**Delete the imported Test plan**/
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("DRM_TestPlan_BG039_playready", null);
		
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