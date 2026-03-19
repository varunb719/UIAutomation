package com.interra.baton.testcaseSuite.Testplan;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_O_0063 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1=null;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify working of Enable/Disable buttons in Search page.");
		attributeMap.put("JIRA_ID", "BTN-32882");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_O_0063");
		attributeMap.put("SVN_REVISION","92801");	
	}
	public TP_O_0063(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {			
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for TP_O_0063", 1);
		Testplan.accessTestplan().gotoConformanceChecks();
		WebElement ele = TestplanOR.getElement("Conformance_Search_Left");
		TLM.accessTLM().addReport("Clicking on Search Button on conformance Page ",1, "EQ",WebUtility.accessWebUtility().clickElement(ele) , 1);
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE"));
		List<String> list = new ArrayList<>();
		list.add("6004");
		list.add("6005");
		list.add("6008");
		list.add("6015");
		list.add("6016");
		/*** Changing the state of check from enable to Disable ***/
		int Diable_Status = change_Status("Disable",list);
		System.out.println(Diable_Status);
		TLM.accessTLM().addReport("Verify working of Disable buttons in Search page.", 1, "EQ",Diable_Status,5);
		Navigator.navigateTo("TASKS");
		Testplan.accessTestplan().gotoConformanceChecks();
	    ele = TestplanOR.getElement("Conformance_Search_Left");
		TLM.accessTLM().addReport("Clicking on Search Button on conformance Page ",1, "EQ",WebUtility.accessWebUtility().clickElement(ele) , 1);
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE"));
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE"));
		/*** Changing the state of check from Disable to Enable ***/
		int Enable_Status = verify_Changes("Enable",list);
		System.out.println(Enable_Status);
		TLM.accessTLM().addReport("Verify working of Enable buttons in Search page.", 1, "EQ",Enable_Status , 5);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : cleanState initiated for TP_O_0063 ..... ",1); 	
	}

	/*** This method is used to change status from Enable to Disable and vice versa ***/
	int change_Status(String status, List<String>List) {
		String flag = null;
		int result = 0;
		if(status.contains("Enable"))
			flag = "True";
		else
			flag = "False";
		for(String itr : List ) {
			if(/**getCheck_Id(itr)==1 && **/ getState(flag,itr)==1) {
				setCheck_Id(itr);
				clickOnEnable_Disable_Button("Disable");

				SuiteUtility.accessSuiteUtility().closeToastMessageDialog();
				Browser.getBrowserInstance().delay(9);
				result++;
			}
		}
		return result;
	}
	
	/*** This method is used to get check whether it is avialable or not ***/
	public int getCheck_Id(String check) {
		String Xpath = "//span[contains(text(),"+check+")]";
		WebElement ele1 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		return ele1.isDisplayed() ?1:0;
	}

	/*** This method is used to get state of a check whether it is enable or disable ***/
	public int getState(String State, String checkId) {
//		/*** Select Enable as YES ***/
//		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Enabled");
//		Browser.getBrowserInstance().delay(5);
//		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("Yes ");
		WebUtility.accessWebUtility().setElementText(SuiteUtility.accessSuiteUtility().getInputElementAfterText("Check Id"),checkId);
		WebUtility.accessWebUtility().clickElement(TestplanOR.getElement("Conformance_Search_Right"));
		//add enabled yes
		String Xpath = "//div[@checkid='"+checkId+"']";
		WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		if(!ele.getAttribute("alt").contains(State))
			return 1;
		else return 0;

	}

	/*** This method is used to select checkbox before any Check ***/
	public int setCheck_Id(String checkID) {
		System.out.println(checkID);
		return WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText(checkID));
	}
	
	/*** This method is used to Click on Enable and Disable Button ***/
	public int clickOnEnable_Disable_Button(String Button) {
		String Xpath = null;
		WebElement ele = null;
		if(Button.contains("Enable")) {
			Xpath = "//span[@data-dojo-attach-point='enableBtnDom']";
		}
		else{
			Xpath = "//span[@class='arrowicon']";
			ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
//			WebDriverWait wait = new WebDriverWait((WebDriver) objBrowser.getBrowserInstance().getDriverInstance(), 30);
//			WebElement button = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(Xpath)));
			 
			Browser.getBrowserInstance().delay(4);
			TLM.accessTLM().addReport("Clicing on Arrow Button : ", 1, "EQ", WebUtility.accessWebUtility().clickElement(ele), 1);
			Xpath = "//a[contains(text(),'"+Button+"')]";
		}
		ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		return WebUtility.accessWebUtility().clickElement(ele);
	}

	/*** This method is used to verify whether changes is successuf or not ***/
	public int verify_Changes(String status, List<String>list) {
		int result = 0;
		for(String itr: list) {
			if(getState(status, itr)==1) {
				setCheck_Id(itr);
				result++;
				System.out.println("ITr ===  " + itr);
				clickOnEnable_Disable_Button("Enable");
				SuiteUtility.accessSuiteUtility().closeToastMessageDialog();
				Browser.getBrowserInstance().delay(9);
			}
		}
		return result;
	}
}

