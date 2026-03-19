package com.interra.baton.testcaseSuite.Testplan;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
public class TP_E_0091 {

	public HashMap<String, String> attributeMap = null;
	private XmlRpcClient AdminBaton;
	private final void intializeTestCase(){
		attributeMap = new HashMap<String,String>();
		attributeMap.put("SCENERIO", "Verify the working of search box , pagination for Target Test plans dialog Window");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("TESTCASE_ID", "TP_E_0091");
		attributeMap.put("SVN_REVISION", "NONE");
		attributeMap.put("PRIORITY", "2");
	}
	public  TP_E_0091(Browser browser){
		intializeTestCase();
		TLM.accessTLM().setAttributes(attributeMap);
	}
	/*******************
	 * Execute Test Case
	 ******************/
	public final void executeTestcase(){
		/***  Open TestPlan Section ***/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		
//		try{
//			AdminBaton.execute("Planner.TestPlans.removeAll", new Vector());
//		}
//		catch(Exception e){
//			System.out.println("No TestPlan to delete");
//		}
		
		/** Import Testplan.  */
		try {
			SuiteUtility.accessSuiteUtility().importTestPlan();
		} catch (XmlRpcException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		TLM.accessTLM().addReport("[ Report | Execution initiated for Test Case TP_E_0091 ]",1);
		Testplan.accessTestplan().openTestplan("Audio Test Plan");
		Navigator.navigateTo("PLANNER");
		Navigator.navigateTo("Sections");
		TestplanNew.accessTestplanNew().expandSectionTemplate("Quality");
		/***  Select any Section say Video Quality  ***/
		TestplanNew.accessTestplanNew().openSectionTemplate("Video Quality");
		/***  Click on the second icon in row "Edit Target Test Plans  ***/
		TestplanNew.accessTestplanNew().clickOnSectionAction("Sample Section","targettp");
		String Xpath = null;
		/*** Select and Un select test plan. ***/
		WebElement elem;
		ArrayList<String> Str = new ArrayList<String>();
		Str.add("Audio Test Plan");
		Str.add("AllFormatTestPlan");
		Str.add("Global Test Plan");
		Str.add("Image Test Plan");
		Xpath = null;
		WebElement ele = null;
		/***   Select ROWS_PER_PAGE on Baton Pop_up  ***/
		WebElement popupElem  = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		for(WebElement option : ElementParser.accessParser().getListOfElements("option", popupElem)) {
			if(option.getText().equals("50")) {
				WebUtility.accessWebUtility().clickElement(option);
				break;
			}
		}
		/***   Selecting Target Test Plans  ***/
		for(String itr : Str)
		{
			Xpath = "//div[text()='"+itr+"']//preceding::input[1]";
			ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
			if(!ele.isSelected())
			{
				Xpath = "//div[text()='"+itr+"']";
				ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
				TLM.accessTLM().addReport("Selecting target testplan"+itr, 1,"EQ", 
						WebUtilityNew.accessWebUtilityNew().scrollIntoViewAndClickElement(ele), 1);
			}
			else{
				TLM.accessTLM().addReport("Test plan"+itr+ "already selected", 1);
			}
		}
		/***  Searching any testPlan using search box option whether given testPlan exist or not   ***/  
		for(String Iter : Str){
			Xpath = "//input[@data-dojo-attach-point='searchTP']";
			elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
			WebUtilityNew.accessWebUtilityNew().clickElement(elem);
			WebUtilityNew.accessWebUtilityNew().clearElementValue(elem);
			elem.sendKeys(Iter);
			Xpath = "//div[text()='"+Iter+"']";
			elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
			TLM.accessTLM().addReport("[ Report | Given Input Test is present ] : ", 1, "EQ", WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
		}
		Xpath = "//input[@data-dojo-attach-point='searchTP']";
		elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		WebUtilityNew.accessWebUtilityNew().clickElement(elem);
		WebUtilityNew.accessWebUtilityNew().clearElementValue(elem);
		/***  Clearing Search box to avail (Get back) by default test plan on popup  ***/
		Actions act = new Actions(Browser.getBrowserInstance().getDriverInstance());		
		Xpath = "//input[@data-dojo-attach-point='searchTP']";
		elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		Action clickandclear = act.keyDown(elem, Keys.CONTROL)
				.sendKeys(Keys.BACK_SPACE)
				.keyUp(elem, Keys.CONTROL)
				.build();
		clickandclear.perform();
		/***  Select ROWS_PER_PAGE on Baton Pop_up ***/
		popupElem  = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		for(WebElement option : ElementParser.accessParser().getListOfElements("option", popupElem)) {
			if(option.getText().equals("10")) {
				WebUtility.accessWebUtility().clickElement(option);
				break;
			}
		}
//		for (WebElement page_elem : ElementParser.accessParser().getListOfElements("span", popupElem)) {
//			if(page_elem.getAttribute("aria-label") != null && page_elem.getAttribute("aria-label").equals("Go to next page")){
//				System.out.println(page_elem.getAttribute("aria-label"));
//				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Go to Next  page..... ",1,"EQ", 
//						WebUtility.accessWebUtility().clickElement(page_elem), 1);
//				break ;
//			}
//		}
		/*** Verifying whether next page succeed or not  ***/
		popupElem = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		Browser.getBrowserInstance().delay(5);
		int flag = 0;
		
		
		for (WebElement page_elem : ElementParser.accessParser().getListOfElements("span", popupElem)) {
			if(page_elem.getAttribute("aria-label") != null && page_elem.getAttribute("aria-label").equals("Go to next page")){
				System.out.println(page_elem.getAttribute("aria-label"));
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Go to Next  page..... ",1,"EQ", 
						WebUtility.accessWebUtility().clickElement(page_elem), 1);
				break ;
			}
		}
		popupElem = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		Browser.getBrowserInstance().delay(5);
		
		flag = 0;
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("td", popupElem)){
			Browser.getBrowserInstance().delay(2);
			if(Elem.getAttribute("class")!= null && Elem.getAttribute("class").contains("TestplanName") && Elem.getText().equals("Audio Test Plan")){
				flag = 1;
				break;
			}
		}
		TLM.accessTLM().addReport("[ Report | Moving Forward to previous testplan page on popup ] : ", 1,"EQ", flag, 0);
	
		/***   clicking on Previous Page on Pop up  ***/
		for (WebElement page_elem : ElementParser.accessParser().getListOfElements( "span", popupElem)) {
			if(page_elem.getAttribute("aria-label") != null && page_elem.getAttribute("aria-label").equals("Go to previous page")){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Go to previous page..... ",1,"EQ", 
						WebUtility.accessWebUtility().clickElement(page_elem), 1);
				break ;
			}
		}
		popupElem = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		Browser.getBrowserInstance().delay(5);
		
		flag = 0;
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("td", popupElem)){
			Browser.getBrowserInstance().delay(2);
			if(Elem.getAttribute("class")!= null && Elem.getAttribute("class").contains("TestplanName") && Elem.getText().equals("Audio Test Plan")){
				flag = 1;
				break;
			}
		}
		TLM.accessTLM().addReport("[ Report | Moving back to previous testplan page on popup ] : ", 1,"EQ", flag, 1);
	}

	/***************
	 * Clean State  *
	 ***************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for TP_E_0091 ..... ",1);
	}
}