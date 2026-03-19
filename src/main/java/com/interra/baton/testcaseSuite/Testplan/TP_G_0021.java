package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class TP_G_0021 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private WebDriver driver;
	private int flag=0;
	private XmlRpcClient AdminBaton;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that a single test plan created for more that one file format with any level prompts error if scheduled files are of different format than test plan.....>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_G_0021");
		attributeMap.put("SVN_REVISION","<72646>");	
	}
	public TP_G_0021(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TreeMap<String,TreeMap<String,TreeMap<String,ArrayList<String>>>> FormatTable= new TreeMap<String,TreeMap<String,TreeMap<String,ArrayList<String>>>>();
		TreeMap<String,TreeMap<String,ArrayList<String>>>  innerMap1= new TreeMap<String,TreeMap<String,ArrayList<String>>>();
		TreeMap<String,ArrayList<String>> innerMap2= new TreeMap<String,ArrayList<String>>();
		ArrayList<String> list=new ArrayList<String>();
		list.add("Combo");
		list.add("Ignore");
		innerMap2.put("If format not supported by Test Plan",list);
		innerMap1.put("Errors", innerMap2);
		FormatTable.put("Common settings", innerMap1);
		Testplan.accessTestplan().verificationsettings(FormatTable);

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
		//Selecting any container format	
		TreeMap<String ,List<String>> Traversalmap = new TreeMap<String,List<String>>();
		List<String>  List01 = new ArrayList<String>();		
		List01.add("MPEG2 Video");		
		Traversalmap.put("Elementary Video Formats",List01);
		List01 = new ArrayList<String>();
		List01.add("MPEG Audio");
		Traversalmap.put("Elementary Audio Formats",List01);		
		List01 = new ArrayList<String>();
		List01.add("DV");
		Traversalmap.put("Containers",List01);
		TreeMap<String ,List<String> > map = new TreeMap<String,List<String> >();
		List<String> innerList = new ArrayList<String>();
		String Node= null;
		List=ElementParser.accessParser().getListOfElements("div",webelementpop);
		
//		for(String Key :Traversalmap.keySet() ){
//			for(WebElement elem:List){
//				if(flag==1 && elem.getAttribute("class")!=null && elem.getAttribute("class").equals("dijitTitlePaneContentOuter")){
//					List<WebElement> List1=ElementParser.accessParser().getListOfElements("tr",elem);
//					for(WebElement tr : List1){														 
//						for(String value : Traversalmap.get(Key)){
//							String fileformat = value.replaceAll("/s+","");
//							if(tr.getAttribute("name")!=null &&  tr.getAttribute("name").equals("MP3Audio")){
//								WebUtility.accessWebUtility().editFormElementForLabel(tr,"MPEG Audio", "CheckBox","ON","Backward");
//
//							}
//							if(tr.getAttribute("name")!=null &&  tr.getAttribute("name").equals(fileformat)){
//								WebUtility.accessWebUtility().editFormElementForLabel(tr,value, "CheckBox","ON","Backward");
//
//							}		
//						}
//
//					}
//				}
				
//				String Xpath = "//div[@class='dijitTitlePaneContentOuter']//table//tr[@name='MPEG Audio']/td/input";
//				WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
//				ele.click();
				
				
				
//				if(elem.getAttribute("aria-pressed")!=null && elem.getAttribute("aria-pressed").equals("true")){
//					flag=0;
//					if(elem.getText().trim().equals(Key)){
//						flag+=1;					
//					}						 
//				}
//			}	
//		}
		
		String Xpath = "//div[@class='dijitTitlePaneContentOuter']//table//tr[@name='MPEG2Video']/td/input";
		WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		ele.click();
		
		 Xpath = "//div[@class='dijitTitlePaneContentOuter']//table//tr[@name='MP3Audio']/td/input";
		WebElement ele1 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		ele1.click();

		Xpath = "//div[@class='dijitTitlePaneContentOuter']//table//tr[@name='DV']/td/input";
		WebElement ele2 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		ele2.click();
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
				elem.sendKeys("TP_G_0021");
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
//		Navigator.navigateTo("TASKS");
		flag=0;
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ "/AAC/Extra/L5_8000.wav","TP_G_0021","null");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		TreeMap<String, TreeMap<String, String>> data1 =MonitorTask.accessMonitorTask().getReportPreviewInfo("L5_8000.wav","File Info");
		if(data1.get("File Info").get("File Name:").contains("L5_8000.wav")  && data1.get("File Info").get("File Format").contains("Unknown")){
			flag+=1;
		}
		for (WebElement elem : ElementParser.accessParser().getListOfElements("img",ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {							
//			if(elem.getAttribute("src")!=null && elem.getAttribute("src").contains("unknown.png")){
			if(elem.getAttribute("src")!=null && elem.getAttribute("src").contains("failure.svg")){
				flag+=1;
				break;
			}}
		TLM.accessTLM().addReport(" [ MESS | Testcase ] :Verify that a single test plan created for more that one file format with any level prompts error if scheduled files are of different format than test plan.",1, "EQ",flag, 2);

	}
	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_G_0021 ..... ",1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_G_0021");
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
