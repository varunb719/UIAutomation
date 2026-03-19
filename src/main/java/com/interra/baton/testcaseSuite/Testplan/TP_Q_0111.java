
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
import com.interra.baton.guiDataBase.MonitorTaskOR;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class TP_Q_0111 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that type=\"complex\" is shown in testplan xml for created and for imported test plan");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_Q_0111");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_Q_0111(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_Q_0111", 1);
		int flag =0;
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		Folders.accessFolders().profileTask(Path + "/MXFStreams/MediaSet/",new String []{"18384831.mxf"});
		Browser.getBrowserInstance().delay(10);
		
	
		ArrayList<String> input1 = new  ArrayList<String>();
		input1.add("18384831.mxf");
		
		System.out.println("Will generate plan now!");
		
		TestplanNew.accessTestplanNew().generateProfiledTestPlan(input1  , "TP_Q_0111");
		Browser.getBrowserInstance().delay(4);
		TestplanNew.accessTestplanNew().openTestplan("TP_Q_0111");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
		TestplanNew.accessTestplanNew().setCheckForFeature("Configuration");
		
		TestplanNew.accessTestplanNew().openRelatedSettings();
		
		WebElement tooltipelem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//*[text()='Black Level']/.."));
		
		System.out.println(tooltipelem.getAttribute("title"));
		if(tooltipelem.getAttribute("title").contains("To edit \"Black Level\" setting go to: \nTest Plan Settings -> Settings ->Video and Image Settings -> Black Level"))
			flag++;
		
		TLM.accessTLM().addReport("VERIFICATION OF THE TOOLTIP FOR BLACK BARS BLACK LEVEL IN RELATED SETTINGS FOR CREATED TEST PLAN ", 1,"EQ", flag,1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_Q_0111", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_Q_0111");
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
}
