package com.interra.baton.testcaseSuite.Testplan;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Writer;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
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
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_A_0819 {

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
				"<Verify that if component check is enabled, corresponding item check will be enabled.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0819");
		attributeMap.put("SVN_REVISION", "77557");
	}

	public TP_A_0819(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 * *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for TP_A_0819", 1);
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription
		= new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String,
		String>();
		TreeMap<String, String> DescriptionValues = new TreeMap<String,
		String>();
		DescriptionValues.put("Name:", "TP_A_0819");
		WorkflowstageAndDescription.put("Workflowstage",
		WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		TreeMap<String, ArrayList<String>> ElementeryFormats = new
		TreeMap<String, ArrayList<String>>();
		ArrayList<String> Arraylist1 = new ArrayList<String>();
		ArrayList<String> Arraylist2 = new ArrayList<String>();
		ArrayList<String> Arraylist3 = new ArrayList<String>();
		ArrayList<String> Arraylist4 = new ArrayList<String>();
		ArrayList<String> Arraylist5 = new ArrayList<String>();
		Arraylist1.add("Containers");
		Arraylist2.add("Elementary Video Formats");
		Arraylist3.add("Elementary Audio Formats");
		Arraylist4.add("Elementary Image Formats");
		Arraylist5.add("Elementary Text Formats");
		ElementeryFormats.put("Containers", Arraylist1);
		ElementeryFormats.put("Elementary Video Formats", Arraylist2);
		ElementeryFormats.put("Elementary Audio Formats", Arraylist3);
		ElementeryFormats.put("Elementary Image Formats", Arraylist4);
		ElementeryFormats.put("Elementary Text Formats", Arraylist5);
		Testplan.accessTestplan().createTestPlanFromScratch(
		WorkflowstageAndDescription, ElementeryFormats, 0);
		Browser.getBrowserInstance().delay(5);
		 
		String SectionCheck = "<section category=\"UncompressedVideo\" label=\"Video Quality\" name=\"Common\" summary=\"Video Quality Features\">";
		String itemCheck11 = "<item check=\"false\" index=\"0\" label=\"Blockiness\" level=\"3\" multiple=\"true\" name=\"Blockiness\" severity=\"Serious\">";
		String componentCheck11 = "<component check=\"false\" name=\"Blockiness Level(0 - 100)\" type=\"integer\" label=\"Blockiness Level\" restriction=\"v &gt; 50\"/>";
		String componentCheck22 = "<component check=\"false\" name=\"Maximum Percentage\" type=\"integer\" label=\"persists\" unit=\"Percent\" restriction=\"\"/>";
		flag = this.VerifyValuesInXML("TP_A_0819", SectionCheck, itemCheck11, componentCheck11, componentCheck22);
		
		this.objBrowser.objTLM.addReport(" [ MESS | TP_A_0819 ] : item and component check is false in XML before enabling in UI ", 1, "EQ", flag, 4);
		Testplan.accessTestplan().openTestplan("TP_A_0819");
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Check");
		map.put("Blockiness", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_BOTTOM_BUTTON");
		WebElement sec = sectionparser.getElementObj();
		List<WebElement> List2 = ElementParser.accessParser().getListOfElements("input", sec);
		for (WebElement elem : List2) {
			try {
				if (elem.getAttribute("value").equalsIgnoreCase("Save Changes")) {
					elem.click();
					break;
				}
			} catch (Exception e) {
			}
		}
		Browser.getBrowserInstance().delay(5);
		String SectionCheck1 = "<section category=\"UncompressedVideo\" label=\"Video Quality\" name=\"Common\" summary=\"Video Quality Features\">";
		String itemCheck1 = "<item check=\"true\" index=\"0\" label=\"Blockiness\" level=\"3\" multiple=\"true\" name=\"Blockiness\" severity=\"Serious\">";
		String componentCheck1 = "<component check=\"true\" name=\"Blockiness Level(0 - 100)\" type=\"integer\" label=\"Blockiness Level\" restriction=\"v &gt; 50\"/>";
		String componentCheck2 = "<component check=\"true\" name=\"Maximum Percentage\" type=\"integer\" label=\"persists\" unit=\"Percent\" restriction=\"v &gt; 30\"/>";
		
		flag = this.VerifyValuesInXML("TP_A_0819", SectionCheck1, itemCheck1, componentCheck1, componentCheck2);
		
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : item and component check is true in XML before enabling in UI ", 1, "EQ", flag, 4);
			
			
	}
	
	
	public int VerifyValuesInXML(String TestPlanName, String SectionCheck, String itemCheck1, String valueToCheck2, String valueToCheck3) {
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
            int flagger = 0; int itemCheckFlag = 0;
            String line = reader.readLine();
            while(line != null){
            	if(line.contains(SectionCheck)){
            		flagger = 1;
            		flag++;
            	}
            	if(flagger == 1 && line.contains(itemCheck1)){
            		itemCheckFlag = 1;
            		flag++;
            	}
                if(flagger == 1 && itemCheckFlag == 1  &&( line.contains(valueToCheck2) || line.contains(valueToCheck3)))
                {
                	System.out.println(line);
                	flag++;
                }
                if(flagger == 1 && itemCheckFlag == 1 && line.contains("</item>")){
                	break;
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
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0819", 1);
		AdminBaton=SuiteUtility.accessSuiteUtility().GetBatonObject("admin","admin");
		Object object = null ;
		Vector para = new Vector();
		para.addElement("TP_A_0819");
		try{
			object = AdminBaton.execute("Planner.TestPlans.remove", para);
			if(object.toString().equals("true")){
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing Global Test Plan ......",1,"EQ", 1, 1);
			}else{ 
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing Global Test Plan......",1,"EQ", 0, 1);
				}
		}catch(Exception e){
			e.printStackTrace();
			}	
	  }
}