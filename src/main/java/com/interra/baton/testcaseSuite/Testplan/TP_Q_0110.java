
package com.interra.baton.testcaseSuite.Testplan;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Writer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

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


public class TP_Q_0110 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that tool tip is shown when user hover on related setting . I.e Black Bar created and for imported test plan");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_Q_0110, TP_Q_0112");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_Q_0110(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_Q_0110", 1);
		int flag =0;

		
		TestplanNew.accessTestplanNew().openTestplan("TP_A_AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
//		TestplanNew.accessTestplanNew().setCheckForFeature("Black Bars");
		TestplanNew.accessTestplanNew().setCheckForFeature("Configuration");
		TestplanNew.accessTestplanNew().setCheckForFeature("Width");
		
		TestplanNew.accessTestplanNew().openRelatedSettings();
		
		WebElement tooltipelem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//*[text()='Black Level']/.."));
		
		System.out.println(tooltipelem.getAttribute("title"));
		if(tooltipelem.getAttribute("title").contains("To edit \"Black Level\" setting go to: \nTest Plan Settings -> Settings ->Video and Image Settings -> Black Level"))
			flag++;
		
		TLM.accessTLM().addReport("VERIFICATION OF THE TOOLTIP FOR BLACK BARS BLACK LEVEL IN RELATED SETTINGS FOR CREATED TEST PLAN ", 1,"EQ", flag,1);
		
		
		TestplanNew.accessTestplanNew().openTestplan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
//		TestplanNew.accessTestplanNew().setCheckForFeature("Black Bars");
		TestplanNew.accessTestplanNew().setCheckForFeature("Configuration");
		TestplanNew.accessTestplanNew().setCheckForFeature("Width");
		
		TestplanNew.accessTestplanNew().openRelatedSettings();
		
		tooltipelem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//*[text()='Black Level']/.."));
		flag =0;
		System.out.println(tooltipelem.getAttribute("title"));
		if(tooltipelem.getAttribute("title").contains("To edit \"Black Level\" setting go to: \nTest Plan Settings -> Settings ->Video and Image Settings -> Black Level"))
			flag++;
		
		TLM.accessTLM().addReport("VERIFICATION OF THE TOOLTIP FOR BLACK BARS BLACK LEVEL IN RELATED SETTINGS FOR CREATED TEST PLAN ", 1,"EQ", flag,1);
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_Q_0110", 1);
		
		
	}
}
