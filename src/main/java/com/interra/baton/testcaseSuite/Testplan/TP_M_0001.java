package com.interra.baton.testcaseSuite.Testplan;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.Writer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.poi.ss.formula.functions.Na;
import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_M_0001 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that a new item Dictionaries are added in Global settings"+
		"");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "TP_M_0001,TP_M_0002,TP_M_0003,TP_M_0004,,TP_M_0005, TP_M_0008,TP_M_0009");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public TP_M_0001(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_M_0001,TC_TP_1545,TC_TP_1546,TC_TP_1547,,TC_TP_1548,TC_TP_1551, TC_TP_1552", 1);

		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/Dictionaries");
		
		try {
		int valueExist = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText("DICT1545");
		if(valueExist >  0) {
			List<String> name = new ArrayList<String>();
			name.add("DICT1545");
			Testplan.accessTestplan().DeleteDictionary(name);
		}
		}catch(Exception e) {
			System.out.println("Not available DICT 1545");
		}
		
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/Dictionaries");
		int flag =0;
		/**Verify by default blank page is shown on dictionary page **/
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser1.getElementObj();
		for (WebElement Name :  ElementParser.accessParser().getListOfElements("div", wb)) {
			if (Name.getText().equalsIgnoreCase("There are no Dictionaries added to Baton yet")) {
				flag++;
				break;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : By default blank page is shown in Dictionary page",1,"EQ",
				flag, 1);
		/**TP_M_0001 - ENDS **/
		
		
		/**TC_TP_1545 - Starts **/
		int  Name = 0;
		int  words = 0;
		Testplan.accessTestplan().CreateDictionary("DICT1545");
		//Verify the dcitionary added with 0 words
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			Table objTable = new Table(elem);
			words  = objTable.getColIdxOfHeader("# Words");
		    Name = objTable.getColIdxOfHeader("Name"); 
 		    if(words >0 && Name >0 ){
		    	break;
		    }
		}
		flag =0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			Table objTable = new Table(elem);
			System.out.println(objTable.getCellInstance(0, Name).getText());
			System.out.println(objTable.getCellInstance(0, words).getText());
		    if(objTable.getCellInstance(0, Name).getText().equalsIgnoreCase("DICT1545") && objTable.getCellInstance(0, words).getText().equalsIgnoreCase("0") ){
		    	flag++;
		    	break;
		    }
		}
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Verify that no error is reported on creating a new dictionary and by defalut 0 words are shown",1,"EQ",
				flag, 1);
//		
		/**TC_TP_1546, TC_TP_1547, TC_TP_1548 - Starts **/
		List<String> WordsToadd = new ArrayList<String>();
		WordsToadd.add("TESTING");
		WordsToadd.add("ä¸‹é™�ä¸‹é™�");
		WordsToadd.add("abc123$##");
		String list = WordsToadd.toString();
		list = list.replace("[", "");
		list = list.replace("]", "");
		list = list.replace(",", "");
		Testplan.accessTestplan().AddWordsToDictionary("DICT1545",list);
////		    
//		 //Verify  different types of words can be added into dictionary   
		flag=0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("DICT_WORDCONTAINER").getElementObj())) {
			System.out.println(elem.getAttribute("word"));
		    if(elem.getAttribute("class")!=null && elem.getAttribute("class").equals("wordContainer") && (elem.getAttribute("word").equals("TESTING") || elem.getAttribute("word").equals("ä¸‹é™�ä¸‹é™�") || elem.getAttribute("word").equals("abc123$##"))){
		    	flag++;
		    }
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Words like unicode, alpha numeric and simple words can be added to dictionary",1,"EQ",
				flag, 3);
//		
//		/*
//		 * * Confirm Folder */
//		
		String filepath = null;
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
			filepath = "C:"+ File.separator +"Baton" + File.separator+ "testplans" + File.separator+"DICT1545.dict";
		}
		else{
			filepath = "Volumes"+ File.separator +"Baton" + File.separator+ "testplans";
		}
		File newFile = new File(filepath);
		if(newFile.exists()){
			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Dict file exist inside checker server folder", 1, "EQ", 1, 1);
		}else{
			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Dict file exist inside checker server folder.", 1, "EQ", 0, 1);
			return;
		}
		
        FileReader fis = null;
        BufferedReader reader = null;
        List<String> WordsINFile = new ArrayList<String>();
        try {
            fis = new FileReader(filepath);
//            reader = new BufferedReader(new InputStreamReader(fis));
            System.out.println("Reading File line by line using BufferedReader");
            flag= 0;
            
            reader = new BufferedReader(fis);  
            String line = reader.readLine();
            while(line != null){
                System.out.println(line);
                WordsINFile.add(line);
                line = reader.readLine();
            }           
          
        } catch (FileNotFoundException ex) {
        } catch (IOException ex) {
          
        } finally {
            try {
                reader.close();
                fis.close();
            } catch (IOException ex) {
            }
        }
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Check that Created dictionary should be created in Test plan folder in checkerserver folder with .dict extension with all words added on new line", 1,"EQ", WordsINFile.size()== 3?1:0, 1);
		
		    
	}


	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_M_0001,TC_TP_1545,TC_TP_1546,TC_TP_1547,,TC_TP_1548,TC_TP_1552 ..... ", 1);
		List<String> name = new ArrayList<String>();
		name.add("DICT1545");
		Testplan.accessTestplan().DeleteDictionary(name);
	}
	
}
