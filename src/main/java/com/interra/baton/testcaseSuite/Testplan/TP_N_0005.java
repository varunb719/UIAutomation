package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_N_0005 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that on selection of any of the word list in reference list , word section is populated with specific GUI details.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "TP_N_0005");
		attributeMap.put("SVN_REVISION","230016");	
	}
	public TP_N_0005(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_N_0005",1); 
		//NAVIGATES THROUGH ALL WORD LISTS PRESENT ON THE PAGE
		
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/WordLists");
		
		
		
		Map<String, List<String>> wordlist = new HashMap<String, List<String>>();
		int flag =0;
		String currList = null;
		int title_index = 0;
		int desc_index = 0;
		int no_words_index = 0;
		WebElement webmaster = ElementParser.accessParser().processElementAsForm("MAPPING_TABLE").getElementObj();
		
		for(WebElement e : ElementParser.accessParser().getListOfElements("table", webmaster))
		{
			Table table01 = new Table(e);
			System.out.println("header check "+ table01.isHeaderPresent().toString());
			if (table01.isHeaderPresent()){				
				title_index = table01.getColIdxOfHeader("Name");
				desc_index = table01.getColIdxOfHeader("Description");
				no_words_index = table01.getColIdxOfHeader("# Words");
			}
			else{
				List<String> values = new ArrayList<String>();
				values.add(table01.getCellInstance(0, title_index).getText());
				values.add(table01.getCellInstance(0, desc_index).getText());
				values.add(table01.getCellInstance(0, no_words_index).getText());
				System.out.println(table01.getCellInstance(0, title_index).getText());
				System.out.println(table01.getCellInstance(0, desc_index).getText());
				System.out.println(table01.getCellInstance(0, no_words_index).getText());
				
				wordlist.put(table01.getCellInstance(0, title_index).getText(), values);
				
			}
			
		}
		
		/*
		old loop
		for(WebElement e : ElementParser.accessParser().getListOfElements("a", webmaster))
		*/
		for(String currentKey : wordlist.keySet()){
			currList = wordlist.get(currentKey).get(0); 
//			e = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
			webmaster = ElementParser.accessParser().processElementAsForm("MAPPING_TABLE").getElementObj();
			for(WebElement e: ElementParser.accessParser().getListOfElements("a", webmaster)){
				if(e.getText()!= null && e.getText().equals(currList))
					WebUtility.accessWebUtility().clickElement(e);
			}
			//verification
			
			webmaster =ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
			for(WebElement tdelement : ElementParser.accessParser().getListOfElements("td", webmaster)){
				if(tdelement.getText()!=null && tdelement.getText().equals("Name:")){
					
					for(WebElement we : ElementParser.accessParser().getListOfFollowingSiblingElements(tdelement)){
						flag = 0;
						if(we.getText()!= null && we.getText().equals(wordlist.get(currList).get(0))){
							//succesfullly matched
							flag = 1;
							break;
						}
					}
					if(flag== 0)
						TLM.accessTLM().addReport(" [ MESS | Testcase ] : Value didnt match for name.", 1, "EQ",
								0, 1);
					else
						TLM.accessTLM().addReport(" [ MESS | Testcase ] : Value matched for name. "+ wordlist.get(currList).get(0) , 1, "EQ",
								1, 1);
					
						
				}
				else if(tdelement.getText()!= null && tdelement.getText().equals("Description:")){
					String temp = null;
					marker:
					for(WebElement we : ElementParser.accessParser().getListOfFollowingSiblingElements(tdelement)){
						flag = 0;
						for(WebElement element1 : ElementParser.accessParser().getListOfElements("textarea", we))
						if(element1.getAttribute("value")!= null && element1.getAttribute("value").equals(wordlist.get(currList).get(1))){
							//succesfullly matched
							temp = element1.getAttribute("value").trim();
							flag = 1;
							break marker;
						}
					}
					if(flag== 0)
						TLM.accessTLM().addReport(" [ MESS | Testcase ] : Value didnt match for description. Stored: "+ wordlist.get(currList).get(1)+" on page: "+ temp, 1, "EQ",
								0, 1);
					else
						TLM.accessTLM().addReport(" [ MESS | Testcase ] : Value matched for Description. "+ wordlist.get(currList).get(1) , 1, "EQ",
								1, 1);
					
				}else if(tdelement.getText()!= null && tdelement.getText().equals("Words:")){
					int words = Integer.parseInt(wordlist.get(currList).get(2));
					int wordicons = 0;
					//	delIcon disabledCheckbox
						for(WebElement master : ElementParser.accessParser().getListOfFollowingSiblingElements(tdelement))
						for(WebElement we: ElementParser.accessParser().getListOfElements("div", master) )
							if(we.getAttribute("class")!= null && we.getAttribute("class").equals("delIcon disabledCheckbox"))
								wordicons++;
								
						if (words == wordicons)
							TLM.accessTLM().addReport(" [ MESS | Testcase ] : Value matched for no of words :" + wordicons, 1, "EQ",
									1, 1);
						else
							TLM.accessTLM().addReport(" [ MESS | Testcase ] : Value didnt match for no of words. Icons :" + wordicons+ " in menu " +words , 1, "EQ",
									0, 1);
					
					}
					
				}
				
			
			Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/WordLists");
			
				
			//navigate back to the mster page where all cases are listed
		}//end of master loop navigating through all the links in the page
		
		/*
		System.out.println(wordlist.get("All").get(0).toString() + wordlist.get("All").get(1).toString() + wordlist.get("All").get(2).toString());
		System.out.println(wordlist.get("Most used").get(0).toString() + wordlist.get("Most used").get(1).toString() + wordlist.get("Most used").get(2).toString());
		System.out.println(wordlist.get("Seven dirty words").get(0).toString() + wordlist.get("Seven dirty words").get(1).toString() + wordlist.get("Seven dirty words").get(2).toString());
		*/
	
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | TP_N_0005 ] : Execution initiated for TP_N_0005 ..... ",1); 
     }
}