package com.interra.baton.testcaseSuite.SCHEDULER;

import java.io.File;
import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.DRM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_I327 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	TreeMap<String, String> User1;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that user is able to import the CSV files in DRM option.");
		attributeMap.put("JIRA_ID", "none");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I327,POS_GUI_I337");
		attributeMap.put("SVN_REVISION", "82770");
	}

	public POS_GUI_I327(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I327.", 1);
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
		/** Validation : Observe the DRM Page. **/
		HashMap<String,HashMap<String,String>>  data = DRM.accessDRM().getDRMinfo();
		if(!data.isEmpty() && data.get("1").containsKey("KeyId")&& data.get("1").containsKey("Type")){
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Correct info is displayed. ",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Correct info is displayed. ",1,"EQ",0, 1);
			}
		/** Validation : Check Folder and Files. **/
		int dir,file1,file2;
		dir = file1 = file2 = 0;
//		String CheckerDir = "C:" + File.separator + "batonSites" + File.separator + "CheckerServer";
		String CheckerDir = "C:" + File.separator + "Baton" + File.separator + "checker_server";
		File Dir = new File(CheckerDir);
		outter : for (File file : Dir.listFiles()){
			if(file.isDirectory() && file.getPath().contains("misc")){
				dir = 1;
				File innerDir = new File(CheckerDir+ File.separator + "misc");
				for (File innerfile : innerDir.listFiles()){
					if(innerfile.isFile() && innerfile.getPath().contains("keys.json")){
						file1 = 1 ;
					}
					if(innerfile.isFile() && innerfile.getPath().contains("leaf.key")){
						file2 = 1 ;
					}
					if(file1 == 1 && file2 == 1 )
						break outter;
				}
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : misc folder created. ",1,"EQ",dir, 1);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : keys.json file is present. ",1,"EQ",file1, 1);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : leaf.key file is present. ",1,"EQ",file2, 1);
		/** Goto DRM Page. **/
		DRM.accessDRM().goto_DRM_Page();
		/** Change Row per page. **/
		for(WebElement element:ElementParser.accessParser().getListOfElements("option", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())){
			if(element.getText().equals("10")){
				TLM.accessTLM().addReport(" [ Folders | Testcase ] : Row per page 10 selected.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		/** Validate : footer of page. **/
		int flag = 0;
		for(WebElement element:ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("TASK_FOOTER").getElementObj())){
			if(null!=element.getAttribute("class") && element.getAttribute("class").equals("dgrid-status")){
				if(element.getText().equals("Total: 14 - Showing from 1 to 10 DRM Services")  ){
                    flag=1;
                    break;
				}
			}
		}
		this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] : row per page is working properly in DRM option.", 1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_I327.", 1);
		DRM.accessDRM().deleteAllKeys();
		}
}