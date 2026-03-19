package com.interra.baton.testcaseSuite.UserAccount;

import java.util.ArrayList;
import java.util.HashMap;

//import javax.jws.soap.SOAPBinding.Use;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGG26 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that on login by Admin and goto \"Baton > Setup > Accounts > Users\" , then user \"iviewer\" should not be shown here."
				+ "Verify that login by Admin and goto \"Baton > Setup > Accounts > Roles\" , then user \"iviewer\" should not be shown here."
				+ "Verify that \"iviewer\" has only \"User\" rights. ");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGG26,POS_GUI_UGG27,POS_GUI_UGG28");
		attributeMap.put("SVN_REVISION","");
	}
	
	public POS_GUI_UGG26(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGG26,POS_GUI_UGG27,POS_GUI_UGG28",	1);
		
		/* "1.Login in Baton through ""admin"".
		2.Goto ""Baton > Setup > Accounts > Users"".
		3.Look for ""iviewer"" user."
		*/
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		Navigator.navigateTo("Users");
		int iviewerExist = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText("iviewer");
		TLM.accessTLM().addReport("[UserAccount | Testcase - POS_GUI_UGU26] : iviewer user should not be shown here.", 1,
				"EQ", (iviewerExist==0) ? 1:0, 1);
		
		
		/*1.Login in Baton through ""admin"".
		2.Goto ""Baton > Setup > Accounts > Roles"".
		3.Look for ""iviewer"" user."
		*/
		Navigator.navigateTo("Roles");
		WebElement iviewerExistInRoles = SuiteUtility.accessSuiteUtility().getTDWithtext("iviewer");
		TLM.accessTLM().addReport("[UserAccount | Testcase - POS_GUI_UGU27] : iviewer user should not be shown here.", 1,
				"EQ", (iviewerExistInRoles==null) ? 1:0, 1);
		
		/*
		 * "1.Login in Baton through internal user ""iviewer"".
     		2.Check for rights/roles of ""iviewer""."
     	*/
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		Navigator.navigateTo("SETUP");	
		Navigator.navigateTo("Content Locations");	
		//116771 build changes - earlier build  -it was working with clickOnBottomButtonWithLabel  -Garima
		//int registerBtn = SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Register");
		int registerBtn = WebUtility.accessWebUtility().selectFormButton(null, "Register");
		TLM.accessTLM().addReport("[UserAccount | Testcase - POS_GUI_UGU28] : At Step 2. \"iviewer\" has same rights/role as that of \"admin\" role in Baton..", 1,
				"EQ", (registerBtn==1) ? 1:0, 1);
		
		
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | CleanState ] : Execution initiated for POS_GUI_UGU26,POS_GUI_UGG27,POS_GUI_UGG28",	1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
     }
}

