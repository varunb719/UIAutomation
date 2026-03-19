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
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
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
public class TP_G_0020 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private WebDriver driver;
	private XmlRpcClient AdminBaton;
	private int flag=0;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that a single test plan created for more that one file format with any level process all the scheduled files of same format as defined in test plan successfully. .....>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "TP_G_0020");
		attributeMap.put("SVN_REVISION","<72646>");	
	}
	public TP_G_0020(Browser browser) {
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

		Browser.getBrowserInstance().delay(5);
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
		webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		List=ElementParser.accessParser().getListOfElements("div",webelementpop);
		for(String Key :Traversalmap.keySet() ){
			for(WebElement elem:List){
				if(flag==1 && elem.getAttribute("class")!=null && elem.getAttribute("class").equals("dijitTitlePaneContentOuter")){
					List<WebElement> List1=ElementParser.accessParser().getListOfElements("tr",elem);
					for(WebElement tr : List1){							 
						for(String value : Traversalmap.get(Key)){
							String fileformat = value.replaceAll("/s+","");
							if(tr.getAttribute("name")!=null &&  tr.getAttribute("name").equals("MP3Audio")){
								WebUtility.accessWebUtility().editFormElementForLabel(tr,"MPEG Audio", "CheckBox","ON","Backward");

							}
							if(tr.getAttribute("name")!=null &&  tr.getAttribute("name").equals(fileformat)){
								WebUtility.accessWebUtility().editFormElementForLabel(tr,value, "CheckBox","ON","Backward");

							}		
						}

					}
				}

				Browser.getBrowserInstance().delay(5);
				if(elem.getAttribute("aria-pressed")!=null && elem.getAttribute("aria-pressed").equals("true")){
					flag=0;
					if(elem.getText().trim().equals(Key)){
						flag+=1;					
					}						 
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
				elem.sendKeys("Testplan0231");
				TLM.accessTLM().addReport(" [ MESS | Testcase ] : Changing  name of testplan as AVI Test Plan.... ",	 1, "EQ",1, 1);
				flag+=1;
				break;				 
			}
		}
		webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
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
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ "/DVStreams/smpte_dv25.dv","Testplan0231","null");
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ "/MPEG2VideoStreams/2ii/LG/missusa.m2v","Testplan0231","File");
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ "/MP3/13033b03.mp3","Testplan0231","File");	
		ArrayList<String> list = new ArrayList<String>();
		list.add("smpte_dv25.dv");
		list.add("missusa.m2v");
		list.add("13033b03.mp3");
		MonitorTask.accessMonitorTask().waitForTaskFinished(list);
		int flag=0;
		Navigator.navigateTo("TASKS");
		for(String file :list ){
			TreeMap<String, TreeMap<String, String>> data1 =MonitorTask.accessMonitorTask().getReportPreviewInfo(file,"File Info");
			if(data1.get("File Info").get("File Name:").contains(file)  && data1.get("File Info").get("Result").trim().contains("Success")){//before 7.4 label was Result:
				flag+=1;
			}//before 7.4 label was Result:
			if(data1.get("File Info").get("File Name:").contains("missusa.m2v")  && data1.get("File Info").get("Result").contains("Failure")){
				flag+=1;
			}
		}
		TLM.accessTLM().addReport(" [ MESS | Testcase ] : Verify that a single test plan created for more that one file format with any level process all the scheduled files of same format as defined in test plan successfully",1, "EQ",flag, 3);		 
	}
	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_G_0020 ..... ",1); 
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Testplan0231");
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
	}

}
