package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;

import org.junit.runners.Suite;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class TP_A_0452 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	String token = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");


	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that User is Able to Export the inactive test plan Logs Also");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0452");
		attributeMap.put("SVN_REVISION","");
	
	}

	public TP_A_0452 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase 
	 * @throws InterruptedException 
	 * Aurhor - Garima*
	 ************************/
	
	//public void checkSawTooth(testPlanName){
		
	//}
	public final void executeTestcase() throws InterruptedException {
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for TP_A_0452.",1);
		String filepath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"batonDump/TestPlan/10gb_turner.wav__7.5_btn20966_audioquality_nielsenwatermark__tc1.xml";
		ArrayList<String> tcList = new ArrayList<String>();
		tcList.add(filepath);
		RestApiCaller.accessRestApiCaller().importTestplan(tcList, token);
	
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Open Inactive test plan ",1);
		TestplanNew.accessTestplanNew().openTestplan("10gb_turner.wav__7.5_btn20966_audioquality_nielsenwatermark__tc1");
		
		Browser.getBrowserInstance().delay(5);
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Open Upgrade logs under Test Plan Settings .",1);
		TestplanNew.accessTestplanNew().testplanSettingsSection("10gb_turner.wav__7.5_btn20966_audioquality_nielsenwatermark__tc1", "Upgrade Logs", 1);
		

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Save Export Logs for Inactive Test plan.",1);		
		//WebElement exportLogs  = this.objBrowser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[contains(@class,'exportimg')]"));
		
		WebElement exportLogs  = this.objBrowser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[contains(@class,'testplan_export')]"));
		
		if(exportLogs.isDisplayed()){
			exportLogs.click();
			this.objBrowser.objTLM.addReport("EXPORT LOGS LINK AVAILABLE ", 1,"EQ",1,1);
		}
		else{
			this.objBrowser.objTLM.addReport("NOT CLICKABLE LINK NOT AVAILABLE ", 1,"EQ",0,1);
		}
		
		Browser.getBrowserInstance().delay(5);
		for(String str : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(str);
			   boolean stringMatch = Browser.getBrowserInstance().getDriverInstance().getPageSource().
				        contains("Section criteria has been removed as unsupported container: ASFFile found in crietia: ASF, section: Common(ContainerEncoding)");
				        if(stringMatch) {
				        	this.objBrowser.objTLM.addReport("[Testcase | executeTestcase ] : EXPORT LOG FOR INACTIVATE TEST PLAN",
				        		1, "EQ", 1, 1);
				        }
				        else {
				        	this.objBrowser.objTLM.addReport("[Testcase | executeTestcase ] : EXPORT LOG FOR INACTIVATE TEST PLAN",
				            		1, "EQ", 0, 1);
				       
				        }
		}
		Browser.getBrowserInstance().delay(5);
		
		
		     
       		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_A_0452.", 1);
		
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("10gb_turner.wav__7.5_btn20966_audioquality_nielsenwatermark__tc1", token);
		}
}
