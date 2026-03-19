package com.interra.baton.testcaseSuite.Settings;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_S0649 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify the features listed on License Status page When license has 1) BatonVM 2) BatonDEV 3) BatonPartnerIntegration 4) BatonPartnerDemo 5) BatonEvaluation");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0649");
		attributeMap.put("SVN_REVISION", "73964");
	}

	public POS_GUI_S0649(Browser browser) {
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

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0649", 1);

		// To create a new license.
		String src = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "\\doc\\interrad All Features.lic";
		String dest = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "\\doc\\newLic.lic";

		ArrayList<String> array = new ArrayList<String>();
		array.add("BATONCONTENTAMOUNT_UNLIMITED");
		array.add("BATONCORES_4");
		array.add("BATONADDCORES2_2");
		array.add("BATONADDCORES1_2");
		array.add("BCCCORES_4");
		array.add("BCCCORES_1");
		array.add("BCCSPEECHGATING");
		array.add("BCCDIALNORM");
		array.add("BCCMETADATA");
		array.add("BCCAUDIOLEVEL");
		array.add("BCCDOLBYCORRECTION");
		array.add("BCCAUDIOLOUDNESS");
		array.add("BCCAPP");
		array.add("BATON_AMBERFIN_INTEGRATION");
		array.add("BatonDTS");
		array.add("BATONMSF");
		array.add("BATONFLASHINESS");
		array.add("BATONAPI");
		array.add("BatonCineformVideo");
		array.add("BATONADDCORES1_1");
		array.add("BatonQuickTimeVideo");
		array.add("BatonSpeechGating");
		array.add("BATONDOLBYE");
		array.add("BATONEAC3");
		array.add("BATONAC3");
		array.add("BatonLIDArabic");
		array.add("BatonLIDItalian");
		array.add("BatonLIDPortuguese");

		try {
			SuiteUtility.accessSuiteUtility().createCustomizedLicense(src, array, dest);
		} catch (IOException e) {
			e.printStackTrace();
		}

		// To upload the license.
		this.UploadLicense(dest);
		Browser.getBrowserInstance().delay(20);
		// To check if the license is uploaded successfully.
		SuiteUtility.accessSuiteUtility().selectMenuTab("SETUP", 1);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals("License")) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim() + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}

		LinkedHashMap<String, String> map1 = new LinkedHashMap<String, String>();
		LinkedHashMap<String, String> map2 = new LinkedHashMap<String, String>();

		map2 = SuiteUtility.accessSuiteUtility().getLicenseInfo("vm", map2);
		System.out.println("MAP2 ::::: " + map2);

		/* Add code for Standard Edition picking system IP 127.0.0.1  - Garima */
		Object BatonEdition = null;
		XmlRpcClient AdminBaton;
		String Edition = null;
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			BatonEdition = AdminBaton.execute("edition", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (BatonEdition.toString().equals("Standard Edition")) {
			Edition  = "BATONSTANDARD";
		} 
		else if (BatonEdition.toString().equals("Enterprise Edition")) {
			Edition = "BATONENTERPRISE";
		}
		int flag = 0;
		if (map2.get("BATONACTIVEVM").contains("true")) {
			flag++;
		}
		if (map2.get("BATONVMGROUP").contains("true")) {
			flag++;
		}
		
		if (map2.get(Edition).contains("true")) {
			flag++;
		}
		if (map2.get("BatonVM").contains("true")) {
			flag++;
		}

		System.out.println("FLAG IS " + flag);

		//Since Baton VM and Active VM is always commented in interrad All Features.lic So these feature will always be disable in UI
		// that's why changing flag = 2
		TLM.accessTLM().addReport(
				"[ Report | TestCase ] : License feature page status successfully found to be correct when BatonEvaluation license is uploaded",
				1, "EQ", (flag == 4) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS  | cleanState ] : Execution initiated for POS_GUI_S0649", 1);
		try {
			String dest = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "\\doc\\newLic.lic";
			File file = new File(dest);
			if (file.delete()) {
				System.out.println(file.getName() + " is deleted!");
			} else {
				System.out.println("Delete operation is failed.");
			}
			SuiteUtility.accessSuiteUtility().uploadlicense();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void UploadLicense(String filepath) {
		SuiteUtility.accessSuiteUtility().selectMenuTab("SETUP", 1);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals("License")) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim() + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Upload");
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		List<WebElement> List1 = ElementParser.accessParser().getListOfElements("input", webelementpop);
		for (WebElement Elem : List1) {
			if (null != Elem.getAttribute("type") && Elem.getAttribute("type").equals("file")
					&& Elem.getAttribute("name").equals("licFile")) {
				Elem.sendKeys(filepath);
				Browser.getBrowserInstance().delay(1);
				break;
			}
		}
		for (WebElement elem : webelementpop.findElements(By.tagName("a"))) {
			if (elem.getText().equals("Upload")) {
				elem.click();
				Browser.getBrowserInstance().delay(5);
				break;
			}
		}
	}
}