package com.interra.baton.testcaseSuite.Settings;

import java.io.File;
import java.io.IOException;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_S0650 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that correct information is displayed on machine with one NIC.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0650");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_S0650(Browser browser) {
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

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0650", 1);

		// To check if the license is uploaded successfully.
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
		
		StringBuilder macAddress = new StringBuilder();
		try {
            for (NetworkInterface ni : Collections.list(NetworkInterface.getNetworkInterfaces())) {

                // Skip loopback and inactive interfaces
                if (ni.isLoopback() || !ni.isUp()) {
                    continue;
                }

                byte[] mac = ni.getHardwareAddress();
                if (mac == null) {
                    continue;
                }

                // Format MAC address
                
                for (byte b : mac) {
                    macAddress.append(String.format("%02X:", b));
                }
                macAddress.deleteCharAt(macAddress.length() - 1);

                System.out.println("Interface: " + ni.getDisplayName());
                System.out.println("MAC Address: " + macAddress);
                System.out.println();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
		
		 WebElement element = this.objBrowser.getDriverInstance().findElement(By.xpath("//div[contains(text(),'@8080')]"));
		 
		 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the " + element.getText().trim() + " .. ", 1, "EQ",WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
		 
		 SuiteUtility.accessSuiteUtility().waitForPageLoading();
		 
		 
		 WebElement ethernetValue = this.objBrowser.getDriverInstance().findElement(By.xpath("//td[normalize-space()='Ethernet Card Address(s)']/following-sibling::td"));

		 String uiEthernet = ethernetValue.getText().trim();
		 System.out.println("Ethernet from UI: " + uiEthernet);
		 
		TLM.accessTLM().addReport(
						"[ Report | TestCase ] : Ther Ethernet value is correctly visible on the License VM page.",
						1, "EQ", uiEthernet.equals(macAddress.toString()) ? 1 : 0, 1);
		
		
			element = this.objBrowser.getDriverInstance().findElement(By.xpath("//div[contains(text(),'@9000')]"));
		 
		 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the " + element.getText().trim() + " .. ", 1, "EQ",WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
		 
		 SuiteUtility.accessSuiteUtility().waitForPageLoading();
		 
		 
		 ethernetValue = this.objBrowser.getDriverInstance().findElement(By.xpath("//td[normalize-space()='Ethernet Card Address(s)']/following-sibling::td"));

		 uiEthernet = ethernetValue.getText().trim();
		 System.out.println("Ethernet from UI: " + uiEthernet);
		 
		TLM.accessTLM().addReport(
						"[ Report | TestCase ] : Ther Ethernet value is correctly visible on the License Checker Server page.",
						1, "EQ", uiEthernet.equals(macAddress.toString()) ? 1 : 0, 1);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS  | cleanState ] : Execution initiated for POS_GUI_S0650", 1);
	}

}