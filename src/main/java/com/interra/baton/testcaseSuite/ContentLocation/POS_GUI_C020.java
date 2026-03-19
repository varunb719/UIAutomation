package com.interra.baton.testcaseSuite.ContentLocation;

import java.util.HashMap;
import java.util.TreeMap;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_C020 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap < String, String> map =new TreeMap<String,String>();

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that multi line description should be displayed properly.");
		attributeMap.put("JIRA_ID", "BTN-22078");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_C020, POS_GUI_C21, POS_GUI_C22");
		attributeMap.put("SVN_REVISION","63128");	}

	public POS_GUI_C020(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_C020",1);
		
		/** Now Registering a Shared  Location  */
        TreeMap<String,TreeMap<String,String>> outermap= new TreeMap<String, TreeMap<String,String>>();
        TreeMap < String, String> innermap =new TreeMap<String,String>();
        String Cl_address = SuiteUtility.accessSuiteUtility().getThirdFTPIPAddress();
		map.put("Location *", "\\\\"+Cl_address+"\\BatonGuiAutomation_SHARED\\BatonDump");
		map.put("Login", "media");
		map.put("Password", "CMmzG^t6HUhw");
		ContentLoc.accessContentLoc().registerContentLoaction("UNC/CIFS/Samba",map, 1);
		Browser.getBrowserInstance().delay(5);
		ContentLoc.accessContentLoc().gotoContentLocationPage();
		// Now Entering the login and password change For Shared location
		this.objBrowser.setAPIStepMark(1);
		
		innermap.put("Description", "Verify that multi line description should be displayed properly."+
                            "\n Verify  that Unicode description should be displayed properly ©«Æ«ã«Æ«å«Æ 뮻호뮻호");
		innermap.put("Password", "CMmzG^t6HUhw");
		outermap.put(map.get("Location *"), innermap);
		ContentLoc.accessContentLoc().editContentLocationDetails(outermap);
		
		//To get the toaster for invalid password.
		int flag = SuiteUtility.accessSuiteUtility().verifyToastContent("success");
		String toaster = SuiteUtility.accessSuiteUtility().getToasterMessage();
		System.out.println("TOASTER IS ::::::: " + toaster);
		
		this.objBrowser.objTLM.addReport("[ REPORT | TESTCASE ] :Verified  that multi line description should be displayed properly.", 1, "EQ", flag, 1);
		
	}
     /*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for ContentLoc_POS_GUI_C020 ..... ", 1);
		String Cl_address = SuiteUtility.accessSuiteUtility().getThirdFTPIPAddress();
		String[] contentLoc = { "\\\\"+Cl_address+"\\BatonGuiAutomation_SHARED\\BatonDump" };
		ContentLoc.accessContentLoc().deleteConLocation(contentLoc, 1);
	}
}