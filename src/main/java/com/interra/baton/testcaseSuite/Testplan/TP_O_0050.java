package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.sustainableLib.Browser;

public class TP_O_0050 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that new conformance checks are added 17476 and 17477"
				+ "Verify that new conformance checks are added 17404"
				+ "Verify that new conformance check is added 19607"
				+ "TP_O_0053 : Verify conformance check Id 1620 is added under quicktime and is enabled by default under global setting of conformance check.");
		attributeMap.put("JIRA_ID", "BTN-30976, BTN-21898");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_O_0050, TP_O_0051, TP_O_0052, TP_O_0053");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public TP_O_0050(Browser browser) {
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
	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for TP_O_0050", 1);
		
		Navigator.navigateTo("Conformance Checks");
		TestplanNew.accessTestplanNew().verifyConformanceCheck("17476", "IMF", "disabled", "Unreferenced asset in package.");
		
		TestplanNew.accessTestplanNew().verifyConformanceCheck("17477", "IMF", "disabled", "File referenced from AssetMap is missing in package.");

		TestplanNew.accessTestplanNew().verifyConformanceCheck("17404", "Package Format", "disabled", "Mismatch between Package and Container data track duration.");
		
		TestplanNew.accessTestplanNew().verifyConformanceCheck("19607", "Subtitle", "disabled", "The timecodes in the SCC file do not qualify for 29.97 fps.");
		
		TestplanNew.accessTestplanNew().verifyConformanceCheck("1620", "QuickTime", "enabled", "Invalid value of field order found in fiel box.");
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for TP_O_0050.",1); 
		Home.accessHome().batonLogin("admin", "admin", 1);
	}
}
