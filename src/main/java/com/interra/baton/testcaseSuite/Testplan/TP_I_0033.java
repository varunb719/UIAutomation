
package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_I_0033 {

	private static final String ActionName = null;
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that user is able to import the zip of multiple testplans (which has one long name testplan, unicode name testplan, inactive after import, warning after import and not supported testplan like (taskreport.xml, .lic) should be present)");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "TP_I_0033");
		attributeMap.put("SVN_REVISION","230016");	
	}
	public TP_I_0033(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_I_0033",1);
		
		this.objBrowser.setAPIStepMark(1);
		TestplanNew.accessTestplanNew().importTestplan("TestPlans_ZIP" +File.separator + "AssortedTP.zip");
		Browser.getBrowserInstance().delay(20);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		//List of test case imported to verify
		ArrayList<String> messages = new ArrayList<String>();
		messages.add("aaaaaaaaaaaaaaaaabbbbbbbbbbbbbbbccccccccccccccdddddddddddddddddeeeeeeeeeeeeeeef has been imported successfully.");
		messages.add("Invalid extension for interrad in AssortedTP.zip. Valid extension for the test plan file is .xml or .tpml.");
		messages.add("Schema not found for Item: AudibleTimeCodeTrack");
		messages.add("호뮻호뮻 has been imported successfully.");
		messages.add("Section criteria has been removed as unsupported container: ASFFile found in crietia: ASF, section: Common(ContainerEncoding).");
		
		
		StringBuilder buffer = new StringBuilder();
		JavascriptExecutor js = (JavascriptExecutor) Browser.getBrowserInstance().getDriverInstance();
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();

		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", webelementpop)) {
		    if ("arrowNode".equals(elem.getAttribute("data-dojo-attach-point"))) {
		        js.executeScript("arguments[0].scrollIntoView();", elem);
		        
		        Browser.getBrowserInstance().delay(5);
		        WebUtility.accessWebUtility().clickElement(elem);
		        
		        // Append the text after clicking
		        buffer.append(SuiteUtility.accessSuiteUtility().getBatonPopup().getText()).append("\n");
		        
		    }    
		}

		// Convert StringBuilder to String if needed
		String result = buffer.toString();


		String popuptext = buffer.toString().trim();
		System.out.println("POPUPTEXT \n" + popuptext);

		for (String msg : messages) {
		    if (popuptext.contains(msg)) {
		        TLM.accessTLM().addReport("[ REPORT | Testcase ] : Message verified on Baton popup. MSG: " + msg, 1, "EQ", 1, 1);
		    } else {
		        TLM.accessTLM().addReport("[ REPORT | Testcase ] : Message couldn't be verified on Baton popup. MSG: " + msg, 1, "EQ", 0, 1);
		    }
		}
		webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		List<WebElement> List1 = ElementParser.accessParser().getListOfElements("span", webelementpop);
		for (WebElement Elem1 :List1){	
			if(null!=Elem1.getAttribute("title")&&Elem1.getAttribute("title").equals("Cancel")){
				System.out.println(Elem1.getText());
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Closing Pop up for Import testplan",1, "EQ",WebUtility.accessWebUtility().clickElement(Elem1) == 1 ? 1 : 0,1);
				break;
			}
		}
			
			
			
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | TP_I_0033 ] : Clean state execution initiated for TP_I_0033. Removing imported test plans. ",1); 
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("aaaaaaaaaaaaaaaaabbbbbbbbbbbbbbbccccccccccccccdddddddddddddddddeeeeeeeeeeeeeeef");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("10gb_turner.wav__7.5_btn20966_audioquality_nielsenwatermark__tc1");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("WarningTP_new");
		ArrayList<String> array = new ArrayList<String>();
		array.add("호뮻호뮻");
		Testplan.accessTestplan().deleteTestplan(array,"OK");	
	  
		
	  }
}