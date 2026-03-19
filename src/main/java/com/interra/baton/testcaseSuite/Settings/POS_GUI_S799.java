package com.interra.baton.testcaseSuite.Settings;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.RootState;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_S799 {

	private int flag = 0;
	private Browser objBrowser;
	public HashMap<String, String> attributeMap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "verify that reset to default button should be working fine");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S799");
	}

	public POS_GUI_S799(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	TreeMap<String, String> SMTP_ServerMAP = new TreeMap<String, String>();

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_S799.", 1);
		RootState.accessRootState().changeSMTPServerSettings();
		/******************************/
		SuiteUtility.accessSuiteUtility().selectMenuTab("SETUP", 1);
		NetworkServices.accessNetworkSer().valuesDropDown("Mail Server");
		Browser.getBrowserInstance().delay(3);

		/********************************************/
		Browser.getBrowserInstance().delay(2);
		WebUtility.accessWebUtility().selectFormButton(null, "Reset to Default");
		WebElement popupElem = SuiteUtility.accessSuiteUtility().getBatonPopup();
		WebUtility.accessWebUtility().selectPopupFormButton(popupElem, "OK");
		String ToasterMsg = SuiteUtility.accessSuiteUtility().getToasterMessage();
		System.out.println(ToasterMsg);
		// "smtp setting have been reset to default values"
		/** Validate it with toaster message. */
		if (ToasterMsg.equals("smtp setting have been reset to default values"))
			TLM.accessTLM().addReport("[REPORT | Testcase] :  (Toaster) ", 1, "EQ", 1, 1);
		else
			TLM.accessTLM().addReport("[REPORT | Testcase] :  (Toaster) " + ToasterMsg, 1, "EQ", 0, 1);

		String filePath = "C:\\Baton\\api_server\\var\\logs\\baton.log";
        String matchText = "User admin have reset the setting smtp";

        List<String> lines = new ArrayList<>();;
		try {
			lines = Files.readAllLines(Paths.get(filePath));
		} catch (IOException e) {
			e.printStackTrace();
		}
		int flag = 0;
        // Loop from bottom to top
        for (int i = lines.size() - 1; i >= 0; i--) {
            String line = lines.get(i);
            if (line.contains(matchText)) {
                System.out.println("FOUND: " + line);
                break;
            }
        }
        System.out.println(flag);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_S799.", 1);
		RootState.accessRootState().changeSMTPServerSettings();
	}
}
