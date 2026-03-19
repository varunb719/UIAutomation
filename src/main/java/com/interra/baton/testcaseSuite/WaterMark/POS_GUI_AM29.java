package com.interra.baton.testcaseSuite.WaterMark;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_AM29 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that footer of the few pages in Baton display '(c)  Interra Systems Inc. All Rights Reserved.' if user upload a license which has BatonDev features.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AM29");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_AM29(Browser browser) {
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

		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_AM29", 1);
		
//		Upload Baton Partner License
		String licPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"doc//Licenses//devLicense.lic";
		RestApiCaller.accessRestApiCaller().uploadLicense(licPath, null);
		
		objBrowser.getDriverInstance().get(objBrowser.getDriverInstance().getCurrentUrl());
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		
		Home.accessHome().batonLogout(0);
		
		String xpath_loginPage = "//div[text()='© Interra Systems Inc, All Rights Reserved.']";
		Boolean visible_loginPage = objBrowser.getDriverInstance().findElement(By.xpath(xpath_loginPage)).isDisplayed();
		
		TLM.accessTLM().addReport("Validation | Testcase | POS_GUI_AM29 ] : The footer is visible Post Dev License Upload",
	            1, "EQ", visible_loginPage ? 1 : 0, 1);
		
		Home.accessHome().batonLogin("admin","admin", 1);
		Home.accessHome().clickDropdown("About");
		Browser.getBrowserInstance().delay(3);
		String xpath_aboutPage = "//div[@role='dialog']//span[normalize-space()='© Interra Systems Inc, All Rights Reserved.']";
		Boolean visible_aboutPage = objBrowser.getDriverInstance().findElement(By.xpath(xpath_aboutPage)).isDisplayed();
		
		TLM.accessTLM().addReport("Validation | Testcase | POS_GUI_AM29 ] : The footer is visible Post Dev License Upload on the About page.",
	            1, "EQ", visible_aboutPage ? 1 : 0, 1);
		
		
		
		licPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"doc//interrad.lic";
		RestApiCaller.accessRestApiCaller().uploadLicense(licPath, null);
        
	}

	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AM29 ..... ",
				1);
		try {
			Home.accessHome().batonLogin("admin","admin", 1);
			} catch (Exception e) {
				e.printStackTrace();
		}
		
		try {
			String licPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"doc//interrad.lic";
			RestApiCaller.accessRestApiCaller().uploadLicense(licPath, null);
			} catch (Exception e) {
				e.printStackTrace();
		}
		
	}

}

