package com.interra.baton.testcaseSuite.Testplan;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_I_0065 {

	public HashMap<String, String> attributeMap;
	public final void initializeTestcase(){
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Baton shows the warning message if vendor database is missing in the Baton after importing a test plan.");
		attributeMap.put("JIRA_ID", "BTN-33875");
		attributeMap.put("TESTCASE_ID", "TP_I_0065");
		attributeMap.put("SVN_REVISION", "92964");
		attributeMap.put("PRIORITY", "3");
	}
	public TP_I_0065(Browser browser){
		initializeTestcase();
		TLM.accessTLM().setAttributes(attributeMap);
	}

	public final void  executeTestcase() throws XmlRpcException{
		TLM.accessTLM().addReport("[ Report | Execution initiated for Test Case TP_I_0065 ]",1);
		Navigator.navigateTo("Vendor Database");
		//TestplanNew.accessTestplanNew().importVendorCSV("TP_I_0065.csv");
		Testplan.accessTestplan().importTestplan("TP_I_0065.xml");
		Testplan.accessTestplan().openTestplan("TP_I_0065"); 
		TestplanNew.accessTestplanNew().ClickOnSection("Container");
		Testplan.accessTestplan().selectTestplanSection("VAST");
		Testplan.accessTestplan().clickOnCheckName("VendorStatus");
		TestplanNew.accessTestplanNew().setCheckForFeature("VendorStatus");
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
//		/*** Export Test Plan ***/
		ArrayList<String> testplanlist = new ArrayList<>();
		testplanlist.add("TP_I_0065");
//		TestplanNew.accessTestplanNew().clearVendorList();
//		//String dlocation = "C:"+File.separator+"Users"+File.separator+System.getProperty("user.name")+File.separator+"Downloads"+File.separator+"TP_Exports";
		String dlocation = Browser.getBrowserInstance().getDownloadFolderPath();
		File directory = new File(dlocation);
		if (! directory.exists())
    	{	System.out.println("Folder didnt exist but has been created.");
    		directory.mkdir();
    	}else
    		System.out.println("Folder exists.");
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(dlocation);
		/*** exports files in the specific folder  ***/
		Testplan.accessTestplan().exportTestPlan(testplanlist);
		Browser.getBrowserInstance().delay(20);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_I_0065");
		Navigator.navigateTo("TASKS");
		String downloadname = "";
		/*** Fetch name downloaded file and calls extraction on it  ***/
		File dir = new File(dlocation);
		for(File f: dir.listFiles()){
			downloadname = f.getAbsolutePath().replaceFirst("[.][^.]+$", "");
		/*** unzipped  ***/	
		SuiteUtility.accessSuiteUtility().unzip(f.getAbsolutePath(), f.getParent());
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Unzipping done from:" + f.getAbsolutePath()+" to "+f.getParent() , 1);
		}		
		for(String fname : testplanlist)
		{
			File f = new File(downloadname + File.separator + fname + ".xml");
			System.out.println(f.getAbsolutePath());
			if (f.exists()) {
				String testplan_name = downloadname + File.separator + fname + ".xml";
				this.import_TestPlan(testplan_name);
				TLM.accessTLM().addReport("Test Plan Imported ",1);
			}
			else
				TLM.accessTLM().addReport("Test plan is not imported" + fname, 1, "EQ", 0, 1);
		}
		int result = verifyWarningError();
		System.out.println("result == " + result);
		TLM.accessTLM().addReport("[Report| Testcase | TP_I_0065] : Warning message [ WARNING : Vendor database is missing ] is poping up ", 1, "EQ", result, 1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Report | Clean State ]: Execution initiated for TP_I_0065", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_I_0065");
		String dlocation = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(dlocation);
		
	}
	
	/***  List of test case imported to verify  ***/
	public int  verifyWarningError() {
		String message = "WARNING : Vendor database is missing";
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement  elem : ElementParser.accessParser().getListOfElements("span", webelementpop))
		{
			if(elem.getAttribute("data-dojo-attach-point")!= null && elem.getAttribute("data-dojo-attach-point").equals("arrowNode"))
			{	
				Browser.getBrowserInstance().delay(5);
				WebUtility.accessWebUtility().clickElement(elem);
			}	
		}
		int flag = 0;
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement  elem : ElementParser.accessParser().getListOfElements("li", webelementpop)) {
			if(elem.getText()!=null && elem.getText().trim().contains(message)) {
				flag = 1;
				break;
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
		return flag;
	}
	
	/*** Import Test Plan ***/
	public void import_TestPlan(String filePath) {
		String FilePath = filePath;
		System.out.println("The File Path is   "+FilePath);
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
			FilePath=FilePath.replace("/","\\");
		}
		System.out.println("The Value after the Replacing of the Slash "+FilePath);
		Navigator.navigateTo("TASKS");
		Testplan.accessTestplan().gotoTestplanPage();
		Browser.getBrowserInstance().delay(2);
//		WebElement el = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//button[text()='Import']"));
//		/*** Scrolling to Import Button **/
//		JavascriptExecutor js = (JavascriptExecutor)Browser.getBrowserInstance().getDriverInstance();
//		js.executeScript("arguments[0].scrollIntoView();", el);
//		Browser.getBrowserInstance().delay(5);
		Testplan.accessTestplan().selectBasicAction("Import");
		Browser.getBrowserInstance().delay(2);
		WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		List<WebElement> List1 = ElementParser.accessParser().getListOfElements("input", webelementpop);
		for (WebElement Elem :List1){		
				if(null!=Elem.getAttribute("type")&& Elem.getAttribute("type").equals("file") && Elem.getAttribute("name").contains("uploadedFiles")){	
					Elem.sendKeys(FilePath);
					Browser.getBrowserInstance().delay(1);
					break;
				}
			}
		for(WebElement elem :List1){
			if(null!=elem.getAttribute("value") && null !=elem.getAttribute("name")&& elem.getAttribute("name").equals("submitBtn") && elem.getAttribute("value").equals("Import")){
				elem.click();
				break;
			}	
		} 	
	}
}
