//package com.interra.baton.testcaseSuite.Settings;
//
//
//import java.util.HashMap;
//import java.util.TreeMap;
//
//import org.openqa.selenium.WebElement;
//import com.interra.baton.controller.TLM;
//import com.interra.baton.library.appSpecificLib.NetworkServices;
//import com.interra.baton.library.sustainableLib.Browser;
//import com.interra.baton.library.sustainableLib.ElementParser;
//import com.interra.baton.library.sustainableLib.Table;
//
//



/***********************
	 *Merged to 352 *
	 ***********************/
//public class POS_GUI_S0481 {
//	
//	private Browser objBrowser;
//	public HashMap<String,String> attributeMap;
//	/***********************
//	 * Testcase Attributes *
//	 ***********************/
//	private final void initializeTestcase() {
//		attributeMap = new HashMap<String, String>();
//		attributeMap.put("SCENARIO","Verify the functionality of Save button while editing the SNMP Manager Settings.");
//		attributeMap.put("JIRA_ID", "NONE");
//		attributeMap.put("PRIORITY", "3");
//		attributeMap.put("TESTCASE_ID", "POS_GUI_S0481");
//		attributeMap.put("SVN_REVISION","63638");	
//	}
//	
//	public POS_GUI_S0481(Browser browser) {
//		objBrowser = browser;
//		initializeTestcase();
//		objBrowser.objTLM.setAttributes(attributeMap);
//		
//		
//	}
///************************
// ** Execute the Testcase *
//************************/
//	public final void executeTestcase() {
//		
//		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0481 ..... ", 1);
//
//		TreeMap<String, String> RegisterMap = new TreeMap<String, String>();
//		RegisterMap.put("SNMP Manager IP *", "192.168.4.141");
//		RegisterMap.put("Community *", "public");
//		RegisterMap.put("Port *", "162");
//		NetworkServices.accessNetworkSer().RegisterSNMPmanagers(RegisterMap);
//
//		int flag = 0;
//		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
//		WebElement wb = elementparser.getElementObj();
//		for (WebElement tableElem : ElementParser.accessParser().getListOfElements("table", wb)) {
//			Table objTable = new Table(tableElem);
//			if (objTable.getElementRow("192.168.4.141", null) != -1) {
//				flag = 1;
//				this.objBrowser.objTLM.addReport("SNMP registered successfully", 1);
//				break;
//			}
//		}
//		TLM.accessTLM().addReport(" [ REPORT | TestCase ] :SNMP successfully registered successfully ", 1, "EQ", flag,
//				1);
//	}
//
//	/*******************
//	 * Clean the State *
//	 *******************/
//	public final void cleanState() {
//		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0481..... ", 1);
//		NetworkServices.accessNetworkSer().deleteSNMP(new String[] { "192.168.4.141"});
//	}
//}
