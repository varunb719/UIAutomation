package com.interra.baton.library.appSpecificLib;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.interra.baton.library.sustainableLib.Table;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class WatchFolder {
	private Browser objBrowser;
	private WebDriver driver;
	private static volatile WatchFolder objWatchFolder = null;

	private WatchFolder() {
		this.objBrowser = Browser.getBrowserInstance();
		this.driver = this.objBrowser.getDriverInstance();
	}

	public static WatchFolder accessWatchFolder() {
		if (null == objWatchFolder) {
			synchronized (WatchFolder.class) {
				if (null == objWatchFolder) {
					objWatchFolder = new WatchFolder();
				}
			}
		}
		return objWatchFolder;
	}
	
	public void watchFolderPage() {
		this.objBrowser.objTLM.addReport("ALB [Watch Folder :: watchFolderPage] : This API takes you to alerts page.", 1);
		Navigator.navigateTo("Watch Folders");
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
	}
	
	
	public void watchFolderAction(String WF , String action){
		this.objBrowser.objTLM.addReport("ALB [WatchFolder::watchFolderAction] : This API takes you to alerts page.", 1);
		
		if(WF.startsWith("ftp://btngui@")){
			System.out.println("Running WF Folder Test cases is of FTP location");
		}
		else{
			if(SuiteUtility.accessSuiteUtility().getMachinePlatform()=="Win"){
				WF=WF.replaceAll("/", "\\\\");
			System.out.println("The WF Folder Path is    "+WF);
			}
			else{
				System.out.println("Code is running in Mac");
			}
		}
		
		
		this.watchFolderPage();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
		for(WebElement element:ElementParser.accessParser().getListOfElements("option", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())){
			if(element.getText().equals("200")){
				TLM.accessTLM().addReport(" [ Folders | Click on Row Page ] : Row per page 200 selected.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
				break;
			}
		}
		/**Select check box of WF.**/
		WebElement obj = ElementParser.accessParser().processElementAsForm("WATCH_FOLDER_GRID_BOX").getElementObj();
		outer : for(WebElement elem : ElementParser.accessParser().getListOfElements("table", obj)){
			System.out.println(elem.getText());
			if(elem.getText().trim().contains(WF)){
				for(WebElement innertable : ElementParser.accessParser().getListOfElements("a", elem)){
					System.out.println(innertable.getText());
					if(innertable.getText().equals(WF)){
						for(WebElement innerelem : ElementParser.accessParser().getListOfDescendantElements(elem)){
							if(innerelem.getTagName().equals("input")){
								if(innerelem.getAttribute("type") != null && innerelem.getAttribute("type").equals("checkbox")){
									this.objBrowser.objTLM.addReport("ALB [WatchFolder::watchFolderAction] : Clicked on checkbox.", 1,"EQ",
											WebUtility.accessWebUtility().clickElement(innerelem),1);
									break outer;
								}
							}
						}
					}
				}
			}
		}
//		WebUtility.accessWebUtility().editFormElementForLabel(obj, WF, "CheckBox", "ON", "Backward");
		WebElement actionobj = ElementParser.accessParser().processElementAsForm("WATCH_FOLDER_ACTION").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("button",actionobj)) {
			if(elem.getText().equals(action)){
				this.objBrowser.objTLM.addReport("ALB [WatchFolder::watchFolderAction] : Clicked on < "+ action +" > button.", 1,"EQ",
						WebUtility.accessWebUtility().clickElement(elem),1);
				break;
				}
			}
		if(Browser.getBrowserInstance().isAPIStepMarkPresent(1)){
			return;
		}
		if(action.equals("Delete")){
			WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
			WebUtility.accessWebUtility().selectPopupFormButton(webelementpop, "okButton");
			}
		}
	
	public void selectWatchFolder(String WF){
		this.objBrowser.objTLM.addReport("ALB [WatchFolder::watchFolderAction] : This API takes you to alerts page.", 1);
		
		if(WF.startsWith("ftp://btngui@")){
			System.out.println("Running WF Folder Test cases is of FTP location");
		}
		else{
			if(SuiteUtility.accessSuiteUtility().getMachinePlatform()=="Win"){
				WF=WF.replaceAll("/", "\\\\");
			System.out.println("The WF Folder Path is    "+WF);
			}
			else{
				System.out.println("Code is running in Mac");
			}
		}
		
		this.watchFolderPage();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(2);
		
		for(WebElement element:ElementParser.accessParser().getListOfElements("option", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())){
			if(element.getText().equals("200")){
				TLM.accessTLM().addReport(" [ Folders | Click on Row Page ] : Row per page 200 selected.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
				break;
			}
		}
		/**Select check box of WF.**/
		Browser.getBrowserInstance().delay(2);
		WebElement obj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",obj)) {
//			JavascriptExecutor exc = (JavascriptExecutor) objBrowser.getDriverInstance();
//			exc.executeScript("arguments[0].scrollIntoView();", elem);
//			Browser.getBrowserInstance().delay(1);
			if(elem.getText().equals(WF)){
				this.objBrowser.objTLM.addReport("ALB [WatchFolder::watchFolderAction] : Selected on required Watch Folder.", 1
						,"EQ",WebUtility.accessWebUtility().clickElement(elem),1);
				Browser.getBrowserInstance().delay(2);
				WebElement chkelement = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText(WF);
				if(chkelement != null) {
					Browser.getBrowserInstance().delay(2);
					this.objBrowser.objTLM.addReport("ALB [WatchFolder::watchFolderAction] : Selected on required Watch Folder once again.", 1
							,"EQ",WebUtility.accessWebUtility().clickElement(elem),1);
					Browser.getBrowserInstance().delay(2);
				}
				break;
				}
			}
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
		}
	
			
	
	
	
	
	
	
}
