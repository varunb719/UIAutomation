
package com.interra.baton.testcaseSuite.Testplan;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_A_0261 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Duration can be Specified in Seconds Also in Combinations check");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_0261, TP_A_0262, TP_A_0263");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_A_0261(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}


	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		// Calling importing and copy testplan Api
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0261, TP_A_0586", 1);
		/******** Go to testplan page. ***********/
		Testplan.accessTestplan().RemoveAndImportTestPlan("Global Test Plan");
		Browser.getBrowserInstance().delay(3);
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_A_0261");
		Testplan.accessTestplan().openTestplan("TP_A_0261");
		Testplan.accessTestplan().selectTestplanSection("Combination of Quality Checks");
		
		Testplan.accessTestplan().CreateCombinationsOfChecks("Freeze Frames","Silence");
			
		/********editing the value in the duration field ***********/
		 elementparser1 = ElementParser.accessParser().processElementAsForm("COMBNATIONCHECKPANE");
		 wb = elementparser1.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("COMBNATIONCHECKPANE").getElementObj())) {
			if (elem.getAttribute("name")!=null && elem.getAttribute("name").equals("CombinationDuration")) {
				elem.clear();
				elem.sendKeys("200");
				elem.click();
				break;
			}
		}
		
		 WebUtility.accessWebUtility().editFormElementForLabelForTestplan(wb, "Silence", "DropDown", "min", "Forward", 2);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		Browser.getBrowserInstance().delay(3);
//		String ValueToCheck = "<item check=\"true\" index=\"0\" label=\"Freeze Frames_Silence\" level=\"3\" name=\"Freeze Frames_Silence\" severity=\"Serious\"><component check=\"true\" label=\"Combination Duration\" name=\"CombinationDuration\" originalRestriction=\"v &gt; 200m\" restriction=\"v &gt; 12000000\" type=\"extended_duration\"/>";
		String ItemText = "<item check=\"true\" index=\"0\" label=\"Freeze Frames_Silence\" level=\"3\" name=\"Freeze Frames_Silence\" severity=\"Serious\">";
		String componentText1 = "<component check=\"false\" name=\"AudioProgramId\" type=\"integer\" label=\"Audio Program Id\" primary=\"false\" restriction=\"\"/>";
		String componentText2 = "<component check=\"false\" name=\"AudioTrackId\" type=\"integer\" label=\"Audio Track Id\" primary=\"false\" restriction=\"\"/>";
		String componentText3 = "<component check=\"true\" name=\"CombinationDuration\" type=\"extended_duration\" label=\"Combination Duration\"";
		int passed = this.VerifyValuesInXML("TP_A_0261", ItemText, componentText1, componentText2, componentText3);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Combination check Value should get saved and should reflect in XML ", 1,
				"EQ", passed, 4);
		
		
		/************************
		TP_A_0586
		 ************************/
		
		/********editing the value in the duration field ***********/
		 elementparser1 = ElementParser.accessParser().processElementAsForm("COMBNATIONCHECKPANE");
		 wb = elementparser1.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("COMBNATIONCHECKPANE").getElementObj())) {
			if (elem.getAttribute("name")!=null && elem.getAttribute("name").equals("CombinationDuration")) {
				elem.clear();
				elem.sendKeys("2");
				elem.click();
				break;
			}
		}
		
		 WebUtility.accessWebUtility().editFormElementForLabelForTestplan(wb, "Silence", "DropDown", "hr", "Forward", 2);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		Browser.getBrowserInstance().delay(3);
		String itemCheck = "<item check=\"true\" index=\"0\" label=\"Freeze Frames_Silence\" level=\"3\" name=\"Freeze Frames_Silence\" severity=\"Serious\">";
		String componentCheck1 = "<component check=\"false\" name=\"AudioProgramId\" type=\"integer\" label=\"Audio Program Id\" primary=\"false\" restriction=\"\"/>";
		String componentCheck2 = "<component check=\"false\" name=\"AudioTrackId\" type=\"integer\" label=\"Audio Track Id\" primary=\"false\" restriction=\"\"/>";
		String componentCheck3 = "<component check=\"true\" name=\"CombinationDuration\" type=\"extended_duration\" label=\"Combination Duration\" restriction=\"v &gt; 7200000\" originalRestriction=\"v &gt; 2h\"/>";
		//String componentCheck3 = "<component check=\"true\" label=\"Combination Duration\" name=\"CombinationDuration\" originalRestriction=\"v &gt; 2h\" restriction=\"v &gt; 7200000\" type=\"extended_duration\"/>";
