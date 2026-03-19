package com.interra.baton.testcaseSuite.DRM;

import java.io.File;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_BG001 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that user is able to export the 'Public key' from Encrypted DCP page");
		attributeMap.put("JIRA_ID", "BTN-13221 & BTN-31054 & BTN-31448");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BG001");
		attributeMap.put("SVN_REVISION", "92826");
	}

	public POS_GUI_BG001(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BG001", 1);
		/**
		 * Delete all previous files on the tasks page.
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}

//		String dlocation = "C:" + File.separator + "Users" + File.separator + System.getProperty("user.name")
//				+ File.separator + "Downloads" + File.separator + "TP_Exports";
		String dlocation = Browser.getBrowserInstance().getDownloadFolderPath();
		File directory = new File(dlocation);
		if (!directory.exists()) {
			System.out.println("Folder didnt exist but has been created.");
			directory.mkdir();
		} else
			System.out.println("Folder exists.");
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(dlocation);
		Browser.getBrowserInstance().delay(10);
		/** Navigate to DRM **/
		Navigator.navigateTo("Encrypted DCP");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);

		/** Click on Export Public Key **/
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
//				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
//			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("containerNode") && elem.getText().trim().equals("Export Key(s)")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Export key Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
//				Browser.getBrowserInstance().delay(4);
//				break;
//			}
//		}
		
		WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getSpanElementText("Export Key(s)"));
		/* Click on key format *
		 */
		WebElement el = CommonUtility.getElement("KEY_FORMAT");
		WebUtility.accessWebUtility().clickElement(el);
		/**Now wait for some time and check the TP_Exports folder.**/
		Browser.getBrowserInstance().delay(15);
		String filepath = dlocation +  File.separator+ "Keys.zip";
		int flag=0;
		File keyFile = new File(filepath);
		if(!keyFile.exists()) {
			flag =0;
		} else {
			flag =1;
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Public Key format file is displayed. ", 1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BG001", 1);
		String dlocation = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(dlocation);
	}
}
