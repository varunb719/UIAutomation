package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_N_0017 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Error msg for wrong type"
				+ "Erroe msg for size"
				+ "Eror msg for duplicate words.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_N_0017, TP_N_0018, TP_N_0035");
		attributeMap.put("SVN_REVISION","230016");	
	}
	public TP_N_0017(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_N_0017, TP_N_0018, TP_N_0035",1);
				
		
		/****************************************************************************************************/
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/WordLists");
		Browser.getBrowserInstance().delay(3);
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser1.getElementObj();
		List<WebElement> SettingName = ElementParser.accessParser().getListOfElements("a", wb);
		for (WebElement Name : SettingName) {
			if (Name.getText().equals("All")) {
				WebUtility.accessWebUtility().clickElement(Name);
				break;
			}
		}
		
		Browser.getBrowserInstance().delay(2);
		
		 elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL");
		 wb = elementparser1.getElementObj();
		 SettingName.clear();
		 SettingName = ElementParser.accessParser().getListOfElements("button", wb);
		 //Click on Edit Button
		for (WebElement Name : SettingName) {
			if (Name.getAttribute("data-dojo-attach-point")!=null && Name.getAttribute("data-dojo-attach-point").equals("edit")) {
				WebUtility.accessWebUtility().clickElement(Name);
				break;
			}
		}
		//Click on Add button
		for (WebElement Name : SettingName) {
			if (Name.getAttribute("data-dojo-attach-point")!=null && Name.getAttribute("data-dojo-attach-point").equals("add")) {
				WebUtility.accessWebUtility().clickElement(Name);
				break;
			}
		}
//		
		
		
		
//		int flag =0;
		
//		String file = System.getProperty("user.dir") + File.separator+ "src"+File.separator + "com"+File.separator + "interra"+File.separator + "baton_automation";
		String file = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "batonDump"+File.separator + "WordList" + File.separator + "abc.mp3";
	
		System.out.println("file>" + file);
	
		TLM.accessTLM().addReport(" [ REPORT | Testplan ] : Option using file selected. ",1);
			WebElement wb1 = ElementParser.accessParser().processElementAsForm("TUNDRA").getElementObj();
			outer:
			for(WebElement tun : ElementParser.accessParser().getListOfChildElements(wb1)){
				if(tun.getAttribute("class") != null){
				}
				if(tun.getAttribute("class").contains("dijitDialog dlgMsgBox")){
					for(WebElement elem : ElementParser.accessParser().getListOfElements("input", tun)){
						if(elem.getAttribute("data-dojo-attach-point") != null && elem.getAttribute("data-dojo-attach-point").equals("fileRadio") && elem.isDisplayed()){
							elem.click();
							System.out.println("Clicked on the radio button.");
							break;
						}
					}
					for (WebElement Name : ElementParser.accessParser().getListOfElements("input", tun)) {
						if(Name.getAttribute("type")!=null && Name.getAttribute("type").equals("file")){
							Name.sendKeys(file);
							System.out.println("send keys done for the file upload");
							break;
						}
					}
					for(WebElement elem : ElementParser.accessParser().getListOfElements("a", tun)){
						if(elem.getText().equals("Add")){
							Browser.getBrowserInstance().delay(3);
							elem.click();
							System.out.println("Clicked on the add button.");
							break outer;
						}
					}
				}
			}
		
		String msg =  Browser.getBrowserInstance().getDriverInstance().getPageSource();
		
		//verify that message is recieved for non txt file
		if(SuiteUtility.accessSuiteUtility().verifyToastContent("Only text(.txt) files are supported.")==1)
		{	
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Message for file type verified on screen.", 1, "EQ", 1, 1);
		}else
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Message for file type couldnt be verified on screen." , 1, "EQ", 0, 1);
	
		
		//close
		SuiteUtility.accessSuiteUtility().closeBatonPopup();
		//click add
		for (WebElement Name : SettingName) {
			if (Name.getAttribute("data-dojo-attach-point")!=null && Name.getAttribute("data-dojo-attach-point").equals("add")) {
				WebUtility.accessWebUtility().clickElement(Name);
				break;
			}
		}
		
		file =SuiteUtility.accessSuiteUtility().getLocalDumpPath()+File.separator + "batonDump"+File.separator + "WordList" + File.separator + "bigfile.txt";
		wb1 = ElementParser.accessParser().processElementAsForm("TUNDRA").getElementObj();		
		outer2:
		for(WebElement tun : ElementParser.accessParser().getListOfChildElements(wb1)){
			if(tun.getAttribute("class") != null){
			}
			if(tun.getAttribute("class").contains("dijitDialog dlgMsgBox")){
				for(WebElement elem : ElementParser.accessParser().getListOfElements("input", tun)){
					if(elem.getAttribute("data-dojo-attach-point") != null && elem.getAttribute("data-dojo-attach-point").equals("fileRadio") && elem.isDisplayed()){
						elem.click();
						System.out.println("Clicked on the radio button.");
						break;
					}
				}
				for (WebElement Name : ElementParser.accessParser().getListOfElements("input", tun)) {
					if(Name.getAttribute("type")!=null && Name.getAttribute("type").equals("file")){
						Name.sendKeys(file);
						System.out.println("send keys done for the file upload");
						break;
					}
				}
				for(WebElement elem : ElementParser.accessParser().getListOfElements("a", tun)){
					if(elem.getText().equals("Add")){
						Browser.getBrowserInstance().delay(3);
						elem.click();
						System.out.println("Clicked on the add button.");
						break outer2;
					}
				}
			}
		}
		msg =  Browser.getBrowserInstance().getDriverInstance().getPageSource();
		//verify that message is recieved for file greater than 1000kb
		if(SuiteUtility.accessSuiteUtility().verifyToastContent("File is too big.")==1)
		{	
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Message for file size published verified on screen.", 1, "EQ", 1, 1);
		}else
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Message for file size couldnt be verified on screen. ", 1, "EQ", 0, 1);
	
		
		
		//close
				SuiteUtility.accessSuiteUtility().closeBatonPopup();
				//click add
//				for (WebElement Name : SettingName) {
//					if (Name.getAttribute("data-dojo-attach-point")!=null && Name.getAttribute("data-dojo-attach-point").equals("add")) {
//						WebUtility.accessWebUtility().clickElement(Name);
//						break;
//					}
//				}
				
				
				
				
		file =SuiteUtility.accessSuiteUtility().getLocalDumpPath() +File.separator + "batonDump"+File.separator + "WordList" + File.separator + "usedwords.txt";
	
		//Word(s) already in list: dyke fag. Remaining words added
//		wb1 = ElementParser.accessParser().processElementAsForm("TUNDRA").getElementObj();
//				
//				outer2:
//				for(WebElement tun : ElementParser.accessParser().getListOfChildElements(wb1)){
//					if(tun.getAttribute("class") != null){
//					}
//					if(tun.getAttribute("class").contains("dijitDialog dlgMsgBox")){
//						for(WebElement elem : ElementParser.accessParser().getListOfElements("input", tun)){
//							if(elem.getAttribute("data-dojo-attach-point") != null && elem.getAttribute("data-dojo-attach-point").equals("fileRadio") && elem.isDisplayed()){
//								elem.click();
//								System.out.println("Clicked on the radio button.");
//								break;
//							}
//						}
//						for (WebElement Name : ElementParser.accessParser().getListOfElements("input", tun)) {
//							if(Name.getAttribute("type")!=null && Name.getAttribute("type").equals("file")){
//								Name.sendKeys(file);
//								System.out.println("send keys done for the file upload");
//								break;
//							}
//						}
//						for(WebElement elem : ElementParser.accessParser().getListOfElements("a", tun)){
//							if(elem.getText().equals("Add")){
//								Browser.getBrowserInstance().delay(3);
//								elem.click();
//								System.out.println("Clicked on the add button.");
//								break outer2;
//							}
//						}
//					}
//				}

		
//		Browser.getBrowserInstance().delay(1);
		

		Browser.getBrowserInstance().setAPIStepMark(1);
		TestplanNew.accessTestplanNew().addWordsToWordList("All", " ", "file", file);		
		if(SuiteUtility.accessSuiteUtility().verifyToastContent("Word(s) already in list: dyke fag")==1)
		{	
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Message for duplicate words verified on screen.", 1, "EQ", 1, 1);
		}else
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Message for duplicate words couldnt be verified on screen.", 1, "EQ", 0, 1);
	

		
	
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | TP_N_0017 ] : Execution initiated for TP_N_0017, TP_N_0018, TP_N_0035 ",1); 
     }
	  public String getBatonSitePath() {
			String path = null;
			if(new File("C:/batonSites").exists()){
				return "C:/batonSites";
				
			}
			
			if(new File("D:/batonSites").exists()){
				return "D:/batonSites";
				
			}
			return null;
		}
}