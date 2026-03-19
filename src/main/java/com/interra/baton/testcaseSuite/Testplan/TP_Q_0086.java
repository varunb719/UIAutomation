
package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.junit.runners.Suite;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class TP_Q_0086 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that the check is correctly displayed in Flat view.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_Q_0086");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_Q_0086(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_Q_0086", 1);
		int flag =0;

		TestplanNew.accessTestplanNew().openTestplan("TP_A_AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Container Description");
		TestplanNew.accessTestplanNew().setLogForFeature("PackageBitrate");
		
		// As discussed with PP - adding save button after changes in checks feature- BTN-49181
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("FLAT_VIEW"));
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("EXPAND_ALL"));
		
	//	WebElement el = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//a[contains(text(),'Package Bitrate')]//.."));
		 // Locate the <td> containing the <b>Package Bitrate</b>
        WebElement packageBitrateTd =  Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[contains(text(), 'Package Bitrate')]//ancestor::td"));

        // Locate the following sibling <td>
        WebElement followingTd = packageBitrateTd.findElement(By.xpath("following-sibling::td"));

        // Now locate the <span> within the following <td>
        WebElement logSpan = followingTd.findElement(By.xpath(".//span"));

        // Get the text of the located <span>
        String logSpanText = logSpan.getText();

        // Validate if it contains "Log"
        if (logSpanText.contains("Log") && packageBitrateTd.getText().contains("Package Bitrate")) {
            System.out.println("The <span> contains 'Log' and the previous <td> contains 'Package Bitrate'");
            flag++;
        } else {
            System.out.println("Conditions not met: 'Log' or 'Package Bitrate' not found.");
        }
		
		TLM.accessTLM().addReport("TP_Q_0086 : VERIFICATION OF LOG PACKAGE BITRATE IN FLAT VIEW.", 1, "EQ",flag, 1);		
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_Q_0086", 1);
	}
}
