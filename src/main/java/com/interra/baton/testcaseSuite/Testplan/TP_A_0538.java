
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
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.google.common.io.Files;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_A_0538 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify new video quality check Action Safe Area when restriction is given in sec/pixels.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0538");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_A_0538(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0538", 1);
		Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "TP_A_0538");
		Testplan.accessTestplan().openTestplan("TP_A_0538");
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();			
		value.add("Check");
		map.put("Action Safe Area", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		Browser.getBrowserInstance().delay(2);
		
		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		WebElement tablist = tabparser.getElementObj();
		
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(tablist, "more than", "Edit", "68", "Forward", 1);
		

		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Report as");
		Browser.getBrowserInstance().delay(3);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("Serious");
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Content out of Action Safe Area persists", 1);
		Browser.getBrowserInstance().delay(3);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("more than");
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Content out of Action Safe Area persists", 2);
		Browser.getBrowserInstance().delay(3);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("msec");
		
		Testplan.accessTestplan().OpenRelatedSettings();
		
		String[] parameters = {"Top","5", "Bottom","10","Left","15", "Right","20"};
		int i=0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL", tablist)) {
			System.out.println("Element  == " + elem.getText());
			if (elem.getText() != null && elem.getText().trim().equals(parameters[i])) {
								
					String xpath =  "//tr//input[@value='5' and @aria-required='true']";
					List<WebElement> xpath1 = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath));
					for(WebElement xpath1_elem : xpath1) {
						xpath1_elem.clear();
						xpath1_elem.sendKeys(parameters[i+1]);
						i=i+2;					
				}
			}
			if(i==8){
				break;
			}
		
		}
		
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		Browser.getBrowserInstance().delay(3);
		String itemCheck = "<item check=\"true\" index=\"0\" label=\"Action Safe Area\" level=\"3\" name=\"ActionSafeArea\" severity=\"Serious\">";
		//String valueToCheck = "<component name=\"VideoMargins\" type=\"complex\" label=\"Margin\" value_format=\"json\" complex_value_type=\"VideoMargins\" rule=\"==\" restriction=\"{&quot;r&quot;:20,&quot;b&quot;:10,&quot;t&quot;:5,&quot;unit&quot;:&quot;percent&quot;,&quot;l&quot;:15}\"/>";
		String valueToCheck = "<component name=\"VideoMargins\" type=\"complex\" label=\"Margin\" value_format=\"json\" complex_value_type=\"VideoMargins\" rule=\"==\" restriction=\"{&quot;mode&quot;:&quot;custom&quot;,&quot;value&quot;:{&quot;r&quot;:20,&quot;b&quot;:10,&quot;t&quot;:5,&quot;unit&quot;:&quot;percent&quot;,&quot;l&quot;:15}}\"/>";
		
		String valueToCheck2 = "<component check=\"true\" name=\"ErrorPersistenceCheck\" type=\"extended_duration\" label=\"Content out of Action Safe Area persists\" restriction=\"v &gt; 68\" originalRestriction=\"v &gt; 68\"/>";
		flag = this.VerifyValuesInXML("TP_A_0538", itemCheck, valueToCheck, valueToCheck2);
  		TLM.accessTLM().addReport(
  				" [ REPORT | Testcase ] : Verify new video quality check Action Safe Area with changed restrictions are shown in XML, severty as Warning", 1, "EQ",
  				flag, 3);
		
	}
	
	public int VerifyValuesInXML(String TestPlanName, String itemCheck11, String valueToCheck1, String valueToCheck2) {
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
                if(line.contains(itemCheck11) || line.contains(valueToCheck1) || line.contains(valueToCheck2))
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
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_906 ..... ", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0538");
	}
}