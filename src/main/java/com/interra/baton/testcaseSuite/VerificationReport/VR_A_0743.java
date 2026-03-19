package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_A_0743 {


	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify whether 'statistical report' option is available for Profiled reports.>");
		attributeMap.put("JIRA_ID", "BTN-35217");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0743");
		attributeMap.put("SVN_REVISION","95384");	
	}
	public VR_A_0743 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_A_0743", 1);
		/**  Delete All Profiles. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Profiles.deleteAllProfiles", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}
//		String Path = SuiteUtility.accessSuiteUtility().get_SATA_StorageLocation() + File.separator + "Baton" + File.separator + "Baton Customer" + File.separator + "JIRA" + File.separator + "Korea Telecom" + File.separator + "BTN-35217" + File.separator + "People_color-blackb-blackf-freeze-silence-tone_18.00M_256k_25p_12_GOOD_1.1.3.2_49.ts";
		String Path = SuiteUtility.accessSuiteUtility().get88Location() + File.separator + "JiraStreamArchive" + File.separator + "BTN" + File.separator +"2019" + File.separator + "Korea Telecom" + File.separator + "BTN-35217" + File.separator + "People_color-blackb-blackf-freeze-silence-tone_18.00M_256k_25p_12_GOOD_1.1.3.2_49.ts";
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement(Path);
		try {
			AdminBaton.execute("Profiles.profileFile", verifyFileParams);
		}
		catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get profiled." + e2.getMessage(), 1, "EQ", 0, 1);
			return;
		}
		Profiler.accessProfiler().waitForTaskFinished();
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		// Open the verification report    
		Map<String, ArrayList<String>> data1 = VerificationReport.accessVerificationReport().openVRInNewWindow("People_color-blackb-blackf-freeze-silence-tone_18.00M_256k_25p_12_GOOD_1.1.3.2_49.ts" );
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/**Check for Report Option.**/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if (null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("exportReportBtn") && elem.getAttribute("class") != null && elem.getAttribute("class").contains("exportReporticon")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Report Icon. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		/**Verify that Statistical Report is present. **/
		int flag =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if(elem.getText().trim().equals("Statistical Report")) {
				flag =1;
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Verified that Statiscal Report Option is not present for Profiled file. ", 1, "EQ", flag, 0);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(data1);
		Browser.getBrowserInstance().delay(3);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0743.",1); 
		/**  Delete Profiles. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Profiles.deleteAllProfiles", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}
	}
}