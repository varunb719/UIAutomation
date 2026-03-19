package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_710 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO",
						"Verify on one content location: Verify the copy folder wizard and the functionality is working fine.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_710");
		attributeMap
				.put("SVN_REVISION",
						"76602");
	}

	public SF_A_710(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_710 ..... ",
		
						1);
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/quar_2";
		AdminBaton=SuiteUtility.accessSuiteUtility().GetBatonObject("admin","admin");
		Vector vecot= new Vector();
		vecot.add(path);
		try{
			AdminBaton.execute("Planner.SmartFolders.register", vecot);	
			}
			catch(Exception e){
			}
		
		
		SmartFolder.accessSmartFolder().gotoSmartFolderPage();
		
		
		if (path.startsWith("ftp://btngui@")) {
			System.out.println("Running Smart Folder Test cases is of FTP location");
		} else {
			if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {
				path = path.replaceAll("/", "\\\\");
				System.out.println("The smart Folder Path is    " + path);
			} else {
				System.out.println("Code is running in Mac");
			}

		}
		

		SmartFolder.accessSmartFolder().ClickSmartFolerActionElement(path, "copy");
		
		WebDriver driver = this.objBrowser.getDriverInstance();
		
		int count = 0;

		// TITLE
		String xpath_title = "//span[text()='Clone Smart Folder']";
		WebElement title = driver.findElement(By.xpath(xpath_title));
		if (title.isDisplayed()) {
		    System.out.println("Title displayed");
		    count++;
		}

		// NAME LABEL
		WebElement nameLabel = driver.findElement(By.xpath("//td[normalize-space()='Name: *']"));
		if (nameLabel.isDisplayed()) {
		    System.out.println("Name label displayed");
		    count++;
		}

		// NAME INPUT FIELD
		WebElement nameInput = driver.findElement(By.cssSelector("input[data-dojo-attach-point='sfCopyNameText']"));
		if (nameInput.isDisplayed()) {
		    System.out.println("Name input displayed");
		    count++;
		}

		// SELECT FOLDER LABEL
		WebElement folderLabel = driver.findElement(By.xpath("//td[normalize-space()='Select folder:']"));
		if (folderLabel.isDisplayed()) {
		    System.out.println("Select folder label displayed");
		    count++;
		}

		// SELECT FOLDER INPUT
		WebElement folderInput = driver.findElement(By.cssSelector("input[data-dojo-attach-point='inputBox']"));
		if (folderInput.isDisplayed()) {
		    System.out.println("Select folder input displayed");
		    count++;
		}

		// BROWSE BUTTON
		WebElement browseBtn = driver.findElement(By.cssSelector("input[data-dojo-attach-point='browseBtn']"));
		if (browseBtn.isDisplayed()) {
		    System.out.println("Browse button displayed");
		    count++;
		}

		// DESCRIPTION LABEL
		WebElement descriptionLabel = driver.findElement(By.xpath("//td[normalize-space()='Description:']"));
		if (descriptionLabel.isDisplayed()) {
		    System.out.println("Description label displayed");
		    count++;
		}

		// DESCRIPTION TEXTAREA
		WebElement descriptionTxt = driver.findElement(By.cssSelector("textarea[data-dojo-attach-point='sfCopyDescText']"));
		if (descriptionTxt.isDisplayed()) {
		    System.out.println("Description text field displayed");
		    count++;
		}

		// COPY BUTTON
		WebElement copyBtn = driver.findElement(By.cssSelector("input[data-dojo-attach-point='copywizardsubmit']"));
		if (copyBtn.isDisplayed()) {
		    System.out.println("Copy button displayed");
		    count++;
		}

		List<WebElement> closeButtons = driver.findElements(
		        By.cssSelector("span[data-dojo-attach-point='closeButtonNode']")
		);
		for (WebElement btn : closeButtons) {
		    // Only the REAL close button has title="Cancel"
		    if (btn.getDomAttribute("title") != null && btn.getDomAttribute("title").equals("Cancel")) {
		        if (btn.isDisplayed()) {
		            System.out.println("Close button displayed");
		            count++;
		            break;
		        }
		    }
		}
		this.objBrowser.objTLM
		.addReport(" [Report::SmartFolder] :MESS: All the expected Elements on the UI are visible.", 1,"EQ",count==10?1:0,1);
		
		
		
		browseBtn = driver.findElement(
		        By.cssSelector("input[data-dojo-attach-point='browseBtn']")
		);

		if (browseBtn.isDisplayed() && browseBtn.isEnabled()) {
		    browseBtn.click();
		    System.out.println("Browse button clicked");
		}
		
		
		    count = 0;

		    // Scope everything inside this dialog
		    WebElement dialog = driver.findElement(
		            By.cssSelector("div.dlgFolderSelect.dijitDialog")
		    );

		    // 1️⃣ TITLE: "Select a folder"
		    List<WebElement> titles = dialog.findElements(
		            By.xpath(".//span[@data-dojo-attach-point='titleNode' and normalize-space()='Select a folder']")
		    );
		    for (WebElement t : titles) {
		        if (t.isDisplayed()) {
		            System.out.println("Title 'Select a folder' is displayed");
		            count++;
		        }
		    }

		    // 2️⃣ TREE ITEMS (paths like \\192.168.4.90\Baton, ftp://..., etc.)
		    List<WebElement> treeItems = dialog.findElements(
		            By.cssSelector("span.dijitTreeLabel")
		    );
		    for (WebElement item : treeItems) {
		        if (item.isDisplayed()) {
		            String text = item.getText().trim();
		            // optional: only count items that look like paths
		            if (text.startsWith("\\\\") || text.startsWith("ftp://")) {
		                System.out.println("Tree path item displayed: " + text);
		                count++;
		            }
		        }
		    }

		    // 3️⃣ CLOSE BUTTON (closeButtonNode) – loop & filter (like previous dialog)
		    closeButtons = dialog.findElements(
		            By.cssSelector("span[data-dojo-attach-point='closeButtonNode']")
		    );
		    for (WebElement btn : closeButtons) {
		        String titleAttr = btn.getDomAttribute("title");
		        if ("Cancel".equals(titleAttr) && btn.isDisplayed()) {
		            System.out.println("Close button (X) is displayed");
		            count++;
		        }
		    }

		    // 4️⃣ CANCEL BUTTON (bottom bar)
		    List<WebElement> cancelButtons = dialog.findElements(
		            By.xpath(".//div[contains(@class,'buttonBar')]//input[@type='button' and @value='Cancel']")
		    );
		    for (WebElement can : cancelButtons) {
		        if (can.isDisplayed()) {
		            System.out.println("Bottom 'Cancel' button is displayed");
		            count++;
		        }
		    }

		    // 5️⃣ OK BUTTON (bottom bar)
		    List<WebElement> okButtons = dialog.findElements(
		            By.xpath(".//div[contains(@class,'buttonBar')]//input[@type='button' and @value='OK']")
		    );
		    for (WebElement ok : okButtons) {
		        if (ok.isDisplayed()) {
		            System.out.println("Bottom 'OK' button is displayed");
		            count++;
		        }
		    }

		    this.objBrowser.objTLM
			.addReport(" [Report::SmartFolder] :MESS: All the expected Elements on the UI are visible on Sleect a folder UI page.", 1,"EQ",count==9?1:0,1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_710 ..... ",
						1);
		try{
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
			
		}
	}
}
