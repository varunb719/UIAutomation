package com.interra.baton.testcaseSuite.Unicode;


import java.util.HashMap;

import com.interra.baton.controller.TLM;
import com.interra.baton.controller.TRM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class UNICODE_POS_GUI_S0009 {
	private Browser objBrowser;
	public HashMap<String, String> attributeMap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that user is allowed to change password when new password is in Unicode.>");
		attributeMap.put("JIRA_ID", "BTN-22090");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "UNICODE_POS_GUI_S0009,UNICODE_POS_GUI_S010");
		attributeMap.put("SVN_REVISION", "71239");
		attributeMap.put("Edition", "NotStandard");
	}

	public UNICODE_POS_GUI_S0009(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM
				.addReport(" [ Report | executeTestcase ] : Execution initiated for UNICODE_POS_GUI_S0009 ..... ", 1);
		/******************************
		 * UNICODE_POS_GUI_S09
		 ****************************/
		this.objBrowser.objTLM.addReport(" [ MESS | UNICODE_POS_GUI_O9 ] : Change password API is called..... ", 1);
		System.out.println(TRM.BatonToken);
		String tokenID = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");
		TRM.BatonToken = tokenID;
		
		
		Home.accessHome().changePassword("admin", "뮻호뮻호뮻호뮻호");
		/****************
		 * UNICODE_POS_GUI_S010
		 ***************/
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "뮻호뮻호뮻호뮻호", 1);
		Browser.getBrowserInstance().delay(4);
		/** Validation point. */
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		try {
			if (Checkers.accessCheckers().isCheckersServerExists(Localchecker))
				this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Page working properly.", 1, "EQ", 1, 1);
		} catch (Exception error) {
			this.objBrowser.objTLM.addReport(
					" REPORT | TestCases ] : Page working properly. error : " + error.toString(), 1, "EQ", 0, 1);
		}		

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(" [ Report | cleanState ] : Execution initiated for UNICODE_POS_GUI_S0009 ..... ", 1);
		
		
				
		try {
			
			String tokenID = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "뮻호뮻호뮻호뮻호");		
			TRM.BatonToken = tokenID;		
				try {				
					Home.accessHome().batonLogin("admin", "뮻호뮻호뮻호뮻호", 1);		
					Home.accessHome().changePassword("뮻호뮻호뮻호뮻호", "admin");		
					Home.accessHome().batonLogin("admin", "admin", 1);
				} catch (Exception eInner) {
				
					this.objBrowser.objTLM.addReport("Clean State FAiled - " + eInner.toString(), 1);
				}
			} catch (Exception e) {			
				this.objBrowser.objTLM.addReport("cleanState: admin/admin token failed, trying admin/unicode - " + e.toString(), 1);
				try {
					Home.accessHome().batonLogin("admin", "뮻호뮻호뮻호뮻호", 1);		
					Home.accessHome().changePassword("뮻호뮻호뮻호뮻호", "admin");		
					Home.accessHome().batonLogin("admin", "admin", 1);
				} catch (Exception ex) {
				this.objBrowser.objTLM.addReport("cleanState: fallback attempt also failed - " + ex.toString(), 1);
				}
			} finally {
			
				try {
				TRM.BatonToken = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");
				} catch (Exception finalEx) {
					this.objBrowser.objTLM.addReport("cLEANsTATE - unicode_pos_gui_s0009: could not set TRM.BatonToken to admin/admin - " + finalEx.toString(), 1);
				}
			}
			
	}
}


