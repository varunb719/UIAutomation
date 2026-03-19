package com.interra.baton.testcaseSuite.DRM;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_BG046 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that user is not able to register 'Key Database, PlayReady and WideVine''server under DRM server if uploaded licence does not have 'BatonDRMKeyDatabase, BatonPlayReady and BatonWidevine' feature");
		attributeMap.put("JIRA_ID", "BTN-34730");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BG046");
		attributeMap.put("SVN_REVISION", "92826");
	}

	public POS_GUI_BG046(Browser browser) {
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
	public final void executeTestcase() throws IOException{
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BG046", 1);
		Navigator.navigateTo("SETUP");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals("License")) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim() + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		int flag =0;
		LinkedHashMap<String, String> map2 = new LinkedHashMap<String, String>();
		
		map2 = SuiteUtility.accessSuiteUtility().getLicenseInfo("checker", map2);
		System.out.println("MAP2 ::::: " + map2);
		for (String str : map2.keySet()) {
			if (str.contains("BatonDRMKeyDatabase")) {
					flag++;
			}
		}
		TLM.accessTLM().addReport("License Feature BatonDRMKeyDatabase is Enabled ",1,"EQ",(flag==1)?1:0, 1);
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
				elem.sendKeys(SuiteUtility.accessSuiteUtility().get_SATA_StorageLocation()+"\\Baton\\Baton Customer\\JIRA\\Interra-DMG\\BTN-30117\\cnc.csv");
				Browser.getBrowserInstance().delay(3);
			}
		}
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", popup)) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("upload") && elem.getText().trim().contains("Upload")) {
				Browser.getBrowserInstance().delay(3);
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Upload on popup. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : File has been uploaded.", 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		/**Now Delete the uploaded above csv file.**/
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
			popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
				if(null != elem.getAttribute("type") && elem.getAttribute("type").equals("button") && elem.getAttribute("value").trim().equals("OK")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on OK button on popup. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					Browser.getBrowserInstance().delay(3);
					break;
				}
			}
			Browser.getBrowserInstance().delay(3);
		}
		String old_license = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "doc//interrad All Features.lic";
		String new_license = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "doc//interrad_lic_testing_new.lic";
		ArrayList<String> lic_comment = new ArrayList<String>();
		lic_comment.add("BatonDRMKeyDatabase");
		SuiteUtility.accessSuiteUtility().createCustomizedLicense(old_license, lic_comment, new_license);
		try {
			SuiteUtility.accessSuiteUtility().uploadlicenseUsingRestAPI(new_license);
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
		Navigator.navigateTo("License");
		// To check if the license is uploaded successfully.
		map2.clear();
		flag = 0;
		map2 = SuiteUtility.accessSuiteUtility().getLicenseInfo("checker", map2);
		System.out.println("MAP2 ::::: " + map2);
		if(map2.get("BatonDRMKeyDatabase").contains("icon false")){
			flag++;
		}
		if(map2.get("BatonPlayReady").contains("icon false")){
			flag++;
		}
		if(map2.get("BatonWidevine").contains("icon false")){
			flag++;
		}
		Navigator.navigateTo("SETUP");
		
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
		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Upload CSV File");
		popup = null;
		popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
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
		int verified =0;
		verified = SuiteUtility.accessSuiteUtility().verifyToastContent("BatonDRMKeyDatabase feature is not present");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : User is not able to register 'Key Database' if license does not have BatonDRMKeyDatabase  Feature. ", 1, "EQ", verified, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BG046", 1);
		String new_license = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "doc//interrad_lic_testing_new.lic";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(new_license);
		String Actual_License = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/doc/interrad.lic";
        try {
            SuiteUtility.accessSuiteUtility().uploadlicenseUsingRestAPI(Actual_License);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
	}
}