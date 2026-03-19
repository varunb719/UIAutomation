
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
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.junit.runners.Suite;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class TP_Q_0106 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that on Import testplan Creative rotation count log is properly displayed in testplan."
				+ "Verity that Export testplan Creative rotation count is properly dispalyed on xml."
				+ "Verify that restriction of check Creative Roatation Count is properly displayed in PDF of testplan.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_Q_0106, TP_Q_0107,TP_Q_0108");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_Q_0106(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_Q_0106", 1);
		int flag =0;

		Testplan.accessTestplan().copyTestPlanUsingAPI("TP_A_AllFormatTestPlan", "TP_Q_0106");

		TestplanNew.accessTestplanNew().openTestplan("TP_Q_0106");
		
		TestplanNew.accessTestplanNew().selectTestplanSection("VAST");
		flag =TestplanNew.accessTestplanNew().setLogForFeature("CreativeRotationCount");

		String contents = TestplanOR.getElement("THIRD_PANE").getText(); 		
						
		TLM.accessTLM().addReport("TP_Q_0106 : VERIFICATION OF Creative Rotation Count LOG", 1, "EQ",flag, 1);
		
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		
		//TP_Q_0107
		flag =0;		
		flag = this.VerifyValuesInXML("TP_Q_0106", "index=\"0\" label=\"Creative Rotation Count\" level=\"1\" log=\"true\" name=\"CreativeRotationCount\"");
		TLM.accessTLM().addReport("TP_Q_0107 : VERIFICATION OF Creative Rotation Count CHECK IN THE TESTPLAN XML", 1, "EQ",flag, 1);
	
		String pdfFilePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "PDFREPORT" ;  		
		File newPDFFilePath  =  new File(pdfFilePath);
		if (newPDFFilePath.isDirectory()) {
			this.objBrowser.objTLM.addReport("[TP :: TestCases] : PDF FILE PATH   is already exist.", 1);
		} else {
			newPDFFilePath.mkdir();
			this.objBrowser.objTLM.addReport("[TP :: TestCases] : PDF FILE PATH   is created.", 1);
		}
		RestApiCaller.accessRestApiCaller().getpdfOfTestplan("TP_Q_0106",pdfFilePath , null);			
		String pdfPath = pdfFilePath + File.separator + "TP_Q_0106.pdf";
		String pdfdata = null;
		try {
			pdfdata = SuiteUtility.accessSuiteUtility().readPdfToJson(pdfPath);
		} catch (IOException e) {
			e.printStackTrace();
		}
		TLM.accessTLM().addReport(  "[TP_Q_0108] Validate CreativeRotationCount values exist in PDF", 1,  "EQ",
				pdfdata.contains("Log: Creative Rotation Count") ? 1 : 0, 1);

	}
	
	
	private int VerifyValuesInXML(String TestPlanName, String valueToCheck) {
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
		
		String Report = TaskReport.toString();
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
                System.out.println(line);
                String text = valueToCheck;
                if(line.contains(text))
                {
                	flag++;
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
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_Q_0106,TP_Q_0107,TP_Q_0108", 1);
		try
		{
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("TP_Q_0106", null);
			String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT";
			SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
			
		}
		catch(Exception e){
			e.printStackTrace();}
		}
		
	
}
