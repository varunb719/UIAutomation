package com.interra.baton.testcaseSuite.Alerts;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.controller.TRM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_F525 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	Boolean diplayVM;
	Boolean diplayCS;
	
	
	public final void initializeTestcase(){
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that 2 new setting have been added in the hidden setting "
				+ "http://localhost:8080/Baton/@@settings.html” and should be user configurable :.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F525");
		attributeMap.put("SVN_REVISION", "");
		attributeMap.put("PRIORITY", "1");
	}
	public POS_GUI_F525(Browser browser){
		initializeTestcase();
		TLM.accessTLM().setAttributes(attributeMap);
	}
	
	
	public final void  executeTestcase() throws XmlRpcException{
		TLM.accessTLM().addReport("[ Report | Execution initiated for Test Case POS_GUI_F525 ]",1);	
		/*** Open Baton Settings by URL : [ http://localhost:8080/Baton/@@settings.html ]  ***/
		String currenturl = Browser.getBrowserInstance().getDriverInstance().getCurrentUrl();
		System.out.println("Url =   "  +  currenturl);
		String url = null;
		
		if(currenturl.contains("http:")) {
			url = "http://localhost:8080/";
			
		}
		else if(currenturl.contains("https:")){
			url = "https://localhost:8080";			
		}
		WebUtility.accessWebUtility().navigateToBatonSettingByURLHTTP_HTTPS(url);
		
		
		String Xpath = "//input[@name='system_alert_disk_size_vm']";
		String Xpath1 = "//input[@name='system_alert_disk_size_cs']";
		
		WebElement VM = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		WebElement CS = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath1));
		
		String xpathVM = "//*[normalize-space(text())='Minimum disk size to trigger Low Disk Size Alert for Verification Manager']";
		String xpathCS = "//*[normalize-space(text())='Minimum disk size to trigger Low Disk Size Alert for Checker Server']";

		//label[text()='Minimum disk size to trigger Low Disk Size Alert for Verification Manager:']
		WebElement displayVM = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpathVM));
		WebElement displayCS = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpathCS));
		
				
		if(displayVM.isDisplayed()) {
			TLM.accessTLM().addReport("[Validation Point | Visible Disk Size for VM ", 1, "EQ", 1, 1);
		}
		else{
			TLM.accessTLM().addReport("[Validation Point | Visible Disk Size for VM ", 1, "EQ", 0, 1);
			
		}
		
		if(displayCS.isDisplayed()) {
			TLM.accessTLM().addReport("[Validation Point | Visible Disk Size for CS ", 1, "EQ", 1, 1);
		}
		else{
			TLM.accessTLM().addReport("[Validation Point | Visible Disk Size for CS ", 1, "EQ", 0, 1);
			
		}
		
		int flag = 0;
		if(VM.getAttribute("value").equals("5") &&  CS.getAttribute("value").equals("10")){
			flag++;
			TLM.accessTLM().addReport("[ Validation Point ]: Minimum disk size to trigger Low Disk Size Alert for Verification Manager, Default value : 5%"
			+ "Minimum disk size to trigger Low Disk Size Alert for Checker Server , Default value : 10%", 1, "EQ",flag, 1);
		}
		else {
			TLM.accessTLM().addReport("[ Validation Point ]: Minimum disk size to trigger Low Disk Size Alert for Verification Manager, Default value : 5%"
					+ "Minimum disk size to trigger Low Disk Size Alert for Checker Server , Default value : 10%", 1, "EQ",flag, 1);
			
		}
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Report | Clean State ]: Execution initiated for POS_GUI_F525", 1);
	}
}
