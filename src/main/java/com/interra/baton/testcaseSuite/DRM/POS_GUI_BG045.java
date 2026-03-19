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

public class POS_GUI_BG045 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that 'BatonDRMKeyDatabase, BatonPlayReady and BatonWidevine' is displayed in licence status page");
		attributeMap.put("JIRA_ID", "BTN-34730");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BG045");
		attributeMap.put("SVN_REVISION", "92826");
	}

	public POS_GUI_BG045(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BG045", 1);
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
			else if (str.contains("BatonPlayReady")) {
				flag++;
			}
			else if (str.contains("BatonWidevine")) {
				flag++;
			}
		}
		TLM.accessTLM().addReport("License Feature BatonDRMKeyDatabase,BatonPlayReady,BatonWidevine is Enabled ",1,"EQ",(flag==3)?1:0, 1);
		String old_license = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "doc//interrad All Features.lic";
		String new_license = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "doc//interrad_lic_testing_new.lic";
		ArrayList<String> lic_comment = new ArrayList<String>();
		lic_comment.add("BatonDRMKeyDatabase");
		lic_comment.add("BatonPlayReady");
		lic_comment.add("BatonWidevine");
		SuiteUtility.accessSuiteUtility().createCustomizedLicense(old_license, lic_comment, new_license);
		try {
			SuiteUtility.accessSuiteUtility().uploadlicenseUsingRestAPI(new_license);
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
		Navigator.navigateTo("License");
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
		
		
		// To check if the license is uploaded successfully.
				TLM.accessTLM().addReport("License Feature BatonWidevine, BatonPlayReady, BatonDRMKeyDatabase is Disabled. ",1,"EQ",(flag==3)?1:0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BG045", 1);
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