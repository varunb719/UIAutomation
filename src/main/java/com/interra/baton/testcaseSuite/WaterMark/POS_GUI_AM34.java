package com.interra.baton.testcaseSuite.WaterMark;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Dashboard;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_AM34 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Baton would show the System alert on Baton Health page if a license file having no core is uploaded in Baton.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AM34, POS_GUI_AM35");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_AM34(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws IOException
	 * @throws XmlRpcException
	 ************************/
	public final void executeTestcase() throws IOException {

		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_AM34", 1);
		
//		Upload Baton Partner License
		String licPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"doc//Licenses//noCores_License.lic";
		RestApiCaller.accessRestApiCaller().uploadLicense(licPath, null);
//		Browser.getBrowserInstance().delay(300);
		
		String logPath = "C:\\Baton\\api_server\\var\\logs\\background.log";

		try {
			this.waitForLogEntry(
			        logPath,
			        "SynchronizerThread Periodic Maintenance ended.",
			        360
			);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		String previous = objBrowser.getDriverInstance().getWindowHandle();
		// To go to the Baton Health page.
		Dashboard.accessDashBoards().goToBatonHealthPage("Baton Alerts");
		int flag = 0;
		ArrayList<String> list = Dashboard.accessDashBoards().gettextfromSystemHealthSummary("System Alerts");
		for (String str : list) {
			if (str.contains(
					"Core value is unavailable in the license file. Click here to rectify the problem.")) {
				flag = 1;
				break;
			}
		}

		if (!previous.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle())) {
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(previous);
		} else {
			System.out.println("Else");
		}

		this.objBrowser.objTLM.addReport(
				"[ License | POS_GUI_AM34 ] : System alerts found in the baton health page when License With No Cores is Uploaded.  ... ",
				1, "EQ", flag, 1);
		
		
		licPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"doc//interrad.lic";
		RestApiCaller.accessRestApiCaller().uploadLicense(licPath, null);
//		Browser.getBrowserInstance().delay(300);
		
		try {
			this.waitForLogEntry(
			        logPath,
			        "SynchronizerThread Periodic Maintenance ended.",
			        360
			);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		
		WebUtility.accessWebUtility().refreshBrowser();
		previous = objBrowser.getDriverInstance().getWindowHandle();
		// To go to the Baton Health page.
		Dashboard.accessDashBoards().goToBatonHealthPage("Baton Alerts");
		flag = 0;
		list = Dashboard.accessDashBoards().gettextfromSystemHealthSummary("System Alerts");
		for (String str : list) {
			if (str.contains(
					"Core value is unavailable in the license file. Click here to rectify the problem.")) {
				flag = 1;
				break;
			}
		}

		if (!previous.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle())) {
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(previous);
		} else {
			System.out.println("Else");
		}

		this.objBrowser.objTLM.addReport(
				"[ License | POS_GUI_AM34 ] : System alerts is removed from baton health page when License With Cores is Uploaded.  ... ",
				1, "EQ", flag, 0);
		
		
		
        
	}

	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AM34 ..... ",
				1);
		try {
			String licPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"doc//interrad.lic";
			RestApiCaller.accessRestApiCaller().uploadLicense(licPath, null);
			} catch (Exception e) {
				e.printStackTrace();
		}
		
	}
	
	
	public void waitForLogEntry(
            String logFilePath,
            String expectedText,
            int timeoutSeconds) throws Exception {

        File file = new File(logFilePath);

        long startPointer = file.length();  // Capture current size

        long endTime = System.currentTimeMillis() + (timeoutSeconds * 1000);

        while (System.currentTimeMillis() < endTime) {

            long currentLength = file.length();

            if (currentLength > startPointer) {

                RandomAccessFile raf = new RandomAccessFile(file, "r");
                raf.seek(startPointer);

                byte[] bytes = new byte[(int) (currentLength - startPointer)];
                raf.readFully(bytes);
                raf.close();

                String newContent = new String(bytes, StandardCharsets.UTF_8);

                if (newContent.contains(expectedText)) {
                    System.out.println("Log detected: " + expectedText);
                    return;
                }

                startPointer = currentLength;
            }

            Thread.sleep(2000); // Poll every 2 sec
        }

        throw new RuntimeException("Timeout waiting for log entry: " + expectedText);
    }
	
	
	

}

