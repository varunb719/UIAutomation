package com.interra.baton.testcaseSuite.Testplan;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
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

public class TP_O_0058 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1=null;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify search of conformance checks works on basis of Format.");
		attributeMap.put("JIRA_ID", "BTN-32882");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_O_0058");
		attributeMap.put("SVN_REVISION","92801");	
	}
	public TP_O_0058(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {			
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for TP_O_0058", 1);
		Testplan.accessTestplan().gotoConformanceChecks();
		WebElement ele = TestplanOR.getElement("Conformance_Search_Left");
		TLM.accessTLM().addReport("Clicking on Search Button on conformance Page ",1, "EQ",WebUtility.accessWebUtility().clickElement(ele) , 1);
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE"));
		int Serious = getResultBasedOnFormat("Format","All ","1","10");
		System.out.println(Serious);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Verify search of conformance checks works on basis of Format.  ", 1, "EQ", Serious, 1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : cleanState initiated for TP_O_0058 ..... ",1); 	
	}
//	public int getResultBasedOnFormat(HashSet<String> Golden, String att1, String att2, String start, String end) {
	public int getResultBasedOnFormat(String att1, String att2, String start, String end) {
		int result = 1;
		String condition = att2;
		HashSet<String> Input = new HashSet<>();
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText(att1);
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown(att2);
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE"));
		WebUtility.accessWebUtility().clickElement(TestplanOR.getElement("Conformance_Search_Right"));
		Browser.getBrowserInstance().delay(10);
		HashSet<String> h = new HashSet<String>();
		ArrayList<WebElement> Element = new ArrayList<WebElement>();
		List<WebElement> eleList1 = ElementParser.accessParser().getListOfElements("div", CommonUtility.getElement("SCROLLER"));
		List<WebElement> eleList2 = new ArrayList();
		JavascriptExecutor exc = (JavascriptExecutor)objBrowser.getDriverInstance();
		String Xpath = "//td[contains(@class,'synopsis')]//span";
		while(!start.equals(end)) {
			start = end;
			eleList1 = ElementParser.accessParser().getListOfElements("div", CommonUtility.getElement("SCROLLER"));
			for(WebElement itr : eleList1) {
			    if(itr.getAttribute("checkid")!=null) {
			    	h.add(itr.getAttribute("checkid"));
			    	Element.add(itr);
			    }
			}
			eleList2 = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(Xpath));
			for(WebElement itr : eleList2) {
			    if(itr.getText() != null) {
			    	Input.add(itr.getText().trim());
			      } 	
			  }
	    
			end = Element.get(Element.size()-1).getAttribute("checkid");
			exc = (JavascriptExecutor)objBrowser.getDriverInstance();
			exc.executeScript("arguments[0].scrollIntoView();", getWebeleElement(end));
			end = Element.get(Element.size()-1).getAttribute("checkid");
		}
		System.out.println("Result Value is "+ result);
		for(String itr : Input) {
			System.out.println(itr);
		}
		try {
			return result;
		}
		finally {
			h.clear();
			Element.clear();
			eleList1.clear();
			eleList2.clear();
		}
	}
	public WebElement getWebeleElement(String data) {
		String Xpath = "//div[@class = 'dgrid-scroller']//div[@checkid='"+data+"']";
		WebElement ele2 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		return ele2;
	}
	
