package com.interra.baton.testcaseSuite.SCHEDULER;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.DRM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_I328 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	TreeMap<String, String> User1;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that user is able to delete the Keys in DRM option");
		attributeMap.put("JIRA_ID", "none");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I328");
		attributeMap.put("SVN_REVISION", "82770");
	}

	public POS_GUI_I328(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I328.", 1);
		/** Goto DRM Page. **/
		DRM.accessDRM().goto_DRM_Page();
		/** Import First .csv file **/
		DRM.accessDRM().upload_CSV_File(SuiteUtility.accessSuiteUtility().get_SATA_StorageLocation() 
		+ File.separator + "Baton" + File.separator + "Baton Customer" + File.separator + "JIRA" + File.separator 
		+ "Interra-DMG" + File.separator + "BTN-30117" + File.separator + "cnc.csv", "Common Encryption");
		/** Import Second .csv file **/
		DRM.accessDRM().upload_CSV_File(SuiteUtility.accessSuiteUtility().get_SATA_StorageLocation() 
		+ File.separator + "Baton" + File.separator + "Baton Customer" + File.separator + "JIRA" + File.separator 
		+ "Interra-DMG" + File.separator + "BTN-30117" + File.separator + "sample_aes.csv", "Sample AES");
		/** Delete single key. **/
		List <String> KeysList = new ArrayList<String>();
		KeysList.add("247debe5cd8e4a43bdb19bb5295f04e0");
		DRM.accessDRM().deleteKeys(KeysList, "OK");
		/** Validation : check deleted keys**/
		int result = 1;
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		for(WebElement ele : ElementParser.accessParser().getListOfElements("td", wb)){
			if(ele.getText().equals("247debe5cd8e4a43bdb19bb5295f04e0")){
				result = 0 ;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Single key deleted properly . ",1,"EQ",result, 1);
		/** Click on Cancel Button on delete pop. **/
		Browser.getBrowserInstance().setAPIStepMark(1);
		DRM.accessDRM().deleteAllKeys();
		/** Delete all keys. **/
		DRM.accessDRM().deleteAllKeys();
		/** Validation : No keys not present **/
		int tag = 0 ;
		ElementParser elementparser3 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb3 = elementparser3.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("ALL",wb3 )){
			if(elem.getText().contains("No DRM keys registered in Baton yet")){
				tag = 1;
				break;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : All key deleted properly . ",1,"EQ",tag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_I328.", 1);
		DRM.accessDRM().deleteAllKeys();
		}
}