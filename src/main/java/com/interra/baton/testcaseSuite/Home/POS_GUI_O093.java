package com.interra.baton.testcaseSuite.Home;
import java.util.HashMap;
import java.util.List;
import org.apache.xmlrpc.XmlRpcException;
import org.junit.runners.Suite;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_O093 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that under General Settings new preference has been added 'Select banner color' and user is able to select any color");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_O093, POS_GUI_O94 , POS_GUI_O95");
		attributeMap.put("SVN_REVISION","73964");	
	}
	public POS_GUI_O093 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}
/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_O093",	1);
		Home.accessHome().clickDropdown("My Preferences");
		Browser.getBrowserInstance().delay(2);
		WebElement batonPopup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		Browser.getBrowserInstance().delay(2);
		List<WebElement> list1 = ElementParser.accessParser().getListOfElements("a", batonPopup);
		for (WebElement wb : list1) {
			if (null != wb.getAttribute("class")
					&& wb.getAttribute("class").equals("testplanBtnEnabled") && wb.getText().contains("Edit")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Edit Button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(wb), 1);
				try {
					wb.click();
				} catch (Exception e) {
				}
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		
		Browser.getBrowserInstance().delay(2);
		WebElement ele1 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@role = 'dialog']//div[@name = '#098693']"));
		ele1.click();	
		WebElement ele2 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@role = 'dialog']//div[@name = '#B25065']"));
		ele2.click();
		WebUtility.accessWebUtility().selectPopupFormButton(batonPopup, "Save");
		Browser.getBrowserInstance().delay(7);
//		List<WebElement> elementlist = SuiteUtility.accessSuiteUtility().getBatonPopup().findElements(By.xpath("//span[@class = 'dijitDialogCloseIcon' and @role = 'button']"));
//		for(WebElement element : elementlist){
//			if(element.isDisplayed()){
//				WebUtility.accessWebUtility().clickElement(element);
//			}
//			
//		}
		SuiteUtility.accessSuiteUtility().CloseBatonPopupNewWithName("User Preferences");
		Browser.getBrowserInstance().delay(5);
		WebElement elm = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@id='header']"));		
//		elm.click();
//        String text =  elm.getCssValue("background-color");
//		System.out.println("TEXT GOT IS ::: " + text);
//        String[] numbers = text.replace("rgba(", "").replace(")", "").split(",");
//		int r = Integer.parseInt(numbers[0].trim());
//		int g = Integer.parseInt(numbers[1].trim());
//		int b = Integer.parseInt(numbers[2].trim());
//		String hex = "#" + Integer.toHexString(r) + Integer.toHexString(g) + Integer.toHexString(b);
//		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Color : "+hex, 1);
//		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : That under General Settings new preference has been added 'Select banner color' and user is able to select any color",1,"EQ", hex.equals("#b25065") ? 1 : 0, 1);
		String text = elm.getAttribute("style");
		System.out.println(text);
		System.out.println(text.indexOf("rgb(178, 80, 101)"));
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : That under General Settings new preference has been added 'Select banner color' and user is able to select any color",1,"EQ",text.contains("background-image: url(\"/resource/image/base/general/banner/header_B25065.png\");")?1:0,1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_O093",1); 
     }
}