package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.controller.TRM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class TP_G_0087 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","verify that testplan pdf\\xml of this newly added template's testplan can be exported ");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_G_0087");
		attributeMap.put("SVN_REVISION", "");
	}

	public TP_G_0087(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}
	public final void executeTestcase()  {
		
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_G_0087", 1);
		int Confirmationflag = 1;
	    TreeMap<String,TreeMap<String,String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String,String>>();
	    TreeMap<String,String> WorkflowstageValues = new TreeMap<String,String>();
		WorkflowstageValues.put("Test Plan Level:","3 (Full Decoding)");
		TreeMap < String, String> DescriptionValues = new TreeMap<String,String>(); 
		DescriptionValues.put("Name:","TP_G_0087");
		DescriptionValues.put("Summary:","Summary");
		DescriptionValues.put("Description:","Description");
		WorkflowstageAndDescription.put("Workflowstage",WorkflowstageValues);
		WorkflowstageAndDescription.put("Description",DescriptionValues);
		TreeMap<String,ArrayList<String>> ElementeryFormats = new TreeMap<String,ArrayList<String>>();
		Testplan.accessTestplan().create_BuiltinTestPlan("ABEMA-Original-Contents_QuickTime_HD_Progressive", WorkflowstageAndDescription, ElementeryFormats, Confirmationflag);
		
		ArrayList<String> array = new ArrayList<String>();
		array.add("TP_G_0087");
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ABEMA-Original-Contents_QuickTime_HD_ProgressiveTest plan found", 1, "EQ",
				Testplan.accessTestplan().isTestplanExists(array) ? 1 : 0, 1);		

   	    String folderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT";
   	    RestApiCaller.accessRestApiCaller().getpdfOfTestplan("TP_G_0087", folderName, TRM.BatonToken);
   		System.out.println("Planner token = "   + TRM.BatonToken);

   	    String pdfFilePath = folderName + File.separator + "TP_G_0087.pdf";
   	    File pdfFile = new File(pdfFilePath);
   	    boolean fileExists = pdfFile.exists() && pdfFile.isFile();

   	    TLM.accessTLM().addReport( "Validation | Testcase | TP_G_0087 : Built in TP PDF file exists in folder",1,"EQ", fileExists ? 1 : 0,   1 );
   	    
   	    folderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT";
	    RestApiCaller.accessRestApiCaller().getxmlOfTestplan("TP_G_0087", folderName, TRM.BatonToken);
		System.out.println("User token = "   + TRM.BatonToken);

		String xmlFilePath = folderName + File.separator + "TP_G_0087.xml";
	    File xmlFile = new File(xmlFilePath);
	    boolean xmlfileExists = xmlFile.exists() && xmlFile.isFile();
	    TLM.accessTLM().addReport( "Validation | Testcase | TP_G_0087 : Baton would show the XML version of  Built In Test Plan.",1,"EQ", xmlfileExists ? 1 : 0,   1 	    );	    

   	    
	}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_G_0087 ..... ", 1);
		
		try {
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("TP_G_0087", null);
			String XMLFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT";
		    SuiteUtility.accessSuiteUtility().deleteFileAndFolder(XMLFolderName);
		    
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
}
