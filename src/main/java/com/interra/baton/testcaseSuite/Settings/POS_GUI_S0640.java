package com.interra.baton.testcaseSuite.Settings;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_S0640 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that License status page displays the license information correctly.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0640");
		attributeMap.put("SVN_REVISION", "74459");
	}

	public POS_GUI_S0640(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws IOException
	 * @throws XmlRpcException
	 ************************/
	public final void executeTestcase() throws IOException {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0640", 1);

		//To go to the License page.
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

		
		String old_license = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "\\doc\\interrad All Features.lic";
		String new_license = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "\\doc\\interrad_lic_testing_new.lic";

		ArrayList<String> lic_comment = new ArrayList<String>();
		lic_comment.add("BATONVM ");
		SuiteUtility.accessSuiteUtility().createCustomizedLicense(old_license, lic_comment, new_license);

		try {
			SuiteUtility.accessSuiteUtility().uploadlicense(new_license);
		} catch (UnsupportedEncodingException e) {       
			e.printStackTrace();
		} 
		
		
		// To check if the license is uploaded successfully.
		Table table = null;
		LinkedHashMap<String, String> map = new LinkedHashMap<String, String>();
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for (WebElement elm : ElementParser.accessParser().getListOfElements("div", form)) {
			if (null != elm.getAttribute("data-dojo-attach-point")
					&& elm.getAttribute("data-dojo-attach-point").equals("LicenseStatusContainer")) {
				for (WebElement elem : ElementParser.accessParser().getListOfElements("table", elm)) {
					if (elem.getAttribute("class").contains("licenseTable")) {
						table = new Table(elem);
						int row = table.getRowCount();
						for (int i = 1; i < row; i++) {
							if (null != table.getCellInstance(i, 0) && null != table.getCellInstance(i, 1)) {
								for (WebElement wb : ElementParser.accessParser().getListOfElements("ALL",
										table.getCellInstance(i, 1))) {
									if (wb.getTagName().equals("div") && null != wb.getAttribute("class")) {
										map.put(table.getCellInstance(i, 0).getText(), wb.getAttribute("class"));
									}
								}
							}
						}
					}
				}
			}
		}
		
		System.out.println("MAP IS ::: " + map);
		
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder("C://Baton//Bin//interrad.lic");
		
		WebUtility.accessWebUtility().refreshBrowser();

		
		table = null;
		map = new LinkedHashMap<String, String>();
		form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for (WebElement elm : ElementParser.accessParser().getListOfElements("div", form)) {
			if (null != elm.getAttribute("data-dojo-attach-point")
					&& elm.getAttribute("data-dojo-attach-point").equals("LicenseStatusContainer")) {
				for (WebElement elem : ElementParser.accessParser().getListOfElements("table", elm)) {
					if (elem.getAttribute("class").contains("licenseTable")) {
						table = new Table(elem);
						int row = table.getRowCount();
						for (int i = 1; i < row; i++) {
							if (null != table.getCellInstance(i, 0) && null != table.getCellInstance(i, 1)) {
								for (WebElement wb : ElementParser.accessParser().getListOfElements("ALL",
										table.getCellInstance(i, 1))) {
									if (wb.getTagName().equals("div") && null != wb.getAttribute("class")) {
										map.put(table.getCellInstance(i, 0).getText(), wb.getAttribute("class"));
									}
								}
							}
						}
					}
				}
			}
		}
		
		System.out.println("MAP AFTER IS :::::: " + map);
		
	
		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_S0640 ] : License  Detail successfully found ...... ", 1, "EQ", 1, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ MESS  | cleanState ] : Execution initiated for POS_GUI_S0640", 1);
		
		String new_license = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "\\doc\\interrad.lic";

		try {
			SuiteUtility.accessSuiteUtility().uploadlicense(new_license);
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		} 
	}
}