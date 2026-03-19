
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
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_J_0033 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int rows, cols;
	int flag=0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify the option in Define new logical program with: is updated correctly.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_J_0033");
		attributeMap.put("SVN_REVISION", "77807");
	}
	
	public TP_J_0033(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		String content = null;
		WebDriverWait wait = new WebDriverWait((WebDriver) objBrowser.getBrowserInstance().getDriverInstance(), Duration.ofSeconds(3));
		
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_J_0033", 1);
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/VerificationSettings");
		Testplan.accessTestplan().OpenSettingInGlobalTestPlanSetting("Audio settings");

		WebElement wb =null;
		//WebUtility.accessWebUtility().editFormElementForLabelForTestplan(wb, "Define program configuration", "DropDown", "4", "Forward", 1);
		WebElement dropdown = objBrowser.getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='wipeNode']//td[@nameofnode='AudioProgramConfiguration']//span[@role='option']"));
		WebUtility.accessWebUtility().clickElement(dropdown);
		
		wb = objBrowser.getDriverInstance().findElement(By.xpath("//div[@class='dijitPopup dijitMenuPopup']//tr//td[text()='8']"));
		WebUtility.accessWebUtility().clickElement(wb);
		
		//clicking on add button
		wb= objBrowser.getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='wipeNode']//tr[@nameofnode='AudioProgramConfiguration']//span[contains(@class,'plusDijitButton')]"));
		WebUtility.accessWebUtility().clickElement(wb);
		
		
		//clicking to open dropdown
		objBrowser.getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='wipeNode']//div[@class='newTrackCell testplanEditorSelectSmall']//span[@role='option']")).click();
		WebElement element = null;
		//select value 2
		ArrayList<WebElement> options = (ArrayList<WebElement>) objBrowser.getDriverInstance().findElements(By.xpath("//div[@class='dijitPopup dijitMenuPopup']//tr//td[text()='6']"));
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
		
		//System.out.println("<> 8 Tracks selected <>");			
		objBrowser.getDriverInstance().findElement(By.xpath("//ul[@dojoattachpoint='trackList']//span[contains(@class,'plusDijitButton')]")).click();
		
		Browser.getBrowserInstance().delay(2);
		
		objBrowser.getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='wipeNode']//div[@class='newTrackCell testplanEditorSelectSmall']//span[@role='option']")).click();
		
		options = (ArrayList<WebElement>) objBrowser.getDriverInstance().findElements(By.xpath("//div[@class='dijitPopup dijitMenuPopup']"));
		for(WebElement op : options)
		{	
			try{
			element = wait.until(ExpectedConditions.elementToBeClickable(op));
			content = element.getText();
			
			System.out.println("CONTENT : " + content);
			break;
			}catch(Exception e)
			{
				System.out.println("Exception occured in clicking 2nd time" + e.getMessage());
			}
		}
		
		flag =0;
		
		if(content.contains("3") || content.contains("4") || content.contains("5") || content.contains("6") || !content.contains("2") || !content.contains("1"))
			flag =1;
		
		TLM.accessTLM().addReport(" [ REPORT | TP_J_0033] : Verification of languages. " , 1, "EQ", flag, 0);
		
		
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0033 ..... ", 1);
	}
}