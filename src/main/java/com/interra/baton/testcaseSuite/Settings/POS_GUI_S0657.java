package com.interra.baton.testcaseSuite.Settings;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.MonitorTaskOR;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_S0657 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that proper Info is reported in �License Generation Related Information�");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0657, POS_GUI_S0658");
		attributeMap.put("SVN_REVISION", "74459");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_S0657(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws IOException
	 * @throws XmlRpcException
	 ************************/
	public final void executeTestcase() throws IOException {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0657", 1);

		SuiteUtility.accessSuiteUtility().selectMenuTab("SETUP", 1);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals("License")) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim() + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}


		LinkedHashMap<String, String> map2 = new LinkedHashMap<String, String>();
		
		map2 = SuiteUtility.accessSuiteUtility().getLicenseInfo("checker", map2);
		int flag = 0;
		for (String str : map2.keySet()) {
			if (str.contains("Platform")) {
				if (map2.get(str).contains(SuiteUtility.accessSuiteUtility().getMachinePlatform())) {
					flag++;
				}
			}
		}
		
		if((System.getProperty("sun.arch.data.model").contains("64") && map2.get("Checker Server Application").contains("Win64")) || (System.getProperty("sun.arch.data.model").contains("32") && map2.get("Checker Server Application").contains("Win32"))){
			flag++;
		}
				
		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_S0657 ] : License  Detail for checker successfully found ...... ", 1, "EQ", (flag == 2) ? 1 : 0, 1);
		
		//To delete the checker.
		List<String> list = new ArrayList<String>();
		list.add(SuiteUtility.accessSuiteUtility().localChecker());

		Checkers.accessCheckers().deleteChecker(list, "OK");
		
		WebUtility.accessWebUtility().refreshBrowser();
		Navigator.navigateTo("License");
		int count = 0;
		
		//To get info after deleting localchecker
		WebElement Resources = CommonUtility.getElement("LICENSE INFO");
		String text = Resources.getText();
		if(!(text.contains("CS"))) {
			count ++;
		}
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		WebElement checkerlink = CommonUtility.getElement("LICENSE link");
		if(!(checkerlink.getText().contains(Localchecker + "@9000"))) {
			count++;
		}
	
		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_S0657 ] : License  Detail for checker not found upon deleting the checker server...... ", 1, "EQ", (count == 2) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ MESS  | cleanState ] : Execution initiated for POS_GUI_S0657", 1);
		
		String local = SuiteUtility.accessSuiteUtility().localChecker();
		String Port = SuiteUtility.accessSuiteUtility().getCheckerport();
		
		HashMap<String, String> innerMap = new HashMap<String, String>();
		TreeMap<Integer, HashMap<String, String>> checkersMap = new TreeMap<Integer, HashMap<String, String>>();
		innerMap.put("Address", local);
		innerMap.put("Port", Port);
		checkersMap.put(1, innerMap);
		Checkers.accessCheckers().registerCheckerServers(checkersMap);
	}
}