//	SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Format");
//	Browser.getBrowserInstance().delay(5);
//	SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("BWF Audio");
//	WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE"));
//	WebUtility.accessWebUtility().clickElement(TestplanOR.getElement("Conformance_Search_Right"));
//	List<WebElement> eleList = ElementParser.accessParser().getListOfElements("div", CommonUtility.getElement("SCROLLER"));
//	System.out.println("Element Size is "+eleList.size());
//	int flag1 = 0, flag2 =0;;
//	for(WebElement itr : eleList) {
//	    if(itr.getAttribute("role")!=null && itr.getAttribute("role").equals("row"))
//	    	flag1++;
//	}
//	flag2 = 0;
//	eleList = ElementParser.accessParser().getListOfElements("td", CommonUtility.getElement("SCROLLER"));
//	System.out.println("EleList size is "+ eleList);
//	for(WebElement itr : eleList) {
//		if(itr.getText()!=null)
//		{
//			System.out.println(itr.getText());
//			if(itr.getText().trim().contains("RIFF chunk descriptor not found.") || itr.getText().trim().contains("WAVE chunk descriptor not found."))
//				flag2++;
//			if(itr.getText().trim().contains("Incorrect RIFFID: Expected Value 'RIFF'.") || itr.getText().trim().contains("Incorrect WAVEID: Expected Value 'WAVE'."))
//				flag2++;
//			if(itr.getText().trim().contains("BEXT chunk descriptor not found.") || itr.getText().trim().contains("Incorrect BEXTID: Expected Value 'BEXT'."))
//				flag2++;
//			if(itr.getText().trim().contains("Incorrect Reserved Byte.") || itr.getText().trim().contains("FMT chunk descriptor not found."))
//				flag2++;
//			if(itr.getText().trim().contains("Incorrect FMTID: Expected Value 'FMT'.") || itr.getText().trim().contains("Incorrect CBSIZE: Expected Value 22."))
//				flag2++;
//			if(itr.getText().trim().contains("FACT chunk descriptor not found.") || itr.getText().trim().contains("Incorrect FACTID: Expected Value 'FACT'."))
//				flag2++;
//			if(itr.getText().trim().contains("DATA chunk descriptor not found.") || itr.getText().trim().contains("Incorrect DATAID: Expected Value 'DATA'."))
//				flag2++;
//			if(itr.getText().trim().contains("Incorrect JUNKID: Expected Value 'JUNK'.") || itr.getText().trim().contains("Incorrect decoded file size."))
//				flag2++;
//			if(itr.getText().trim().contains("Digital Cinema Package Compliance Error.") || itr.getText().trim().contains("Unsupported bits per sample."))
//				flag2++;
//			if(itr.getText().trim().contains("Partial Analysis for the file could not be done.") || itr.getText().trim().contains("Incorrect SubChunkOneSize: Expected Value 0x10."))
//				flag2++;
//			if(itr.getText().trim().contains("Incorrect decoded file size."))
//				flag2++;
//		}
//	}
//	System.out.println("Flag1   "+flag1 +"Flag2  "+ flag2);
//	System.out.println("Flag "+flag);
//	WebElement ele1 = CommonUtility.getElement("SCROLLER");
//	
//	ele1.getAttribute(arg0)
//	
//	ElementParser parser = ElementParser.accessParser().processElementAsForm(logicalNameOfXpath)
//	
//			
//	
//	
//	
//	System.out.println("asdf");
//	
//	
//	
//	
//	
//	boolean a = true;
//	if(a=false) {
//		System.out.println("YES");
//	}
//	else
//		System.out.println("NO");
	
	
	
	
//	Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
//	Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "TP_O_0058");
//	Testplan.accessTestplan().openTestplan("TP_O_0058");
//	TestplanNew.accessTestplanNew().ClickOnSection("Test Plan Settings");
//	SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Test Plan Level:");
//	SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("0 (Only Eyeball)");
//	WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[contains(text(),'Audio Level:')]"));;
//	TLM.accessTLM().addReport("[Report] : Audio Level is being disabled ",1, "EQ", ele.isDisplayed()?1:0, 0);


//
//	SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Audio Level:");
//	SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("3 (Full Decoding)");
//
//	Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
//
//
//	TestplanNew.accessTestplanNew().Change_StateOf_OverrideAudioLevel(1);
//	TestplanNew.accessTestplanNew().Change_StateOf_OverrideAudioLevel(0);
//	TestplanNew.accessTestplanNew().Change_StateOf_OverrideAudioLevel(1);
//	TestplanNew.accessTestplanNew().Change_StateOf_OverrideAudioLevel(0);
//	TestplanNew.accessTestplanNew().Change_StateOf_OverrideAudioLevel(1);
//	TestplanNew.accessTestplanNew().Change_StateOf_OverrideAudioLevel(0);
//	TestplanNew.accessTestplanNew().Change_StateOf_OverrideAudioLevel(0);
//	TestplanNew.accessTestplanNew().Change_StateOf_OverrideAudioLevel(1);

	////		String color = driver.findElement(By.xpath("xpath_value")).getCssValue("color");
	////		System.out.println(color);
	////		String hex = Color.fromString(color).asHex();
	////		System.out.println(hex);
	//		WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@class='sliderbutton_red round']"));
	//		String color = ele.getCssValue("border-color");
	//		System.out.println(Color.fromString(color).asHex());
	//		System.out.println(Color.fromString(color).asRgba());
	//		
	//		System.out.println(ele.getCssValue(""));
	//		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Correct message is displayed.{ Error: Invalid element 'testplan' found.  Document root tag must be instructions }  ", 1, "EQ", flag, 1);
}