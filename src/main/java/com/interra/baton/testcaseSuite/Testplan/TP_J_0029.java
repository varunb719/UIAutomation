
package com.interra.baton.testcaseSuite.Testplan;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_J_0029 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int rows, cols;
	int flag=0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify the working of - button while providing Audio Program Configuration");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_J_0029");
		attributeMap.put("SVN_REVISION", "77807");
	}
	
	public TP_J_0029(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		WebDriverWait wait = new WebDriverWait((WebDriver) objBrowser.getBrowserInstance().getDriverInstance(), Duration.ofSeconds(5));
		
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_J_0029", 1);
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/VerificationSettings");
		Testplan.accessTestplan().OpenSettingInGlobalTestPlanSetting("Audio settings");

		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Define program configuration", 1);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("4");
		WebElement wb =null;
	//	WebUtility.accessWebUtility().editFormElementForLabelForTestplan(wb, "Define program configuration", "DropDown", "4", "Forward", 1);
//		WebElement dropdown = objBrowser.getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='wipeNode']//td[@nameofnode='AudioProgramConfiguration']//span[@role='option']"));
//		WebUtility.accessWebUtility().clickElement(dropdown);
//		node = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
//		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(node, "Define program configuration", "DropDown", "8", "Forward", 1);
//		Browser.getBrowserInstance().delay(5);
		
		/*******************/
//		this.objBrowser.objTLM.addReport(" [ Report | Testcase ] : Execution initiated for TP_J_0029", 1,"EQ",
//				SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Add Audio Track Layout")
//		, 1 );
		/*******************/
		
		
		
//		wb = objBrowser.getDriverInstance().findElement(By.xpath("//div[@class='dijitPopup dijitMenuPopup']//tr//td[text()='4']"));
//		WebUtility.accessWebUtility().clickElement(wb);
		

		//clicking on add button
		wb= objBrowser.getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='wipeNode']//tr[@nameofnode='AudioProgramConfiguration']//span[@class='dijitReset dijitInline dijitButtonNode']"));
		WebUtility.accessWebUtility().clickElement(wb);
		
		//clicking to open dropdown
		objBrowser.getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='wipeNode']//div[@class='newTrackCell testplanEditorSelectSmall']//span[@role='option']")).click();

		//select value 2
		
		//div[@class='dijitPopup dijitMenuPopup']//tr[contains(@class,'dijitMenuItemFocused')]/td[text()='2']
		//div[@class='dijitPopup dijitMenuPopup']//tr/td[text()='2']
//		wb = objBrowser.getDriverInstance().findElement(By.xpath("//div[@class='dijitPopup dijitMenuPopup']//tr/td[text()='2']"));
//		WebUtility.accessWebUtility().clickElement(wb);
		
		WebElement element = null;
		ArrayList<WebElement> options = (ArrayList<WebElement>) objBrowser.getDriverInstance().findElements(By.xpath("//div[@class='dijitPopup dijitMenuPopup']//tr//td[text()='2']"));
		for(WebElement op : options)
		{	
			try{
			element = wait.until(ExpectedConditions.elementToBeClickable(op));
			element.click();
			System.out.println("Element clicked...");
			break;
			}catch(Exception e)
			{
				System.out.println("E X C E P T I O N" + e.getMessage());
			}
		}
		
		
		
		
		System.out.println("Selected 2");
		
		//clicking on add
		objBrowser.getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='wipeNode']//div[@class='newTrackCell testplanEditorSelectSmall']//span[@class='dijitReset dijitInline dijitButtonNode']")).click();		
		
		
		//clicking to open dropdown
		objBrowser.getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='wipeNode']//div[@class='newTrackCell testplanEditorSelectSmall']//span[@role='option']")).click();
		
		//to add 2
//		wb = objBrowser.getDriverInstance().findElement(By.xpath("//div[@class='dijitPopup dijitMenuPopup']//table//tr//td[text()='2']"));
//		WebUtility.accessWebUtility().clickElement(wb);
		options = (ArrayList<WebElement>) objBrowser.getDriverInstance().findElements(By.xpath("//div[@class='dijitPopup dijitMenuPopup']//tr//td[text()='2']"));
		for(WebElement op : options)
		{	
			try{
			element = wait.until(ExpectedConditions.elementToBeClickable(op));
			element.click();
			System.out.println("Element clicked...");
			break;
			}catch(Exception e)
			{
				System.out.println("E X C E P T I O N" + e.getMessage());
			}
		}
		
		
		

		objBrowser.getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='wipeNode']//div[@class='newTrackCell testplanEditorSelectSmall']//span[@class='dijitReset dijitInline dijitButtonNode']")).click();
		
		
		//to remove 2
		objBrowser.getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='wipeNode']//ul[@class='AudioTrackLayoutGroup']//span[contains(@class,'minusDijitButton')]")).click();

		//to add 1
		objBrowser.getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='wipeNode']//div[@class='newTrackCell testplanEditorSelectSmall']//span[@role='option']")).click();
		wb = objBrowser.getDriverInstance().findElement(By.xpath("//div[@class='dijitPopup dijitMenuPopup']//tr[contains(@class,'dijitMenuItemFocused')]/td[text()='1']"));
		WebUtility.accessWebUtility().clickElement(wb);
		objBrowser.getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='wipeNode']//div[@class='newTrackCell testplanEditorSelectSmall']//span[@class='dijitReset dijitInline dijitButtonNode']")).click();
		
		//to add 1 again
		objBrowser.getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='wipeNode']//div[@class='newTrackCell testplanEditorSelectSmall']//span[@role='option']")).click();
		wb = objBrowser.getDriverInstance().findElement(By.xpath("//div[@class='dijitPopup dijitMenuPopup']//tr/td[text()='1']"));
		WebUtility.accessWebUtility().clickElement(wb);
		objBrowser.getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='wipeNode']//div[@class='newTrackCell testplanEditorSelectSmall']//span[@class='dijitReset dijitInline dijitButtonNode']")).click();
		
		
		
		Browser.getBrowserInstance().delay(3);
		
		/** Verify existence of the values as labels */
		flag=0;
		//AUDIOTRACKLAYOUTGROUP
		wb = ElementParser.accessParser().processElementAsForm("AUDIOTRACKLAYOUTGROUP").getElementObj();
		for(WebElement elem :ElementParser.accessParser().getListOfElements("li", wb))
		{
			if( elem.getText()!= null && (elem.getText().contains("Program of 2 channels:") || elem.getText().contains("Program of 1 channels:") ))
			{
				flag ++;
			}
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TP_J_0029] : VERIFICATION OF SAVED FIELD OPTIONS. " , 1, "EQ", flag, 3);
			
		
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_1282 ..... ", 1);
	}
}