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

public class POS_GUI_BG048 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that user is not able to edit the already registered 'DRM KeyDatabase, PlayReady and Widevine' server, if we remove the 'BatonDRMKeyDatabase, BatonPlayReady and BatonWidevine' feature from licence");
		attributeMap.put("JIRA_ID", "BTN-34730");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BG048");
		attributeMap.put("SVN_REVISION", "92826");
	}

	public POS_GUI_BG048(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BG048", 1);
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
		WebElement popup = null;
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
		Browser.getBrowserInstance().delay(3);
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
		/**Enter the correct value 'https://license.uat.widevine.com' in the 'License Server URL' textbox so that these can be updated later to get the toaster message.**/
		int setText =0;
		setText = SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabel("License Server URL *", "https://license.uat.widevine.com");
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
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Widevine Server Details updated before uploading the incorrect license. ", 1);
//				break;
//			}
//		}
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		Browser.getBrowserInstance().delay(5);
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
		/**Enter the correct value 'f5ebad0ccc6e661fa950e171ad7757f8dd2ef89ea723e5de6c4ace0064df' in the 'Key seed' textbox inorder to verify the toaster message when clicked on 'Save' Button.**/
		setText =0;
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
		String old_license = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "doc//interrad All Features.lic";
		String new_license = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "doc//interrad_lic_testing_new.lic";
		ArrayList<String> lic_comment = new ArrayList<String>();
		lic_comment.add("BatonDRMKeyDatabase");
		lic_comment.add("BatonPlayReady");
		lic_comment.add("BatonWidevine");
		SuiteUtility.accessSuiteUtility().createCustomizedLicense(old_license, lic_comment, new_license);
		try {
			SuiteUtility.accessSuiteUtility().uploadlicense(new_license);
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
		Navigator.navigateTo("License");

		LinkedHashMap<String, String> map1 = new LinkedHashMap<String, String>();
		LinkedHashMap<String, String> map2 = new LinkedHashMap<String, String>();
		
		map2 = SuiteUtility.accessSuiteUtility().getLicenseInfo("checker", map2);
		System.out.println("MAP2 ::::: " + map2);
		int flag = 0;
		for (String str : map2.keySet()) {
			if (str.contains("BatonDRMKeyDatabase")) {
				if (map2.get(str).contains("icon false")) {
					flag=1;
				}
			}
			if (str.contains("BatonPlayReady")) {
				if (map2.get(str).contains("icon false")) {
					flag++;
				}
		}
			if (str.contains("BatonWidevine")) {
				if (map2.get(str).contains("icon false")) {
					flag++;
				}
		}
		}
		TLM.accessTLM().addReport("[ REPORT | License_376 ] : BVS watermark feature is disable in License Page", 1, "EQ", flag, 3);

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
		}
		int verified =0;
		verified = SuiteUtility.accessSuiteUtility().verifyToastContent("BatonDRMKeyDatabase feature is not present");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : User is not able to register 'Key Database' if license does not have BatonDRMKeyDatabase  Feature. ", 1, "EQ", verified, 1);
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		Browser.getBrowserInstance().delay(5);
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
		/**Enter the incorrect value 'f5abcdcccc6e661fa950e171ad7757f8dd2ef89ea723e5de6c4ace0064df' in the 'Key seed' textbox inorder to verify the toaster message when clicked on 'Save' Button.**/
		setText =0;
		setText = SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabel("Key Seed *", "f5abcdcccc6e661fa950e171ad7757f8dd2ef89ea723e5de6c4ace0064df");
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
		verified =0;
		verified = SuiteUtility.accessSuiteUtility().verifyToastContent("BatonPlayReady feature is not present");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : User is not able to register 'Playready server' if license does not have BatonPlayReady  Feature. ", 1, "EQ", verified, 1);
		Browser.getBrowserInstance().delay(5);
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
		/**Enter the incorrect value 'https://license.u.widevine.com' in the 'License Server URL' textbox so that toaster message appears on the save.**/
		setText =0;
		setText = SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabel("License Server URL *", "https://license.u.widevine.com");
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
		verified =0;
		verified = SuiteUtility.accessSuiteUtility().verifyToastContent("BatonWidevine feature is not present");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : User is not able to register 'Widevine server' if license does not have BatonWidevine  Feature. ", 1, "EQ", verified, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BG048", 1);
		String new_license = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "doc//interrad_lic_testing_new.lic";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(new_license);
		try {
			SuiteUtility.accessSuiteUtility().uploadlicense();
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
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