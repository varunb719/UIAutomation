package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_I_0060 {

	public HashMap<String, String> attributeMap;

	public final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that Baton shows the warning message if test image is missing in the Baton after importing a test plan.");
		attributeMap.put("JIRA_ID", "BTN-33875");
		attributeMap.put("TESTCASE_ID", "TP_I_0060");
		attributeMap.put("SVN_REVISION", "92964");
		attributeMap.put("PRIORITY", "2");
	}

	public TP_I_0060(Browser browser) {
		initializeTestcase();
		TLM.accessTLM().setAttributes(attributeMap);
	}

	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport("[ Report | Execution initiated for Test Case TP_I_0060 ]", 1);
		Navigator.navigateTo("Images");

		String filepath = null;
		String filepath1 = null;
		if (SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")) {
			filepath = "batonDump\\Bitmap\\Disney.jpg";
			filepath1 = "batonDump\\Bitmap\\Tom_AllQualityErr64.jpg";
		} else {

			filepath = "batonDump/Bitmap/Disney.jpg";
			filepath1 = "batonDump\\Bitmap\\Tom_AllQualityErr64.jpg";
		}
		TreeMap<String, TreeMap<String, String>> FileDetails = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> innermap = new TreeMap<String, String>();
		innermap.put(filepath, "Disney.jpg");
		FileDetails.put("Test Images", innermap);
		Testplan.accessTestplan().uploadTestColorBarImage(FileDetails);

        FileDetails = new TreeMap<String,TreeMap<String,String>>();
		innermap=new TreeMap<String,String>(); 
		innermap.put(filepath1,"Tom_AllQualityErr64.jpg"); 
		FileDetails.put("Test Images", innermap);
        this.uploadTestColorBarImage(FileDetails);
		// Testplan.accessTestplan().uploadTestColorBarImage(FileDetails);

		// String filepath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() +
		// File.separator + "Bitmap"+ File.separator + "Disney.jpg";
		// upload_Test_Images(filepath);
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "TP_I_0060");
		Testplan.accessTestplan().openTestplan("TP_I_0060");
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		Testplan.accessTestplan().clickOnCheckName("Image Presence");
		TestplanNew.accessTestplanNew().setCheckForFeature("Image Matcher");
		ArrayList<String> list = new ArrayList<String>();
		list.add("Disney");
		WebElement elem11 = Browser.getBrowserInstance().getDriverInstance()
				.findElement(By.xpath("//select[@name='ImagePresent']"));
		SuiteUtility.accessSuiteUtility().selectMultipleValuesInSelect(elem11, list);
		list.clear();
		list.add("Tom_AllQualityErr64");
		elem11 = Browser.getBrowserInstance().getDriverInstance()
				.findElement(By.xpath("//select[@name='ImageAbsent']"));
		SuiteUtility.accessSuiteUtility().selectMultipleValuesInSelect(elem11, list);
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		/*** Export Test Plan ***/
		String dlocation = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(dlocation);
		ArrayList<String> testplanlist = new ArrayList<>();
		testplanlist.add("TP_I_0060");
		Testplan.accessTestplan().exportTestPlan(testplanlist);
		Browser.getBrowserInstance().delay(20);
		/*** Delete added Image Text ***/
		Navigator.navigateTo("Images");
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Test Images");
		Browser.getBrowserInstance().delay(5);
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getElement("USER_ACCOUNT_IMAGE"));
		String xpath = "//div[@title='Disney.jpg']//following::div[@title='Delete']";
		WebElement del = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		TLM.accessTLM().addReport("Deleting added Test Images [Disney]", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(del), 1);

		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("OK");

		xpath = "//div[@title='Tom_AllQualityErr64.jpg']//following::div[@title='Delete']";
		del = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		TLM.accessTLM().addReport("Deleting added Test Images [Disney]", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(del), 1);

		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("OK");
		/*** Deleting Modified Test Plan ***/
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_I_0060");
		Navigator.navigateTo("TASKS");
		File directory = new File(dlocation);
		if (!directory.exists()) {
			System.out.println("Folder didnt exist but has been created.");
			directory.mkdir();
		} else
			System.out.println("Folder exists.");
		String downloadname = "";
		/*** Fetch name downloaded file and calls extraction on it ***/
		File dir = new File(dlocation);
		for (File f : dir.listFiles()) {
			downloadname = f.getAbsolutePath().replaceFirst("[.][^.]+$", "");
			/*** unzipped ***/
			SuiteUtility.accessSuiteUtility().unzip(f.getAbsolutePath(), f.getParent());
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] : Unzipping done from:" + f.getAbsolutePath() + " to " + f.getParent(), 1);
		}
		for (String fname : testplanlist) {
			File f = new File(downloadname + File.separator + fname + ".xml");
			System.out.println(f.getAbsolutePath());
			if (f.exists()) {
				String testplan_name = downloadname + File.separator + fname + ".xml";
				this.import_TestPlan(testplan_name);
				TLM.accessTLM().addReport("Test Plan Imported ", 1);
			} else
				TLM.accessTLM().addReport("Test plan is not imported" + fname, 1, "EQ", 0, 1);
		}
		int result = verifyWarningError();
		TLM.accessTLM().addReport(
				"[ Report| Testcase | TP_I_0060 ] : Warning message [ Disney Test image(s) are missing from Baton ] is poping up ",
				1, "EQ", result, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Report | Clean State ]: Execution initiated for TP_I_0060", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_I_0060");
	}

	/*** Add Images ***/
	public void upload_Test_Images(String filePath) {
		WebElement wb = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Add");
		WebElement wb1 = ElementParser.accessParser().processElementAsForm("TUNDRA").getElementObj();
		for (WebElement tun : ElementParser.accessParser().getListOfChildElements(wb1)) {
			if (tun.getAttribute("class") != null
					&& (tun.getAttribute("class").equals("dijitDialog dlgBPBox dlgMsgBox dlgMsgBoxFocused dijitFocused")
							|| tun.getAttribute("class").equals("dijitDialog dlgBPBox dlgMsgBox"))) {
				/*** Change captions of file ***/
				for (WebElement elem : ElementParser.accessParser().getListOfElements("input", tun)) {
					if (null != elem.getAttribute("type") && elem.getAttribute("type").equals("file")
							&& elem.getAttribute("name").equals("file")) {
						elem.sendKeys(filePath);
						Browser.getBrowserInstance().delay(1);
					}
				}
			}
			/*** Click on Upload Button ***/
			for (WebElement elem : ElementParser.accessParser().getListOfElements("a", tun)) {
				if (elem.getText().equals("Upload") && elem.getTagName().equals("a")) {
					TLM.accessTLM().addReport("Report|Testcase] : Clicked on upload button", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				}
			}
		}
	}

	/*** List of test case imported to verify ***/
	public int verifyWarningError() {
		String message = "WARNING_ : Disney.jpg, Tom_AllQualityErr64.jpg Test image(s) are missing from Baton";
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", webelementpop)) {
			if (elem.getAttribute("data-dojo-attach-point") != null
					&& elem.getAttribute("data-dojo-attach-point").equals("arrowNode")) {
				Browser.getBrowserInstance().delay(5);
				WebUtility.accessWebUtility().clickElement(elem);
			}
		}
		int flag = 0;
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("li", webelementpop)) {
			if (elem.getText() != null && elem.getText().trim().contains(message)) {
				flag = 1;
				break;
			}
		}
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		List<WebElement> List1 = ElementParser.accessParser().getListOfElements("span", webelementpop);
		for (WebElement Elem1 : List1) {
			if (null != Elem1.getAttribute("title") && Elem1.getAttribute("title").equals("Cancel")) {
				System.out.println(Elem1.getText());
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Closing Pop up for Import testplan", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(Elem1) == 1 ? 1 : 0, 1);
				break;
			}
		}
		return flag;
	}

	/*** Import Test Plan ***/
	public void import_TestPlan(String filePath) {
		String FilePath = filePath;
		System.out.println("The File Path is   " + FilePath);
		if (SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")) {
			FilePath = FilePath.replace("/", "\\");
		}
		System.out.println("The Value after the Replacing of the Slash " + FilePath);
		Navigator.navigateTo("TASKS");
		Testplan.accessTestplan().gotoTestplanPage();
		Browser.getBrowserInstance().delay(2);
		WebElement el = Browser.getBrowserInstance().getDriverInstance()
				.findElement(By.xpath("//button[text()='Import']"));
		/*** Scrolling to Import Button **/
		JavascriptExecutor js = (JavascriptExecutor) Browser.getBrowserInstance().getDriverInstance();
		js.executeScript("arguments[0].scrollIntoView();", el);
		Browser.getBrowserInstance().delay(5);
		Testplan.accessTestplan().selectBasicAction("Import");
		Browser.getBrowserInstance().delay(2);
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		List<WebElement> List1 = ElementParser.accessParser().getListOfElements("input", webelementpop);
		for (WebElement Elem : List1) {
			if (null != Elem.getAttribute("type") && Elem.getAttribute("type").equals("file")
					&& Elem.getAttribute("name").contains("uploadedFiles")) {
				Elem.sendKeys(FilePath);
				Browser.getBrowserInstance().delay(1);
				break;
			}
		}
		for (WebElement elem : List1) {
			if (null != elem.getAttribute("value") && null != elem.getAttribute("name")
					&& elem.getAttribute("name").equals("submitBtn") && elem.getAttribute("value").equals("Import")) {
				elem.click();
				break;
			}
		}
	}

	public void uploadTestColorBarImage(TreeMap<String, TreeMap<String, String>> FileDetails) {
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		String FilePath = null;
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("Add");
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();

		List<WebElement> List1 = ElementParser.accessParser().getListOfElements("input", webelementpop);
		for (String type : FileDetails.keySet()) {
			for (String filepath : FileDetails.get(type).keySet()) {
				FilePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + filepath;
				for (WebElement Elem : List1) {
					if (null != Elem.getAttribute("type") && Elem.getAttribute("type").equals("file")
							&& Elem.getAttribute("name").equals("file")) {
						if (SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")) {
							FilePath = FilePath.replace("/", "\\");
						}
						System.out.println("FILE PATH ==== " + FilePath);
						Elem.sendKeys(FilePath);
						Browser.getBrowserInstance().delay(1);
						break;
					}
				}
			}
		}
		for (WebElement elem : webelementpop.findElements(By.tagName("a"))) {
			if (elem.getText().equals("Upload")) {
				elem.click();

				break;
			}
		}
	}
}
