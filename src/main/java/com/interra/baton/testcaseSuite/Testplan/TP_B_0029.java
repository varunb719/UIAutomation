package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.openqa.selenium.WebElement;
import org.w3c.dom.Document;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import com.interra.baton.library.sustainableLib.Table;
import com.interra.baton.library.sustainableLib.XmlUtils;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class TP_B_0029 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Baton opens the viewer of the test plan version  if test plan name and version name are in Unicode chars."
				+ "Verify that when user clicks on \"Export Test plan with all version\" button then the test plan draft along with all the saved versions of a test "
				+ "plan is exported.if testplan name and version name are in Unicode.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_B_0029,TP_B_0011");
		attributeMap.put("SVN_REVISION","");	
	}
	public TP_B_0029 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		int flag =0;
		
		TestplanNew.accessTestplanNew().copyTestplan("Video Test Plan", "£«ê«§", "OK");
		Browser.getBrowserInstance().delay(20);
		TestplanNew.accessTestplanNew().openTestplan("£«ê«§");
		Testplan.accessTestplan().createTestplanVersion("£«ê«§", "«ê£«§");
		if(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[contains(@class,'versionimg')]")).getAttribute("title").equals("View Version"))
			flag++;
		
		TLM.accessTLM().addReport("VERIFICAITON OF THE TOOLTIP OF THE VIEW VERSION ICON. ", 1, "EQ", flag, 1);
		flag =0;
		
		TestplanNew.accessTestplanNew().clickOnTestPlanVersionAction("«ê£«§", "View Version");
		Browser.getBrowserInstance().delay(20);
		WebElement pop = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		if(pop.findElement(By.cssSelector("span[role='heading']")).getText().equals("Version Viewer"))
			flag++;
		
		TLM.accessTLM().addReport("VERIFICAITON OF THE WINDOW BEING OPENED UP WITH TITLE VERSION VIEWER. ", 1, "EQ", flag, 1);
		// -------------------------------------------------------------------------
	    // TP_B_0011 - EXPORT AND VALIDATE XML
	    // -------------------------------------------------------------------------

	    String downloadPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT";

	    File xmlFolder = new File(downloadPath);
	    if (!xmlFolder.exists()) xmlFolder.mkdirs();

	    RestApiCaller.accessRestApiCaller().exportAllVersionOfTestplan("£«ê«§", downloadPath, null);

	    // Find XML
	    File[] files = xmlFolder.listFiles((dir, name) -> name.toLowerCase().endsWith(".xml"));

	    if (files == null || files.length == 0) {
	        TLM.accessTLM().addReport("❌ No XML found at: " + downloadPath, 1, "EQ", 0, 1);
	        return;
	    }

	    File xmlFile = files[0];
	    TLM.accessTLM().addReport("XML Downloaded: " + xmlFile.getAbsolutePath(), 1);

	    // Correct expected name
	    String expectedName = "£«ê«§.xml";

	    boolean correctName = xmlFile.getName().equals(expectedName);

	    TLM.accessTLM().addReport("[XML NAME CHECK] Expected: " + expectedName,
	            1, "EQ", correctName ? 1 : 0, 1);

	    // -------------------------------------------------------------------------
	    // Load XML safely (Avoid Malformed URL)
	    // -------------------------------------------------------------------------
	    Document doc = null;
	    try {
	        doc = XmlUtils.loadXml(xmlFile.getAbsolutePath());
	    } catch (Exception e) {
	        e.printStackTrace();
	        TLM.accessTLM().addReport("❌ XML Load Failed!", 1, "EQ", 0, 1);
	        return;
	    }

	    // -------------------------------------------------------------------------
	    // Validate Version Comment
	    // -------------------------------------------------------------------------

	    HashMap<String, String> attr = new HashMap<>();
	    attr.put("comment", "«ê£«§");

	    boolean versionExists = XmlUtils.containsTagWithAttributes(doc, "version", attr);

	    TLM.accessTLM().addReport("[TP_B_0011] Validate version comment in exported XML",1, "EQ", versionExists ? 1 : 0, 1);

	} 
		   
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_B_0029 , TP_B_0011..... ",1); 
		try {		
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("£«ê«§", null);
			}catch(Exception e) {
			e.printStackTrace();
		}
     }
}