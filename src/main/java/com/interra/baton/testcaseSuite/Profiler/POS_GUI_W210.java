package com.interra.baton.testcaseSuite.Profiler;

import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.simple.parser.ParseException;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_W210 {


	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that if a file aborted while doing profile, the user can not generate test plan from it.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W210");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_W210(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() throws ParseException {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W210.", 1);

		String old_license = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/doc/interrad All Features.lic";
		String new_license = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/doc/interrad_lic_testing_new.lic";

		ArrayList<String> lic_comment = new ArrayList<String>();
		lic_comment.add("BATONMP3");

		try {
			SuiteUtility.accessSuiteUtility().createCustomizedLicense(old_license, lic_comment, new_license);
		} catch (IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}

		try {
			SuiteUtility.accessSuiteUtility().uploadlicense(new_license);
		} catch (UnsupportedEncodingException e) {

			e.printStackTrace();
		}
		
		/** Profile the file given in the input. **/
		String path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "\\MP3\\Main Hoon Don.mp3";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Object profileId = null;
		Vector parameters = new Vector();
		parameters.addElement(path);
		try{
			profileId = AdminBaton.execute("Profiles.profileFile", parameters);
		}catch(Exception e){
			e.printStackTrace();
		}
		Profiler.accessProfiler().waitForTaskFinishedusingAPI();
		Profiler.accessProfiler().gotoProfiler();
		
		/** when the profile is aborted select it and click on the button “generate test plan”. **/
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("Main Hoon Don.mp3");
		
		WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getAnchorTag("generatebtn"));
		
		String S = SuiteUtility.accessSuiteUtility().getToasterMessage();
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Check that pop-up is displayed with the message “Unable to create Test plan as profile is not complete”.”.", 1, "EQ",
				1, S.equals("Unable to create Test Plan as selected Profile is not completed.")?1:0);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W210.", 1);

		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		
		try {
			SuiteUtility.accessSuiteUtility().uploadlicense();
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
		// delete "interrad_lic_testing_new.lic" license file
		try {
			String dest = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/doc/interrad_lic_testing_new.lic";
			File file = new File(dest);
			if (file.delete()) {
				System.out.println(file.getName() + " is deleted!");
			} else {
				System.out.println("Delete operation is failed.");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
