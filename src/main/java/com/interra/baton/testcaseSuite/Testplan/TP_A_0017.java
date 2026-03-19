package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0017 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that user can view the test plan in PDF version if testplan name is in Unicode");
		attributeMap.put("JIR_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "TP_A_0017");
		attributeMap.put("SVN_REVISION", "");
	}

	public TP_A_0017(Browser browser) {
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
	    this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0017", 1);

	    Testplan.accessTestplan().copyTestplan("AllFormatTestPlan", "こんにちは","OK");
	    
	    String folderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT";
	    RestApiCaller.accessRestApiCaller().getpdfOfTestplan("こんにちは", folderName, null);

	    String pdfFilePath = folderName + File.separator + "こんにちは.pdf";
	    File pdfFile = new File(pdfFilePath);
	    boolean fileExists = pdfFile.exists() && pdfFile.isFile();
	    TLM.accessTLM().addReport( "Validation | Testcase | TP_A_0017 : Unicode PDF file exists in folder",1,"EQ", fileExists ? 1 : 0,1 );     
	       
	}


	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0017", 1);
		String XMLFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT";
	    SuiteUtility.accessSuiteUtility().deleteFileAndFolder(XMLFolderName);
	    RestApiCaller.accessRestApiCaller().deletePerticularTestplan("こんにちは", null);
			
		
	}
}