//		 ValueToCheck = "<item check=\"true\" index=\"0\" label=\"Freeze Frames_Silence\" level=\"3\" name=\"Freeze Frames_Silence\" severity=\"Serious\"><component check=\"true\" label=\"Combination Duration\" name=\"CombinationDuration\" originalRestriction=\"v &gt; 2h\" restriction=\"v &gt; 7200000\" type=\"extended_duration\"/>";
		 passed = this.VerifyValuesInXML("TP_A_0261", itemCheck, componentCheck1, componentCheck2, componentCheck3);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Combination check Value should get saved and should reflect in XML when value saved is 2 hr.", 1,
				"EQ", passed, 4);
		
		
		/************************
		TP_A_0587
		 ************************/
		
		/********editing the value in the duration field ***********/
		 elementparser1 = ElementParser.accessParser().processElementAsForm("COMBNATIONCHECKPANE");
		 wb = elementparser1.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("COMBNATIONCHECKPANE").getElementObj())) {
			if (elem.getAttribute("name")!=null && elem.getAttribute("name").equals("CombinationDuration")) {
				elem.clear();
				elem.sendKeys("00:34:02:879");
				elem.click();
				break;
			}
		}
		
		 WebUtility.accessWebUtility().editFormElementForLabelForTestplan(wb, "Silence", "DropDown", "hh:mm:ss:msec", "Forward", 2);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		Browser.getBrowserInstance().delay(3);
		String ItemCheck1 = "<item check=\"true\" index=\"0\" label=\"Freeze Frames_Silence\" level=\"3\" name=\"Freeze Frames_Silence\" severity=\"Serious\">";
		String componentCheck11 = "<component check=\"false\" name=\"AudioProgramId\" type=\"integer\" label=\"Audio Program Id\" primary=\"false\" restriction=\"\"/>";
		String componentCheck22 = "<component check=\"false\" name=\"AudioTrackId\" type=\"integer\" label=\"Audio Track Id\" primary=\"false\" restriction=\"\"/>";
		String componentCheck33 = "<component check=\"true\" name=\"CombinationDuration\" type=\"extended_duration\" label=\"Combination Duration\" restriction=\"v &gt; 2042879\" originalRestriction=\"v &gt; 00:34:02:879\"/>";
		passed = this.VerifyValuesInXML("TP_A_0261", ItemCheck1, componentCheck11, componentCheck22, componentCheck33);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Combination check Value should get saved and should reflect in XML when value saved is hh:mm:sec:msec format.", 1,
				"EQ", passed, 4);
		
		
	}

	private int VerifyValuesInXML(String TestPlanName, String valueToCheck1, String valueToCheck2, String valueToCheck3, String valueToCheck4) {
		/** Export Required TestPlan */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Object TaskReport = null ;
		Vector export = new Vector();
		export.addElement(TestPlanName);
		try{
			TaskReport = AdminBaton.execute("Planner.TestPlans.xmlExport", export);
			}catch(Exception e){
				e.printStackTrace();
				}
		
//		String Report = TaskReport.toString();
		/** Confirm Folder */
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT" ;    
		File newFile = new File(FolderName);
		if(newFile.isDirectory()){
			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Content Location is already exist.", 1);
		}else{
			newFile.mkdir();
			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Content Location is created.", 1);
		}
		/*******************************************************************************/
		/** Store TestPlan on Specified Folder */
		String first_filename = FolderName + "/"+ TestPlanName + ".xml";
		File File = new File(first_filename);
		if(File.exists()){
			File.delete();
		}
		Writer writer;
		try {
			writer = new FileWriter(first_filename);
			writer.write(TaskReport.toString());
			writer.close();
		} catch (IOException e1) {
			System.out.println(e1.getMessage());
		}
		//Reading xml file line by line
		//reading file line by line in Java using BufferedReader       
        FileInputStream fis = null;
        BufferedReader reader = null;
      
        try {
            fis = new FileInputStream(first_filename);
            reader = new BufferedReader(new InputStreamReader(fis));
          
            System.out.println("Reading File line by line using BufferedReader");
          flag= 0;
            String line = reader.readLine();
            while(line != null){
                if(line.contains(valueToCheck1)|| line.contains(valueToCheck2)|| line.contains(valueToCheck3) || line.contains(valueToCheck4))
                {
                	System.out.println(line);
                	flag++;
                }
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
        
        return flag;
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0261", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0261");
	}
}