//	public int getResultBasedOnFormat(HashSet<String> Golden, String att1, String att2, String start, String end) {
//	public int getResultBasedOnEnabled(String att1, String att2, String start, String end) {
//		int result = 1;
//		String condition = att2;
//		HashSet<String> Input = new HashSet<>();
//		HashSet<String> h = new HashSet<String>();
//		ArrayList<WebElement> Element = new ArrayList<WebElement>();
//		SuiteUtility.accessSuiteUtility().expandDropdownAfterText(att1);
//		Browser.getBrowserInstance().delay(5);
//		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown(att2);
//		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE"));
//		WebUtility.accessWebUtility().clickElement(TestplanOR.getElement("Conformance_Search_Right"));
//		Browser.getBrowserInstance().delay(10);
//		List<WebElement> eleList1 = ElementParser.accessParser().getListOfElements("img", CommonUtility.getElement("SCROLLER"));
//		List<WebElement> eleList2 = new ArrayList();
//		JavascriptExecutor exc = (JavascriptExecutor)objBrowser.getDriverInstance();
//		String Xpath = "//td[contains(@class,'checkId')]//span";
//		while(!start.equals(end)) {
//			start = end;
//			eleList1 = ElementParser.accessParser().getListOfElements("img", CommonUtility.getElement("SCROLLER"));
//			for(WebElement itr : eleList1) {
//			    if(itr.getAttribute("checkid")!=null) {
//			    	h.add(itr.getAttribute("checkid"));
//			    	Element.add(itr);
//			    }
//			}
//			eleList2 = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(Xpath));
//			for(WebElement itr : eleList2) {
//			    if(itr.getText() != null) {
//			    	Input.add(itr.getText().trim());
//			      } 	
//			  }
//	    
//			end = Element.get(Element.size()-1).getAttribute("checkid");
//			exc = (JavascriptExecutor)objBrowser.getDriverInstance();
//			exc.executeScript("arguments[0].scrollIntoView();", getWebeleElement(end));
//			end = Element.get(Element.size()-1).getAttribute("checkid");
//		}
//		System.out.println("Result Value is "+ result);
//		
//		for(int i=0; i<5;i++) {
//			System.out.println(Element.get(i));
//			String status = h.
//			Change_state("Enable",status);
//		}
//		for(String itr : Input) {
//			System.out.println(itr);
//		}
//		try {
//			return result;
//		}
//		finally {
//			h.clear();
//			Element.clear();
//			eleList1.clear();
//			eleList2.clear();
//		}
//		
//		
////		return result;
////		finally{System.out.println("finally block is always executed");}
//	
//	}
//	public WebElement getWebeleElement(String data) {
//		String Xpath = "//div[@class = 'dgrid-scroller']//img[@checkid='"+data+"']";
//		WebElement ele2 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
//		return ele2;
//	}
//
//	public int  Change_state(String status, String CheckId) {
//		int result = 1;
//		
//		String start = "a", end= "b";
//		HashSet<String> Input = new HashSet<>();
//		HashSet<String> h = new HashSet<String>();
//		ArrayList<WebElement> Element = new ArrayList<WebElement>();
//		List<WebElement> eleList1 = ElementParser.accessParser().getListOfElements("img", CommonUtility.getElement("SCROLLER"));
//		List<WebElement> eleList2 = new ArrayList();
//		JavascriptExecutor exc = (JavascriptExecutor)objBrowser.getDriverInstance();
//		String Xpath = "//td[contains(@class,'checkId')]//span";
//		while(!start.equals(end)) {
//			start = end;
//			eleList1 = ElementParser.accessParser().getListOfElements("img", CommonUtility.getElement("SCROLLER"));
//			for(WebElement itr : eleList1) {
//			    if(itr.getAttribute("checkid")!=null) {
//			    	h.add(itr.getAttribute("checkid"));
//			    	Element.add(itr);
//			    }
//			}
//			eleList2 = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(Xpath));
//			for(WebElement itr : eleList2) {
//			    if(itr.getText() != null) {
//			    	if(itr.getText().trim().contains(CheckId)) {
//			    		SuiteUtility.accessSuiteUtility().setCheckBox(getWebelemnt2(CheckId), 1);
//			    		boolean arrowclicked =false;
//			    		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
//			    				ElementParser.accessParser().processElementAsForm("CONFROMANCE_PAGE_BOTTOM_BUTTON").getElementObj())) {
//			    			if (elem.getAttribute("class").contains("arrowicon")) {
//			    				TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Clicked on Arrow Button", 1 ,"EQ", WebUtility.accessWebUtility().clickElement(elem),1);
//			    				arrowclicked = true;
//			    			}
//			    			if( arrowclicked && elem.getText().trim().contains(status)){
//			    				TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Clicked on Profile Button", 1 ,"EQ", WebUtility.accessWebUtility().clickElement(elem),1);
//			    				break;
//			    			}
//			    		}
//			    		break;
//			    	}
//			      } 	
//			  }
//	    
//			end = Element.get(Element.size()-1).getAttribute("checkid");
//			exc = (JavascriptExecutor)objBrowser.getDriverInstance();
//			exc.executeScript("arguments[0].scrollIntoView();", getWebeleElement(end));
//			end = Element.get(Element.size()-1).getAttribute("checkid");
//		}
//		System.out.println("Result Value is "+ result);
//		
//		
//		for(String itr : Input) {
//			System.out.println(itr);
//		}
//		try {
//			return result;
//		}
//		finally {
//			h.clear();
//			Element.clear();
//			eleList1.clear();
//			eleList2.clear();
//		}
//	}
//	public WebElement getWebelemnt2(String Check_Id) {
//		String Xpath = "//span[text()='"+Check_Id+"']//preceding::input[1]";
//		WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
//		return ele;
//	}