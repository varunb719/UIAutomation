package com.interra.baton.testcaseSuite.Testplan;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_O_0064 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1=null;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify working of \"Edit Severity\" button in Search page.");
		attributeMap.put("JIRA_ID", "BTN-32882");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_O_0064");
		attributeMap.put("SVN_REVISION","92801");	
	}
	public TP_O_0064(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {			
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for TP_O_0064", 1);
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
		/*** Changing the severity of check from Serious to Fatal ***/
		change_Severity("Fatal",list);
		int result = veriry_Severity("Fatal",list);
	    TLM.accessTLM().addReport("Severity is being changed from Serious to Fatal", 1, "EQ", result, 5);
	    /*** Changing the severity of check from Fatal  to Warning ***/
	    result = 0;
	    change_Severity("Warning",list);
	    result = veriry_Severity("Warning",list);
	    TLM.accessTLM().addReport("Severity is being changed from Fatal to Warning", 1, "EQ", result, 5);
	    /*** Changing the severity of check from Warning to Serious***/
	    result = 0;
	    change_Severity("Serious",list);
	    result = veriry_Severity("Serious",list);
	    TLM.accessTLM().addReport("Severity is being changed from Fatal to Serious", 1, "EQ", result, 5);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : cleanState initiated for TP_O_0064 ..... ",1); 	
	}

	/*** This method is used to change status from Enable to Disable and vice versa ***/
	public void change_Severity(String status, List<String>List) {
		
		for(String itr : List) {
			/*** get check present or not ***/
			getState(itr);
			/*** Set check Id ***/ 
			setCheck_Id(itr);
			Browser.getBrowserInstance().delay(4);
			/*** Click on Edit Severity Button ***/
			Click_On_Bottom_Button("Edit Severity");
			Browser.getBrowserInstance().delay(4);
			/*** Choose Severity ***/
			SuiteUtility.accessSuiteUtility().expandDropdownAfterText(itr);
			Browser.getBrowserInstance().delay(5);
			SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown(status);
			Browser.getBrowserInstance().delay(5);
			Click_On_Bottom_Button("Save");
		}
		
		
 
	
//		String flag = null;
//		int result = 0;
//		if(status.contains("Enable"))
//			flag = "True.png";
//		else
//			flag = "False.png";
//		for(String itr : List ) {
//			if(/**getCheck_Id(itr)==1 && **/ getState(flag,itr)==1) {
//				setCheck_Id(itr);
//				clickOnEnable_Disable_Button("Disable");
//				result++;
//			}
//		}
//		return result;
	}
	
	/*** This method is used to verify succuessful changed ***/
	public int veriry_Severity(String severity, List<String> Lis) {
		int flag = 0;
		String Xpath = null;
		WebElement ele2 = null;
		for(String itr : Lis) {
			getState(itr);
			Browser.getBrowserInstance().delay(5);
			Xpath = "//div[@checkid='"+itr+"']//span[contains(text(),'"+severity+"')]";
			ele2 = getWebelElement(Xpath);
			if(ele2.isDisplayed())
				flag++;
		}
		return flag;
	}
	
	/*** This method is used to return a Webelement of a given xpath ***/
	public WebElement getWebelElement(String Xpath) {
		return Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
	}
	/*** This method is used to get check whether it is avialable or not ***/
	public int getCheck_Id(String check) {
		String Xpath = "//span[contains(text(),"+check+")]";
		WebElement ele1 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		return ele1.isDisplayed() ?1:0;
	}

	/*** This method is used to get state of a check whether it is enable or disable ***/
	public void getState(String checkId) {
		WebUtility.accessWebUtility().setElementText(SuiteUtility.accessSuiteUtility().getInputElementAfterText("Check Id"),checkId);
		WebUtility.accessWebUtility().clickElement(TestplanOR.getElement("Conformance_Search_Right"));
		TLM.accessTLM().addReport("Check is found", 1, "EQ",getCheck_Id(checkId),1);
//		String Xpath = "//img[@checkid='"+checkId+"']";
//		WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
//		if(!ele.getAttribute("src").contains(State))
//			return 1;
//		else return 0;

	}
	
	/*** This method is used to Click on Edit Severity Button  ***/
	public void Click_On_Bottom_Button(String button) {
//		String Xpath = "//span[contains(text(),'"+button+"')]";
		String Xpath = "//div[contains(text(),'"+button+"')]";
		WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		TLM.accessTLM().addReport("clicking on "+button+" Button ",1, "EQ",WebUtility.accessWebUtility().clickElement(ele), 1);
	}
	
	/*** This method is used to select checkbox before any Check ***/
	public int setCheck_Id(String checkID) {
		return WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText(checkID));
	}
	
//	/*** This method is used to Click on Enable and Disable Button ***/
//	public int clickOnEnable_Disable_Button(String Button) {
//		String Xpath = null;
//		WebElement ele = null;
//		if(Button.contains("Enable")) {
//			Xpath = "//span[@data-dojo-attach-point='enableBtnDom']";
//		}
//		else{
//			Xpath = "//span[@class='arrowicon']";
//			ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
//			TLM.accessTLM().addReport("Clicing on Arrow Button : ", 1, "EQ", WebUtility.accessWebUtility().clickElement(ele), 1);
//			Xpath = "//a[contains(text(),'"+Button+"')]";
//		}
//		ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
//		return WebUtility.accessWebUtility().clickElement(ele);
//	}

	/*** This method is used to verify whether changes is successuf or not ***/
//	public int verify_Changes(String status, List<String>list) {
//		int result = 0;
//		for(String itr: list) {
//			if(getState(status, itr)==1) {
//				setCheck_Id(itr);
//				result++;
//				clickOnEnable_Disable_Button("Enable");
//			}
//		}
//		return result;
//	}
}
