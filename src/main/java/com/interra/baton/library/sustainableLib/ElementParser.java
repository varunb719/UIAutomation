package com.interra.baton.library.sustainableLib;

import com.interra.baton.guiDataBase.Archive;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ElementParser {
	
	private WebDriver driver = null;
	private Browser objBrowser = null;
	private Archive objArchive = null;
	private Map<WebElement,String> mapOfElementObjectWithElementXPath = null;
	
	private static volatile ElementParser objElementParser = null;

	private ElementParser() {
		this.objBrowser = Browser.getBrowserInstance();
		this.mapOfElementObjectWithElementXPath = new HashMap<WebElement,String>();
}

	
	public static ElementParser accessParser() {
		if(null == objElementParser) {
			synchronized (ElementParser.class) {
				if(null == objElementParser) {
					objElementParser = new ElementParser();
				}
			}
		}
		return objElementParser;
	}
		
	public ElementParser processElementAsForm(String logicalNameOfXpath) {
		this.objArchive  = new Archive(logicalNameOfXpath);
		this.driver = Browser.getBrowserInstance().getDriverInstance();
		return objElementParser;
	}
	
	public WebElement getElementObj() {		
		this.objBrowser.delay(3);
		WebElement obj = null ;
		for (WebElement tempObj : Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(this.objArchive.getXPath()))) {
			if(tempObj.isDisplayed()) {
				obj = tempObj;
				break;
			}
		}
		this.mapOfElementObjectWithElementXPath.put(obj, this.objArchive.getXPath());
		return obj;
	}
	
//	public WebElement getElementObj() {		
//		By by = By.xpath(this.objArchive.getXPath());
//	    WebDriver driver = Browser.getBrowserInstance().getDriverInstance();
//	    return new WebDriverWait(driver, Duration.ofSeconds(10))
//	            .until(ExpectedConditions.visibilityOfElementLocated(by));
//	}
	
	
	public WebElement update(WebElement elem) {		
		String elemXPath = this.mapOfElementObjectWithElementXPath.get(elem);
		WebElement objUpdate =  this.driver.findElement(By.xpath(elemXPath));
		this.mapOfElementObjectWithElementXPath.put(objUpdate, elemXPath);
		return objUpdate;
	}
	
	public void generateID() {
		 try {
			MessageDigest md = MessageDigest.getInstance("MD5");
		} catch (NoSuchAlgorithmException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
		
	
	
	public List<WebElement> getListOfElements(String typeTag,WebElement obj) {
		if(!typeTag.equalsIgnoreCase("ALL")) {
			return obj.findElements(By.tagName(typeTag));
		}
		else {
			return obj.findElements(By.xpath("descendant-or-self::*"));
		}
	}
	
	
	public WebElement getParentElement(WebElement elem) {
		List<WebElement> objList = elem.findElements(By.xpath(".."));
			return objList.get(0);

	}
	
	public ArrayList<WebElement> getListOfParentElements(WebElement elem) {
		ArrayList<WebElement> listOfParentElements;
		List<WebElement> objList = elem.findElements(By.xpath("ancestor::*"));
		listOfParentElements = new ArrayList<WebElement>();
		for(WebElement parentObj : objList) {
			if(parentObj.isDisplayed()) {
				listOfParentElements.add(parentObj);
			}
		}
		return listOfParentElements;
	}
	
	
	
	public ArrayList<WebElement> getListOfFollowingSiblingElements(WebElement elem) {
		ArrayList<WebElement> listOfFollowingSiblingElements;
		List<WebElement> objList = elem.findElements(By.xpath("following-sibling::*"));
		listOfFollowingSiblingElements = new ArrayList<WebElement>();
		for(WebElement objFollowingSibling : objList) {
			if(objFollowingSibling.isDisplayed()) {
				listOfFollowingSiblingElements.add(objFollowingSibling);
			}
		}
		return listOfFollowingSiblingElements;
	}
	
	public List<WebElement> getListOfPrecedingSiblingElements(WebElement elem) {
		List<WebElement> listOfPrecedingSiblingElements;
		listOfPrecedingSiblingElements = elem.findElements(By.xpath("preceding-sibling::*"));
		return listOfPrecedingSiblingElements;
	}
	
	
	public List<WebElement> getListOfDescendantElements(WebElement elem) {
		return elem.findElements(By.xpath("descendant-or-self::*"));
	}
	
	
	public List<WebElement> getListOfChildElements(WebElement elem) {
		 return elem.findElements(By.xpath("child::*"));
		
	}
	
	public WebElement getFirstChildElement(WebElement elem) {
		List<WebElement> objList = elem.findElements(By.xpath("child::*"));
		for(WebElement objChildElement : objList) {
			if(objChildElement.isDisplayed()) {
				return objChildElement;
			}
		}
		return null;
	}

}
