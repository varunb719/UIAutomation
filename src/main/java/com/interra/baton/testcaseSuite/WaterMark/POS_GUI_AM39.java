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
import java.util.Set;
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

public class POS_GUI_AM39 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify  URL added to Baton health page alerts:License issue is detected :License page URL");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AM39");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_AM39(Browser browser) {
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

		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_AM39", 1);
		
//		Upload Baton Partner License
		String licPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"doc//interrad_expired.lic";
		RestApiCaller.accessRestApiCaller().uploadLicense(licPath, null);
		Browser.getBrowserInstance().delay(60);
		
		
		String parentWindow = objBrowser.getDriverInstance().getWindowHandle();
		// To go to the Baton Health page.
		Dashboard.accessDashBoards().goToBatonHealthPage("Baton Alerts");
		int flag = 0;
		ArrayList<String> list = Dashboard.accessDashBoards().gettextfromSystemHealthSummary("System Alerts");
		for (String str : list) {
			if (str.contains("for Verification Manager-")
				&& str.contains("Hosted at machine:")
				&& str.contains("Please renew the license to continue using Baton. Click here to rectify the problem")) {
				flag = 1;
				break;
			}
		}

		

		this.objBrowser.objTLM.addReport(
				"[ License | POS_GUI_AM39 ] : System alerts found in the baton health page when Expired License is Uploaded.  ... ",
				1, "EQ", flag, 1);
		
		
		WebElement link = objBrowser.getDriverInstance().findElement(
			    By.xpath("//td[contains(text(),'Please renew the license to continue using Baton')]//a[text()='Click here']")
			);
		this.objBrowser.objTLM.addReport(
				"[ License | POS_GUI_AM39 ] : Clicked on 'Click Here' link",
				1, "EQ", WebUtility.accessWebUtility().clickElement(link), 1);
		
		Browser.getBrowserInstance().delay(5);
		
		
		for (String winHandle : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(winHandle);
		}
		
		String xpath = "//th[text()='Resource']";
		String xpath_upload = "//button[@data-dojo-attach-point='upload']";
		
		this.objBrowser.objTLM.addReport(
				"[ License | POS_GUI_AM39 ] : Landed on the License page after clicking on 'CLick Here' Text on the blocker alert of Baton Alert diagnostic page.",
				1, "EQ", objBrowser.getDriverInstance().findElement(By.xpath(xpath)).isDisplayed()
				&& objBrowser.getDriverInstance().findElement(By.xpath(xpath_upload)).isDisplayed()?1:0, 1);
		
		Set<String> allWindows = objBrowser.getDriverInstance().getWindowHandles();

		for (String window : allWindows) {
		    if (!window.equals(parentWindow)) {
		        objBrowser.getDriverInstance().switchTo().window(window);
		        objBrowser.getDriverInstance().close();
		    }
		}

		// Switch back to parent
		objBrowser.getDriverInstance().switchTo().window(parentWindow);
		
		
	}

	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AM39 ..... ",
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

