package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class TP_G_0022 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private WebDriver driver;
	private int flag=0;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that application process only those elementary formats contained in a container format for which user has selected in a test plan.....>");
		attributeMap.put("JIRA_ID", "BTN-28969");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_G_0022");
		attributeMap.put("SVN_REVISION","<72646>");	
	}
	public TP_G_0022(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		 List<WebElement> List = new ArrayList<WebElement>();
		 Testplan.accessTestplan().gotoTestplanPage();
		 // Click on create button
		 Browser.getBrowserInstance().delay(5);
		 ElementParser  elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		 WebElement wb=elementparser.getElementObj();
		 for (WebElement Elem : ElementParser.accessParser().getListOfElements("button", wb)) {
		  if(Elem.getText().equals("Create")){
		 	 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the " +Elem.getText().trim() + " .. ",1, "EQ", WebUtility.accessWebUtility().clickElement(Elem) == 1 ? 1 :0, 1);		 
			 break;
		  }
		 }
		 Browser.getBrowserInstance().delay(5);
			 // Click on Built In Test Plan
		 WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		 List=ElementParser.accessParser().getListOfElements("ALL",webelementpop);
		 for(WebElement elem:List){
			 if(null!=elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("scratchButton")){		 
			 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the " +elem.getText().trim() + " .. ",	 1, "EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);	
			 break;
		  }
		}
		List=ElementParser.accessParser().getListOfElements("input",webelementpop);
		for(WebElement elem:List){
				 if(null!=elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("nextButton")){
					 elem.click();
					 break;
				 }
		}
		 int flag=0;
		 TreeMap<String ,List<String> > map = new TreeMap<String,List<String> >();
		 List<String> innerList = new ArrayList<String>();
		 String Node= null;
		 List=ElementParser.accessParser().getListOfElements("div",webelementpop);
//		 for(WebElement elem:List){
//			 if(flag==1 && elem.getAttribute("class")!=null && elem.getAttribute("class").equals("dijitTitlePaneContentOuter")){
//				 List<WebElement> List1=ElementParser.accessParser().getListOfElements("tr",elem);
//				 for(WebElement tr : List1){
//					 if(tr.getAttribute("name")!=null &&  tr.getAttribute("name").equals("MP4")){
//						 WebUtility.accessWebUtility().editFormElementForLabel(tr,"QuickTime", "CheckBox","ON","Backward");
//						 break;
//					 }				 
//			 }
//			 }
//			 if(elem.getAttribute("aria-pressed")!=null && elem.getAttribute("aria-pressed").equals("true")){
//				 flag=0;
//				if(elem.getText().trim().equals("Containers")){
//					flag+=1;					
//					}
//				 
//			 }
//		 }
		 Testplan.accessTestplan().createTestPlanFromScratchFormatSpecific("MP4");
		 flag=0;
		 webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		 List=ElementParser.accessParser().getListOfElements("td",webelementpop);
		 for(WebElement elem :List ){
				 if(elem.getAttribute("name")!=null && elem.getAttribute("name").equals("MPEG4Part2Video")){
					 List<WebElement> List1=ElementParser.accessParser().getListOfElements("input",elem);
					 if(List1.get(0).isSelected() && List1.get(0).getAttribute("type")!=null && List1.get(0).getAttribute("type").equals("checkbox")){
						 Browser.getBrowserInstance().delay(2); 
						 WebUtility.accessWebUtility().clickElement(List1.get(0));
						 break;
					 }
				 }
			 }
	
	 //click on next button for describe testplan page 
	 webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
	 List=ElementParser.accessParser().getListOfElements("input",webelementpop);
	 for(WebElement elem:List){
		 if(null!=elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("nextButton")){
				 elem.click();
				 break;
			 }
	 }
	 flag=0;
	webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();				
	List=ElementParser.accessParser().getListOfElements("input",webelementpop);
	for(WebElement elem:List){
		 if(null!=elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("tpName")){
				 elem.clear();
				 elem.sendKeys("TP_G_0022");
				 TLM.accessTLM().addReport(" [ MESS | Testcase ] : Changing  name of testplan as AVI Test Plan.... ",	 1, "EQ",1, 1);
				 flag+=1;
				break;				 
			 }
	 }
			
	 List=ElementParser.accessParser().getListOfElements("input",webelementpop);
	 for(WebElement elem:List){
			if(null!=elem.getAttribute("value") && elem.getAttribute("value").equals("Finish")){				
					 TLM.accessTLM().addReport(" [ MESS | Testcase ] : Finish  button is present on the required  page.... ",	 1, "EQ",WebUtility.accessWebUtility().clickElement(elem), 1);
					 break;
				 }
			 }		
    webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
	List=ElementParser.accessParser().getListOfElements("input",webelementpop);
	 for(WebElement elem:List){
		 if(null!=elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("cancelButton") && elem.getAttribute("value").equals("Stay On This Page")){				
			 TLM.accessTLM().addReport(" [ MESS | Testcase ] : Take me to Testplan editor.. ",	 1, "EQ",WebUtility.accessWebUtility().clickElement(elem), 1);
			 break;
		 }
	 }	  		
	/******************** Open TestPlan *************************/
	Testplan.accessTestplan().openTestplan("TP_G_0022");
	Browser.getBrowserInstance().delay(5);
	Testplan.accessTestplan().selectTestplanSection("AAC Audio");
	/*******************  Changes in Check *******************/
	HashMap<String, ArrayList<String>> map4 = new HashMap<String, ArrayList<String>>();
	ArrayList<String> value4 = new ArrayList<String>();
	value4.add("Check");
	map4.put("Header Type", value4);
	Testplan.accessTestplan().selectFeturesLogAndCheck(map4);
	/** Save Changes */
	ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_BOTTOM_BUTTON");
	WebElement sec = sectionparser.getElementObj();
	List<WebElement> List2 = ElementParser.accessParser().getListOfElements("input", sec);
	for(WebElement elem : List2){
		try{
			if(elem.getAttribute("value").equalsIgnoreCase("Save Changes")){
				elem.click();
				break;
				}
			}catch(Exception e){}
		}
	Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ "/MP4Streams/Shakira.mp4","TP_G_0022","null");
	//RestApiCaller.accessRestApiCaller().
	MonitorTask.accessMonitorTask().waitForTaskFinished();
	Browser.getBrowserInstance().delay(5);
	flag=0;
	Map<String, ArrayList<String>> data = VerificationReport.accessVerificationReport().openVRInNewWindow("Shakira.mp4");
	VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
	HashMap<String,HashMap<String,HashMap<String,String>>> ResultMap= VerificationReport.accessVerificationReport().getAllErrors();
	if(ResultMap.get("AAC Audio (ID=2)").get("1").get("synopsis").contains("The check specified on the Header Type of the AAC audio failed.")){
		flag+=1;
	}
	if(ResultMap.get("MPEG4 Video (ID=1)").isEmpty()){
		flag+=1;	
	}
	TLM.accessTLM().addReport(" [ MESS | Testcase ] : Verified  that application process only those elementary formats contained in a container format for which user has selected in a test plan",1, "EQ",flag==2?1:0, 1);
	VerificationReport.accessVerificationReport().closeVRInNewWindow(data);
	}
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_G_0022 ..... ",1); 
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_G_0022");
		
	  }
	  
}
