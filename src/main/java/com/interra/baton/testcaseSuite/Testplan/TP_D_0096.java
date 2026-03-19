package com.interra.baton.testcaseSuite.Testplan;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0096 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that all applied tags to test plan should be present in exported test plan xml.");
		attributeMap.put("JIRA_ID", " BTN-26075");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "TP_D_0096");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_D_0096(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_D_0096", 1);
		String FileName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator +  File.separator + "batonDump"+  File.separator + "TestPlan"
				+ File.separator + "TP_D_0097.xml";
//		String text ="tag hidden=\"false\" parentdescription=\"\" parentid=\"Baton_Builtin_e93e28e1-3c64-11e6-a282-a0b3ccf8cae1\" parentname=\"Content Type\" tagdescription=\"\" tagid=\"Baton_Builtin_b979d6cf-3cf6-11e6-91c2-a0b3ccf8cae1\" tagname=\"MusicAudio\"/>";
//		String tag="tag hidden=\"false\" parentdescription=\"\" parentid=\"Baton_Builtin_e93e28e1-3c64-11e6-a282-a0b3ccf8cae1\" parentname=\"Content Type\" tagdescription=\"\" tagid=\"Baton_Builtin_3352bf51-3c50-11e6-bbab-a0b3ccf8cae1\" tagname=\"Film\"/>";
		String text ="tag hidden=\"false\" parentdescription=\"\" parentid=\"Baton_Builtin_5b788e1e-2962-11e6-ab8f-a0b3ccf8cae1\" parentname=\"Scanning\" tagdescription=\"\" tagid=\"Baton_Builtin_629f26f0-2962-11e6-b52f-a0b3ccf8cae1\" tagname=\"Progressive\"/>";
		String tag="tag hidden=\"false\" parentdescription=\"\" parentid=\"Baton_Builtin_5b788e1e-2962-11e6-ab8f-a0b3ccf8cae1\" parentname=\"Scanning\" tagdescription=\"\" tagid=\"Baton_Builtin_69daa74f-2962-11e6-accf-a0b3ccf8cae1\" tagname=\"Interlaced\"/>";

		FileInputStream fis = null;
		BufferedReader reader = null;
		int flag = 0;
		try {
			fis = new FileInputStream(FileName);
			reader = new BufferedReader(new InputStreamReader(fis));
			TLM.accessTLM().addReport("Reading File line by line using BufferedReader", 1);
			String line = reader.readLine();
			
			while (line != null) {
				
				if (line.contains(text) || line.contains(tag)) {
					flag++;
				}
				line = reader.readLine();
				if(flag==2) {
					break;
				}
				}
		} 
		catch (FileNotFoundException ex) {
		} catch (IOException ex) {

		} finally {
			try {
				reader.close();
				fis.close();
			} catch (IOException ex) {
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: Tag details found in xml file", 1, "EQ", flag, 2);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_D_0096", 1);

	}
}
