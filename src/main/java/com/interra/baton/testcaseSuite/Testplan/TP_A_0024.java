package com.interra.baton.testcaseSuite.Testplan;
import java.io.File;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.controller.TRM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0024 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that user can view the test plan in PDF version with planner credentials."
				+ "Verify that user can view test plan in XML version if user login Baton with user credentials."
				+ " Verify that user can view the test plan in PDF version with user credentials");
		attributeMap.put("JIR_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0024,TP_A_0026,TP_A_0029");
		attributeMap.put("SVN_REVISION", "");
		attributeMap.put("Edition", "NotStandard");
	}

	public TP_A_0024(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
	    this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0024", 1);

	       	System.out.println("Admintoken = "   + TRM.BatonToken);
	    	Home.accessHome().batonLogin("planner","planner", 1);	   	    
	   	    Navigator.navigateTo("PLANNER");
	   	    Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "TP_A_0024");
	   	    
	   	    String folderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT";
	   	    RestApiCaller.accessRestApiCaller().getpdfOfTestplan("TP_A_0024", folderName, TRM.BatonToken);
	   		System.out.println("Planner token = "   + TRM.BatonToken);

	   	    String pdfFilePath = folderName + File.separator + "TP_A_0024.pdf";
	   	    File pdfFile = new File(pdfFilePath);
	   	    boolean fileExists = pdfFile.exists() && pdfFile.isFile();

	   	    TLM.accessTLM().addReport( "Validation | Testcase | TP_A_0024 : Planner Login  PDF file exists in folder",1,"EQ", fileExists ? 1 : 0,   1 );
	   	    
	   	    //TP_A_0026
	   	    Home.accessHome().batonLogin("user","user", 1);	   	    
	   	    Navigator.navigateTo("PLANNER");
			Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "TP_A_0026");
	   	    
	   	    folderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT";
	   	    RestApiCaller.accessRestApiCaller().getxmlOfTestplan("TP_A_0026", folderName, TRM.BatonToken);
	   		System.out.println("User token = "   + TRM.BatonToken);

	   		String xmlFilePath = folderName + File.separator + "TP_A_0026.xml";
	   	    File xmlFile = new File(xmlFilePath);
	   	    boolean xmlfileExists = xmlFile.exists() && xmlFile.isFile();
	   	    TLM.accessTLM().addReport( "Validation | Testcase | TP_A_0026 : Baton would show the XML version of  Test Plan.",1,"EQ", xmlfileExists ? 1 : 0,   1 	    );	    

	   	    //TP_A_0029
	   	    Home.accessHome().batonLogin("user","user", 1);	   	    
	   	    Navigator.navigateTo("PLANNER");
			Testplan.accessTestplan().copyTestPlanUsingAPI("Audio Test Plan", "TP_A_0029");
	   	    
	   	    folderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT";
	   	    RestApiCaller.accessRestApiCaller().getpdfOfTestplan("TP_A_0029", folderName, TRM.BatonToken);
	   		System.out.println("User token = "   + TRM.BatonToken);

	   		String pdfFilePath_29 = folderName + File.separator + "TP_A_0029.pdf";
	   	    File xmlFile_29 = new File(pdfFilePath_29);
	   	    boolean xmlfileExists_29 = xmlFile_29.exists() && xmlFile_29.isFile();
	   	    TLM.accessTLM().addReport( "Validation | Testcase | TP_A_0029 : Baton would show the PDF report of  Test Plan.",1,"EQ", xmlfileExists_29 ? 1 : 0,   1 	    );	    

	       
	}


	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0024,TP_A_0026", 1);
		try {
			Home.accessHome().batonLogin("admin", "admin", 1);
			String XMLFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT";
		    SuiteUtility.accessSuiteUtility().deleteFileAndFolder(XMLFolderName);
		    RestApiCaller.accessRestApiCaller().deletePerticularTestplan("TP_A_0024", null);
		    RestApiCaller.accessRestApiCaller().deletePerticularTestplan("TP_A_0026", null);
		    RestApiCaller.accessRestApiCaller().deletePerticularTestplan("TP_A_0029", null);
		}catch(Exception e) {
			e.printStackTrace();
			e.getMessage();
		}
		
	}
}
