package com.interra.baton.library.appSpecificLib;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.RandomAccessFile;
import java.io.StringReader;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.lang.reflect.Field;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLDecoder;
import java.net.UnknownHostException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.InvalidKeyException;
import java.security.cert.X509Certificate;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.NoSuchElementException;
import java.util.Properties;
import java.util.Random;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

import javax.activation.DataHandler;
import javax.mail.BodyPart;
import javax.mail.Folder;
import javax.mail.Message;
import javax.mail.Multipart;
import javax.mail.Part;
import javax.mail.Session;
import javax.mail.Store;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import javax.swing.JTextField;
import javax.xml.namespace.QName;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.ws.Service;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;  // for XLSX
import org.apache.poi.hssf.usermodel.HSSFWorkbook;  // for XLS
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.apache.commons.net.ftp.FTPClient;
import org.apache.commons.net.ftp.FTPFile;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.encryption.InvalidPasswordException;
import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.codehaus.jackson.map.ObjectMapper;
import org.custommonkey.xmlunit.DetailedDiff;
import org.custommonkey.xmlunit.Diff;
import org.custommonkey.xmlunit.Difference;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.simple.JSONValue;
import org.junit.runners.Suite;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.w3c.dom.Document;
//import org.xml.sax.InputSource;
//import org.xml.sax.SAXException;

import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.AWSStaticCredentialsProvider;
import com.amazonaws.auth.BasicAWSCredentials;
import com.amazonaws.regions.Regions;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.AmazonS3Client;
import com.amazonaws.services.s3.AmazonS3ClientBuilder;
import com.amazonaws.services.s3.model.GetObjectRequest;
import com.amazonaws.services.s3.model.ListObjectsRequest;
import com.amazonaws.services.s3.model.ObjectListing;
import com.amazonaws.services.s3.model.S3Object;
import com.amazonaws.services.s3.model.S3ObjectSummary;
//import com.avid.interplay.ws.assets.AssetDescriptionType;
//import com.avid.interplay.ws.assets.Assets;
//import com.avid.interplay.ws.assets.AssetsFault;
//import com.avid.interplay.ws.assets.AssetsPortType;
//import com.avid.interplay.ws.assets.DeleteAssetsResponseType;
//import com.avid.interplay.ws.assets.DeleteAssetsType;
//import com.avid.interplay.ws.assets.ErrorListType;
//import com.avid.interplay.ws.assets.ErrorType;
//import com.avid.interplay.ws.assets.GetChildrenResponseType;
//import com.avid.interplay.ws.assets.GetChildrenType;
//import com.avid.interplay.ws.assets.InterplayURIListType;
//import com.avid.interplay.ws.assets.UserCredentialsType;
import com.google.api.gax.paging.Page;
import com.google.cloud.storage.Blob;
import com.google.cloud.storage.Blob.BlobSourceOption;
import com.google.cloud.storage.BlobId;
import com.google.cloud.storage.BlobInfo;
import com.google.cloud.storage.Bucket;
import com.google.cloud.storage.Storage;
import com.google.cloud.storage.Storage.BlobListOption;
import com.google.cloud.storage.Storage.BucketListOption;
import com.google.cloud.storage.Storage.CopyRequest;
import com.google.cloud.storage.StorageOptions;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.protobuf.util.JsonFormat;
import com.interra.baton.controller.DBConnector;
import com.interra.baton.controller.master;
import com.interra.baton.controller.SingleRun;
import com.interra.baton.controller.TLM;
import com.interra.baton.controller.TRM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.MonitorTaskOR;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.apiSpecificLib.RestCall;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;
import com.interra.baton.testcaseSuite.GCS_Local.Base_State;
import com.microsoft.azure.storage.CloudStorageAccount;
import com.microsoft.azure.storage.OperationContext;
import com.microsoft.azure.storage.blob.BlobContainerPermissions;
import com.microsoft.azure.storage.blob.BlobContainerPublicAccessType;
import com.microsoft.azure.storage.blob.BlobListingDetails;
import com.microsoft.azure.storage.blob.BlobRequestOptions;
import com.microsoft.azure.storage.blob.CloudBlob;
import com.microsoft.azure.storage.blob.CloudBlobClient;
import com.microsoft.azure.storage.blob.CloudBlobContainer;
import com.microsoft.azure.storage.blob.CloudBlobDirectory;
import com.microsoft.azure.storage.blob.CloudBlockBlob;
import com.microsoft.azure.storage.blob.ListBlobItem;
import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.Kernel32;
import com.sun.jna.platform.win32.WinNT;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import technology.tabula.ObjectExtractor;
import technology.tabula.RectangularTextContainer;
import technology.tabula.extractors.SpreadsheetExtractionAlgorithm;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

import org.apache.pdfbox.text.PDFTextStripperByArea;
//import org.apache.poi.util.SystemOutLogger;
//import java.io.File;
//import javax.xml.parsers.DocumentBuilder;
//import javax.xml.parsers.DocumentBuilderFactory;
//import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.yaml.snakeyaml.Yaml;



public class SuiteUtility {
	private Browser objBrowser;
	
	
	public static String baseURL = Configuration.accessConfiguration().getBaseURL();
	
	public static HashMap<String, String> dyn_values = new HashMap<>();

	private static volatile SuiteUtility objSuiteUtility = null;
	public List<WebElement> List = new ArrayList<WebElement>();
	public static WebDriver driver;
	private SuiteUtility() {

		this.objBrowser = Browser.getBrowserInstance();
		this.driver = this.objBrowser.getDriverInstance();
		
	}

	public int varAPIStepMark;
	public TreeMap<String, String> dataLanguageP = new TreeMap<>();
	private XmlRpcClient AdminBaton;
	private TreeMap<String, Long> map_FileSize = new TreeMap<String, Long>();
	TreeMap<String, Long> sizemap = null;
	static String mobId = "";
	static String mobIdAfterCopy = "";

	// TODO: correction .
	// private final WebDriverWait wait = new WebDriverWait((WebDriver)
	// Browser.getBrowserInstance().getDriverInstance(), 10);

	public static SuiteUtility accessSuiteUtility() {
		if (null == objSuiteUtility) {
			synchronized (SuiteUtility.class) {
				if (null == objSuiteUtility) {
					objSuiteUtility = new SuiteUtility();
				}
			}
		}
		return objSuiteUtility;
	}

	// Auto Refresh ON/OFF from UI TASK tab
	/**
	 * This Api is used to OFF or On the Auto refresh functionality of the Baton
	 * 
	 * @param action
	 *            :"ON"/"OFF"
	 */

	public void autoRefreshSettingFromUI(String action) {
		try {
			this.selectMenuTab("TASKS", 1);
			Browser.getBrowserInstance().delay(3);
			WebElement element = CommonUtility.getDisplayedElement("REFRESH_BUTTON");
			String color = element.getCssValue("background-color");

			String[] numbers = color.replace("rgba(", "").replace(")", "").split(",");
			int r = Integer.parseInt(numbers[0].trim());
			int g = Integer.parseInt(numbers[1].trim());
			int b = Integer.parseInt(numbers[2].trim());
			String hex = "#" + Integer.toHexString(r) + Integer.toHexString(g) + Integer.toHexString(b);

			if (action.equalsIgnoreCase("ON") && hex.equalsIgnoreCase("#cccccc")) {
				TLM.accessTLM().addReport(
						" [ REPORT | SuiteUtility  ] : Cliked on Auto Refresh icon to ON auto-refresh..... ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(element), 1);
			} else if (action.equalsIgnoreCase("ON") && hex.equalsIgnoreCase("#4caf50")) {
				TLM.accessTLM().addReport(" [ REPORT | SuiteUtility  ] : Auto Refresh already been ON..... ", 1);
			}
			if (action.equalsIgnoreCase("OFF") && hex.equalsIgnoreCase("#4caf50")) {
				TLM.accessTLM().addReport(
						" [ REPORT | SuiteUtility  ] : Cliked on Auto Refresh icon to OFF auto-refresh..... ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(element), 1);
			} else if (action.equalsIgnoreCase("OFF") && hex.equalsIgnoreCase("#cccccc")) {
				TLM.accessTLM().addReport(" [ REPORT | SuiteUtility  ] : Auto Refresh already been OFF..... ", 1);
			}
		} catch (Exception e) {
		}
	}

	// An Api for selecting menu tab in baton
	public void selectMenuTab(String menutab, int tab) {
		Browser.getBrowserInstance().delay(5);
		
		String xpath = "//a[@name='"+menutab+"']//span[text()=\""+SuiteUtility.accessSuiteUtility().getValue(menutab)+"\"]";
		
		TLM.accessTLM().addReport(
				" [ REPORT | selectMenuTab ] : Clicking done on the " + menutab + " button.. ", 1,
				"EQ", WebUtility.accessWebUtility().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath))) == 1 ? 1 : 0, 1);
		
//		
//		
//		
//		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("HEADER_MENU");
//		WebElement wb = elementparser.getElementObj();
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("a", wb)) {
//			if (elem.getAttribute("name") != null && elem.getAttribute("name").equals(menutab)) {
//				
//				TLM.accessTLM().addReport(
//						" [ REPORT | selectMenuTab ] : Clicking done on the " + elem.getAttribute("name") + " .. ", 1,
//						"EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
//				break;
//			}
//		}
		// Navigator.navigateTo(menutab);
	}

	/*
	 * Get Baton Toaster Message Need to wait for a second to get the message
	 * for sure
	 */
	public final String getToasterMessage() {
		// Browser.getBrowserInstance().delay(1);
		String returnElem = "NULL";
		int max = 0;
		do {
			ElementParser elementparser = ElementParser.accessParser().processElementAsForm("TOASTER_FORM");
			WebElement wb = elementparser.getElementObj();
			try {
				for (WebElement elem : wb.findElements(By.tagName("div"))) {
					// System.out.println(elem.getTagName());
					// System.out.println(elem.getClass());
					//System.out.println(elem.getText());
					String text = elem.getText().split("\n")[1].trim();
					return text;
				}
			} catch (Exception e) {

			}
			max += 1;
		} while (returnElem.equals("NULL") && max < 15);
		return returnElem;
	}

	public int getNumberOfMails(HashMap<String, String> Values) {
		Session session = null;
		Store store = null;
		Folder inbox = null;
		int count = -1;
		Properties props = new Properties();
		props.setProperty("mail.store.protocol", "smtp");
		
	
		try {
			Properties properties = System.getProperties();
			properties.setProperty("mail.store.protocol", "smtp");
			session = Session.getDefaultInstance(properties, null);
			store = session.getStore("pop3");
			store.connect(Values.get("Host"), Values.get("User"), Values.get("Password"));
			inbox = store.getFolder("inbox");
			inbox.open(Folder.READ_ONLY);
			count = inbox.getMessageCount();
			inbox.close(true);
			store.close();
			return count;
		} catch (Exception e) {
			e.printStackTrace();
			return count;
		}
		
//		Session session = null;
//		Store store = null;
//		Folder inbox = null;
//		int count = -1;
//		Properties props = new Properties();
//		props.setProperty("mail.store.protocol", "pop3");
//		try {
//		    Properties properties = System.getProperties();
//		    properties.setProperty("mail.store.protocol", "pop3");
//		    session = Session.getDefaultInstance(properties, null);
//		    store = session.getStore("pop3");
//		    store.connect(Values.get("Host"), Values.get("User"), Values.get("Password"));
//		    inbox = store.getFolder("inbox");
//		    inbox.open(Folder.READ_ONLY);
//		    count = inbox.getMessageCount();
//		    inbox.close(true);
//		    store.close();
//		    return count;
//		} catch (Exception e) {
//		    e.printStackTrace();
//		    return count;
//		}
		//With this change, the code should now connect to the POP3 server correctly and retrieve the number of messages in the inbox.







	}

	public HashMap<String, String> getMailContents(HashMap<String, String> Values, int Count) {
		int i = 0;
		HashMap<String, String> mailData = null;

		while (i < 60) {
			int No_mail = this.getNumberOfMails(Values);
			if (Count < No_mail) {
				mailData = this.MailContents(Values);
				return mailData;
			} else {
				i += 1;
				try {
					Thread.sleep(5000);
				} catch (InterruptedException ex) {
					Thread.currentThread().interrupt();
				}
			}
		}
		return mailData;
	}
	// Testing purpose
	
	
	
//	private HashMap<String, String> MailContents(HashMap<String, String> Values) {
//	    Session session = null;
//	    Store store = null;
//	    Folder inbox = null;
//	    Message message = null;
//
//	    HashMap<String, String> mailData = new HashMap<>();
//	    String messageBodyContents = "";
//	    List<String> attachments = new ArrayList<>();
//
//	    try {
//	        Properties properties = new Properties();
//	        properties.setProperty("mail.store.protocol", "pop3");
//	        session = Session.getDefaultInstance(properties, null);
//	        store = session.getStore("pop3");
//	        store.connect(Values.get("Host"), Values.get("User"), Values.get("Password"));
//	        inbox = store.getFolder("inbox");
//	        inbox.open(Folder.READ_ONLY);
//
//	        message = inbox.getMessage(inbox.getMessageCount());
//
//	        mailData.put("From", message.getFrom()[0].toString());
//	        mailData.put("To", message.getAllRecipients()[0].toString());
//	        mailData.put("Subject", message.getSubject());
//
//	        if (message.getContent() instanceof Multipart) {
//	            Multipart multipart = (Multipart) message.getContent();
//
//	            // Reading the body content and collecting attachments
//	            for (int i = 0; i < multipart.getCount(); i++) {
//	                BodyPart bodyPart = multipart.getBodyPart(i);
//	                System.out.println("Part " + i + " Content-Type: " + bodyPart.getContentType());
//	                System.out.println("Part " + i + " Content-Disposition: " + bodyPart.getDisposition());
//
//	                // If the part is multipart/alternative, handle it recursively
//	                if (bodyPart.getContent() instanceof Multipart) {
//	                    Multipart nestedMultipart = (Multipart) bodyPart.getContent();
//	                    for (int j = 0; j < nestedMultipart.getCount(); j++) {
//	                        BodyPart nestedBodyPart = nestedMultipart.getBodyPart(j);
//	                        System.out.println("Nested Part " + j + " Content-Type: " + nestedBodyPart.getContentType());
//	                        handleBodyPart(nestedBodyPart, mailData, messageBodyContents, attachments);
//	                    }
//	                } else {
//	                    // Handle each part as it is, based on content type
//	                    handleBodyPart(bodyPart, mailData, messageBodyContents, attachments);
//	                }
//	            }
//	        }
//
//	        // Collect attachments into the mailData
//	        mailData.put("Attachment(s)", String.join(", ", attachments));
//	        inbox.close(false);
//	        store.close();
//	        return mailData;
//	    } catch (Exception e) {
//	        e.printStackTrace(); // Replace with your error handling
//	    }
//	    return null;
//	}
//
//	private void handleBodyPart(BodyPart bodyPart, HashMap<String, String> mailData, String messageBodyContents, List<String> attachments) {
//	    try {
//	        String contentType = bodyPart.getContentType();
//	        String disposition = bodyPart.getDisposition();
//
//	        // If it's text content, handle text parts
//	        if (bodyPart.isMimeType("text/plain") || bodyPart.isMimeType("text/html")) {
//	            if (disposition != null && disposition.equalsIgnoreCase(BodyPart.ATTACHMENT)) {
//	                // Handle the attachment case where content-type is text/plain or text/html
//	                String filename = bodyPart.getFileName();
//	                if (filename == null) {
//	                    filename = getFileNameFromDisposition(bodyPart);
//	                }
//	                if (filename != null) {
//	                    attachments.add(filename);
//	                    System.out.println("Attachment added: " + filename);
//	                }
//	            } else {
//	            	
//	            	BufferedReader br = null;
//	                if (contentType.toLowerCase().contains("base64")) {
//	                    // For base64 encoded content
//	                    byte[] decodedBytes = decodeBase64(bodyPart.getInputStream());
//	                    String decodedContent = new String(decodedBytes, "UTF-8");
//	                    messageBodyContents += decodedContent;
//	                } else {
//	                    // For regular content
//	                    br = new BufferedReader(new InputStreamReader(bodyPart.getInputStream()));
//	                    String line;
//	                    StringBuilder bodyContent = new StringBuilder();
//	                    while ((line = br.readLine()) != null) {
//	                        bodyContent.append(line).append("\n");
//	                    }
//	                    messageBodyContents += bodyContent.toString();
//	                }
//	                mailData.put("Message", messageBodyContents);
//	           
////	                // Otherwise, it's part of the message body (text/plain or text/html)
////	                BufferedReader br = new BufferedReader(new InputStreamReader(bodyPart.getInputStream()));
////	                String line;
////	                StringBuilder bodyContent = new StringBuilder();
////	                while ((line = br.readLine()) != null) {
////	                    bodyContent.append(line).append("\n");
////	                }
////	                messageBodyContents += bodyContent.toString();
////	                mailData.put("Message", messageBodyContents);
//	            }
//	        } 
//	        // Handle other content types such as attachments or files (image, pdf, etc.)
//	        else {
//	            if (disposition != null && disposition.equalsIgnoreCase(BodyPart.ATTACHMENT)) {
//	                String filename = bodyPart.getFileName();
//	                if (filename == null) {
//	                    filename = getFileNameFromDisposition(bodyPart);
//	                }
//	                if (filename != null) {
//	                    attachments.add(filename);
//	                    System.out.println("Attachment added: " + filename);
//	                }
//	            }
//	        }
//	    } catch (Exception e) {
//	        e.printStackTrace();
//	    }
//	}
//
//	private byte[] decodeBase64(InputStream inputStream) throws IOException {
//	    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
//	    Base64.Decoder decoder = Base64.getDecoder();
//	    byte[] buffer = new byte[1024];
//	    int length;
//	    
//	    // Decode the content from the input stream (which is base64-encoded)
//	    while ((length = inputStream.read(buffer)) != -1) {
//	        byteArrayOutputStream.write(decoder.decode(buffer));
//	    }
//	    
//	    return byteArrayOutputStream.toByteArray();
//	}
//	private String getFileNameFromDisposition(BodyPart bodyPart) {
//	    String filename = null;
//	    try {
//	        String contentDisposition = bodyPart.getHeader("Content-Disposition")[0];
//	        if (contentDisposition != null) {
//	            String[] parts = contentDisposition.split(";");
//	            for (String part : parts) {
//	                part = part.trim();
//	                if (part.startsWith("filename*=") || part.startsWith("fileName*=")) {
//	                    String encodedFilename = part.substring(10).trim();
//	                    filename = URLDecoder.decode(encodedFilename, "UTF-8");
//	                    break;
//	                } else if (part.startsWith("filename=")) {
//	                    filename = part.substring(9).trim().replace("\"", "");
//	                }
//	            }
//	        }
//	    } catch (Exception e) {
//	        e.printStackTrace();
//	    }
//	    return filename;
//	}

	
	

	private HashMap<String, String> MailContents(HashMap<String, String> Values) {
	    Session session = null;
	    Store store = null;
	    Folder inbox = null;
	    Message message = null;
	
	    HashMap<String, String> mailData = new HashMap<>();
	    String messageBodyContents = "";
	    List<String> attachments = new ArrayList<>();
	
	    try {
	        Properties properties = new Properties();
	        properties.setProperty("mail.store.protocol", "pop3");
	        session = Session.getDefaultInstance(properties, null);
	        store = session.getStore("pop3");
	        store.connect(Values.get("Host"), Values.get("User"), Values.get("Password"));
	        inbox = store.getFolder("inbox");
	        inbox.open(Folder.READ_ONLY);
	
	        message = inbox.getMessage(inbox.getMessageCount());
	
	        mailData.put("From", message.getFrom()[0].toString());
	        mailData.put("To", message.getAllRecipients()[0].toString());
	        mailData.put("Subject", message.getSubject());
	
	        if (message.getContent() instanceof Multipart) {
	            Multipart multipart = (Multipart) message.getContent();
	
	            // Reading the body content and collecting attachments
	         // Reading the body content and collecting attachments
	            for (int i = 0; i < multipart.getCount(); i++) {
	                BodyPart bodyPart = multipart.getBodyPart(i);
	                System.out.println("Part " + i + " Content-Type: " + bodyPart.getContentType());
	                System.out.println("Part " + i + " Content-Disposition: " + bodyPart.getDisposition());

	                // Check if this is text content, including handling base64-encoded plain text.
	                if (bodyPart.isMimeType("text/plain") || bodyPart.isMimeType("text/html")) {
	 	                    // If the disposition is attachment even though it is text/plain
	                    if (bodyPart.getDisposition() != null && bodyPart.getDisposition().equalsIgnoreCase(BodyPart.ATTACHMENT)) {
	                        // Handle the attachment case where content-type is text/plain
	                        String filename = bodyPart.getFileName();

	                        // Handle potential Unicode filenames
	                        if (filename == null) {
	                            String contentDisposition = bodyPart.getHeader("Content-Disposition")[0];
	                            if (contentDisposition != null) {
	                                String[] parts = contentDisposition.split(";");
	                                for (String part : parts) {
	                                    part = part.trim();
	                                    if (part.startsWith("filename*=") || part.startsWith("fileName*=")) {
	                                        String encodedFilename = part.substring(10).trim();
	                                        filename = URLDecoder.decode(encodedFilename, "UTF-8");
	                                        break;
	                                    } else if (part.startsWith("filename=")) {
	                                        filename = part.substring(9).trim().replace("\"", "");
	                                    }
	                                }
	                            }
	                        }

	                        if (filename != null) {
	                            attachments.add(filename);  // Add the filename to the list
	                            System.out.println("Attachment added: " + filename);
	                        }
	                    } else {
	                    	
	                    	BufferedReader br = null;
	                        StringBuilder bodyContent = new StringBuilder();
	                        
	                        // Handle Base64 encoded text content (for both text/plain and text/html)
	                        if (bodyPart.getContentType().contains("base64")) {
	                            byte[] decodedBytes = decodeBase64(bodyPart.getInputStream());
	                            String decodedContent = new String(decodedBytes, "UTF-8");
	                            bodyContent.append(decodedContent);
	                        } else {
	                            // Handle regular text content (not Base64)
	                            br = new BufferedReader(new InputStreamReader(bodyPart.getInputStream()));
	                            String line;
	                            while ((line = br.readLine()) != null) {
	                                bodyContent.append(line).append("\n");
	                            }
	                        }

	                        messageBodyContents += bodyContent.toString();
	                        mailData.put("Message", messageBodyContents);
//	                        // Otherwise handle it as text content
//	                        BufferedReader br = new BufferedReader(new InputStreamReader(bodyPart.getInputStream()));
//	                        String line;
//	                        while ((line = br.readLine()) != null) {
//	                            messageBodyContents += line + "\n";  // Append lines
//	                        }
//	                        mailData.put("Message", messageBodyContents);
	                    }
	                } 
	                
	                else if (bodyPart.getContentType().contains("multipart/related") || bodyPart.getContentType().contains("multipart/alternative")) {
			            Multipart relatedMultipart = (Multipart) bodyPart.getContent();
			            for (int j = 0; j < relatedMultipart.getCount(); j++) {
			                BodyPart relatedBodyPart = relatedMultipart.getBodyPart(j);
			                System.out.println("Nested Part " + j + " Content-Type: " + relatedBodyPart.getContentType());
			                
			                // Check for text/html inside multipart/alternative
			                if (relatedBodyPart.isMimeType("text/html")) {
			                    // Handle HTML content
			                    BufferedReader reader = new BufferedReader(new InputStreamReader(relatedBodyPart.getInputStream()));
			                    StringBuilder htmlContent = new StringBuilder();
			                    String line;
			                    while ((line = reader.readLine()) != null) {
			                        htmlContent.append(line).append("\n");
			                    }
			                    mailData.put("Message", htmlContent.toString());
			                  //  System.out.println("HTML Content: " + htmlContent);
			                }
			            }
			        }
	                else {
	                    // Handle attachments where the content-type is something else, e.g., text/xml for the .bvr file
	                    String disposition = bodyPart.getDisposition();
	                    if (disposition != null && disposition.equalsIgnoreCase(BodyPart.ATTACHMENT)) {
	                        String filename = bodyPart.getFileName();

	                        // Handle potential Unicode filenames
	                        if (filename == null) {
	                            String contentDisposition = bodyPart.getHeader("Content-Disposition")[0];
	                            if (contentDisposition != null) {
	                                String[] parts = contentDisposition.split(";");
	                                for (String part : parts) {
	                                    part = part.trim();
	                                    if (part.startsWith("filename*=") || part.startsWith("fileName*=")) {
	                                        String encodedFilename = part.substring(10).trim();
	                                        filename = URLDecoder.decode(encodedFilename, "UTF-8");
	                                        break;
	                                    } else if (part.startsWith("filename=")) {
	                                        filename = part.substring(9).trim().replace("\"", "");
	                                    }
	                                }
	                            }
	                        }

	                        if (filename != null) {
	                            attachments.add(filename);  // Add the filename to the list
	                            System.out.println("Attachment added: " + filename);
	                        }
	                    }
	                }
	            }
	            
	        }
	
	        // Collect attachments into the mailData
	        mailData.put("Attachment(s)", String.join(", ", attachments));
	        inbox.close(false);
	        store.close();
	        return mailData;
	    } catch (Exception e) {
	        e.printStackTrace(); // Replace with your error handling
	    }
	    return null;
	}
	

	private byte[] decodeBase64(InputStream inputStream) throws IOException {
	    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
	    Base64.Decoder decoder = Base64.getDecoder();
	    byte[] buffer = new byte[1024];
	    int length;

	    while ((length = inputStream.read(buffer)) != -1) {
	        // We should use Arrays.copyOfRange or create a new byte array of size 'length' 
	        // and copy the bytes before decoding
	        byte[] temp = Arrays.copyOfRange(buffer, 0, length);
	        byte[] decodedBytes = decoder.decode(temp);
	        byteArrayOutputStream.write(decodedBytes);
	    }

	    return byteArrayOutputStream.toByteArray();
	}
	
	
	
	 public HashMap<String, String> readLatestMail(HashMap<String, String> values) {

	        HashMap<String, String> mailData = new HashMap<>();
	        List<String> attachments = new ArrayList<>();

	        Store store = null;
	        Folder inbox = null;

	        try {
	            // 1️⃣ Mail properties
	            Properties props = new Properties();
	            props.setProperty("mail.store.protocol", "pop3");

	            Session session = Session.getInstance(props);
	            store = session.getStore("pop3");

	            // 2️⃣ Connect
	            store.connect(
	                    values.get("Host"),
	                    values.get("User"),
	                    values.get("Password")
	            );

	            // 3️⃣ Open inbox
	            inbox = store.getFolder("INBOX");
	            inbox.open(Folder.READ_ONLY);

	            // 4️⃣ Get latest message
	            Message message = inbox.getMessage(inbox.getMessageCount());
	            Message[] messages = inbox.getMessages();

	            if (messages.length == 0) {
	                throw new RuntimeException("No messages found via POP3");
	            }

	            message = messages[messages.length - 1];


	            mailData.put("From", message.getFrom()[0].toString());
	            mailData.put("To", message.getAllRecipients()[0].toString());
	            mailData.put("Subject", message.getSubject());

	            // 5️⃣ Read body
	            String body = extractBody(message);
	            mailData.put("Message", body);

	            // 6️⃣ Read attachment names
	            extractAttachments(message, attachments);
	            mailData.put("Attachments", String.join(", ", attachments));

	        } catch (Exception e) {
	            e.printStackTrace();
	        } finally {
	            try {
	                if (inbox != null) inbox.close(false);
	                if (store != null) store.close();
	            } catch (Exception ignored) {}
	        }

	        return mailData;
	    }

	    // 🔹 Recursive body extraction
	    private static String extractBody(Part part) throws Exception {

	        if (part.isMimeType("text/plain")) {
	            return part.getContent().toString();
	        }

	        if (part.isMimeType("text/html")) {
	            return part.getContent().toString();
	        }

	        if (part.isMimeType("multipart/*")) {
	            Multipart multipart = (Multipart) part.getContent();
	            StringBuilder body = new StringBuilder();

	            for (int i = 0; i < multipart.getCount(); i++) {
	                Part bodyPart = multipart.getBodyPart(i);

	                if (Part.ATTACHMENT.equalsIgnoreCase(bodyPart.getDisposition())) {
	                    continue;
	                }

	                body.append(extractBody(bodyPart));
	            }
	            return body.toString();
	        }

	        return "";
	    }

	    // 🔹 Recursive attachment extraction
	    private static void extractAttachments(Part part, List<String> attachments) throws Exception {

	        if (part.isMimeType("multipart/*")) {
	            Multipart multipart = (Multipart) part.getContent();

	            for (int i = 0; i < multipart.getCount(); i++) {
	                BodyPart bodyPart = multipart.getBodyPart(i);

	                if (Part.ATTACHMENT.equalsIgnoreCase(bodyPart.getDisposition())
	                        && bodyPart.getFileName() != null) {
	                    attachments.add(bodyPart.getFileName());
	                }

	                extractAttachments(bodyPart, attachments);
	            }
	        }
	    }
	
	
	
	
	/* Start - Last run on this method - Working for all test case except POS_GUI_F519 where data.message reading */
	
//
//	private HashMap<String, String> MailContents(HashMap<String, String> Values) {
//	    Session session = null;
//	    Store store = null;
//	    Folder inbox = null;
//	    Message message = null;
//	
//	    HashMap<String, String> mailData = new HashMap<>();
//	    String messageBodyContents = "";
//	    List<String> attachments = new ArrayList<>();
//	
//	    try {
//	        Properties properties = new Properties();
//	        properties.setProperty("mail.store.protocol", "pop3");
//	        session = Session.getDefaultInstance(properties, null);
//	        store = session.getStore("pop3");
//	        store.connect(Values.get("Host"), Values.get("User"), Values.get("Password"));
//	        inbox = store.getFolder("inbox");
//	        inbox.open(Folder.READ_ONLY);
//	
//	        message = inbox.getMessage(inbox.getMessageCount());
//	
//	        mailData.put("From", message.getFrom()[0].toString());
//	        mailData.put("To", message.getAllRecipients()[0].toString());
//	        mailData.put("Subject", message.getSubject());
//	
//	        if (message.getContent() instanceof Multipart) {
//	            Multipart multipart = (Multipart) message.getContent();
//	
//	            // Reading the body content and collecting attachments
//	         // Reading the body content and collecting attachments
//	            for (int i = 0; i < multipart.getCount(); i++) {
//	                BodyPart bodyPart = multipart.getBodyPart(i);
//	                System.out.println("Part " + i + " Content-Type: " + bodyPart.getContentType());
//	                System.out.println("Part " + i + " Content-Disposition: " + bodyPart.getDisposition());
//
//	                // Check if this is text content, including handling base64-encoded plain text.
//	                if (bodyPart.isMimeType("text/plain") || bodyPart.isMimeType("text/html")) {
//	                    // If the disposition is attachment even though it is text/plain
//	                    if (bodyPart.getDisposition() != null && bodyPart.getDisposition().equalsIgnoreCase(BodyPart.ATTACHMENT)) {
//	                        // Handle the attachment case where content-type is text/plain
//	                        String filename = bodyPart.getFileName();
//
//	                        // Handle potential Unicode filenames
//	                        if (filename == null) {
//	                            String contentDisposition = bodyPart.getHeader("Content-Disposition")[0];
//	                            if (contentDisposition != null) {
//	                                String[] parts = contentDisposition.split(";");
//	                                for (String part : parts) {
//	                                    part = part.trim();
//	                                    if (part.startsWith("filename*=") || part.startsWith("fileName*=")) {
//	                                        String encodedFilename = part.substring(10).trim();
//	                                        filename = URLDecoder.decode(encodedFilename, "UTF-8");
//	                                        break;
//	                                    } else if (part.startsWith("filename=")) {
//	                                        filename = part.substring(9).trim().replace("\"", "");
//	                                    }
//	                                }
//	                            }
//	                        }
//
//	                        if (filename != null) {
//	                            attachments.add(filename);  // Add the filename to the list
//	                            System.out.println("Attachment added: " + filename);
//	                        }
//	                    } else {
//	                        // Otherwise handle it as text content
//	                        BufferedReader br = new BufferedReader(new InputStreamReader(bodyPart.getInputStream()));
//	                        String line;
//	                        while ((line = br.readLine()) != null) {
//	                            messageBodyContents += line + "\n";  // Append lines
//	                        }
//	                        mailData.put("Message", messageBodyContents);
//	                    }
//	                } 
//	                else {
//	                    // Handle attachments where the content-type is something else, e.g., text/xml for the .bvr file
//	                    String disposition = bodyPart.getDisposition();
//	                    if (disposition != null && disposition.equalsIgnoreCase(BodyPart.ATTACHMENT)) {
//	                        String filename = bodyPart.getFileName();
//
//	                        // Handle potential Unicode filenames
//	                        if (filename == null) {
//	                            String contentDisposition = bodyPart.getHeader("Content-Disposition")[0];
//	                            if (contentDisposition != null) {
//	                                String[] parts = contentDisposition.split(";");
//	                                for (String part : parts) {
//	                                    part = part.trim();
//	                                    if (part.startsWith("filename*=") || part.startsWith("fileName*=")) {
//	                                        String encodedFilename = part.substring(10).trim();
//	                                        filename = URLDecoder.decode(encodedFilename, "UTF-8");
//	                                        break;
//	                                    } else if (part.startsWith("filename=")) {
//	                                        filename = part.substring(9).trim().replace("\"", "");
//	                                    }
//	                                }
//	                            }
//	                        }
//
//	                        if (filename != null) {
//	                            attachments.add(filename);  // Add the filename to the list
//	                            System.out.println("Attachment added: " + filename);
//	                        }
//	                    }
//	                }
//	            }
//	            
//	        }
//	
//	        // Collect attachments into the mailData
//	        mailData.put("Attachment(s)", String.join(", ", attachments));
//	        inbox.close(false);
//	        store.close();
//	        return mailData;
//	    } catch (Exception e) {
//	        e.printStackTrace(); // Replace with your error handling
//	    }
//	    return null;
//	}
//	
//	
	/* End- Working for all test case except POS_GUI_F519 where data.message reading */
	
	/* Original Method - below ( Above method is used for testing unicode stream check )
	private HashMap<String, String> MailContents(HashMap<String, String> Values) {
		Session session = null;
		Store store = null;
		Folder inbox = null;
		Message message = null;

		Properties props = new Properties();
		props.setProperty("mail.store.protocol", "smtp");

		HashMap<String, String> mailData = new HashMap<String, String>();
		String messageBodyContents = null;
		String line = "";
		String filename ="";

		try {
			Properties properties = System.getProperties();
			properties.setProperty("mail.store.protocol", "smtp");
			session = Session.getDefaultInstance(properties, null);
			store = session.getStore("pop3"); // create store instance
			store.connect(Values.get("Host"), Values.get("User"), Values.get("Password"));
			inbox = store.getFolder("inbox");
			inbox.open(Folder.READ_ONLY); // set access type of Inbox

			message = inbox.getMessage(inbox.getMessageCount());

			mailData.put("From", message.getFrom()[0].toString());
			mailData.put("To", message.getAllRecipients()[0].toString());
			mailData.put("Subject", message.getSubject().toString());

			List<String> list1 = new ArrayList<String>();

			if (message.getContent() instanceof Multipart) {
				Multipart multipart = (Multipart) message.getContent();
				for (int i = 0; i < multipart.getCount(); i++) {
					BufferedReader br = new BufferedReader(
							new InputStreamReader((multipart.getBodyPart(i).getInputStream())));
					while ((line = br.readLine()) != null) {
						messageBodyContents = messageBodyContents + line;
					}
					mailData.put("Message", messageBodyContents);
					for (int j = 0; j < multipart.getCount(); j++) {
						BodyPart bodyPart = multipart.getBodyPart(j);
						String disposition = bodyPart.getDisposition();
						String content = bodyPart.getContentType();
						System.out.println(disposition);
						if (disposition != null && (disposition.equalsIgnoreCase("attachment"))) {
							 filename = bodyPart.getFileName();
							DataHandler handler = bodyPart.getDataHandler();
							if (!list1.contains(handler.getName()))
								list1.add(handler.getName());

						}
					}
				}
			}
			mailData.put("Attachment(s)", filename);
			inbox.close(true);
			store.close();
			return mailData;
		} catch (Exception e) {
			TLM.accessTLM().addReport(" [ REPORT | Application Specific Library ] : Page is being loaded correctly ..",
					1, "EQ", 0, 1);
		}
		return null;
	}
	*/

	/*****************************************************************
	 * This API execute the Command on cmd.
	 *****************************************************************/
	public boolean executeCommand(String command, String checkStr) {
		/*************************************************************
		 * <This API used for start and stop a checker service.>
		 * 
		 * Parameter : command : ["net stop \"Baton Checker Server\""] checkStr
		 * : ["successfully"]
		 * 
		 * 
		 * Calling : SuiteUtility.accessSuiteUtility().executeCommand(
		 * "net stop \"Baton Checker Server\"", "successfully")
		 ****************************************************************/
		try {
			Process p = Runtime.getRuntime().exec(command);
			try {
				p.waitFor();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			BufferedReader inStreamReader = new BufferedReader(new InputStreamReader(p.getInputStream()));
			StringBuffer output = new StringBuffer();
			String line = "";
			while ((line = inStreamReader.readLine()) != null) {
				output.append(line + "\n");
			}
			return output.toString().contains(checkStr);
		} catch (Exception e) {
			return false;
		}
	}

	public final WebElement getBatonPopup() {
		Browser.getBrowserInstance().delay(5);
		WebElement popUp = null;
		popUp = ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj();
		Browser.getBrowserInstance().delay(5);
		// TLM.accessTLM()
		// .addReport(
		// "[ REPORT | Application Specific Library ] : SuiteUtility module -
		// PopUp found correctly .. ",
		// 1, "EQ", popUp == null ? 0 : 1, 1);
		return popUp;

	}

	/*
	 * method for Alert Pop Up
	 */
	public final WebElement getAlertPopup() {
		Browser.getBrowserInstance().delay(5);
		WebElement popUp = null;
		popUp = ElementParser.accessParser().processElementAsForm("ALERT_POPUP").getElementObj();
		Browser.getBrowserInstance().delay(5);
		TLM.accessTLM().addReport(
				"[ REPORT | Application Specific Library ] : SuiteUtility module - AlertPopUp found correctly .. ", 1,
				"EQ", popUp == null ? 0 : 1, 1);
		return popUp;

	}

	public final WebElement getBatonPopup(String popupTitle) {
		WebElement popUp = null;
		Browser.getBrowserInstance().delay(2);
		for (WebElement titleElem : Browser.getBrowserInstance().getDriverInstance()
				.findElements(By.className("dijitDialogTitleBar"))) {
			System.out.println(titleElem.getText());
			if ((titleElem.getAttribute("title") != null && titleElem.getAttribute("title").equals(SuiteUtility.accessSuiteUtility().getValue(popupTitle)))
					|| titleElem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue(popupTitle))) {
				popUp = ElementParser.accessParser().getParentElement(titleElem);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		return popUp;

	}

	public final int closeBatonPopup() {
		WebElement closeIcon = this.getBatonPopup().findElement(By.className("dijitDialogCloseIcon"));
		Browser.getBrowserInstance().delay(5);
		return WebUtility.accessWebUtility().clickElement(closeIcon);
	}

	/*
	 * Close Orion Popup by Popup Title Useful when there are more than one
	 * popups are present
	 */
	/*
	 * public final int closeBatonPopup(String popupTitle) { WebElement
	 * closeIcon = null; for(WebElement titleElem :
	 * this.getBatonPopup().findElements(By.className("dijitDialogTitleBar"))) {
	 * if(titleElem.equals(popupTitle)) { closeIcon =
	 * titleElem.findElement(By.className("dijitDialogCloseIcon")); } } return
	 * WebUtility.accessWebUtility().clickElement(closeIcon); }
	 */

	/*
	 * This method is used to Copy files form one Location to Another location
	 */
	public void filecopy(String source, String destination) {

		/*
		 * Parameters: String source : Address from where user need to copy
		 * files String destination :Address where user need to copy that file
		 * 
		 * Usage:Webutility.accessWebUtility.filecopy(
		 * "\\\\192.168.4.150\\Data1\\TestStreams\\MP3\\GeneratedStreams\\MP3_Mono_8bps16KLow",
		 * "D:\\Work_Space\\AutomatedBatonSuite\\BatonDump\\WatchDump\\watch_1")
		 * ;
		 * 
		 */
		File source1 = new File(source);
		File dest1 = new File(destination);
		try {
			FileUtils.copyFileToDirectory(source1, dest1);
			this.objBrowser.objTLM
     		.addReport("Successfully copied all the files to destination ", 1,"EQ",1,1);
		} catch (IOException e) {
			this.objBrowser.objTLM
     		.addReport("Successfully copied all the files to destination >>>> Failure Reason >>>> " + e.getMessage(), 1,"EQ",0,1);
		}
	}

	/*
	 * This method is used to Copy whole content form one Location to Another
	 * location
	 */
	public void directorycontentcopy(String source, String destination) {

		/*
		 * Parameters: String source : Address from where user need to copy
		 * files String destination :Address where user need to copy that file
		 * 
		 * Usage:Webutility.accessWebUtility.filecopy(
		 * "\\\\192.168.4.150\\Data1\\TestStreams\\MP3\\GeneratedStreams\\MP3_Mono_8bps16KLow",
		 * "D:\\Work_Space\\AutomatedBatonSuite\\BatonDump\\WatchDump\\watch_1")
		 * ;
		 * 
		 */
		File source1 = new File(source);
		File dest1 = new File(destination);
		try {
//			if (!source1.canRead()) {
//	            System.out.println("Cannot read source directory: " + source1.getAbsolutePath());
//	            return;
//	        }
			FileUtils.copyDirectory(source1, dest1);
			this.objBrowser.objTLM
     		.addReport("Successfully copied all the files to destination ", 1,"EQ",1,1);
		} catch (IOException e) {
			this.objBrowser.objTLM
     		.addReport("Successfully copied all the files to destination >>>> Failure Reason >>>> " + e.getMessage(), 1,"EQ",0,1);
		}
	}

	/*
	 * API : searchFiles Purpose : Search a file or file pattern recursively
	 * inside a directory Parameters : directory : File handle of the directory
	 * searchString : searching file name or pattern (regex pattern string)
	 * searchType : "name" | "pattern" Return : List of searched files' absolute
	 * files Usage : Webutility.accessWebUtility.searchFiles(new
	 * File("D:\\Directory"), "(.*)\\.ts", "pattern")
	 * 
	 * By Name: Webutility.accessWebUtility.searchFiles(new File(
	 * "\\\\192.168.4.150\\Data1\\TestStreams\\MP3\\GeneratedStreams\\MP3_Mono_8bps16KLow")
	 * , "boom.mp3","name");
	 */

	public List<String> searchFiles(File directory, String searchString, String searchType) {
		String s1 = directory.toString();
		List<String> listFiles = new ArrayList<String>();
		try {
			for (File fileName : directory.listFiles()) {
				if (fileName.isDirectory()) {
					listFiles.addAll(searchFiles(fileName, searchString, searchType));
				} else {
					if (searchType.equals("name")) {
						if (fileName.getName().equals(searchString)) {
							listFiles.add(fileName.getAbsolutePath());
						}
					} else if (searchType.equals("pattern")) {
						Pattern p = Pattern.compile(searchString);
						Matcher m = p.matcher(fileName.getName().replace(".lnk", ""));
						if (m.matches()) {
							String s = fileName.getAbsolutePath();
							String[] array = null;
							if (s.contains("\\\\")) {
								array = s.split("\\\\");
							}
							if (s.contains("/")) {
								array = s.split("/");
							}
							if (s.contains(":")) {
								array = s.split("\\\\");
							}
							if (array.length != 0) {
								int length = array.length;
								listFiles.add(array[length - 1].replace(".lnk", ""));

							}
						}
					}
				}
			}
			String del = null;
			for (String s : listFiles) {
				if (s.contains("Thumbs.db")) {
					del = s;
					break;
				}
			}
			listFiles.remove(del);
		} catch (Exception e) {

		}
		return listFiles;
	}

	/**
	 * This Method is used to delete Files and Folders form a location
	 */

	public void deleteFileAndFolder(String dirPath) {
		File file = new File(dirPath);
		try {
			if (file.isDirectory()) {
				FileUtils.cleanDirectory(file);
				TLM.accessTLM().addReport(
						"Contents of directory [" + file.getAbsolutePath() + "] deleted successfully ..... ", 1, "EQ",
						1, 1);
			} else {
				if (file.exists()) {
					file.delete();
					TLM.accessTLM().addReport("File [" + file.getName() + "] is deleted successfully ..... ", 1, "EQ",
							1, 1);
				} else {
					TLM.accessTLM().addReport("Specified file [" + file.getName() + "] not found ..... ", 1);//, "EQ", 0,	1);
				}
			}
		} catch (IOException e) {
			TLM.accessTLM().addReport("Exception occured as : [" + e.getMessage() + "] while deleting files ..... ", 1,
					"EQ", 1, 1);
		}
	}
	
	public final XmlRpcClient GetBatonObject(String user, String pass) {
		/*
		 * import org.apache.xmlrpc.*; import java.util.Vector; private
		 * WebDriver driver; private XmlRpcClient Baton; Baton =
		 * SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		 * System.out.println(":::::::::::::::::::::"); Vector parameters = new
		 * Vector(); try{ Object result = Baton.execute("edition",
		 * parameters); System.out.println(result.toString()); }catch(Exception
		 * e){ e.printStackTrace(); }
		 * 
		 */

		JTextField URLFrom_Master = master.textField;
		String common_URL = null;
		try {
			common_URL = URLFrom_Master.getText();
		} catch (Exception e) {
			common_URL = SingleRun.url;
		}
		String BatonAppURL = null;
		String IP = null;
		Pattern pattern = Pattern.compile("(.*)://(.*):(.*)");
		Matcher matcher = pattern.matcher(common_URL);
		if (matcher.matches())
			IP = matcher.group(2).toString();
		if (SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")) {
			if (common_URL.contains("https")) {
				BatonAppURL = "https://" + IP + ":8080/Baton";
			} else
				BatonAppURL = "http://" + IP + ":8080/Baton";
		} else {
			if (common_URL.contains("https")) {
				BatonAppURL = "https://" + IP + ":2020";
			} else
				BatonAppURL = "http://" + IP + ":2020";
		}

		XmlRpcClient baton;
		if (BatonAppURL.contains("https")) {
			createSSLconnection();
		}
		try {
			baton = new XmlRpcClient(BatonAppURL);
			baton.setBasicAuthentication(user, pass);
			return baton;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public String batonEdition() {
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		/** Get Baton Edition. */
		Object BatonEdition = null;
		try {
			BatonEdition = AdminBaton.execute("edition", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return BatonEdition.toString();
	}

	public String batonEdition_Version_BuildNumber(String URL) {
		try {
			String strLine = null;
			String version = null;
			String edition = null;
			String build = null;
			String cfgFeature = null;
			Yaml yaml = new Yaml();
			// String machineName = System.getenv("COMPUTERNAME").toUpperCase();

			// Read features.cfg file to gather information
			if (SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")) {
				if (URL.contains("localhost")) {
					cfgFeature = "C:\\Baton\\api_server\\config\\features.yaml";
				} else {
					String split = URL.split("//")[1];
					String finalip = split.split(":")[0];

					cfgFeature = "\\\\" + finalip
							+ "\\c$\\Baton\\api_server\\config\\features.yaml";
					
				}

			} else {
				cfgFeature = "\\Volumes\\api_server\\config\\features.yaml";
			}

			FileInputStream fstream = new FileInputStream(cfgFeature);
			Map<String, Object> data = yaml.load(fstream);
			edition = data.get("edition").toString().replace("_edition", "").toUpperCase();
			Map<String, Object> versiondata = (Map<String, Object>) data.get("version");
			version = versiondata.get("major").toString()+"."+versiondata.get("minor").toString()+"."+versiondata.get("patch").toString();
			if(!versiondata.get("post_release_tag").toString().equals(""))
				version = version+"_"+versiondata.get("post_release_tag").toString();
			build = versiondata.get("build").toString();
//			BufferedReader br = new BufferedReader(new InputStreamReader(fstream));
//			while ((strLine = br.readLine()) != null) {
//				strLine = strLine.trim();
//				if (strLine.isEmpty())
//					continue;
//				if (strLine.startsWith("major"))
//					version = strLine.split(" = ")[1];
//				else if (strLine.startsWith("minor"))
//					version += "." + strLine.split(" = ")[1];
//				else if (strLine.startsWith("patch"))
//					version += "." + strLine.split(" = ")[1];
//				else if (strLine.startsWith("edition"))
//					edition = strLine.split(" = ")[1].replace("_edition", "").toUpperCase();
//				else if (strLine.startsWith("build"))
//					build = strLine.split(" = ")[1];
//				else if (strLine.startsWith("postreleasetag") && !strLine.endsWith("="))
//					version += "_" + strLine.split(" = ")[1];
//			}
//			br.close();

			// Create Directory by Date

			// Create Directory for current regression
			return edition + "_" + version + "_" + build;

		} catch (Exception e) {
			System.out.println(e.getMessage());
			return " ";
		}
	}

	public void exportSystemInformation() {
		ArrayList<String> checkerArr = new ArrayList<>();
		TLM.accessTLM().addReport("[LicenseREST] Calling getChecker api....", 1);
		Response obj = RestApiCaller.accessRestApiCaller().exportSystemInformation(null);
		File file = new File("installationInfo.txt");
		FileWriter fw = null;
		try {
			fw = new FileWriter(file);
			fw.write(obj.getBody().asString());
			fw.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	/** Return Local Checker Address. */
	public String localChecker() {
		return RestApiCaller.accessRestApiCaller().getAllRegisterCheckers(null).get(0);
		
//		// Creating Baton Object
//		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
//		/** Get Baton Edition. */
//		Object BatonEdition = null;
//		try {
//			BatonEdition = AdminBaton.execute("edition", new Vector());
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		if (BatonEdition.toString().equals("Standard Edition")) {
//			return "127.0.0.1";
//		} else if (BatonEdition.toString().equals("Enterprise Edition")) {
//			String address;
//			try {
//				InetAddress ipAddr = InetAddress.getLocalHost();
//				address = ipAddr.getHostAddress();
//				return address.toString();
//			} catch (UnknownHostException ex) {
//				ex.printStackTrace();
//			}
//		}
//		return null;
	}

	public String getSystemIP() {
		// Creating Baton Object
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		/** Get Baton Edition. */
		String address;
		//Earlier Code --
//		try {
//			InetAddress ipAddr = InetAddress.getLocalHost();
//			address = ipAddr.getHostAddress();
//			return address.toString();
//		} catch (UnknownHostException ex) {
//			ex.printStackTrace();
//		}
		
		try {
            InetAddress[] allIPs = InetAddress.getAllByName(InetAddress.getLocalHost().getHostName());
            for (InetAddress ip : allIPs) {
                String ipAddress = ip.getHostAddress();
                // As discussed with PP, if more than one ip assigned to machine then there willbe one ip address which starts from below mention 4*,5* or 6*
                // others ip will be except 4*, 5* or 6* like 9* , 10*
                if (ipAddress.startsWith("192.168.4.") || ipAddress.startsWith("192.168.5.") || ipAddress.startsWith("192.168.6.")) {
                    System.out.println("Filtered IP Address: " + ipAddress);
                    return ipAddress.toString();
                }
            }
        } catch (UnknownHostException ex) {
            ex.printStackTrace();
        }

		return null;
	}
	/****************************************************************************************
	 * GET REMOTE CHECKER ADDRESS
	 ****************************************************************************************/
	public String RemoteCheckerAddress() {
		/********************************************************************************************
		 * <This API return the remote checker.
		 * 
		 * Parameters : No parameter required.
		 *
		 * Calling : Checkers.accessCheckers().getRemoteCheckerAddress();
		 * 
		 *********************************************************************************************/
		TLM.accessTLM().addReport("ALB [Checker::getRemoteCheckerAddress] : This API return the remote checker.", 1);
		String ipAddress = null;
		String Address = null;
		try {
			ipAddress = InetAddress.getLocalHost().getHostAddress();
		} catch (Exception e) {
			e.printStackTrace();
			TLM.accessTLM().addReport(
					"ALB [REPORT::getRemoteCheckerAddress] : Mess : Exception occurs during finding system ip due to : "
							+ e.toString(),
					1);
		}
		if (ipAddress.equals("192.168.5.145")) {
			Address = "192.168.5.85";
		} else if (ipAddress.equals("192.168.5.85")) {
			Address = "192.168.5.145";
		} else if (ipAddress.equals("192.168.5.32")) {
			Address = "192.168.4.126";
		} else if (ipAddress.equals("192.168.4.126")) {
			Address = "192.168.4.98";
		} else if (ipAddress.equals("192.168.4.98")) {
			Address = "192.168.5.32";
		} else if (ipAddress.equals("192.168.4.101")) {
			Address = "192.168.4.14";
		} else if (ipAddress.equals("192.168.4.14")) {
			Address = "192.168.4.101";
		} 
//		else if (ipAddress.equals("192.168.4.14")) {
//			Address = "192.168.4.101";
//		} 	else if (ipAddress.equals("192.168.4.47")) {
//			Address = "192.168.4.181";
//		} else if (ipAddress.equals("192.168.4.53")) {
//			Address = "192.168.4.181";
//		}

		else {
			Address = "192.168.4.14";
		}
		return Address;
	}

	/** Return Path till baton */
	public String getQuadPath() {
		String path = null;
		// String cwd = System.getProperty("user.dir").replace("\\", "/");
		String cwd = System.getProperty("user.dir");
		Pattern pattern = Pattern.compile("(.*)AutomatedBatonSuite(.*)");
		Matcher matcher = pattern.matcher(cwd);
		if (matcher.matches()) {
			path = matcher.group(0).toString() + File.separator + "src" + File.separator + "main" + File.separator+ "java" +File.separator + "com" + File.separator
					+ "interra" + File.separator + "baton";
		}

		else {
			System.out.println("FATAL : Could not resolve baton path ...");
			System.exit(1);
		}
		return path;
	}

	/** Return OS name */
	public String getMachinePlatform() {
		return System.getProperty("os.name").startsWith("Win") ? "Win" : "Mac";
	}

	/** get checker port */
	public String getCheckerport() {
		return System.getProperty("os.name").startsWith("Win") ? "9000" : "5050";
	}

	/** get Baton Pot */
	public String getBatonPort() {
		return System.getProperty("os.name").startsWith("Win") ? "8080" : "2020";
	}

	/** Return Local Dump Path. */
	public String getLocalDumpPath() {
		String filePath = SuiteUtility.class.getResource("/").getPath();
		if (filePath.startsWith("/")) {
	        filePath = filePath.substring(1); // Remove the leading slash
		}

		return filePath;
	}
	
	public String getLocalResourcePath() {
		String path = null;
		// String cwd = System.getProperty("user.dir").replace("\\", "/");
		String cwd = System.getProperty("user.dir");
		Pattern pattern = Pattern.compile("(.*)AutomatedBatonSuite(.*)");
		Matcher matcher = pattern.matcher(cwd);
		if (matcher.matches()) {
			path = matcher.group(0).toString() + File.separator + "src" + File.separator + "main" + File.separator+ "resources";
		}

		else {
			System.out.println("FATAL : Could not resolve baton path ...");
			System.exit(1);
		}
		return path;
	}

	/** Return Local Test Stream Path. */
	public String getLocalTestStreamPath() {
		// String path = this.getQuadPath();
		// String filePath = path + "baton/BatonDump/TestStreams";
		// return filePath;

		String filePath = null;
		// String cwd = System.getProperty("user.dir").replace("\\", "/");
		String cwd = System.getProperty("user.dir");
		Pattern pattern = Pattern.compile("(.*)AutomatedBatonSuite(.*)");
		Matcher matcher = pattern.matcher(cwd);
		if (matcher.matches())
			filePath = matcher.group(1).toString() + "TestStreams";
		return filePath;
	}

	/** To get the AMP address **/
	public String getAMPaddress() {
		String address = "192.168.4.18";
		return address;
	}

	/** Get X SAN Location. **/
	public String getXSANaddress() {
		if (this.getMachinePlatform() == "Win") {
			return "X:";
		} else {
			return "/Volumes";
		}
	}

	/** Get Y SAN Location. **/
	public String getYSANaddress() {
		if (this.getMachinePlatform() == "Win") {
			return "Y:";
		} else {
			return "/Volumes";
		}
	}
	/** Get D SAN Location. **/
	public String getDSANaddress() {
		if (this.getMachinePlatform() == "Win") {
			String path = System.getProperty("user.dir");
			String[] str = path.split("\\\\");
	        String joinedString = String.join("\\", str[0],str[1]);
			return joinedString;
		} else {
			return "/Volumes";
		}
	}
	/** Return Shared stream path */
	public String getSharedStreamPath() {
		if (this.getMachinePlatform() == "Win") {
			// return "\\\\192.168.4.150\\Data1\\TestStreams";
//			return "\\\\192.168.4.66\\sas\\Baton Regression\\Oliver_Data\\Data1\\TestStreams";
			return "\\\\192.168.4.90\\Baton\\Baton Regression\\Oliver_Data\\Data1\\TestStreams";
		} else {
			// return "/Volumes/Data1/TestStreams";
			return "/Volumes/sas/Baton Regression/Oliver_Data/Data1/TestStreams";
		}
	}

	/** Return Shared Content Location path */
		
		public String getSharedLocationPath() {
			String path = "Null";
		if (this.getMachinePlatform() == "Win") {
			
			String filePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"doc"+File.separator;
			BufferedReader br;
			try {
				br = new BufferedReader(new FileReader(filePath + "SharedSetting.txt"));
				path = br.readLine();
				br.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
			return path;
		} else {
			return "/Volumes/BatonGuiAutomation_SHARED";
		}
	}

	/** Return Shared customer stream path */
	public String getSharedCustomerStreamPath() {
		if (this.getMachinePlatform() == "Win") {
			// return "\\\\192.168.4.85";
//			return "\\\\192.168.4.66\\sata";
			return "\\\\192.168.4.90";

		} else {
			// return "/Volumes/BatonQA";
			return "/Volumes/sata";
		}
	}

	public String get_SATA_StorageLocation() {
		if (this.getMachinePlatform() == "Win") {
//			return "\\\\192.168.4.66\\sata";
			return "\\\\192.168.4.90";
		} else {
			return "/Volumes/sata";
		}
	}

	public String get_SAS_StorageLocation() {
		if (this.getMachinePlatform() == "Win") {
//			return "\\\\192.168.4.66\\sas";
			return "\\\\192.168.4.90\\Baton";
		} else {
			return "/Volumes/sas";
		}
	}

	/** Return Shared customer stream path */
	public String getSharedBackupCustomerStreamPath() {
		if (this.getMachinePlatform() == "Win") {
			// return "\\\\192.168.4.86";
//			return "\\\\192.168.4.66";
			return "\\\\192.168.4.90";
		} else {
			return "/Volumes";
		}
	}

	/** Return Shared large stream path */
	public String getSharedLargeStreamPath() {
		if (this.getMachinePlatform() == "Win") {
			// return "\\\\192.168.4.150\\Data2\\LargeStreams";
//			return "\\\\192.168.4.66\\sas\\Baton Regression\\Oliver_Data\\Data2\\LargeStreams";
			return "\\\\192.168.4.90\\Baton\\Baton Regression\\Oliver_Data\\Data2\\LargeStreams";
		} else {
			// return "/Volumes/Data2/LargeStreams";
			return "/Volumes/sas/Baton Regression/Oliver_Data/Data2/LargeStreams";
		}
	}

	/** Return FTP Content Location Registering Path */
	public String getFTPIPAddress() {

		String path = "Null";

		String filePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"doc";
		BufferedReader br;
		try {
			br = new BufferedReader(new FileReader(filePath +File.separator+ "FTPSetting.txt"));
			path = br.readLine();
			br.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return path;
	}

	public String getSecondFTPIPAddress() {

		String path = "Null";

		String filePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"doc";
		BufferedReader br;
		try {
			br = new BufferedReader(new FileReader(filePath +File.separator+ "SecondFTPSetting.txt"));
			path = br.readLine();
			br.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return path;
	}

	public String getThirdFTPIPAddress() {

		String path = "Null";

		String filePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"doc";
		BufferedReader br;
		try {
			br = new BufferedReader(new FileReader(filePath +File.separator+ "ThirdFTPSetting.txt"));
			path = br.readLine();
			br.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return path;
	}

	public String getHTTPAddress() {

		return "192.168.4.98";
	}

	public String getHTTPPort() {

		return "7272";
	}
	
	public String getHTTPSAddress() {

		return "192.168.4.70";
	}

	public String getHTTPSPort() {

		return "443";
	}

	public String getFTPLocation() {
		/********************************************************************************************
		 * <This API return the FTP content Location.> Parameters : No parameter
		 * required. Calling : Checkers.accessCheckers().getFTPLocation();
		 *********************************************************************************************/
		String Address = "Null";
		String filePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"doc"+File.separator;
		BufferedReader br;
		try {
			br = new BufferedReader(new FileReader(filePath + "FTPSetting.txt"));
			Address = br.readLine();
			br.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "ftp://btngui@" + Address + "/BatonDump/";
	}

	public String getFTPAsSharedLocation() {
		/********************************************************************************************
		 * <This API return the FTP content Location.> Parameters : No parameter
		 * required. Calling : Checkers.accessCheckers().getFTPLocation();
		 *********************************************************************************************/
		String Address = "Null";
		String filePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"doc//FTPSetting.txt";
		String path = null;
		BufferedReader br;
		try {
			br = new BufferedReader(new FileReader(filePath));
			Address = br.readLine();
			br.close();
		} catch (Exception e) {
			e.printStackTrace();
		}

		if (getMachinePlatform().equals("Win")) {
			path = "\\\\" + Address + "\\BatonGuiAutomation_FTP\\BatonDump";
		} else {
			path = "/Volumes/BatonGuiAutomation_FTP/BatonDump";
		}
		return path;
	}

	public HashMap<String, String> getMailDetails() {
		/********************************************************************************************
		 * <This API return the Mails details..> Parameters : No parameter
		 * required. Calling :
		 * SuiteUtility.accessSuiteUtility().getMailDetails() Return :
		 * HashMap<String, String> data =
		 * SuiteUtility.accessSuiteUtility().getMailDetails();
		 *********************************************************************************************/
		HashMap<String, String> data = new HashMap<String, String>();
		FileReader fileReader = null;
		String filePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"doc//MailSetting.txt";
		String Line;
		try {
			fileReader = new FileReader(new File(filePath));
		} catch (FileNotFoundException e2) {
			e2.printStackTrace();
		}
		BufferedReader bufferedReader = new BufferedReader(fileReader);
		try {
			while ((Line = bufferedReader.readLine()) != null) {
				try {
					if (Line.contains("Host")) {
						String host = Line.split("=")[1];
						data.put("Host", host);
					} else if (Line.contains("User")) {
						String user = Line.split("=")[1];
						data.put("User", user);
					} else if (Line.contains("Password")) {
						String pass = Line.split("=")[1];
						data.put("Password", pass);
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			bufferedReader.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
		System.out.println(data);
		return data;
	}

	public HashMap<String, String> get_SSL_MailDetails() {
		/********************************************************************************************
		 * <This API return the SSL Mails details..> Parameters : No parameter
		 * required. Calling :
		 * SuiteUtility.accessSuiteUtility().get_SSL_MailDetails() Return :
		 * HashMap<String, String> data =
		 * SuiteUtility.accessSuiteUtility().get_SSL_MailDetails();
		 *********************************************************************************************/
		HashMap<String, String> data = new HashMap<String, String>();
		FileReader fileReader = null;
		String filePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"doc//SSLMailSetting.txt";
		String Line;
		try {
			fileReader = new FileReader(new File(filePath));
		} catch (FileNotFoundException e2) {
			e2.printStackTrace();
		}
		BufferedReader bufferedReader = new BufferedReader(fileReader);
		try {
			while ((Line = bufferedReader.readLine()) != null) {
				try {
					if (Line.contains("Host")) {
						String host = Line.split("=")[1];
						data.put("Host", host);
					} else if (Line.contains("User")) {
						String user = Line.split("=")[1];
						data.put("User", user);
					} else if (Line.contains("Password")) {
						String pass = Line.split("=")[1];
						data.put("Password", pass);
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			bufferedReader.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
		System.out.println(data);
		return data;
	}

	/**
	 * This Method is used to compare String List
	 */
	public List<String> comparelist(List<String> firstList, List<String> secondList) {

		// adding default values as one
		List<String> firstList1 = new ArrayList<String>();
		List<String> secondList1 = new ArrayList<String>();
		firstList1.addAll(firstList);
		secondList1.addAll(secondList);
		if (firstList1.size() == secondList.size()) {
			firstList1.removeAll(secondList);
		} else {
			if (firstList1.size() > secondList.size()) {
				firstList1.removeAll(secondList);
				return firstList1;
			}
			if (firstList1.size() < secondList.size()) {
				List.removeAll(firstList1);
				return secondList;
			}
		}
		return firstList1;
	}

	/**
	 * This Method is used to remove Duplicate values from the list
	 */

	public ArrayList<String> removeDuplicates(List<String> list) {

		// Store unique items in result.
		ArrayList<String> result = new ArrayList<String>();
		list.remove("");
		list.remove(" ");
		// Record encountered Strings in HashSet.
		HashSet<String> set = new HashSet<>();

		// Loop over argument list.
		for (String item : list) {

			// If String is not in set, add it to the list and the set.
			if (!set.contains(item)) {
				result.add(item);
				set.add(item);
			}
		}
		return result;
	}

	/**
	 * Return the machine name
	 */
	public String getSystemName() {
		String hostname;
		InetAddress addr = null;
		try {
			addr = InetAddress.getLocalHost();
		} catch (UnknownHostException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		hostname = addr.getHostName();
		return hostname;
	}

	public void UploadLicense() {
		String filePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"doc//interrad.lic";
		SuiteUtility.accessSuiteUtility().selectMenuTab("SETUP", 1);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("License"))) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim() + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Upload");
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		List<WebElement> List1 = ElementParser.accessParser().getListOfElements("input", webelementpop);
		for (WebElement Elem : List1) {
			if (null != Elem.getAttribute("type") && Elem.getAttribute("type").equals("file")
					&& Elem.getAttribute("name").equals("licFile")) {
				Elem.sendKeys(filePath);
				Browser.getBrowserInstance().delay(1);
				break;
			}
		}
		for (WebElement elem : webelementpop.findElements(By.tagName("a"))) {
			if (elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Upload"))) {
				elem.click();
				Browser.getBrowserInstance().delay(5);
				break;
			}
		}
	}
	
	public String getPythonPath(){
		String path = "C:\\Baton";
		File[] directories = new File(path).listFiles(File::isDirectory);
		for(File batonDir : directories){
			if(batonDir.getName().startsWith("python3")){
				path = batonDir.getAbsolutePath()+File.separator+"python";
			}
		}
		return path+ " ";
//		return "python ";
	}
	
	public int InitiateTCPUDPListener(String Listner) {
		long PID = 0;
		String Command = "";
		String DumpPath = null;
		String TCPFile = null;
		String UDPFile = null;
		String HTTPFile = null;

//		DumpPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath();
		DumpPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath().replace("\\", "/")+"batonDump";
		
		TCPFile = (this.getQuadPath() + File.separator + "library"+ File.separator +"sustainableLib"+ File.separator +"tcplistener.py");
		UDPFile = (this.getQuadPath() + File.separator + "library"+ File.separator +"sustainableLib"+ File.separator +"udplistener.py");
		HTTPFile = (this.getQuadPath() + File.separator + "library"+ File.separator +"sustainableLib"+ File.separator +"httplistener.py");
		
		/****************************************************************************************/
		String pythonPath = this.getPythonPath();
		if (Listner == "TCP") {
			File f = new File(TCPFile);
			if (f.exists()) {
				Command = pythonPath + "\""+TCPFile+"\"";
				String path = DumpPath + "/TCP.txt";
				File file = new File(path);
				if (file.exists()) {
					try {
						file.delete();
						file.createNewFile();
					} catch (IOException e) {
						e.printStackTrace();
					}
				} else {
					try {
						file.createNewFile();
					} catch (IOException e) {
						e.printStackTrace();
					}
				}
			} else {
				TLM.accessTLM().addReport(
						" REPORT | TestCases ] : TCP Listener script does not exists , Failed to initiate..", 1, "EQ",
						0, 1);
			}
		} else if (Listner == "UDP") {
			File f = new File(UDPFile);
			if (f.exists()) {
				Command = pythonPath + "\""+UDPFile+"\"";
				String path = DumpPath + "/UDP.txt";
				File file = new File(path);
				if (file.exists()) {
					try {
						file.delete();
						file.createNewFile();
					} catch (IOException e) {
						e.printStackTrace();
					}
				} else {
					try {
						file.createNewFile();
					} catch (IOException e) {
						e.printStackTrace();
					}
				}
			}

			else {
				TLM.accessTLM().addReport(
						" REPORT | TestCases ] : UDP Listener script does not exists , Failed to initiate..", 1, "EQ",
						0, 1);
			}
		} else if (Listner == "HTTP") {
			File f = new File(HTTPFile);
			if (f.exists()) {
				Command = pythonPath  + "\""+HTTPFile+"\"";
				String path = DumpPath + "/HTTP.txt";
				File file = new File(path);
				if (file.exists()) {
					try {
						file.delete();
						file.createNewFile();
					} catch (IOException e) {
						e.printStackTrace();
					}
				} else {
					try {
						file.createNewFile();
					} catch (IOException e) {
						e.printStackTrace();
					}
				}
			} else {
				TLM.accessTLM().addReport(
						" REPORT | TestCases ] : HTTP Listener script does not exists , Failed to initiate..", 1, "EQ",
						0, 1);
			}
		} else {
			TLM.accessTLM().addReport(" REPORT | TestCases ] : Wrong value <" + Listner
					+ "> of argument InitiateType, expected TCP/UDP/HTTP.", 1, "EQ", 0, 1);
		}
		/****************************************************************************************/
		if (System.getProperty("os.name").startsWith("Win")) {
			if (Command.equals("")) {
				TLM.accessTLM().addReport(" REPORT | TestCases ] : Script does not exist , so Command not running..", 1,
						"EQ", 1, 1);
			} 
			else {
				// TODO for mac
				try {
					Process p = Runtime.getRuntime().exec(Command);
					PID = p.pid();   // Java 9+ API
					System.out.println("PID: " + PID);
	
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
		/****************************************************************************************/
		return (int) PID;
	}
	
	public int killTCPUDPListener() {
		int PID = 0;
		String Command = "";
		String KILLLISTENER = null;

		String platform = SuiteUtility.accessSuiteUtility().getMachinePlatform();
		if (platform.equals("Mac")) {
			KILLLISTENER = (this.getQuadPath() + "\\library\\sustainableLib\\killListener.py").replace("\\", "/");
		} else {
			KILLLISTENER = (this.getQuadPath() + "\\library\\sustainableLib\\killListener.py");
		}
		/****KILL ALL THE PREVIOUS LISTENERS, IF ANY****/
		File f_kill = new File(KILLLISTENER);
		if (f_kill.exists()) {
			Command = "python " + "\"" + KILLLISTENER + "\"";
		} else {
			TLM.accessTLM().addReport(" REPORT | TestCases ] : KILL Listener script does not exists , Failed to initiate.", 1, "EQ",0, 1);
		}
		if (System.getProperty("os.name").startsWith("Win")) {
			if (Command.equals("")) {
				TLM.accessTLM().addReport(" REPORT | TestCases ] : KILL Listeners Script does not exist , so Command not running.", 1,"EQ", 1, 1);
			} else {
				try {
					Process p = Runtime.getRuntime().exec(Command);
					PID = (int) p.pid();   // Java 9+ API
					System.out.println("PID: " + PID);
	
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		} else {
			// TODO for mac
			try {
				Process p = Runtime.getRuntime().exec(Command);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		}
		return 0;

	}

	public void killPythonProcess() {
		if (System.getProperty("os.name").startsWith("Win")) {
			try {
				Runtime.getRuntime().exec("taskkill /f /im python.exe");
				Runtime.getRuntime().exec("taskkill /f /im pythonw.exe");
			} catch (IOException e) {
				TLM.accessTLM().addReport(" REPORT | TestCases ] : Unable To find Task to kill: " + e.getMessage(), 1);
			}
			TLM.accessTLM().addReport(" REPORT | TestCases ] : process killed sucessfully...", 1, "EQ", 1, 1);
		}
		Browser.getBrowserInstance().delay(3);
	}

	public void killprocess(int PID) {
		this.freeTCPUDPHTTPPorts();
		Browser.getBrowserInstance().delay(3);
		int flag = 0;
		if (System.getProperty("os.name").startsWith("Win")) {
			try {
				String line;
				Process p = Runtime.getRuntime().exec(System.getenv("windir") + "\\system32\\" + "tasklist.exe");
				BufferedReader input = new BufferedReader(new InputStreamReader(p.getInputStream()));
				while ((line = input.readLine()) != null) {
					if (line.contains("" + PID)) {
						try {
							Runtime.getRuntime().exec("taskkill /f /im " + PID);
						} catch (IOException e) {
							TLM.accessTLM().addReport(
									" REPORT | TestCases ] : Unable To find Task to kill: " + e.getMessage(), 1, "EQ",
									0, 1);
						}
						TLM.accessTLM().addReport(" REPORT | TestCases ] : process killed sucessfully...", 1, "EQ", 1,
								1);
						flag = 1;
						break;
					}
				}
				if (flag == 0)
					TLM.accessTLM().addReport(" REPORT | TestCases ] : No Process of GIVEN PID >>>"+ PID +" was present.", 1, "EQ", 1, 1);
				input.close();
			} catch (Exception err) {
				TLM.accessTLM().addReport(" REPORT | TestCases ] : Unable To find Task to kill: " + err.getMessage(), 1,
						"EQ", 0, 1);
			}
		} else {
			// TODO mac
		}
		Browser.getBrowserInstance().delay(3);
	}

	public HashMap<String, String> getlistenerData(String filetype) throws IOException {

		HashMap<String, String> data = new HashMap<String, String>();
		// data = null;
		String DumpPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath().replace("\\", "/")+"batonDump";
		System.out.println("Dump Path of Alert is    " + DumpPath);

		String FilePath = "";
		if (filetype == "UDP") {
			FilePath = DumpPath + "/UDP.txt";
		} else if (filetype == "TCP") {
			FilePath = DumpPath + "/TCP.txt";
		} else if (filetype == "HTTP") {
			FilePath = DumpPath + "/HTTP.txt";
		} else
			TLM.accessTLM().addReport(
					"MESS : Wrong value <" + filetype + "> of argument InitiateType, expected TCP/UDP/HTTP ", 1, "EQ",
					0, 1);
		String line = null;
		StringBuilder sb = new StringBuilder();
		BufferedReader br;
		int count = 0;
		outter: do {
			br = new BufferedReader(new FileReader(FilePath));
			line = br.readLine();
			if (count == 50) {
				TLM.accessTLM().addReport("MESS : User is not able to receive listerner data  ", 1);
				return new HashMap<String, String>();
			}
			while (line != null) {
				sb.append(line);
				sb.append(System.lineSeparator());
				line = br.readLine();
				break outter;
			}
			Browser.getBrowserInstance().delay(5);
			count += 1;
		} while (line == null);
		String everything = sb.toString();
		everything = everything.replace("<TaskInfo ", "");
		everything = everything.replace("<FileOperation", "");
		everything = everything.replace("/>", "");
		everything = everything.replace("\" ", "\"__");
		for (String str : everything.split("__")) {
			Pattern pattern = Pattern.compile("(.*)=(.*)");
			Matcher matcher = pattern.matcher(str);
			if (matcher.matches()) {
				try {
					if (matcher.group(2) == null || matcher.group(2) == "") {
						data.put(matcher.group(1), "");
					} else {
						data.put(matcher.group(1), matcher.group(2).replace("\"", ""));
					}
				} catch (Exception e) {
					System.out.println(e.toString());
				}
			}
		}
		br.close();
		return data;
	}
	public List<HashMap<String, String>> getAllListenerData(String filetype) throws IOException {
        List<HashMap<String, String>> taskList = new ArrayList<>();

        // Get the file path
        String dumpPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath().replace("\\", "/") + "batonDump";
        System.out.println("Dump Path of Alert is " + dumpPath);

        String filePath = "";
        if (filetype.equals("UDP")) {
            filePath = dumpPath + "/UDP.txt";
        } else if (filetype.equals("TCP")) {
            filePath = dumpPath + "/TCP.txt";
        } else if (filetype.equals("HTTP")) {
            filePath = dumpPath + "/HTTP.txt";
        } else {
            TLM.accessTLM().addReport(
                "MESS : Wrong value <" + filetype + "> of argument InitiateType, expected TCP/UDP/HTTP ", 1, "EQ", 0, 1);
            return taskList;
        }

        // Read the entire file content
        StringBuilder sb = new StringBuilder();
        BufferedReader br;
        int count = 0;
        String line;

        do {
            br = new BufferedReader(new FileReader(filePath));
            while ((line = br.readLine()) != null) {  
                sb.append(line);
                sb.append(System.lineSeparator());
            }
            br.close();
            
            if (sb.length() == 0 && count == 50) {
                TLM.accessTLM().addReport("MESS : User is not able to receive listener data", 1);
                return taskList;
            }
            
            Browser.getBrowserInstance().delay(5);
            count += 1;
        } while (sb.length() == 0);

        // Process file contents to extract multiple <TaskInfo> entries
        String fileContent = sb.toString();
        Pattern taskPattern = Pattern.compile("<TaskInfo (.*?) />");
        Matcher matcher = taskPattern.matcher(fileContent);

        while (matcher.find()) {
            String taskData = matcher.group(1);
            HashMap<String, String> taskMap = parseTaskInfo(taskData);
            taskList.add(taskMap);
        }

        return taskList;
    }

    // Helper method to parse key-value pairs from TaskInfo
    private static HashMap<String, String> parseTaskInfo(String taskData) {
        HashMap<String, String> taskMap = new HashMap<>();

        // Replace extra spaces for easier splitting
        taskData = taskData.replace("\" ", "\"__");

        // Extract key-value pairs using regex
        for (String str : taskData.split("__")) {
            Pattern pattern = Pattern.compile("(.*?)=\"(.*?)\"");
            Matcher matcher = pattern.matcher(str);
            if (matcher.matches()) {
                try {
                    taskMap.put(matcher.group(1), matcher.group(2));
                } catch (Exception e) {
                    System.out.println("Error parsing: " + e.toString());
                }
            }
        }
        return taskMap;
    }

	/**
	 * #########################################################################
	 * ###### This API is used to get the Text of the Tool Tip while Entering
	 * the Wrong Value
	 * #########################################################################
	 * ######
	 */
	public String getToolTipMessage(WebElement wb) {
		/**
		 * @Parameters:Pass the WebElement object form in it
		 * 
		 * @Usage: SuiteUtility.accessSuiteUtility().getToolTipMessage(
		 *         webelementpop);
		 */
		String returnMessage = "Null";
		List<WebElement> List = new ArrayList<WebElement>();
		List = ElementParser.accessParser().getListOfElements("ALL", wb);
		for (WebElement element : List) {
			if (null != element.getAttribute("class")
					&& element.getAttribute("class")
							.equals("dijitReset dijitInputField dijitValidationIcon dijitValidationInner")
					&& element.isDisplayed()) {
				element.click();
				ElementParser elementparser = ElementParser.accessParser().processElementAsForm("TOOLTIP");
				WebElement web = elementparser.getElementObj();
				List = ElementParser.accessParser().getListOfElements("div", web);
				for (WebElement e : List) {
					if (null != e.getAttribute("data-dojo-attach-point")
							&& e.getAttribute("data-dojo-attach-point").equals("containerNode")) {
						returnMessage = e.getText();
						return returnMessage;
					}
				}
			}
		}
		return returnMessage;
	}

	public final String getToolTipMessage(boolean tooltipType) {
		try {
			if (tooltipType) {
				WebElement FormObj = Browser.getBrowserInstance().getDriverInstance()
						.findElement(By.id("dijit__MasterTooltip_0"));
				return FormObj.getText();
			}
		} catch (Exception e) {
			System.out.println("EXCEPTION CAUGHT");
		}
		return "Tooltip not found";
	}

	public String[] removeValuesInStringArray(String[] Array, List<String> vals) {
		final List<String> list = new ArrayList<String>();
		Collections.addAll(list, Array);
		for (String val : vals) {
			list.remove(val);
		}
		Array = list.toArray(new String[list.size()]);
		return Array;
	}

	public List<String> ComparsionStringArrayList(String[] StringArray, List<String> List) {

		final List<String> Convertedlist = new ArrayList<String>();
		Collections.addAll(Convertedlist, StringArray);
		if (Convertedlist.size() == List.size()) {
			Convertedlist.removeAll(List);
		} else {
			if (Convertedlist.size() > List.size()) {
				Convertedlist.removeAll(List);
				return Convertedlist;
			}
			if (Convertedlist.size() < List.size()) {
				List.removeAll(Convertedlist);
				return List;
			}
		}
		return Convertedlist;
	}

	/**
	 * XML Comparision Calling String filename=
	 * "\\\\192.168.5.112\\AKASH_Shared\\import testplan\\Video Test Plan.xml";
	 * String comparfilename=
	 * "\\\\192.168.5.112\\AKASH_Shared\\import testplan\\Video Test Plan.xml";
	 * getXmlComparison(filename, comparfilename); System.out.println(
	 * "The value under the Map is  "+getXmlComparison(filename,
	 * comparfilename)); TreeMap<String,TreeMap<String,String>> map1=new
	 * TreeMap<String,TreeMap<String,String>>(); map1=getXmlComparison(filename,
	 * comparfilename); System.out.println("the size of map is   "
	 * +map1.get("originalfile").size());
	 * @throws SAXException 
	 * 
	 * 
	 */
	public static TreeMap<String, TreeMap<String, String>> getXmlComparison(String originalfileName,
			String comparefileName) {
		TreeMap<String, TreeMap<String, String>> map = new TreeMap<>();
	    TreeMap<String, String> s = new TreeMap<>();
	    TreeMap<String, String> s1 = new TreeMap<>();
		try {
			DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
			DocumentBuilder builder = factory.newDocumentBuilder();
			Document originalfile = builder.parse(new File(originalfileName));
			Document comparefile = builder.parse(new File(comparefileName));
			Diff diff = new Diff(originalfile, comparefile);
			DetailedDiff detailedDiff = new DetailedDiff(diff);
			List differenceList = detailedDiff.getAllDifferences();
			System.out.println("Teh valeu ogf the xml is  " + differenceList.size());
			System.out.println("Teh valeu ogf the xml is  " + differenceList);
			// System.out.println("" + differenceList.size() + " differences:");
			Iterator differences = differenceList.iterator();
			while (differences.hasNext()) {
				Difference difference = (Difference) differences.next();
	
				System.out.println("DIFFERENCE IS ::: " + difference);
				for (int i = 0; i <= differenceList.size(); i++) {
	
					String node1 = difference.getControlNodeDetail().getNode().toString();
					List<String> items = new ArrayList<String>();
					if (node1.contains(":")) {
						items = Arrays.asList(node1.split(":"));
					} else {
						items = Arrays.asList(node1.split("\""));
					}
					System.out.println("the value of the item is   " + items.size());
					System.out.println("The value of the item i s " + items);
					s.put(items.get(0), items.get(1));
					List<String> item = new ArrayList<String>();
					String node2 = difference.getTestNodeDetail().getNode().toString();
					if (node2.contains(":")) {
						item = Arrays.asList(node2.split(":"));
					} else {
						item = Arrays.asList(node2.split("\""));
					}
					s1.put(item.get(0), item.get(1));
				}
			}
			
		} catch (Exception e) {
	        throw new RuntimeException("XML processing failed: " + e.getMessage(), e);
	    }
		map.put("originalfile", s);
		map.put("comparefile", s1);
		return map;
	}

	/**
	 * Upload License Code which return the String and this String is used in
	 * Base State to Upload License from Backend
	 * 
	 * @throws UnsupportedEncodingException
	 */
	public void uploadlicense() throws UnsupportedEncodingException {
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		String FilePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"doc//interrad.lic";
		String str = "";
		File licensefile = new File(FilePath);
		FileInputStream fis = null;
		try {
			fis = new FileInputStream(licensefile);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		byte[] data = new byte[(int) licensefile.length()];
		try {
			fis.read(data);
		} catch (IOException e) {
			e.printStackTrace();
		}
		try {
			fis.close();
		} catch (IOException e) {
			e.printStackTrace();
		}

		try {
			str = new String(data, "UTF-8");
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
		Vector<String> License = new Vector<String>();
		License.add(str);
		try {
			AdminBaton.execute("uploadVMLicense", License);
			Browser.getBrowserInstance().getDriverInstance().navigate().refresh();
		}

		catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * This Method is to import Test Plan from API
	 * 
	 * @throws XmlRpcException
	 */

	public void importTestPlan() throws XmlRpcException {
		System.out.println("The value under the arear is   ");
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		String Path = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"batonDump"+File.separator+"TestPlan"+File.separator+"DefaultTestPlan";
		File file1 = new File(Path);
		if (file1.isDirectory()) {
			for (String Testplan : file1.list()) {
				Vector importtestplan = new Vector();
				FileReader testplanFile = null;
				try {
					testplanFile = new FileReader(Path + File.separator + Testplan);
					File file = new File(testplanFile.toString());

					String testPlanData = readFile(Path + File.separator + Testplan);

					try {
						importtestplan.addElement(testPlanData);
						AdminBaton.execute("Planner.TestPlans.xmlImport", importtestplan);
					} catch (Exception e) {
						e.printStackTrace();
					}

					importtestplan.clear();
					try {
						testplanFile.close();
					} catch (Exception e) {
						e.printStackTrace();
					}
				} catch (Exception e) {
					e.printStackTrace();
				}

			}
		}

	}

	public void importSingleTestPlan(String Path) throws XmlRpcException {
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		File file1 = new File(Path);
		if (file1.isFile()) {
			Vector importtestplan = new Vector();
			FileReader testplanFile = null;
			try {
				testplanFile = new FileReader(Path);
				File file = new File(testplanFile.toString());
				String testPlanData = readFile(Path);
				try {
					importtestplan.addElement(testPlanData);
					AdminBaton.execute("Planner.TestPlans.xmlImport", importtestplan);
				} catch (Exception e) {
					e.printStackTrace();
				}
				importtestplan.clear();
				try {
					testplanFile.close();
				} catch (Exception e) {
					e.printStackTrace();
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

	/**
	 * This is internal Method used in Importing Test Plan
	 */
	public String readFile(String file) {

		File fileHandle = new File(file);
		Scanner scanner = null;
		String data = "";
		try {
			scanner = new Scanner(fileHandle);
			while (scanner.hasNext()) {
				data = data + scanner.nextLine().trim();
			}
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		return data;

	}

	/**
	 * This Code is used to check whether Ok button Present on Pop Ip when new
	 * Baton is installed and if nopt present it will move ahead and do rest of
	 * all code
	 */
	public void clickOKOnPopUP() {
		try {

			Browser.getBrowserInstance().delay(5);
			WebElement popUp = null;
			popUp = ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj();
			WebUtility.accessWebUtility().selectPopupFormButton(popUp, "doNothingButton");
		} catch (Exception e) {
			System.out.println("Baton is not newly installed");
		}
	}

	/**
	 * This is used to change the SMTP Setting
	 */

	public void changeSMTPSetting() {
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector SMTP = new Vector();
		SMTP.addElement("btnreg4@nda.interrasystems.com");
		SMTP.addElement("192.168.4.181");
		SMTP.addElement(new Integer("25"));
//		SMTP.addElement("btnreg4@nda.interrasystems.com");
//		SMTP.addElement("xp2kal1");
		
		try {
			AdminBaton.execute("Setup.Settings.MailSettings.change", SMTP);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public Response uploadlicense(String FilePath) throws UnsupportedEncodingException {
		Response response = null;		
		String LicensePath =FilePath;
		String jsonStr = null;
		JSONObject json = new JSONObject();
	
		byte[] bytes;
		try {
			bytes = Files.readAllBytes(Paths.get(LicensePath));		
			json.put("action", "upload_vm_license");
			json.put("content",new String(bytes,"ISO-8859-1") );
			jsonStr = JSONValue.toJSONString(json);
			
			String url = Configuration.accessConfiguration().getRestAPIBaseURL() + "license";		
			response = RestCall.accessRestCall().doPost(url, json, null);
			
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return response;
		}

	
	public Response uploadlicenseUsingRestAPI(String FilePath) throws UnsupportedEncodingException {
		Response response = null;		
		String LicensePath =FilePath;
		String jsonStr = null;
		JSONObject json = new JSONObject();
		byte[] bytes;
		try {
			for (int i = 1; i <= 2; i++) {				 
			bytes = Files.readAllBytes(Paths.get(LicensePath));		
			json.put("action", "upload_vm_license");
			json.put("content",new String(bytes,"ISO-8859-1") );
			jsonStr = JSONValue.toJSONString(json);
			
			String url = Configuration.accessConfiguration().getRestAPIBaseURL() + "license";		
			response = RestCall.accessRestCall().doPost(url, json, null);
			System.out.println(response.asString());

		//	Browser.getBrowserInstance().delay(20);
			 boolean licenseUploaded = false;

		        while (!licenseUploaded) {
		            if (checkLicenseUpload()) {
		                licenseUploaded = true;
		                System.out.println("License uploaded successfully!");
		            } else {
		                System.out.println("License not uploaded yet. Waiting...");
		                try {
		                    TimeUnit.SECONDS.sleep(5);  // Wait for 5 seconds before checking again
		                } catch (InterruptedException e) {
		                    e.printStackTrace();
		                }
		            }
		        }
			
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			System.out.println("License Upload = "+ e.getMessage());
			e.printStackTrace();
		}
		return response;
	}
	
	public boolean checkLicenseUpload() throws UnsupportedEncodingException {
		Response response = null;	
		String jsonStr = null;
		JSONObject json = new JSONObject();
		String LicStatus = null;
		String token = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");
		byte[] bytes;
		try {
			String url = Configuration.accessConfiguration().getRestAPIBaseURL() + "license";		
			response = RestCall.accessRestCall().doGet(url, token);
			 
			JSONArray array = new JSONArray(response.getBody().asString());  
			for(int i=0; i < array.length(); i++)   
			{  
				JSONObject object = array.getJSONObject(i);
				LicStatus =  object.getString("upload_status");

				
			}
			//LicStatus = Parser.getKeyValueFromJson(response.getBody().asString(), "upload_status");
			
			
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		//return "completed";
		return LicStatus.equals("completed");
	}
	

	/*****************************************************************************************
	 * This API is used to create customized license by copying all feature
	 * license to another.
	 * 
	 * @param licName
	 * @param listofFeature
	 * @param newLic
	 * @throws IOException
	 *****************************************************************************************/

	public void createCustomizedLicense(String licName, ArrayList<String> listofFeature, String newLic)
			throws IOException {

		TLM.accessTLM().addReport(" [ Report | ALB ] : This API creates customized license ...", 1);		
		    try {
		     
		        BufferedReader reader = new BufferedReader(new FileReader(licName));
		        StringBuilder contentBuilder = new StringBuilder();
		        String line;
		        while ((line = reader.readLine()) != null) {
		            contentBuilder.append(line).append("\n");
		        }
		        reader.close();
		        String content = contentBuilder.toString();
		      
		        for (String feature : listofFeature) {		            
		            String featureLineRegex = "(?m)^FEATURE\\s+" + Pattern.quote(feature) + ".*\\n";
		            content = content.replaceAll(featureLineRegex, "");
		            content = content.replace("\r\n", "\n");
		            String machineBlockRegex = "^" + Pattern.quote(feature) + "\\s*\\n"
		                    + "\\s*-----BEGIN MACHINE FILE-----\\s*\\n"
		                    + ".*?"
		                    + "-----END MACHINE FILE-----\\s*\\n?";

		            Pattern pattern = Pattern.compile(machineBlockRegex, Pattern.DOTALL | Pattern.MULTILINE);
		            Matcher matcher = pattern.matcher(content);
		            content = matcher.replaceAll("");
		        }

		        BufferedWriter writer = new BufferedWriter(new FileWriter(newLic));
		        writer.write(content);
		        writer.close();
		        System.out.println("Customized license file created at: " + newLic);

		    } catch (IOException e) {
		        System.err.println("Error processing license file: " + e.getMessage());
		        throw e;
		    }
		

		
	}
	
	
	public void createCustomizedLicenseContains(String licName, ArrayList<String> listofFeature, String newLic)
			throws IOException {
		TLM.accessTLM().addReport(" [ Report | ALB ] : This API creates customized license ...", 1);

		try {
		    BufferedReader reader = new BufferedReader(new FileReader(licName));
		    StringBuilder contentBuilder = new StringBuilder();
		    String line;
		    while ((line = reader.readLine()) != null) {
		        contentBuilder.append(line).append("\n");
		    }
		    reader.close();
		    String content = contentBuilder.toString();

		    for (String feature : listofFeature) {
		        // 1. Remove FEATURE lines that contain the feature string anywhere in the name
		        String featureLineRegex = "(?m)^FEATURE\\s+\\S*" + Pattern.quote(feature) + "\\S*\\s+.*\\n";
		        content = content.replaceAll(featureLineRegex, "");

		        // 2. Remove the entire machine block associated with features containing the string
		        String machineBlockRegex = "(?m)^\\s*\\S*" + Pattern.quote(feature) + "\\S*\\s*\\n"
		                + "\\s*-----BEGIN MACHINE FILE-----\\s*\\n"
		                + ".*?"
		                + "-----END MACHINE FILE-----\\s*\\n?";

		        Pattern pattern = Pattern.compile(machineBlockRegex, Pattern.DOTALL | Pattern.MULTILINE);
		        Matcher matcher = pattern.matcher(content);
		        content = matcher.replaceAll("");
		    }

		    BufferedWriter writer = new BufferedWriter(new FileWriter(newLic));
		    writer.write(content);
		    writer.close();
		    System.out.println("Customized license file created at: " + newLic);

		} catch (IOException e) {
		    System.err.println("Error processing license file: " + e.getMessage());
		    throw e;
		}




		
	}

	public void Comment_All_License(String licName, String newLic) throws IOException {

		TLM.accessTLM().addReport(" [ Report | ALB ] : This API comment all feature of licens ...", 1);

		File src = new File(licName);
		File dest = new File(newLic);
		FileUtils.copyFile(src, dest);
		try {
			String line = null;
			String lines = "";
			File f1 = new File(newLic);
			FileReader fr = new FileReader(f1);
			BufferedReader br = new BufferedReader(fr);
			for (line = br.readLine(); line != null; line = br.readLine()) {
				if (line.contains("FEATURE")) {
					line = line.replace("FEATURE", "##FEATURE");
				}
				lines = lines + line + "\n";
			}
			fr.close();
			br.close();

			FileWriter fw = new FileWriter(f1);
			BufferedWriter out = new BufferedWriter(fw);
			out.write(lines);
			out.flush();
			out.close();
		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}

	public void Uncomment_any_Feature(String licName, ArrayList<String> listofFeature) throws IOException {
		TLM.accessTLM().addReport(" [ Report | ALB ] : This API is used to Uncomment any feature ...", 1);

		File src = new File(licName);
		// File dest = new File(newLic);
		// FileUtils.copyFile(src, dest);
		try {
			String line = null;
			String lines = "";
			File f1 = new File(licName);
			FileReader fr = new FileReader(f1);
			BufferedReader br = new BufferedReader(fr);
			for (line = br.readLine(); line != null; line = br.readLine()) {
				for (String str : listofFeature) {
					if (line.contains("##FEATURE") && (line.contains(str))) {
						line = line.replace("##FEATURE", "FEATURE");
					}
				}
				lines = lines + line + "\n";
			}
			fr.close();
			br.close();

			FileWriter fw = new FileWriter(f1);
			BufferedWriter out = new BufferedWriter(fw);
			out.write(lines);
			out.flush();
			out.close();
		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}

	public String getFTPPathAsSharedLocationForUpgrade() {
		if (this.getMachinePlatform() == "Win") {
			return "\\\\192.168.4.181\\BatonGuiAutomation_FTP\\BatonDump";
		} else {
			return "/Volumes/BatonGuiAutomation_FTP/BatonDump";
		}
	}
	public String getSharedLocationPathof181machine() {
		if (this.getMachinePlatform() == "Win") {
			return "\\\\192.168.4.181\\BatonGuiAutomation_SHARED\\batondump";
		} else {
			return "/Volumes/BatonGuiAutomation_SHARED/BatonDump";
		}
	}

	public String getSharedLocationPathForUpgrade() {
		if (this.getMachinePlatform() == "Win") {
			return "\\\\minnie\\batonguiautomation_shared\\batondump";
		} else {
			return "/Volumes/Batonguiautomation_SHARED/BatonDump";
		}
	}

	/***********************************************************************************
	 * This API is used to get all the details of the License page.
	 * 
	 **********************************************************************************/
	public Map<String, List<Map<String, ArrayList<String>>>> getLicenseDetail() {

		TLM.accessTLM().addReport(" [ Report | ALB ] : This API is used to get the License page details ...", 1);

		Map<String, List<Map<String, ArrayList<String>>>> retMap = new HashMap<String, List<Map<String, ArrayList<String>>>>();
		Map<String, ArrayList<String>> innerMap = new HashMap<String, ArrayList<String>>();
		List<Map<String, ArrayList<String>>> list = new ArrayList<Map<String, ArrayList<String>>>();

		SuiteUtility.accessSuiteUtility().selectMenuTab("SETUP", 1);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals("License")) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim() + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(15);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		String header = null;
		Table table = null;
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for (WebElement elm : ElementParser.accessParser().getListOfElements("ALL", form)) {
			if (elm.getTagName().equals("div") && elm.getAttribute("class").contains("titlebarDiv")) {
				header = elm.getText();
			}
			if (elm.getTagName().equals("table") && elm.getAttribute("class").contains("licenseTable")) {
				table = new Table(elm);
				int row = table.getRowCount();
				for (int i = 0; i < row; i++) {
					int col = table.getColCountOfRow(i);
					ArrayList<String> list1 = new ArrayList<String>();
					try {
						for (int j = 0; j < col; j++) {
							list1.add(table.getCellInstance(i, j + 1).getText());
							innerMap.put(table.getCellInstance(i, 0).getText(), list1);
							list.add(innerMap);
						}
					} catch (Exception e) {
					}

				}
			}
			if (null != header && !(list.isEmpty())) {
				retMap.put(header, list);
			}
		}
		return retMap;
	}
	
	
	public LinkedHashMap<String, String>  getLicenseInfo(String service , LinkedHashMap<String, String> map) {
		Navigator.navigateTo("License");
		WebElement elem1 = Browser.getBrowserInstance().getDriverInstance()
				.findElement(By.xpath("//div[@type='"+service+"']"));
		WebUtilityNew.accessWebUtilityNew().clickElement(elem1);
		Table table = null;
		//LinkedHashMap<String, String> map = new LinkedHashMap<String, String>();
		
		
		String LicenseStatus = "//div[@data-dojo-attach-point='LicenseStatusContainer']//table[contains(@class,'licenseTable')]//td[1]";
		String LicenseStatusVal = "//div[@data-dojo-attach-point='LicenseStatusContainer']//table[contains(@class,'licenseTable')]//td[2]";
		
//		for (WebElement elem : Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(LicenseStatus))) {
//			for (WebElement elem2 : Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(LicenseStatusVal))) {
//				System.out.println("elem2=  " + elem2.getText());
//					
//				}
//		
//			
//		}
		

		List<WebElement> statusElements = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(LicenseStatus));
		List<WebElement> valueElements = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(LicenseStatusVal));
		
		// Ensure both lists have the same size before iterating
		//if (statusElements.size() == valueElements.size()) {
		    for (int i = 0; i < statusElements.size(); i++) {
		        WebElement statusElement = statusElements.get(i);
		        WebElement valueElement = valueElements.get(i);
		
		        System.out.println("License Status: " + statusElement.getText());
		        System.out.println("Corresponding Value: " + valueElement.getText());
		        map.put( statusElement.getText(),valueElement.getText() );
		    }

		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for (WebElement elm : ElementParser.accessParser().getListOfElements("div", form)) {
			if (null != elm.getAttribute("data-dojo-attach-point")
					&& elm.getAttribute("data-dojo-attach-point").equals("LicenseStatusContainer")) {
				for (WebElement elem : ElementParser.accessParser().getListOfElements("table", elm)) {
					if (elem.getAttribute("class").contains("licenseTable")) {
						table = new Table(elem);
						int row = table.getRowCount();
						for (int i = 1; i < row; i++) {
							if (null != table.getCellInstance(i, 0) && null != table.getCellInstance(i, 1)) {
								for (WebElement wb : ElementParser.accessParser().getListOfElements("ALL",
										table.getCellInstance(i, 1))) {
									if (wb.getTagName().equals("div") && null != wb.getAttribute("class")) {
										map.put(table.getCellInstance(i, 0).getText(), wb.getAttribute("class"));
									}
								}
							}
						}
					}
				}
			}
		}
		elem1 = Browser.getBrowserInstance().getDriverInstance()
				.findElement(By.xpath("//div[@type='"+service+"']"));
		WebUtilityNew.accessWebUtilityNew().clickElement(elem1);
		
		
		form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for (WebElement elm : ElementParser.accessParser().getListOfElements("div", form)) {
			if (null != elm.getAttribute("data-dojo-attach-point")
					&& elm.getAttribute("data-dojo-attach-point").equals("LicenseInfoContainer")) {
				for (WebElement elem : ElementParser.accessParser().getListOfElements("table", elm)) {
					if (elem.getAttribute("class").contains("licenseTable")) {
						table = new Table(elem);
						int row = table.getRowCount();
						for (int i = 1; i < row; i++) {
							if (null != table.getCellInstance(i, 0) && null != table.getCellInstance(i, 1)) {
								for (WebElement wb : ElementParser.accessParser().getListOfElements("ALL",
										table.getCellInstance(i, 1))) {
									if (wb.getTagName().equals("div") && null != wb.getAttribute("class")) {
											}
									else {
										map.put(table.getCellInstance(i, 0).getText(), table.getCellInstance(i, 1).getText());
										
									}
								}
							}
						}
					}
				}
			}
		}
				
		return map;
	}


	// This Api is used for Watch Folder _mIgration code specific for Mac and
	// window
	public String getWatchFolderPathMigration() {
		if (this.getMachinePlatform() == "Win") {
			return "\\\\192.168.4.181\\batonguiautomation_shared\\batondump\\watchfolder_migration";
		} else {
			return "/Volumes/BatonGuiAutomation_SHARED/BatonDump/WatchFolder_Migration";
		}
	}

	// This Api is used for Watch Folder _mIgration code specific for Mac and
	// window for FTP location
	public String getWatchFolderFTPPathMigration() {
		if (this.getMachinePlatform() == "Win") {
			return "ftp://btngui@192.168.4.181/BatonDump/WatchFolder_Migration";
		} else {
			// TODO:Validate with respect to Mac
			return "/Volumes/BatonGuiAutomation_SHARED/BatonDump/WatchFolder_Migration";
		}
	}

	// This Api is used for Watch Folder _mIgration code specific for Mac and
	// window for FTP location
	public String getWatchFolderFTPPathMigrationCopyFile() {
		if (this.getMachinePlatform() == "Win") {
			return "\\\\192.168.4.181\\BatonGuiAutomation_FTP\\BatonDump\\WatchFolder_Migration";
		} else {
			// TODO:Validate with respect to Mac
			return "/Volumes/BatonGuiAutomation_SHARED/BatonDump/WatchFolder_Migration";
		}
	}

	public String getWatchFolderSuiteSharedPath() {
		if (this.getMachinePlatform() == "Win") {
			return "\\\\192.168.4.181\\BatonGuiAutomation_SHARED\\BatonDump\\WatchFolderSuite\\";
		} else {
			return "/Volumes/BatonGuiAutomation_SHARED/BatonDump/WatchFolderSuite/";
		}
	}

	public String getWatchFolderSuiteFTPPath() {
		return "ftp://btngui@192.168.4.181/BatonDump/WatchFolderSuite/";
	}

	public String getWatchFolderSuiteFTPCopyPath() {
		if (this.getMachinePlatform() == "Win") {
			return "\\\\192.168.4.181\\BatonGuiAutomation_FTP\\BatonDump\\WatchFolderSuite\\";
		} else {
			return "/Volumes/BatonGuiAutomation_FTP/BatonDump/WatchFolderSuite/";
		}
	}

	public void deleteExecutables(String nameOfExecutable) {
		String run = "taskkill /IM " + nameOfExecutable + " /f";
		try {
			Runtime.getRuntime().exec(run);
		} catch (IOException e) {
			e.printStackTrace();
		}
		// taskkill /IM PsExec.exe /f
	}

	public void DeleteAllTasksAPI() {
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	public void DeleteAllProfiledTasksAPI() {
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Profiles.deleteAllProfiles", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/***  Delete all Alert using API  ***/
	public void deleteAllAlertApi() {
		/** Delete Alerts. */
		try {
			AdminBaton.execute("Planner.Alerts.removeAll", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	/**
	 * For Content Location Task
	 */

	public String waitforFinishTask(String taskID) throws XmlRpcException, IOException {
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		String finishTask = null;
		int limitWaitTime = 0;
		while (limitWaitTime < 850) {
			Vector finishedstatus = new Vector();
			finishedstatus.add(taskID);
			Object result = AdminBaton.execute("Tasks.taskInfo", finishedstatus);
			String resultString = String.valueOf(result);
			if (resultString.contains("status=Finished")) {
				finishTask = "The Verification of the Scheduled task is Completed";
				return finishTask;

			} else if (resultString.contains("status=Aborted")) {
				finishTask = "The file has been aborted";
				return finishTask;
			} else if (resultString.contains("status=Cancelled")) {
				finishTask = "The file has been cancelled";
				return finishTask;
			}

			else {
				TLM.accessTLM().addReport(" [ REPORT | Smart Folder ] :MESS : Task Is In InProgress State", 1);
				Browser.getBrowserInstance().delay(10);
				limitWaitTime += 1;
			}

		}
		return finishTask;

	}

	/**
	 * For the File Value count
	 */

	public List<String> getObjectslistFromFolder(String bucketName, String folderKey, AmazonS3 s3client) {

		ListObjectsRequest listObjectsRequest = new ListObjectsRequest().withBucketName(bucketName)
				.withPrefix(folderKey + "/");

		List<String> keys = new ArrayList<>();

		ObjectListing objects = s3client.listObjects(listObjectsRequest);
		for (;;) {
			List<S3ObjectSummary> summaries = objects.getObjectSummaries();
			if (summaries.size() < 1) {
				break;
			}
			summaries.forEach(s -> keys.add(s.getKey()));
			keys.removeIf(Str -> Str.endsWith("/"));
			objects = s3client.listNextBatchOfObjects(objects);
		}

		return keys;
	}

	/**
	 * To get the size of the File
	 */
	public TreeMap<String, Long> getObjectslistSizeFromFolder(String bucketName, String folderKey, AmazonS3 s3client) {
		TreeMap<String, Long> map = new TreeMap<String, Long>();
		ListObjectsRequest listObjectsRequest = new ListObjectsRequest().withBucketName(bucketName)
				.withPrefix(folderKey + "/");

		List<String> keys = new ArrayList<>();

		ObjectListing objects = s3client.listObjects(listObjectsRequest);
		for (;;) {
			List<S3ObjectSummary> summaries = objects.getObjectSummaries();
			if (summaries.size() < 1) {
				break;
			}
			summaries.forEach(s -> map.put(s.getKey(), s.getSize()));
			objects = s3client.listNextBatchOfObjects(objects);
		}

		return map;
	}

	/*
	 * To delete file sin S3 location
	 */
	public void deleteFilesInDirectory(String bucketName, String prefix, AmazonS3 s3client) {
		String delimiter = "/";
		if (!prefix.endsWith(delimiter)) {
			prefix += delimiter;
		}
		ListObjectsRequest listObjectsRequest = new ListObjectsRequest().withBucketName(bucketName).withPrefix(prefix);

		ObjectListing objects = s3client.listObjects(listObjectsRequest);
		for (S3ObjectSummary summary : objects.getObjectSummaries()) {
			if (!summary.getKey().endsWith("/") || summary.getKey().contains(".")) {
				s3client.deleteObject(bucketName, summary.getKey());
			}
		}
	}

	public TreeMap<String, Long> getSizeoffilefromFolder_GCS(String bucketname, String Foldername,
			Storage storageclient) {

		TreeMap<String, Long> map = new TreeMap<String, Long>();
		try {

			Page<Bucket> bucks = (Page<Bucket>) storageclient.list(BucketListOption.pageSize(100));

			for (Bucket b : bucks.getValues()) {
				if (b.getName().equalsIgnoreCase(bucketname)) {
					Page<Blob> blbs = (Page<Blob>) b.list(BlobListOption.prefix(Foldername + "/"));
					for (Blob bl : blbs.getValues()) {
						String name = bl.getName();
						Long size = bl.getSize();
						map.put(name, size);
						System.out.println(name);
						System.out.println(size);

					}
					break;
				}
			}
		} catch (Exception e) {
			System.out.println("Unable to get GCS bucket listing: " + e);
		}
		return map;

	}

	public List<String> getObjectslistFromFolder_GCS(String bucketname, String Foldername, Storage storageclient) {

		List<String> names = new ArrayList<>();
		try {

			Page<Bucket> bucks = (Page<Bucket>) storageclient.list(BucketListOption.pageSize(100));

			for (Bucket b : bucks.getValues()) {
				if (b.getName().equalsIgnoreCase(bucketname)) {
					Page<Blob> blbs = (Page<Blob>) b.list(BlobListOption.prefix(Foldername + "/"));
					for (Blob bl : blbs.getValues()) {
						String name = bl.getName();
						names.add(name);
						// Long size = bl.getSize();
						// System.out.println(size);

					}
					break;
				}
			}
		} catch (Exception e) {
			System.out.println("Unable to get GCS bucket listing: " + e);
		}
		return names;

	}

	public void DeleteFilesAndFolder_GCS(String bucketname, String Foldername, Storage storageclient) {

		List<String> names = new ArrayList<>();
		try {

			Page<Bucket> bucks = (Page<Bucket>) storageclient.list(BucketListOption.pageSize(100));

			for (Bucket b : bucks.getValues()) {
				if (b.getName().equalsIgnoreCase(bucketname)) {
					Page<Blob> blbs = (Page<Blob>) b.list(BlobListOption.prefix(Foldername + "/"));

					for (Blob bl : blbs.getValues()) {
						bl.getName();
						bl.delete();

					}
					break;
				}
			}
		} catch (Exception e) {
			System.out.println("Unable to get GCS bucket listing: " + e);
		}

	}

	public void CreateFolder_GCS(String BucketName, String Foldername, Storage storage) {

		BlobId blobId = BlobId.of(BucketName, Foldername + "/");
		BlobInfo blobInfo = BlobInfo.newBuilder(blobId).setContentType("text/plain").build();
		storage.create(blobInfo);

	}

	public List<String> listDirectory(FTPClient ftpClient, String currentDir, String parentDir) throws Exception {
		List<String> names = new ArrayList<>();
		String dirToList = parentDir;
		if (!currentDir.equals("")) {
			if (dirToList.trim().isEmpty()) {
				dirToList += currentDir;
			} else {
				dirToList += "/" + currentDir;
			}
		}
		FTPFile[] subFiles = ftpClient.listFiles(dirToList);
		if (subFiles != null && subFiles.length > 0) {
			for (FTPFile aFile : subFiles) {
				String currentFileName = aFile.getName();
				if (currentFileName.equals(".") || currentFileName.equals("..")) {
					continue;
				}
				if (aFile.isDirectory()) {
					names.addAll(listDirectory(ftpClient, currentFileName, dirToList));
				} else {
					names.add(currentFileName);
				}
			}
		}
		return names;
	}

	public List<String> listDirectoryFiles_FTP(FTPClient ftpClient, String folderName) throws Exception {
		List<String> names = new ArrayList<>();
		ftpClient.changeWorkingDirectory("/test/clip.dir/");
		showServerReply(ftpClient);
		names = new ArrayList<>();
		names = listDirectory(ftpClient, folderName, "");
		return names;
	}

	public void DeleteDirectoryFiles_FTP(FTPClient ftpClient, String currentDir, String parentDir) throws Exception {
		// List<String> names = new ArrayList<>();
		ftpClient.changeWorkingDirectory("/test/clip.dir/");
		ftpClient.deleteFile(currentDir);
		showServerReply(ftpClient);
		// names = new ArrayList<>();
		// names = listDirectory(ftpClient, folderName, "");
		// return names;

		// List<String> names = new ArrayList<>();
		// String dirToList = parentDir;
		// if (!currentDir.equals("")) {
		// if (dirToList.trim().isEmpty()) {
		// dirToList += currentDir;
		// } else {
		// dirToList += "/" + currentDir;
		// }
		// }
		// FTPFile[] subFiles = ftpClient.listFiles(dirToList);
		// if (subFiles != null && subFiles.length > 0) {
		// for (FTPFile aFile : subFiles) {
		// String currentFileName = aFile.getName();
		//// if (currentFileName.equals(".") || currentFileName.equals("..")) {
		//// continue;
		//// }
		// if (aFile.isDirectory()) {
		//// names.addAll(listDirectory(ftpClient, currentFileName, dirToList));
		//
		// } else {
		// names.add(currentFileName);
		// }
		// }
		// }
		// return names;

	}

	public TreeMap<String, Long> getSizeoffilefromFolder_FTP(FTPClient ftpClient, String currentDir, String parentDir)
			throws IOException {

		TreeMap<String, Long> map = new TreeMap<String, Long>();
		TreeMap<String, Long> map1 = new TreeMap<String, Long>();

		try {
			ftpClient.changeWorkingDirectory("/test/clip.dir/");
			List<String> names = new ArrayList<>();
			String dirToList = parentDir;
			if (!currentDir.equals("")) {
				if (dirToList.trim().isEmpty()) {
					dirToList += currentDir;
				} else {
					dirToList += "/" + currentDir;
				}
			}
			FTPFile[] subFiles = ftpClient.listFiles(dirToList);
			if (subFiles != null && subFiles.length > 0) {
				for (FTPFile aFile : subFiles) {
					String currentFileName = aFile.getName();
					if (currentFileName.equals(".") || currentFileName.equals("..")) {
						continue;
					}
					if (aFile.isDirectory()) {
						map1 = list_nestedDirectory_FileSize(ftpClient, currentFileName, dirToList);
						for (String keys : map1.keySet()) {
							map.put(keys, map1.get(keys));

						}
						map1.clear();
					} else {
						map.put(currentFileName, aFile.getSize());
						// names.add(currentFileName);
					}
				}
			}
			if (map.containsKey(" Thumbs.db") || map.containsKey("Thumbs.db")) {
				map.remove("Thumbs.db");
			}
			return map;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return map1;

	}

	public TreeMap<String, Long> list_nestedDirectory_FileSize(FTPClient ftpClient, String currentDir, String parentDir)
			throws Exception {

		String dirToList = parentDir;
		if (!currentDir.equals("")) {
			if (dirToList.trim().isEmpty()) {
				dirToList += currentDir;
			} else {
				dirToList += "/" + currentDir;
			}
		}
		FTPFile[] subFiles = ftpClient.listFiles(dirToList);
		if (subFiles != null && subFiles.length > 0) {
			for (FTPFile aFile : subFiles) {
				String currentFileName = aFile.getName();
				if (currentFileName.equals(".") || currentFileName.equals("..")) {
					continue;
				}
				if (aFile.isDirectory()) {
					list_nestedDirectory_FileSize(ftpClient, currentFileName, dirToList);
				} else {
					map_FileSize.put(currentFileName, aFile.getSize());
				}
			}
		}
		return map_FileSize;
	}

	public void showServerReply(FTPClient ftpClient) {
		String[] replies = ftpClient.getReplyStrings();
		if (replies != null && replies.length > 0) {
			for (String aReply : replies) {
				// logger.debug("FTP SERVER: " + aReply);
				System.out.println(aReply);
			}
		}
	}

	public List<String> getObjectslistFromFolder_AZURE(String bucketname, String folderName, CloudBlobClient client) {

		try {
			String[] parts = folderName.split("/");
			String parent = parts[0];
			parent = parent.replace("_", "-").toLowerCase();
			List<String> names = new ArrayList<>();

			Iterable<CloudBlobContainer> containers = client.listContainers();
			String prefix = null;
			boolean useFlatBlobListing = true;
			// Specify the blob list which include snapshot blob
			EnumSet<BlobListingDetails> listingDetails = EnumSet.of(BlobListingDetails.SNAPSHOTS);
			BlobRequestOptions options = null;
			OperationContext opContext = null;
			for (CloudBlobContainer container : containers) {
				// System.out.println(container.getName());
				if (container.getName().trim().equalsIgnoreCase(parent.trim())) {
					prefix = null;
				} else {
					prefix = parent;
				}
				Iterable<ListBlobItem> blobItems = container.listBlobs(prefix, useFlatBlobListing, listingDetails,
						options, opContext);
				for (ListBlobItem blobItem : blobItems) {
					if (blobItem.getUri().toString().contains("net/"+folderName)) {
						// CloudBlob tmp = (CloudBlob)blobItem;
						// System.out.println(tmp.getProperties().getLength());
						String n = blobItem.getUri().toString().split(folderName + "/")[1];
						if (n.startsWith("/") || n.startsWith("\\")) {
							n = n.substring(1);
						}

						String temp = FilenameUtils.getName(URLDecoder.decode(n, "UTF-8"));
						if (!temp.trim().isEmpty()) {

							names.add(temp);
						}
					}
				}
			}

			return names;
		} catch (Exception e) {
			return null;
		}

	}

	public TreeMap<String, Long> getSizeoffilefromFolder_AZURE(String bucketname, String folderName,
			CloudBlobClient client) {

		try {
			String[] parts = folderName.split("/");
			String parent = parts[0];
			parent = parent.replace("_", "-").toLowerCase();
			List<String> names = new ArrayList<>();
			TreeMap<String, Long> map = new TreeMap<String, Long>();
			long Size;

			Iterable<CloudBlobContainer> containers = client.listContainers();
			String prefix = null;
			boolean useFlatBlobListing = true;
			// Specify the blob list which include snapshot blob
			EnumSet<BlobListingDetails> listingDetails = EnumSet.of(BlobListingDetails.SNAPSHOTS);
			BlobRequestOptions options = null;
			OperationContext opContext = null;
			for (CloudBlobContainer container : containers) {
				// System.out.println(container.getName());
				if (container.getName().trim().equalsIgnoreCase(parent.trim())) {
					prefix = null;
				} else {
					prefix = parent;
				}
				Iterable<ListBlobItem> blobItems = container.listBlobs(prefix, useFlatBlobListing, listingDetails,
						options, opContext);
				for (ListBlobItem blobItem : blobItems) {
					if (blobItem.getUri().toString().contains("net/"+folderName)) {
						CloudBlob tmp = (CloudBlob) blobItem;
						Size = tmp.getProperties().getLength();
						String n = blobItem.getUri().toString().split(folderName + "/")[1];
						if (n.startsWith("/") || n.startsWith("\\")) {
							n = n.substring(1);
						}

						String temp = FilenameUtils.getName(URLDecoder.decode(n, "UTF-8"));
						if (!temp.trim().isEmpty()) {
							map.put(temp, Size);
						}
					}
				}
			}

			return map;
		} catch (Exception e) {
			return null;
		}

	}

	public void DeleteFilesAndFolder_AZURE(String getvalue_Accountname, String foldernmae, CloudBlobClient storage) {
		try {

			CloudBlobContainer containerNew = storage.getContainerReference(foldernmae.toLowerCase().replace("_", "-"));
			containerNew.deleteIfExists();
			// Thread.sleep(31000);
			while (containerNew.exists()) {
				Thread.sleep(1000);
			}
		} catch (Exception e) {

		}

	}

	public void CreateFolder_AZURE(String getvalue_Accountname, String foldername, CloudBlobClient storage) {

		try {
			CloudBlobContainer containerNew = storage.getContainerReference(foldername.toLowerCase().replace("_", "-"));
			int count = 0;
			int maxTries = 3;
			while (true) {
				try {
					containerNew.createIfNotExists();
					break;
				} catch (Exception e) {
					if (e.getMessage().contains("Try operation later")) {
						System.out.println(e.getMessage());
						Thread.sleep(31000);
						if (++count == maxTries)
							throw e;
					} else {
						throw e;
					}
				}
			}
			BlobContainerPermissions permissions = containerNew.downloadPermissions();
			permissions.setPublicAccess(BlobContainerPublicAccessType.BLOB);
			containerNew.uploadPermissions(permissions);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

	}

	public void unzip(String zipFilePath, String destDir) {
		File dir = new File(destDir);
		// create output directory if it doesn't exist
		if (!dir.exists())
			dir.mkdirs();
		FileInputStream fis;
		// buffer for read and write data to file
		byte[] buffer = new byte[1024];
		try {
			fis = new FileInputStream(zipFilePath);
			ZipInputStream zis = new ZipInputStream(fis);
			ZipEntry ze = zis.getNextEntry();
			while (ze != null) {
				String fileName = ze.getName();
				File newFile = new File(destDir + File.separator + fileName);
				System.out.println("Unzipping to " + newFile.getAbsolutePath());
				// create directories for sub directories in zip
				new File(newFile.getParent()).mkdirs();
				FileOutputStream fos = new FileOutputStream(newFile);
				int len;
				while ((len = zis.read(buffer)) > 0) {
					fos.write(buffer, 0, len);
				}
				fos.close();
				// close this ZipEntry
				zis.closeEntry();
				ze = zis.getNextEntry();
			}
			// close last ZipEntry
			zis.closeEntry();
			zis.close();
			fis.close();
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	TrustManager[] trustAllCerts = new TrustManager[] { new X509TrustManager() {
		public X509Certificate[] getAcceptedIssuers() {
			return null;
		}

		public void checkClientTrusted(X509Certificate[] certs, String authType) {
			// Trust always
		}

		public void checkServerTrusted(X509Certificate[] certs, String authType) {
			// Trust always
		}
	} };

	// Install the all-trusting trust manager

	// Create empty HostnameVerifier
	HostnameVerifier hv = new HostnameVerifier() {
		public boolean verify(String arg0, SSLSession arg1) {
			return true;
		}
	};

	public void createSSLconnection() {
		try {
			SSLContext sc = SSLContext.getInstance("SSL");
			sc.init(null, trustAllCerts, new java.security.SecureRandom());
			HttpsURLConnection.setDefaultSSLSocketFactory(sc.getSocketFactory());
			HttpsURLConnection.setDefaultHostnameVerifier(hv);
		} catch (Exception e) {
			System.out.println("EXCEPTION occurred ::: " + e.getMessage());
		}

	}

	public void ConnectToMachines() throws IOException, InterruptedException {
		String machine88Path = "\\\\192.168.4.84";
		String machine88userName = "nasrd";
		String machine88Passowrd = "CMmzG^t6HUhw";
		String storageloc = getSharedBackupCustomerStreamPath();
		String username = "batonQA";
		String Passsword = "B@70nQ@D#c17";
		String Sharedpath = getSharedLocationPath();
		String sharedpathusername = "media";
		String sharedpathpassword = "CMmzG^t6HUhw";
		String Secondpath = getSecondFTPIPAddress();
		String Thirdpath = getThirdFTPIPAddress();
		Runtime rt = Runtime.getRuntime();
		String command = "net use " + storageloc + " /USER:%userdomain%\\" + username + " " + Passsword;
		String command_two = "net use " + Sharedpath + " /USER:%userdomain%\\" + sharedpathusername + " "
				+ sharedpathpassword;
		String command_three = "net use \\\\" + Secondpath + " /USER:%userdomain%\\" + sharedpathusername + " "
				+ sharedpathpassword;
		String command_four = "net use \\\\" + Thirdpath + " /USER:%userdomain%\\" + sharedpathusername + " "
				+ sharedpathpassword;
		String command_Five = "net use " + machine88Path + " /USER:%userdomain%\\" + machine88userName + " " + machine88Passowrd;
		Process pro = rt.exec(command);
		Process pro1 = rt.exec(command_two);
		Process pro2 = rt.exec(command_three);
		Process pro3 = rt.exec(command_four);
		Process pro4 = rt.exec(command_Five);
		pro.waitFor();
		pro1.waitFor();
		pro2.waitFor();
		pro3.waitFor();
		pro4.waitFor();

	}

	public final WebElement getBatonPopupNew() {

		WebElement popUp = null;
		ArrayList<WebElement> elements = null;
		Browser.getBrowserInstance().delay(1);
		elements = CommonUtility.getListOfElements("BATON_POPUP");

		for (WebElement el : elements) {
			if (el.isDisplayed()) {
				popUp = el;
				break;
			}
		}
		TLM.accessTLM().addReport(
				"[ REPORT | Application Specific Library ] : SuiteUtility module - PopUp found correctly .. ", 1, "EQ",
				popUp == null ? 0 : 1, 1);
		return popUp;

	}

	/************ Testing ***********/
	public WebElement getBatonPopupNew(String popupTitle) {
		WebElement popUp = null;
		String xpath = "//span[text()=\"" + SuiteUtility.accessSuiteUtility().getValue(popupTitle) + "\"]//ancestor::div[@role='dialog']";

		// popUp =
		// Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath));
		for (WebElement elem : Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath))) {
			if (elem.isDisplayed()) {
				System.out.println("");
				popUp = elem;
				break;
			}
		}
		return popUp;
	}

	// public WebElement getBatonPopupNew(String popupTitle) {
	// WebElement popUp = null;
	// String xpath =
	// "//span[text()='"+popupTitle+"']//ancestor::div[@role='dialog']";
	//
	// popUp =
	// Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
	// return popUp;
	// }

	// span[contains(text(),'Status Message') and
	// @data-dojo-attach-point='titleNode']//ancestor::div[@role='dialog']
	// for (WebElement titleElem :
	// CommonUtility.getListOfElements("POPUP_TITLE_BAR")) {
	// System.out.println("Entered");
	// System.out.println(titleElem.getText());
	// if ((titleElem.getAttribute("title") != null &&
	// titleElem.getAttribute("title").equals(popupTitle)) ||
	// titleElem.getText().trim().equals(popupTitle)) {
	// popUp =
	// titleElem.findElement(By.xpath("//ancestor::div[@role='dialog']"));
	// break;
	// }
	// }

	public final int closeBatonPopupNew() {
		WebElement closebtn = null;
		int flag = 0;
		for (WebElement el : CommonUtility.getListOfElements("POPUP_CLOSE_BUTTON")) {
			System.out.println("Checking closing popup");
			System.out.println(SuiteUtility.accessSuiteUtility().checkElementIsClickable(el));
			if (SuiteUtility.accessSuiteUtility().checkElementIsClickable(el) == 1) {
				flag = WebUtilityNew.accessWebUtilityNew().clickElement(el);
				break;
			}
		}
		return flag;
	}

	public final int verifyToastContent(String msg) {
		String content = null;
		WebElement toast = null;
		int flag = 0;
		WebDriverWait wait = new WebDriverWait((WebDriver) Browser.getBrowserInstance().getDriverInstance(), Duration.ofSeconds(2));
		try {
//			toast = wait.until(ExpectedConditions
//					.presenceOfNestedElementLocatedBy(CommonUtility.getElement("TOAST_CONTENTS"), By.xpath("//div")));
			toast = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.growl")));
	        
	        // Get the text content of the toast
	        String toastText = toast.getText();
	        System.out.println("TOAST CONTENTS: " + toastText);
//			toast = CommonUtility.getElement("TOAST_CONTENTS");
//			System.out.println("TOASTCONTENTS>> " + toast.getText());
			if (toastText.contains(SuiteUtility.accessSuiteUtility().getValue(msg)))
				flag = 1;

			TLM.accessTLM().addReport("[ SUITEUTILITY | GETTOASTCONTENT ] VERIFICATION OF TOAST CONTENT ", 1, "EQ",
					flag, 1);
		} catch (Exception e) {
			e.printStackTrace();
			TLM.accessTLM().addReport("[ SUITEUTILITY | GETTOASTCONTENT ] Exception in fetching the content of toast",
					1, "EQ", 1, 0);
		}

		return flag;
	}

	
public final int verifyToastWarningMessage(String msg) {
		
		String content = null;
		WebElement toast = null;
		int flag = 0;
		WebDriverWait wait = new WebDriverWait((WebDriver) Browser.getBrowserInstance().getDriverInstance(), Duration.ofSeconds(20));
		try {
			System.out.println("waiting for element");
			toast = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='growl warning']")));
			toast = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@class='growl warning']"));
			System.out.println("waitinfinished");
			System.out.println("TOASTCONTENTS>> " + toast.getText());
			if (toast.getText().contains(SuiteUtility.accessSuiteUtility().getValue(msg)))
				flag = 1;

			TLM.accessTLM().addReport("[ SUITEUTILITY | GETTOASTCONTENT ] VERIFICATION OF TOAST CONTENT ", 1, "EQ",
					flag, 1);

		} catch (Exception e) {
			TLM.accessTLM().addReport("[ SUITEUTILITY | GETTOASTCONTENT ] Exception in fetching the content of toast",
					1, "EQ", 1, 0);
		}
		return flag;
		}

	public void waitForPageLoading() {
		try {
			new WebDriverWait((WebDriver) Browser.getBrowserInstance().getDriverInstance(),Duration.ofSeconds(10))
					.until(ExpectedConditions.visibilityOf(CommonUtility.getElement("PAGE_LOADING")));
		} catch (Exception e) {
		}
		try {
			new WebDriverWait((WebDriver) Browser.getBrowserInstance().getDriverInstance(), Duration.ofSeconds(30))
					.until(ExpectedConditions.invisibilityOf(CommonUtility.getElement("PAGE_LOADING")));
		} catch (Exception waite) {
			TLM.accessTLM().addReport("THE PAGE IS TAKING TOO MUCH TIME TO LOAD. TIME TAKEN: 30+ SECONDS !!! MESSAGE : "
					+ waite.getMessage(), 1);
		}
	}

	public void selectValueFromDropdownPopup(String value) {
		try {
			WebElement popup = TestplanOR.getDisplayedElement("ALERT_MENU_POPUP");
			WebUtilityNew.accessWebUtilityNew()
					.clickElement(popup.findElement(By.xpath(".//td[text()=\"" + SuiteUtility.accessSuiteUtility().getValue(value) + "\"]")));
			TLM.accessTLM().addReport(
					"[ SUITEUTILITY | SELECTVALUEFROMDROPDOWNPOPUP ] Clicked to select " + value + "in popup.", 1, "EQ",
					1, 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport(
					"[ SUITEUTILITY | SELECTVALUEFROMDROPDOWNPOPUP ] Exception " + e.getMessage() + e.getStackTrace(),
					1, "EQ", 1, 0);
		}

	}
	

	public void selectOptionInOpenedDropdown(String option) {
		int flag = 0;
		String xpath = "//div[@class='dijitPopup dijitMenuPopup']//td[text()=\"" + SuiteUtility.accessSuiteUtility().getValue(option) + "\"]";
		// System.out.println("XP>"+ xpath);
		try {
			ArrayList<WebElement> elements = (ArrayList<WebElement>) Browser.getBrowserInstance().getDriverInstance()
					.findElements(By.xpath(xpath));
			System.out.println("Total ELememnts" + elements.size());
			for (WebElement elem : elements) { 
				 System.out.println("in for elem " + elem.isDisplayed());
				if (elem.isDisplayed()) {
					elem.click();
					flag = 1;
					break;
				}
				else {
					System.out.println("Not display");
				}
			}
		} catch (Exception e) {
			TLM.accessTLM().addReport("[ SELECTOPTIONINDROPDOWN ] || EXCEPTION " + e.getMessage(), 1, "EQ", 1, 0);
			flag = 0;
		}

		TLM.accessTLM().addReport("[ SELECT VALUE IN DROPDOWN ] VALUE >" + option + " selected.", 1, "EQ", flag, 1);
	}

	public void set200RowsPerPage() {
		try {
			TLM.accessTLM().addReport("Clicking on 200 rows per page", 1, "EQ",
					WebUtility.accessWebUtility().clickElement(TestplanOR.getElement("200rowsperpage")), 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Exception in clicking on 200 rows per page.", 1, "EQ", 1, 0);
		}
	}

	/********
	 * 
	 * @param buttonText
	 *            the text on the button to be clicked
	 */
	public int clickOnButtonWithText(String buttonText) {
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		WebElement elem = Browser.getBrowserInstance().getDriverInstance()
				.findElement(By.xpath("//button[text()=\"" + SuiteUtility.accessSuiteUtility().getValue(buttonText) + "\"]"));
		return WebUtilityNew.accessWebUtilityNew().clickElement(elem);
	}
	
	/********
	 * 
	 * @param Advance check
	 *            the text on the button to be clicked
	 */
	public void clickOnAdvanceBtn(WebElement restrictions) {
		try{
			WebUtility.accessWebUtility().clickElement		
		(restrictions.findElement
				(By.xpath("//span[@data-dojo-attach-point='advanceControl']")));
			TLM.accessTLM().addReport("Click on Advance Button.", 1, "EQ", 1, 1);
			
			
		}catch(Exception e) {
			TLM.accessTLM().addReport("Click on Advance Button", 1, "EQ", 1, 0);
			
			
		}
		
		}

	/********
	 * 
	 * @param buttonText
	 *            the text on the button to be clicked
	 */
	public int clickOnButtonWithDOJO(String buttonText) {
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		WebElement elem = Browser.getBrowserInstance().getDriverInstance()
				.findElement(By.cssSelector("button[data-dojo-attach-point=\"" + buttonText + "\"]"));
		return WebUtilityNew.accessWebUtilityNew().clickElement(elem);
	}

	/***********
	 * clicks on the bottom pane button with the given text
	 * 
	 * @param buttonlabel
	 */
	public int clickOnBottomButtonWithLabel(String buttonlabel) {
		//Black Theme Changes
		//String xpath = "//div[@data-dojo-attach-point='buttons']//span[text()=\"" + SuiteUtility.accessSuiteUtility().getValue(buttonlabel) + "\"]";
		String xpath = "//div[@data-dojo-attach-point='buttons']//span[contains(text(),\'" + SuiteUtility.accessSuiteUtility().getValue(buttonlabel) + "\')]";
		WebElement btn = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		return WebUtility.accessWebUtility().clickElement(btn);
	}

	public int checkElementIsClickable(WebElement el) {
		WebDriverWait wait = new WebDriverWait((WebDriver) Browser.getBrowserInstance().getDriverInstance(), Duration.ofSeconds(5));
		WebElement elem = null;
		try {
			elem = wait.until(ExpectedConditions.elementToBeClickable(el));
		} catch (TimeoutException e) {
			elem = null;
		}
		if (elem == null)
			return 0;
		else
			return 1;
	}

	/*
	 * can be used to set F on or off state 1 for on and 0 for off
	 */
	public void setCheckBox(WebElement elem, int state) {
		int flag = 0;
//		System.out.println(elem.getAttribute("aria-checked"));
//		System.out.println(elem.getAttribute("name"));
		try {
			if ((!elem.isSelected() && state == 1) || (elem.isSelected() && state == 0)) {
				elem.click();
				TLM.accessTLM().addReport("Check box set.", 1, "EQ", 1, 1);
			} else {
				System.out.println("IS SELECTED?: " + elem.isSelected());
				elem.click();
				elem.click();
				TLM.accessTLM().addReport("Double clicked. Check box set", 1, "EQ", 1, 1);
			}
		} catch (Exception e) {
			TLM.accessTLM().addReport("Exception while checking box" + e.getMessage(), 1, "EQ", 1, 0);
			// return 0;
		}
		// return flag;
	}



	/**********
	 * can be used to select multiple values in select elements
	 * 
	 * @param selectelem
	 *            the webelement on which operation has to be performed
	 * @param list
	 *            the list of values to be selected in the dropdown
	 * @return
	 */
	public int selectMultipleValuesInSelect(WebElement selectelem, ArrayList<String> list) {
		int flag = 0;

		Select dropdown = new Select(selectelem);

		if (dropdown.isMultiple()) {
			dropdown.deselectAll();
		}
		try {
			// builder.keyDown(Keys.CONTROL);
			for (String textOption : list) {
				dropdown.selectByVisibleText(textOption);
			}
			// builder.keyUp(Keys.CONTROL).build().perform();
			flag = 1;
		} catch (Exception e) {
			flag = 0;
		}
		return flag;
	}
	
	public void DeselectMultiSelectBox(WebElement selectelem) {
		int flag = 0;

		Select dropdown = new Select(selectelem);

		if (dropdown.isMultiple()) {
			dropdown.deselectAll();
		}
		
	}

	public int verifyMultipleValuesInSelect(WebElement selectelem, ArrayList<String> list) {
		/**********
		 * This method is used to verify whether given selected items are same or not 
		 * 
		 * @param selectelem
		 *            the Webelement on which operation has to be performed
		 * @param list
		 *            the list of values to be verify in the dropdown
		 * @return    
		 *            1 if input and output are same else 0
		 */
		Select dropdown = new Select(selectelem);
		List<WebElement> LList = dropdown.getAllSelectedOptions();
		ArrayList<String> L = new ArrayList<>();
		for(WebElement ele : LList) {
			L.add(ele.getText());
		}
		if(list.equals(L)) {
			TLM.accessTLM().addReport("Selected item are same as given in input", 1);
			return 1;
		}
		else {
			TLM.accessTLM().addReport("List are not found same as given in input", 1);
			return 0;
		}
	}
	public void acceptBatonPopup() {
		WebElement okbtn = CommonUtility.getDisplayedElement("POPUP_OK_BUTTON");
		TLM.accessTLM().addReport("Clicking on OK button on popup", 1, "EQ",
				WebUtilityNew.accessWebUtilityNew().clickElement(okbtn), 1);
	}

	public int expandDropdownForLabel(String label) {
		String xpath = "//label[text()=\"" + SuiteUtility.accessSuiteUtility().getValue(label) + "\"]//following::td[@aria-haspopup='true'][1]";
		return WebUtilityNew.accessWebUtilityNew()
				.clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));
	}

	/******
	 * waits for number of elements found using the xpath to match the number
	 * given. Waits for 30 seconds
	 * 
	 * @param xpath
	 *            element path
	 * @param n
	 *            the number fo matches to wait for
	 * @return
	 */
	public WebElement waitForElementsToBe(String xpath, int n) {
		int flag = 0;
		long start = System.currentTimeMillis();
		WebElement elem = null;

		while (((long) System.currentTimeMillis() - start) < 30000) {
			if (Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath)).size() >= n) {
				flag = 1;
				break;
			}
		}
		if (flag == 1) {
			elem = ((ArrayList<WebElement>) Browser.getBrowserInstance().getDriverInstance()
					.findElements(By.xpath(xpath))).get(n - 1);
			return elem;
		} else {
			return null;
		}

	}

	public void setCheckBoxBeforeText(String label) {
		int flag = 0;

		String xpath = "//*[normalize-space(text())=\"" + SuiteUtility.accessSuiteUtility().getValue(label) + "\"]//preceding::input[@type='checkbox'][1]";
		this.waitForElementsToBe(xpath, 1);
		SuiteUtility.accessSuiteUtility()
				.setCheckBox(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)), 1);
	}

	public void closeToastMessageDialog() {
		try {
			CommonUtility.getElement("TOAST_CONTENTS").click();
			TLM.accessTLM().addReport("Closed toast dialog", 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Exception in closing toast msg " + e.getMessage(), 1);
		}
	}

	public WebElement getDisplayedElement(String xpath) {
		try {
			for (WebElement el : Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath))) {
				if (el.isDisplayed())
					return el;
			}
		} catch (Exception e) {
			TLM.accessTLM().addReport("EXCEPTION IN FINDING DISPLAYED ELEMENT " + e.getMessage(), 1);
			return null;
		}

		return Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
	}

	public WebElement returnSelectAfterLabel(String label) {
		String xpath = "//*[normalize-space(text())=\"" + SuiteUtility.accessSuiteUtility().getValue(label) + "\"]//following::select[@multiple]";

		for (WebElement temp : Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath))) {
			if (temp.isDisplayed())
				return temp;
		}

		return (WebElement) Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
	}

	public void howerOnAboutIconAfterText(String text) {
		String xpath = "//*[normalize-space(text())=\"" + SuiteUtility.accessSuiteUtility().getValue(text) + "\"]//following::div[contains(@id,'helpIcon')]";
		WebUtilityNew.accessWebUtilityNew()
				.SelectElement_MouseOver(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));
	}

	public int clickOnSpanTagWithText(String txt) {
		System.out.println(SuiteUtility.accessSuiteUtility().getValue(txt));
		String xpath = "//span[normalize-space(text())=\"" + SuiteUtility.accessSuiteUtility().getValue(txt) + "\"]";
		return WebUtility.accessWebUtility()
				.clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));
	}

	public int clickOnTdWithText(String text) {
		String xpath = "//td[normalize-space(text())=\"" + SuiteUtility.accessSuiteUtility().getValue(text) + "\"]";
		return WebUtilityNew.accessWebUtilityNew()
				.clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));
	}

	/*************** THIRD PANE Restriction - Drop down ***************************************************/
	public void expandRestrictionDropdownInThirdPane(String componentname, int n){
		WebElement thirdpane = TestplanOR.getDisplayedElement("THIRD_PANE");
		WebUtilityNew.accessWebUtilityNew().clickElement(thirdpane.findElements(By.cssSelector("span[componentname='"+componentname+"'] span[class='conditionCell'] span[role='option']")).get(n));	
	}
	
	public void setTextInThirdPaneInputUsingName(String name, int n,String valueToBeSet){
		WebElement thirdpane = TestplanOR.getDisplayedElement("THIRD_PANE");
		WebUtilityNew.accessWebUtilityNew().setElementText(thirdpane.findElements(By.cssSelector("input[name='name']")).get(n), valueToBeSet);		
	}
	/*************** THIRD PANE Restriction - Drop down - END ***************************************************/
	
	
	public int expandDropdownAfterText(String label) {
		String xpath = "//*[normalize-space(text())=\"" + SuiteUtility.accessSuiteUtility().getValue(label) + "\"]//following::span[@role='option'][1]";
		return WebUtilityNew.accessWebUtilityNew()
				.clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));
	}
	
	
	
	public int checkDisplayedTextInTestPlanSetting(String label) {
		String xpath  = "//tr[@nameofnode=\""+SuiteUtility.accessSuiteUtility().getValue(label)+"\"]";
		boolean labelExist = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)).isDisplayed();
		if(labelExist) {
			TLM.accessTLM().addReport("Label exist  ", 1, "EQ", 1, 1);
			return 1;
		}else {
			TLM.accessTLM().addReport("Label Exist ", 1, "EQ", 0, 1);
			return 0;


		}
	}

	public int verifyToolTipText(String text) {
		WebElement tooltip = TestplanOR.getDisplayedElement("TOOLTIP");
		System.out.println("TOOLTIP TEXT > EXPECTED " + text + " ACTUAL: " + tooltip.getText().trim());
		if (tooltip.getText().trim().contains(SuiteUtility.accessSuiteUtility().getValue(text))) {
			TLM.accessTLM().addReport("Verification of the tooltip text ", 1, "EQ", 1, 1);
			return 1;
		} else {
			TLM.accessTLM().addReport("Verification of the tooltip text ", 1, "EQ", 0, 1);
			return 0;
		}
	}

	public WebElement getInputElementAfterText(String text) {
		String xpath = "//*[normalize-space(text())=\"" + SuiteUtility.accessSuiteUtility().getValue(text)
				+ "\"]//following::input[not(@readonly) and not(@aria-disabled='true') and not(@type='hidden')][1]";
		return Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
	}

	/**
	 * Returns the disabled input element after the text.
	 * 
	 * @Usage: //*[normalize-space(text())='TestPlanSettings']//following::input
	 *         [not(@readonly)and not(@aria-disabled='false') and
	 *         not(@type='hidden')][1]
	 */
	public WebElement getDisabledInputElementAfterText(String text) {
		String xpath = "//*[normalize-space(text())=\"" + SuiteUtility.accessSuiteUtility().getValue(text)
				+ "\"]//following::input[not(@readonly)and not(@aria-disabled='false') and not(@type='hidden')][1]";
		return Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
	}

	/*******
	 * returns the checkbox that is in the DOM before mentioned text
	 * 
	 * @param label
	 * @return
	 */
	public WebElement getCheckBoxBeforeText(String label) {
		// String xpath =
		// "//*[normalize-space(text())='"+label+"']//preceding::input[1]";
		// return
		// Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));

		// for (WebElement elem1 :
		// Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath)))
		// {
		// if(elem1.isDisplayed())
		// return elem1;
		// System.out.println("heksjfdklnfdisnbf");
		// }
		// return null;

		// label="Frame Layout";
		String xpath = "//*[normalize-space(text())=\"" + SuiteUtility.accessSuiteUtility().getValue(label) + "\"]";
		for (WebElement elem1 : Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath))) {
			if (elem1.isDisplayed())// following::input[1]
				return elem1.findElement(By.xpath("./preceding::input[1]"));
		}
		return null;
	}
	
	public void ClickOnAnyButtonOnBatonPopUp(String buttonname) {
		WebElement elemtoclick = null;
		String xpath = "//div[@role='dialog']//*[text()=\"" + SuiteUtility.accessSuiteUtility().getValue(buttonname) + "\" or @data-dojo-attach-point=\"" + buttonname
				+ "\" or @value=\"" + SuiteUtility.accessSuiteUtility().getValue(buttonname) + "\" or @name=\"" + SuiteUtility.accessSuiteUtility().getValue(buttonname) + "\" ]";
		
			for (WebElement elem : this.driver.findElements(By.xpath(xpath))) {

			if (elem.isDisplayed() && SuiteUtility.accessSuiteUtility().checkElementIsClickable(elem) == 1) {
				// System.out.println("The Elem"+elem1.getTagName()
				// +elem1.getAttribute("class"));
				elemtoclick = elem;
				break;
			}

		}
	//	System.out.println(WebUtilityNew.accessWebUtilityNew().clickElement((elemtoclick)));
		TLM.accessTLM().addReport("Clicked on the " + buttonname + "button on the pop up", 1, "EQ",
				WebUtilityNew.accessWebUtilityNew().clickElement((elemtoclick)), 1);

	}

	public void setRowsPerPage(String value) {
		try {
			TLM.accessTLM().addReport("Clicking on 200 rows per page", 1, "EQ", WebUtility.accessWebUtility()
					.clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By
							.xpath("//select[@aria-label='Number of rows per page']//option[@value='" + value + "']"))),
					1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Exception in clicking on rows per page.", 1, "EQ", 1, 0);
		}
	}

	public void setRowPerPageOnAnyPopUp(String value) {
		//div[@role='dialog']//select[@aria-label='Number of rows per page']
		try {
			TLM.accessTLM().addReport("Clicking on Baton PopUp rows per page", 1, "EQ", WebUtility.accessWebUtility()
					.clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By
							.xpath("//div[@role='dialog']//select[@aria-label='Number of rows per page']//option[@value=\"" + SuiteUtility.accessSuiteUtility().getValue(value) + "\"]"))),
					1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Exception in clicking on rows per page.", 1, "EQ", 1, 0);
		}
	}
	// implemented for making the earlier version more dynamic
	/***********
	 * can be used for setting up values in input elements after a certain text
	 * 
	 * @param label
	 * @param value
	 * @param position
	 *            starts with 1
	 * @return
	 */
	public int setTextInFieldAfterLabel(String label, String value, int position) {
		int flag = 0;
		String xp = "//*[normalize-space(text())=\"" + SuiteUtility.accessSuiteUtility().getValue(label) + "\"]//following::input[@aria-disabled='false'][" + position + "]";
		//*[normalize-space(text())='Black Frames in Lead-in']//following::input[@aria-disabled='false'][2]
		try {
			flag = WebUtilityNew.accessWebUtilityNew().setElementText(driver.findElement(By.xpath(xp)), value);
		} catch (Exception e) {
			flag = 0;
			TLM.accessTLM().addReport("Exception in setting value next to label " + label + e.getMessage(), 1, "EQ", 1,
					0);
		}

		return flag;
	}
	
	public int setTextInFieldAfterLabel(String label, String value) {
		int flag = 0;
		String xp = "//*[text()=\"" + SuiteUtility.accessSuiteUtility().getValue(label) + "\"]//following::input[@aria-disabled='false'][1]";

		try {
			flag = WebUtilityNew.accessWebUtilityNew().setElementText(driver.findElement(By.xpath(xp)), value);
		} catch (Exception e) {
			flag = 0;
			TLM.accessTLM().addReport("Exception in setting value next to label " + label + e.getMessage(), 1, "EQ", 1,
					0);
		}

		return flag;

	}
	
	
	
	
	
	
	public WebElement getElementAfterText(String label,int position){
		String xpath = "//*[contains(text(),\"" + SuiteUtility.accessSuiteUtility().getValue(label) + "\")]//following::input[@aria-disabled='false'][" + position + "]";
	    for(WebElement elem: Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath))){
	    if(elem.isDisplayed()){
	    	return elem;
	    }
	  
	}
	    return null;
	}
	// This Method is used to check the check(Enabled & Disabled) after text
	public WebElement getCheckBoxAfterText(String label) {
		// label="Frame Layout";
		String xpath = "//*[normalize-space(text())=\"" + SuiteUtility.accessSuiteUtility().getValue(label) + "\"]";
		for (WebElement elem1 : Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath))) {
			if (elem1.isDisplayed())// following::input[1]
				return elem1.findElement(By.xpath(".//following::input[@type='checkbox'][1]"));
		}
		return null;
	}

	public TreeMap<String, Long> getFilesSizefromSharedandFTPLocation(File directory) {
		sizemap = null;
		sizemap = new TreeMap<>();
		return creatingMapforFilesize(directory);

	}

	public TreeMap<String, Long> creatingMapforFilesize(File directory) {
		try {
			System.out.println(directory.exists());
			for (File fileName : directory.listFiles()) {
				if (fileName.isDirectory()) {
					creatingMapforFilesize(fileName);
				} else {
					sizemap.put(fileName.getName(), fileName.length());
					System.out.println(sizemap);
				}
			}
		} catch (Exception e) {
			TLM.accessTLM().addReport("Unable to extract file size >>>" + e.getMessage(), 1, "EQ", 1, 0);
		}
		return sizemap;

	}
	public int CompareFileofFolders(TreeMap<String, Long> smartfolderlocationmap, TreeMap<String, Long> sizemap_aftercopy) {
		int flag =1;
		for(String key : smartfolderlocationmap.keySet()){

			
			if(!key.contains("Smart_")){
				
				if(smartfolderlocationmap.get(key).equals(sizemap_aftercopy.get(key.replace("OtherFormats/", "OtherFormats/Post_")))){

				}
				else{
					TLM.accessTLM().addReport("Value for file "+ key +" doesn't match:: Expected::"+ smartfolderlocationmap.get(key) +">>Found::" + sizemap_aftercopy.get(key.replace("OtherFormats/", "OtherFormats/Post_")) , 1, "EQ", 1, 0);

					flag++;
				}
				
			}
			else{
				if(smartfolderlocationmap.get(key).equals(sizemap_aftercopy.get(key.replace("Smart_", "Post_")))){

				}
				else{
					TLM.accessTLM().addReport("Value for file "+ key +" doesn't match:: Expected::"+ smartfolderlocationmap.get(key) +">>Found::" + sizemap_aftercopy.get(key) , 1, "EQ", 1, 0);

					flag++;
				}
			}
			
			
			
		}
		return flag;
	}

	public int CompareFileofFoldersSharedandFTP(TreeMap<String, Long> smartfolderlocationmap,
			TreeMap<String, Long> sizemap_aftercopy) {
		int flag = 1;
		for (String key : smartfolderlocationmap.keySet()) {

			if (smartfolderlocationmap.get(key).equals(sizemap_aftercopy.get(key.replace("Smart_", "Post_")))) {

			} else {
				TLM.accessTLM().addReport("Value for file " + key + " doesn't match:: Expected::"
						+ smartfolderlocationmap.get(key) + ">>Found::" + sizemap_aftercopy.get(key), 1, "EQ", 1, 0);

				flag++;
			}
		}
		return flag;
	}

	public int clickOnDivWithText(String text) {
		String xpath = "//div[normalize-space(text())=\"" + SuiteUtility.accessSuiteUtility().getValue(text) + "\"]";
//		return WebUtility.accessWebUtility().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));
		return WebUtilityNew.accessWebUtilityNew()
				.clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));
	}

	/*************
	 * Returns the name of the machine corresponding to the IP passed
	 * 
	 * @param ip
	 * @return
	 */
	public String getMachineNameFromIP(String ip) {
		String name = null;
		System.out.println("select machineip from dumplocationtable where machineip like('%" + ip + "%')");
		name = DBConnector
				.fetchFirstValueFromQuery("select machineip from dumplocationtable where machineip like('%" + ip + "%') ");
		name = name.split("/")[0];
		return name;
	}

	public final String getMultipleToastContents() {
		String content = null;
		WebElement toast = null;
		int flag = 0;
		WebDriverWait wait = new WebDriverWait((WebDriver) Browser.getBrowserInstance().getDriverInstance(), Duration.ofSeconds(10));
		try {
			toast = wait.until(ExpectedConditions
					.presenceOfNestedElementLocatedBy(CommonUtility.getElement("TOAST_CONTENTS"), By.xpath("//div")));
			content = Browser.getBrowserInstance().getDriverInstance().findElement(By.id("growlerDijit")).getText();
			TLM.accessTLM().addReport("[ SUITEUTILITY | getMultipleToastContents ] The toast message is" + SuiteUtility.accessSuiteUtility().getValue(content), 1);

		} catch (Exception e) {
			TLM.accessTLM().addReport(
					"[ SUITEUTILITY | getMultipleToastContents ] Exception in fetching the content of toast", 1, "EQ",
					1, 0);
		}

		return content;
	}

	public WebElement VerifyDisplayedText(String string) {

		String xpath = "//*[normalize-space(text())=\"" + SuiteUtility.accessSuiteUtility().getValue(string) + "\"]";

		for (WebElement elem1 : Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath))) {
			if (elem1.isDisplayed()) {
				TLM.accessTLM().addReport(
						"[ SUITEUTILITY | FindElement ] Text "+ string +  " is visible", 1, "EQ",
						1, 1);
			}
			else {
				TLM.accessTLM().addReport(
						"[ SUITEUTILITY | FindElement ] Text"+  string + " is visible", 1, "EQ",
						0, 1);
			}
			
		}
			
		return null;
	}
	
	public WebElement getDisplayedInputBeforeText(String string) {

		String xpath = "//*[normalize-space(text())=\"" + SuiteUtility.accessSuiteUtility().getValue(string) + "\"]";

		for (WebElement elem1 : Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath))) {
			if (elem1.isDisplayed())
				return elem1.findElement(By.xpath("./preceding::input[1]"));
			System.out.println("heksjfdklnfdisnbf");
		}
		return null;
	}

	public int expandComboBoxAfterText(String label, int n) {
		String xpath = "//*[normalize-space(text())=\"" + SuiteUtility.accessSuiteUtility().getValue(label) + "\"]//following::div[./input[contains(@value,'▼ ')]]["
				+ n + "]";
		
//		String xpath = "//*[normalize-space(text())=\"" + SuiteUtility.accessSuiteUtility().getValue(label) + "\"]//following::div[./input[contains(@value,'â¼')]]["
//				+ n + "]";
		for (WebElement we : Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath))) {
			if (we.isDisplayed())
				return WebUtilityNew.accessWebUtilityNew().clickElement(we);
		}
		return 0;
	}

	public final void CloseBatonPopupNewWithName(String popupTitle) {
		
		this.closeBatonPopupNew();
		/*************************
		 * Replacing code for closing pop up  
		 * below mention code between Start Code- End Code to this.closeBatonPopupNew 
		 * IF anyone face issue using closeBatonPopupNew function, replace the code -
		 * MultiLanguage Support Task  : If someone replace code, Need to check deeply that below code is supported in all languages.
		 * Author  : Garima
		 * *********************/
		
		/*******************************  Start Code **********************************************/
//		WebElement popUp = null;
//		Browser.getBrowserInstance().delay(2);
//		for (WebElement titleElem : Browser.getBrowserInstance().getDriverInstance()
//				.findElements(By.className("dijitDialogTitleBar"))) {
//			System.out.println(titleElem.getText());
//			if ((titleElem.getAttribute("title") != null && titleElem.getAttribute("title").equals(popupTitle))
//					|| titleElem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue(popupTitle))) {
//				popUp = ElementParser.accessParser().getParentElement(titleElem);
//				Browser.getBrowserInstance().delay(2);
//				break;
//			}
//		}
//		WebElement closebuton = popUp.findElement(By.cssSelector("span[data-dojo-attach-point='closeButtonNode']"));
	//	closebuton.click();
		/******************************** End Code ***************************************************/

		// int flag = 0;
		// String Xpath1 = "//span[@data-dojo-attach-point='closeButtonNode']";
		// for (WebElement titleElem :
		// Browser.getBrowserInstance().getDriverInstance().findElements(By.className("dijitDialogTitleBar")))
		// {
		// System.out.println(titleElem.getText());
		// if ((titleElem.getAttribute("title") != null &&
		// titleElem.getAttribute("title").equals(popupTitle)) ||
		// titleElem.getText().trim().equals(popupTitle)) {
		// List<WebElement> elem =
		// Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(Xpath1));
		// for(WebElement el : elem) {
		// if(el.isDisplayed()) {
		// flag = 1;
		// TLM.accessTLM().addReport("Clicking on close button ",
		// WebUtility.accessWebUtility().clickElement(el));
		// break;
		// }
		// }
		// }
		// }
		// return flag;
		// }

	}

	public AmazonS3 getS3ClientObject() {

//		AWSCredentials credentials = new BasicAWSCredentials(
//				Configuration.accessConfiguration().getS3LocationCredentials("accesskey"),
//				Configuration.accessConfiguration().getS3LocationCredentials("secretkey"));
//
//		AmazonS3 s3client = new AmazonS3Client(credentials);
        
        // Set up your credentials
        BasicAWSCredentials credentials = new BasicAWSCredentials(
				Configuration.accessConfiguration().getS3LocationCredentials("accesskey"),
				Configuration.accessConfiguration().getS3LocationCredentials("secretkey"));
        
        // Set the desired AWS region
        Regions region = Regions.AP_SOUTH_1; // Change this to your desired region
        
        // Create an AmazonS3 client with the configured credentials and region
        AmazonS3 s3client = AmazonS3ClientBuilder
                .standard()
                .withCredentials(new AWSStaticCredentialsProvider(credentials))
                .withRegion(region)
                .build();

		return s3client;

	}

	public CloudBlobClient getAZUREClientObject() throws InvalidKeyException, URISyntaxException {

		String storageConnectionString = "DefaultEndpointsProtocol=https;" + "AccountName="
				+ Configuration.accessConfiguration().getAZURELocationCredentials("accountname") + ";AccountKey="
				+ Configuration.accessConfiguration().getAZURELocationCredentials("accountkey");
		CloudStorageAccount storageAccount = CloudStorageAccount.parse(storageConnectionString);
		return storageAccount.createCloudBlobClient();

	}

//	public String deleteFilesinAvidLocation(String copyLocation) throws IOException {
//		UserCredentialsType credentialsHeader = new UserCredentialsType();
//		credentialsHeader.setUsername(Configuration.accessConfiguration().getInterplayLocationCredentials("Login"));
//		credentialsHeader.setPassword(Configuration.accessConfiguration().getInterplayLocationCredentials("Password"));
//
//		URL url = new URL(
//				"http://" + Configuration.accessConfiguration().getInterplayLocationCredentials("InterplayServer") + ":"
//						+ Configuration.accessConfiguration().getInterplayLocationCredentials("Port")
//						+ "/services/Assets?wsdl");
//		QName qname = new QName("http://avid.com/interplay/ws/assets", "Assets");
//
//		// UserCredentialsType credentialsHeader = new UserCredentialsType();
//		// credentialsHeader.setUsername("Administrator");
//		// credentialsHeader.setPassword("xp2kal1");
//		//
//		// URL url = new URL("http://192.168.4.148:8088/services/Assets?wsdl");
//		// QName qname = new QName("http://avid.com/interplay/ws/assets",
//		// "Assets");
//
//		Service service = Assets.create(url, qname);
//		AssetsPortType assets = service.getPort(AssetsPortType.class);
//
//		GetChildrenType ctype = new GetChildrenType();
//		ctype.setIncludeFiles(true);
//		ctype.setIncludeFolders(true);
//		ctype.setIncludeMOBs(true);
//		ctype.setInterplayURI(copyLocation);
//
//		/*
//		 * AttributeListType ltype = new AttributeListType(); AttributeType
//		 * atype = new AttributeType(); ltype.getAttribute().add(atype);
//		 * ctype.setReturnAttributes(ltype);
//		 */
//
//		GsonBuilder gb = new GsonBuilder();
//		gb.setPrettyPrinting();
//		Gson gson = gb.create();
//
//		GetChildrenResponseType resp = null;
//		try {
//			resp = assets.getChildren(ctype, credentialsHeader);
//		} catch (AssetsFault e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		checkError(resp.getErrors());
//
//		List<AssetDescriptionType> assets_dt = resp.getResults().getAssetDescription();
//		assets_dt.forEach(asset -> {
//			System.out.println(gson.toJson(asset));
//			getMobID(gson.toJson(asset));
//		});
//
//		if (mobId.isEmpty()) {
//			return mobId;
//		}
//
//		InterplayURIListType list = new InterplayURIListType();
//
//		list.getInterplayURI().add(copyLocation + mobId);
//
//		System.out.println(list.getInterplayURI());
//
//		DeleteAssetsType dtype = new DeleteAssetsType();
//
//		dtype.setDeleteMedia(true);
//		dtype.setDeleteMetadata(true);
//		dtype.setInterplayURIs(list);
//
//		DeleteAssetsResponseType reps1 = null;
//		try {
//			reps1 = assets.deleteAssets(dtype, credentialsHeader);
//		} catch (AssetsFault e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//
//		// DeleteAssetsResponseType reps1 = assets
//
//		checkError(reps1.getErrors());
//		return mobId;
//	}

	private void getMobID(String json) {
		final JSONObject obj = new JSONObject(json);
		System.out.println(obj.getJSONObject("attributes"));
		final JSONArray geodata = obj.getJSONObject("attributes").getJSONArray("attribute");
		System.out.println(geodata);
		final int n = geodata.length();
		for (int i = 0; i < n; ++i) {
			final JSONObject person = geodata.getJSONObject(i);
			System.out.println(person.getString("value"));
			System.out.println(person.getString("group"));
			System.out.println(person.getString("name"));
			if (person.getString("name").equals("MOB ID")) {
				mobId = person.getString("value");
			}
		}
		// return mobID;
	}

	private String getMobIDasString(String json) {
		String mobID = "";
		final JSONObject obj = new JSONObject(json);
		System.out.println(obj.getJSONObject("attributes"));
		final JSONArray geodata = obj.getJSONObject("attributes").getJSONArray("attribute");
		System.out.println(geodata);
		final int n = geodata.length();
		for (int i = 0; i < n; ++i) {
			final JSONObject person = geodata.getJSONObject(i);
			System.out.println(person.getString("value"));
			System.out.println(person.getString("group"));
			System.out.println(person.getString("name"));
			if (person.getString("name").equals("MOB ID")) {
				mobID = person.getString("value");
			}
		}
		return mobID;
	}

//	public static void checkError(ErrorListType errors) throws IOException {
//		if (errors == null) {
//			return;
//		}
//		List<ErrorType> e_type = errors.getError();
//		if (e_type == null) {
//			return;
//		}
//		if (e_type.isEmpty()) {
//			return;
//		}
//		/*
//		 * e_type.forEach(error -> { error.getMessage() });
//		 */
//		throw new IOException(e_type.get(0).getMessage() + ". " + e_type.get(0).getDetails());
//	}

//	public String getMobIDAfterCopyFromAvidInterplayFolder(String copyLocation) throws IOException {
//		String ID = "";
//
//		UserCredentialsType credentialsHeader = new UserCredentialsType();
//		credentialsHeader.setUsername(Configuration.accessConfiguration().getInterplayLocationCredentials("Login"));
//		credentialsHeader.setPassword(Configuration.accessConfiguration().getInterplayLocationCredentials("Password"));
//
//		URL url = new URL(
//				"http://" + Configuration.accessConfiguration().getInterplayLocationCredentials("InterplayServer") + ":"
//						+ Configuration.accessConfiguration().getInterplayLocationCredentials("Port")
//						+ "/services/Assets?wsdl");
//		QName qname = new QName("http://avid.com/interplay/ws/assets", "Assets");
//
//		// UserCredentialsType credentialsHeader = new UserCredentialsType();
//		// credentialsHeader.setUsername("Administrator");
//		// credentialsHeader.setPassword("xp2kal1");
//		//
//		// URL url = new URL("http://192.168.4.148:8088/services/Assets?wsdl");
//		// QName qname = new QName("http://avid.com/interplay/ws/assets",
//		// "Assets");
//
//		Service service = Assets.create(url, qname);
//		AssetsPortType assets = service.getPort(AssetsPortType.class);
//
//		GetChildrenType ctype = new GetChildrenType();
//		ctype.setIncludeFiles(true);
//		ctype.setIncludeFolders(true);
//		ctype.setIncludeMOBs(true);
//		ctype.setInterplayURI(copyLocation);
//
//		/*
//		 * AttributeListType ltype = new AttributeListType(); AttributeType
//		 * atype = new AttributeType(); ltype.getAttribute().add(atype);
//		 * ctype.setReturnAttributes(ltype);
//		 */
//
//		GsonBuilder gb = new GsonBuilder();
//		gb.setPrettyPrinting();
//		Gson gson = gb.create();
//
//		GetChildrenResponseType resp = null;
//		try {
//			resp = assets.getChildren(ctype, credentialsHeader);
//		} catch (AssetsFault e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		checkError(resp.getErrors());
//
//		List<AssetDescriptionType> assets_dt = resp.getResults().getAssetDescription();
//		assets_dt.forEach(asset -> {
//			System.out.println(gson.toJson(asset));
//			mobIdAfterCopy = getMobIDasString(gson.toJson(asset));
//		});
//		return mobIdAfterCopy;
//	}

	public void validateReportsDumping(String cloudName, String filePath) {
		TreeMap<String, Long> map = new TreeMap<String, Long>();
		if (cloudName.equals("S3")) {

			String substring = filePath.substring(0, filePath.lastIndexOf('/'));

			map = this.getObjectslistSizeFromFolder(
					Configuration.accessConfiguration().getS3LocationCredentials("bucketname"), substring,
					this.getS3ClientObject());
			System.out.println("The Value of the Map is      " + map);

		}

		if (cloudName.equals("AZURE")) {
			try {
				String substring = filePath.substring(0, filePath.lastIndexOf('/'));
				map = SuiteUtility.accessSuiteUtility().getSizeoffilefromFolder_AZURE(
						Configuration.accessConfiguration().getAZURELocationCredentials("bucketname"),
						substring, this.getAZUREClientObject());
				filePath =  filePath.replace(substring+"/", "");
			}

			catch (Exception e) {

			}

		}
		if (cloudName.equals("GCS")) {

			String substring = filePath.substring(0, filePath.lastIndexOf('/'));
			map = SuiteUtility.accessSuiteUtility().getSizeoffilefromFolder_GCS(
					Configuration.accessConfiguration().getGCSLocationCredentials("bucketname"), substring,
					Base_State.getstorageObj());
			System.out.println("The Value of the Map is      " + map);

		} 
		
		if (cloudName.equals("SHARED")) {

			
			
			String substring = filePath.substring(0, filePath.lastIndexOf('/'));
			map = SuiteUtility.accessSuiteUtility().getFilesSizefromSharedandFTPLocation(new File(substring));
			
			filePath =  filePath.replace(substring+"/", "");
			

		}
		
		if (cloudName.equals("FTP")) {

			
			
			String substring = filePath.substring(0, filePath.lastIndexOf('/'));
			map = SuiteUtility.accessSuiteUtility().getFilesSizefromSharedandFTPLocation(new File(substring));
			
			filePath =  filePath.replace(substring+"/", "");
			

		}
		
		

		if (map.get(filePath + ".pdf") > 0) {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for PDF of file " + filePath
							+ "   ...." + map.get(filePath + ".pdf"),
					1, "EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for PDF  "+ filePath
							+ "   ...." + map.get(filePath + ".pdf"),
					1, "EQ", 0, 1);
		}

		if (map.get(filePath + ".bvr") > 0) {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for BVR  "+ filePath
							+ "   ...." + map.get(filePath + ".bvr"),
					1, "EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for BVR  "+ filePath
							+ "   ...." + map.get(filePath + ".bvr"),
					1, "EQ", 0, 1);
		}

		if (map.get(filePath + ".xls") > 0) {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for XLS  "+ filePath
							+ "   ...." + map.get(filePath + ".xls"),
					1, "EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for XLS  "+ filePath
							+ "   ...." + map.get(filePath + ".xls"),
					1, "EQ", 0, 1);
		}

		if (map.get(filePath + ".xml") > 0) {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for XML  "+ filePath
							+ "   ...." + map.get(filePath + ".xml"),
					1, "EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for XML  "+ filePath
							+ "   ...." + map.get(filePath + ".xml"),
					1, "EQ", 0, 1);
		}

	}

	public void validateValueInPDF(String locName, String folderPath) throws InvalidPasswordException, IOException {
		int flag = 0;
		
		String value4 = "Exception occurred in PDF generation";
		String value3 = "Info processing failed";
		String value2 = "**Some issues occurred while generating the report. Please contact baton_support@interrasystems.com.";
		String value1 = "Data for following sections are not processed in report:";

		if (locName.equals("S3")) {

			ListObjectsRequest listObjectsRequest = new ListObjectsRequest()
					.withBucketName(Configuration.accessConfiguration().getS3LocationCredentials("bucketname"))
					.withPrefix(folderPath + "/");

			ObjectListing objects = SuiteUtility.accessSuiteUtility().getS3ClientObject()
					.listObjects(listObjectsRequest);

			// System.out.println(objects.);
			outer: for (;;) {
				List<S3ObjectSummary> summaries = objects.getObjectSummaries();
				if (summaries.size() < 1) {
					break;
				}
				for (S3ObjectSummary objectSummary : summaries) {

					if (objectSummary.getKey().contains("pdf")) {
						String pdfFileInText = readAwsFile(
								Configuration.accessConfiguration().getS3LocationCredentials("bucketname"),
								objectSummary.getKey());
						if (!pdfFileInText.contains(value2) && !pdfFileInText.contains(value1)&& !pdfFileInText.contains(value4)&& !pdfFileInText.contains(value3)) {
							flag = 1;
							break outer;
						}
					}
				}

			}
		}

		if (locName.equals("AZURE")) {
				try
			  {
				CloudBlobClient blobClient = SuiteUtility.accessSuiteUtility().getAZUREClientObject();
				CloudBlobContainer container = blobClient.getContainerReference(folderPath);
				Iterable<ListBlobItem> listBlobItemIterable = container.listBlobs();
				for(ListBlobItem singleblob: listBlobItemIterable) {
					String name = singleblob.getUri().getPath();
					if (name.contains(".pdf")) {
						if (singleblob instanceof CloudBlob) {
			                CloudBlob blob = (CloudBlob) singleblob;
			                String pdfFileInText =  readAzureFile(Configuration.accessConfiguration().getAZURELocationCredentials("bucketname"),
									blob);
							if (!pdfFileInText.contains(value2) && !pdfFileInText.contains(value1)&& !pdfFileInText.contains(value4)&& !pdfFileInText.contains(value3)) {
								flag = 1;
								break;
							}
					 }
					}
				}
			  } catch (Exception e) {
					System.out.println("Unable to get Azure bucket listing: " + e.getMessage());
				}
		}
		if (locName.equals("SHARED")) {
			String pdfFileInText = readPDFFile(folderPath);
			if (!pdfFileInText.contains(value2) && !pdfFileInText.contains(value1)&& !pdfFileInText.contains(value4)&& !pdfFileInText.contains(value3)) {
				flag = 1;
			}
		}
		if (locName.equals("FTP")) {
			String pdfFileInText = readPDFFile(folderPath);
			if (!pdfFileInText.contains(value2) && !pdfFileInText.contains(value1)&& !pdfFileInText.contains(value4)&& !pdfFileInText.contains(value3)) {
				flag = 1;
			}
			
		}
		
		if (locName.equals("GCS")) {
			Storage storageclient = Base_State.getstorageObj();

			try {

				Page<Bucket> bucks = (Page<Bucket>) storageclient.list(BucketListOption.pageSize(100));

			outer: for (Bucket b : bucks.getValues()) {
					if (b.getName().equalsIgnoreCase(
							Configuration.accessConfiguration().getGCSLocationCredentials("bucketname"))) {
						Page<Blob> blbs = (Page<Blob>) b.list(BlobListOption.prefix(folderPath + "/"));
						for (Blob bl : blbs.getValues()) {
							String name = bl.getName();
							if (name.contains(".pdf")) {
								String pdfFileInText =  readGCSFile(Configuration.accessConfiguration().getGCSLocationCredentials("bucketname"),
										bl);
								if (!pdfFileInText.contains(value2) && !pdfFileInText.contains(value1)&& !pdfFileInText.contains(value4)&& !pdfFileInText.contains(value3)) {
									flag = 1;
									break outer;
								}
							}
						}
						break;
					}
				}
			} catch (Exception e) {
				System.out.println("Unable to get GCS bucket listing: " + e);
			}

		}

		this.objBrowser.objTLM.addReport(" [ REPORT | Smart Folder ] :MESS : No Crash is reported in PDF ", 1, "EQ",
				flag, 1);

	}
	public String readPDFFile(String copyReportLocation) {
		S3Object object;
		String pdfFileInText = "";
		try {

			// AmazonS3 s3client = getAmazonS3ClientObject();


			PDDocument document = PDDocument.load(new File(copyReportLocation));
			document.getClass();

			if (!document.isEncrypted()) {

				PDFTextStripperByArea stripper = new PDFTextStripperByArea();
				stripper.setSortByPosition(true);

				PDFTextStripper tStripper = new PDFTextStripper();

				pdfFileInText = tStripper.getText(document);
				document.close();

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return pdfFileInText;
	}

	public String readAwsFile(String bucketName, String keyName) {
		S3Object object;
		String pdfFileInText = "";
		String name = keyName + "";
		try {

			// AmazonS3 s3client = getAmazonS3ClientObject();
			object = SuiteUtility.accessSuiteUtility().getS3ClientObject()
					.getObject(new GetObjectRequest(bucketName, keyName));

			InputStream objectData = object.getObjectContent();

			PDDocument document = PDDocument.load(objectData);
			document.getClass();

			if (!document.isEncrypted()) {

				PDFTextStripperByArea stripper = new PDFTextStripperByArea();
				stripper.setSortByPosition(true);

				PDFTextStripper tStripper = new PDFTextStripper();

				pdfFileInText = tStripper.getText(document);

			}
			document.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return pdfFileInText;
	}

	public String readAzureFile(String bucketName, CloudBlob bl) {
		String pdfFileInText = "";
		try {
			ByteArrayOutputStream out = new ByteArrayOutputStream();
			bl.download(out);
			InputStream objectData = IOUtils.toInputStream(out.toString());
			PDDocument document = PDDocument.load(objectData);
			document.getClass();
			if (!document.isEncrypted()) {
				PDFTextStripperByArea stripper = new PDFTextStripperByArea();
				stripper.setSortByPosition(true);
				PDFTextStripper tStripper = new PDFTextStripper();
				pdfFileInText = tStripper.getText(document);
			}
		} catch (Exception e) {
			TLM.accessTLM().addReport("[Exception] : "+e.getMessage(), 1);
		}
		return pdfFileInText;
	}
	public String readGCSFile(String bucketName, Blob bl) {
	String pdfFileInText = "";
		try {
			String fileContent = new String(bl.getContent());
			InputStream objectData = IOUtils.toInputStream(fileContent);
			PDDocument document = PDDocument.load(objectData);
			document.getClass();
			if (!document.isEncrypted()) {
				PDFTextStripperByArea stripper = new PDFTextStripperByArea();
				stripper.setSortByPosition(true);
				PDFTextStripper tStripper = new PDFTextStripper();
				pdfFileInText = tStripper.getText(document);
			}
		} catch (Exception e) {
			TLM.accessTLM().addReport("[Exception] : "+e.getMessage(), 1);
		}
		return pdfFileInText;
	}

	/**
	 * Performs document text OCR with PDF/TIFF as source files on Google Cloud
	 * Storage.
	 *
	 * @param gcsSourcePath
	 *            The path to the remote file on Google Cloud Storage to detect
	 *            document text on.
	 * @param gcsDestinationPath
	 *            The path to the remote file on Google Cloud Storage to store
	 *            the results on.
	 * @throws IOException
	 * @throws XmlRpcException
	 * @throws Exception
	 *             on errors while closing the client.
	 */
	// public static void detectDocumentsGcs(String gcsSourcePath, String
	// gcsDestinationPath) throws
	// Exception {
	// try (ImageAnnotatorClient client = ImageAnnotatorClient.create()) {
	// List<AsyncAnnotateFileRequest> requests = new ArrayList<>();
	//
	// // Set the GCS source path for the remote file.
	// GcsSource gcsSource = GcsSource.newBuilder()
	// .setUri(gcsSourcePath)
	// .build();
	//
	// // Create the configuration with the specified MIME (Multipurpose
	// Internet Mail Extensions)
	// // types
	// InputConfig inputConfig = InputConfig.newBuilder()
	// .setMimeType("application/pdf") // Supported MimeTypes:
	// "application/pdf", "image/tiff"
	// .setGcsSource(gcsSource)
	// .build();
	//
	// // Set the GCS destination path for where to save the results.
	// GcsDestination gcsDestination = GcsDestination.newBuilder()
	// .setUri(gcsDestinationPath)
	// .build();
	//
	// // Create the configuration for the output with the batch size.
	// // The batch size sets how many pages should be grouped into each json
	// output file.
	// OutputConfig outputConfig = OutputConfig.newBuilder()
	// .setBatchSize(2)
	// .setGcsDestination(gcsDestination)
	// .build();
	//
	// // Select the Feature required by the vision API
	// Feature feature =
	// Feature.newBuilder().setType(Feature.Type.DOCUMENT_TEXT_DETECTION).build();
	//
	// // Build the OCR request
	// AsyncAnnotateFileRequest request = AsyncAnnotateFileRequest.newBuilder()
	// .addFeatures(feature)
	// .setInputConfig(inputConfig)
	// .setOutputConfig(outputConfig)
	// .build();
	//
	// requests.add(request);
	//
	// // Perform the OCR request
	// OperationFuture<AsyncBatchAnnotateFilesResponse, OperationMetadata>
	// response =
	// client.asyncBatchAnnotateFilesAsync(requests);
	//
	// System.out.println("Waiting for the operation to finish.");
	//
	// // Wait for the request to finish. (The result is not used, since the API
	// saves the result to
	// // the specified location on GCS.)
	// List<AsyncAnnotateFileResponse> result = response.get(180,
	// TimeUnit.SECONDS)
	// .getResponsesList();
	//
	// // Once the request has completed and the output has been
	// // written to GCS, we can list all the output files.
	// Storage storage = StorageOptions.getDefaultInstance().getService();
	//
	// // Get the destination location from the gcsDestinationPath
	// Pattern pattern = Pattern.compile("gs://([^/]+)/(.+)");
	// Matcher matcher = pattern.matcher(gcsDestinationPath);
	//
	// if (matcher.find()) {
	// String bucketName = matcher.group(1);
	// String prefix = matcher.group(2);
	//
	// // Get the list of objects with the given prefix from the GCS bucket
	// Bucket bucket = storage.get(bucketName);
	// com.google.api.gax.paging.Page<Blob> pageList =
	// (com.google.api.gax.paging.Page<Blob>)
	// bucket.list(BlobListOption.prefix(prefix));
	//
	// Blob firstOutputFile = null;
	//
	// // List objects with the given prefix.
	// System.out.println("Output files:");
	// for (Blob blob : pageList.iterateAll()) {
	// System.out.println(blob.getName());
	//
	// // Process the first output file from GCS.
	// // Since we specified batch size = 2, the first response contains
	// // the first two pages of the input file.
	// if (firstOutputFile == null) {
	// firstOutputFile = blob;
	// }
	// }
	//
	// // Get the contents of the file and convert the JSON contents to an
	// AnnotateFileResponse
	// // object. If the Blob is small read all its content in one request
	// // (Note: the file is a .json file)
	// // Storage guide:
	// https://cloud.google.com/storage/docs/downloading-objects
	// String jsonContents = new String(firstOutputFile.getContent());
	// Builder builder = AnnotateFileResponse.newBuilder();
	// JsonFormat.parser().merge(jsonContents, builder);
	//
	// // Build the AnnotateFileResponse object
	// AnnotateFileResponse annotateFileResponse = builder.build();
	//
	// // Parse through the object to get the actual response for the first page
	// of the input file.
	// AnnotateImageResponse annotateImageResponse =
	// annotateFileResponse.getResponses(0);
	//
	// // Here we print the full text from the first page.
	// // The response contains more information:
	// // annotation/pages/blocks/paragraphs/words/symbols
	// // including confidence score and bounding boxes
	// System.out.format("\nText: %s\n",
	// annotateImageResponse.getFullTextAnnotation().getText());
	// } else {
	// System.out.println("No MATCH");
	// }
	// }
	// }

	public void VerifyBvrReport(String taskID, String bvrName) throws XmlRpcException, IOException {
		String report = SmartFolder.accessSmartFolder().getBVRReport(taskID);

		System.out.println(report);

		if (report.contains(Configuration.accessConfiguration().getBvrReport(bvrName))) {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : Correct heirarchy is found with no unknown format, BVR report is correct"
							+ " .. ",
					1, "EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : Correct heirarchy is found with no unknown format, BVR report is correct"
							+ " .. ",
					1, "EQ", 0, 1);
		}

	}
	
	/****
	 * This API selects the section on the Health Page.
	 * @param Section : Select Section on Baton Health Page.
	 * @Usage : SuiteUtility.accessSuiteUtility().ClickOnBatonHealthSection("Test Plan");
	 */
	public void ClickOnBatonHealthSection(String Section) {
		String Xpath = "//div[text()=\""+SuiteUtility.accessSuiteUtility().getValue(Section)+"\"]";
		WebElement elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		TLM.accessTLM().addReport("Clicking on Baton Health Page Section '"+Section+"' ", 1,"EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
	}
	/***
	 * 
	 * @param label label after which searching has to start
	 * pos: position of the element to be clicked to expand
	 * @return 1/0
	 */
	
	public int expandDropdownAfterText(String label, int pos) {
		String xpath = "//*[normalize-space(text())=\"" + SuiteUtility.accessSuiteUtility().getValue(label) + "\"]//following::span[@role='option']["+pos+"]";
		return WebUtilityNew.accessWebUtilityNew()
				.clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));
	}
	
	
	
	/**
	 * This API is used to refresh the directory structure on Explorer if new Directory is created at particular location.
	 * @param path : The Path that needs to be refreshed. Just Previous Directory path to be passed if created a new one.
	 */
	public void clickRefreshButtonInExplorer(String path) {
		if(path == null) {
			return;
		}
		/**Navigate to Explorer **/
		Navigator.navigateTo("FOLDERS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
		for (WebElement web : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if(web.getAttribute("title")!=null && web.getAttribute("title").equalsIgnoreCase(SuiteUtility.accessSuiteUtility().getValue("Click to explore registered locations"))){
				web.click();
				TLM.accessTLM().addReport("[API : clickRefreshButtonInExplorer] : Clicked on explore registered locations", 1);
				break;
			}
		}

		Browser.getBrowserInstance().delay(3);
		for (WebElement web : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if(web.getAttribute("class")!=null && web.getAttribute("class").equalsIgnoreCase("newexploreinput")){
				web.sendKeys(path);
				web.sendKeys(Keys.ENTER);
				TLM.accessTLM().addReport("[API : clickRefreshButtonInExplorer] : The File or Folder path is set in "+ "Search Box  on Right side in BreadCrum.", 1);
				break;
			}
		}
		/**Clicking on Refresh Button**/
		Browser.getBrowserInstance().delay(5);
		WebElement elem = CommonUtility.getElement("REFRESH_BUTTON");
		Browser.getBrowserInstance().delay(5);
		if(elem != null) {
			TLM.accessTLM().addReport("[API | clickRefreshButtonInExplorer] : Clicking on Refresh Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
			Browser.getBrowserInstance().delay(5);
		} else {
			TLM.accessTLM().addReport("[MESS | clickRefreshButtonInExplorer] : EXCEPTION :Refresh Button Element not Found. ", 1);
		}
	}

	public WebElement getInputElementAfterText(String string, int i) {
		// TODO Auto-generated method stub
		String xpath = "//*[normalize-space(text())=\"" + SuiteUtility.accessSuiteUtility().getValue(string)
				+ "\"]//following::input[not(@readonly) and not(@aria-disabled='true') and not(@type='hidden')]["+i+"]";
		
		//WebElement e = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		for (WebElement temp : Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath))) {
			if (temp.isDisplayed())
				return temp;
		}
		return (WebElement) Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
	}

	public void clickOnInputButtonUsingValue(String string) {
		// TODO Auto-generated method stub
		String xp = "//input[@value=\""+string+"\"]";
		WebUtility.accessWebUtility().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xp)));
		
	}
	public WebElement getInputButtonUsingtext(String text) {
		// TODO Auto-generated method stub
		String xp = "//input[text()=\""+text+"\"]";
		WebElement returnel = null;

			List<WebElement> SpanExist = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xp));
			for(WebElement spantag : SpanExist){
				if(spantag.isDisplayed()){
					returnel = spantag;
					break;
				}
			}
			return returnel;
		
	}
	public WebElement returnSelectAfterLabel(String label,int n) {
		String xpath = "//*[normalize-space(text())=\"" + SuiteUtility.accessSuiteUtility().getValue(label) + "\"]//following::select["+n+"]";
		for (WebElement temp : Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath))) {
			if (temp.isDisplayed())
				return temp;
		}
		return (WebElement) Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
	}
	public WebElement returnSelectOptionAfterLabel(String label,int n, String option) {
		String xpath = "//*[normalize-space(text())=\"" + SuiteUtility.accessSuiteUtility().getValue(label) + "\"]//following::select["+n+"]/option[text()=\""+SuiteUtility.accessSuiteUtility().getValue(option)+"\"]";
		for (WebElement temp : Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath))) {
			if (temp.isDisplayed())
				return temp;
		}
		return (WebElement) Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
	}
	
	public WebElement getHelpIconAfterText(String txt)
	{
		//String xp = "//*[contains(text(),'"+txt+"')]/img[contains(@src,'Help.png')]";
		String xp = "//span[contains(@data-dojo-attach-point,'moreOptions')]";
		WebElement el = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xp));
		return el;
	}
	
	/**
	 * Returns the disabled input element after the text OVERLOADED.
	 * 
	 * @Usage: same as getDisabledInputElementAfterText
	 */
	public WebElement getDisabledInputElementAfterText(String text, int n) {
		String xpath = "//*[normalize-space(text())=\"" + SuiteUtility.accessSuiteUtility().getValue(text)
				+ "\"]//following::input[not(@readonly)and not(@aria-disabled='false') and not(@type='hidden')]["+n+"]";
		return Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
	}
	
	/***
	 *  This method is used to restore  Relative Path in Baton Systems Settings
	 */
	public void restoreRelativePath() {
		Navigator.navigateTo("Baton System Settings");
//		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Edit");
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		Browser.getBrowserInstance().delay(10);
		WebElement ele = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Relative path");
//		WebElement retainElem = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Retain downloaded files");
		JavascriptExecutor exc = (JavascriptExecutor) objBrowser.getDriverInstance();
		exc.executeScript("arguments[0].scrollIntoView();", ele);
		SuiteUtility.accessSuiteUtility().setCheckBox(ele, 1);
		ele = CommonUtility.getElement("MANAGE");
		TLM.accessTLM().addReport("Clicking on Manage Button", 1,"EQ",WebUtility.accessWebUtility().clickElement(ele), 1);
		ArrayList<WebElement> wlist = CommonUtility.getListOfElements("MINUSICON");
		for(WebElement el : wlist) {
			if(el.isDisplayed()) {
				TLM.accessTLM().addReport("Clicking on Minus Button on Add Relative Paths POPUP", 1, "EQ", WebUtility.accessWebUtility().clickElement(el), 1);
			}
		}
		WebElement RelativeElement = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Relative container path");
		RelativeElement.clear();
		RelativeElement.sendKeys("");
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("OK");
//		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Save");
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		Browser.getBrowserInstance().delay(3);
	}
	
	/*** 
	 * This method is used to add Relative Path 1 or  more like ../ and ../..
	 * @param Pathlist
	 */
	public void addRelativePath(List<String>Pathlist) {
		Navigator.navigateTo("Baton System Settings");
		Browser.getBrowserInstance().delay(2);
//		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Edit");
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		WebElement ele = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Relative path");
		SuiteUtility.accessSuiteUtility().setCheckBox(ele, 1);
		ele = CommonUtility.getElement("MANAGE");
		TLM.accessTLM().addReport("Clicking on Manage Button", 1,"EQ",WebUtility.accessWebUtility().clickElement(ele), 1);
		int count = 0;
		for(int i=0; i<Pathlist.size(); i++) {
			WebElement setbox = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Relative container path",i+1);
			setbox.sendKeys(Pathlist.get(i));
			count++;
			if(count==Pathlist.size())
				break;
			ele = CommonUtility.getElement("RELATIVE_WBPLUSICON");
			if(ele.isDisplayed())
			TLM.accessTLM().addReport("Clicking on Plus Icon + Button", 1, "EQ", WebUtility.accessWebUtility().clickElement(ele), 1);
		}
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("OK");
//		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Save");
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
	}
	
	
	/****
	 * This method is used to add 1 or more Absolute path  
	 * @param Pathlist
	 */
	public void addAbsolutePath(List<String>Pathlist) {
		String Xpath = null;
		Navigator.navigateTo("Baton System Settings");
//		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Edit");
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		Browser.getBrowserInstance().delay(10);
		WebElement ele = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Absolute path");
		JavascriptExecutor exc = (JavascriptExecutor) objBrowser.getDriverInstance();
		exc.executeScript("arguments[0].scrollIntoView();", ele);
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().setCheckBox(ele, 1);
		ele = CommonUtility.getElement("MANAGE");
		TLM.accessTLM().addReport("Clicking on Manage Button", 1,"EQ",WebUtility.accessWebUtility().clickElement(ele), 1);
		for(int i=0; i<Pathlist.size(); i++) {
			Xpath = "//input[@type='text' and @placeholder='Enter absolute path to select in hierarchy']";
			ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
			ele.click();
			ele.sendKeys(Pathlist.get(i));
			ele.sendKeys(Keys.ENTER);
			Browser.getBrowserInstance().delay(3);
		}
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("OK");
//		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Save");
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
	}

	public TreeMap<String, TreeMap<String, String>> readXMLtogetTaskInfo(String taskID, String fileName) throws XmlRpcException, IOException {

//		---------------------------------------------
		
		Object TaskReport = null;
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement(taskID);
		TaskReport = AdminBaton.execute("Tasks.reportInBVR", verifyFileParams);
		System.out.println(TaskReport);
		String report = String.valueOf(TaskReport);
		
		/** Confirm Folder */
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		File newFile = new File(FolderName);
		if (newFile.isDirectory()) {
			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Folder already exist.", 1);
		} else {
			newFile.mkdir();
			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Folder is created.", 1);
		}
		/*******************************************************************************/
		/** Store TestPlan on Specified Folder */
		String first_filename = FolderName + "/" + fileName + ".xml";
		File File = new File(first_filename);
		if (File.exists()) {
			File.delete();
		}
		Writer writer;
		try {
			writer = new FileWriter(first_filename);
			writer.write(TaskReport.toString());
			writer.close();
		} catch (IOException e1) {
			System.out.println(e1.getMessage());
		}
//		--------------------------------------
		
		
		    try {
			File file = new File(first_filename);

			DocumentBuilder dBuilder = DocumentBuilderFactory.newInstance()
		                             .newDocumentBuilder();

			Document doc = dBuilder.parse(file);

			System.out.println("Root element :" + doc.getDocumentElement().getNodeName());

			if (doc.hasChildNodes()) {
//				TreeMap<String, String> childAttributes = new TreeMap<>();
				TreeMap<String, TreeMap<String, String>> attributes = new TreeMap<>();
				
				printNote(doc.getChildNodes(), attributes);
				System.out.println(attributes);
				return attributes;

			}
				
		    } catch (Exception e) {
		    	System.out.println(e.getMessage());
		    	return null;
			
		    }
			return null;

		}

	private static void printNote(NodeList nodeList, TreeMap<String, TreeMap<String, String>> attributes) {
			TreeMap<String, String> childAttributes = new TreeMap<String, String>();
		    for (int count = 0; count < nodeList.getLength(); count++) {

			Node tempNode = nodeList.item(count);

			// make sure it's element node.
			if (tempNode.getNodeType() == Node.ELEMENT_NODE) {

				// get node name and value
				System.out.println("\nNode Name =" + tempNode.getNodeName() + " [OPEN]");
				System.out.println("Node Value =" + tempNode.getTextContent());
				if(tempNode.getNodeName().equals("taskinfo")){
				if (tempNode.hasAttributes()) {
					
					// get attributes names and values
					NamedNodeMap nodeMap = tempNode.getAttributes();

					for (int i = 0; i < nodeMap.getLength(); i++) {

						Node node = nodeMap.item(i);
						System.out.println("Main Node name : " + tempNode.getNodeName());
						System.out.println("attr name : " + node.getNodeName());
						System.out.println("attr value : " + node.getNodeValue());
						childAttributes.put(node.getNodeName(),node.getNodeValue());
						attributes.put(tempNode.getNodeName(), childAttributes);
						System.out.println(attributes);
					}

				}
				}

				if (tempNode.hasChildNodes()) {

					// loop again if has child nodes
					printNote(tempNode.getChildNodes(), attributes);

				}

				System.out.println("Node Name =" + tempNode.getNodeName() + " [CLOSE]");

			}
			}

//		    }

		  }

	@SuppressWarnings("unchecked")
	public TreeMap<String, String> getTaskInfoAttributes(String taskID) {
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Map<String, String > info = null;
		TreeMap<String, String> mainInfo = new TreeMap<>();
		Object taskInfo = null;
		Vector TaskID = new Vector();
			TaskID.addElement(taskID);
			try {
				taskInfo = AdminBaton.execute("Tasks.taskInfo", TaskID);
				info = (Map<String, String>)taskInfo;
				for(String key : info.keySet()){
					mainInfo.put(key.toString(), String.valueOf(info.get(key)));
				}
				
				
			} catch (Exception e1) {
				e1.printStackTrace();
				return null;
			}

		return mainInfo;
	}
	/**
	 * This API is used to copy content on cloud location (Azure, S3, GCS)
	 * Purpose : When the files are moved by SmartFolder operation, then, original file shall be restored back to the original location.
	 * @param location : Cloud Location for which operation needs to be carried out. (azure, s3, gcs)
	 * @param sourcePath : Cloud location (Source) from where files needs to be copied.
	 * @param destinationPath : Cloud location (Destination) where files needs to be copied.
	 * 		for s3 : Configuration.accessConfiguration().getCloudLocationPath("S3") + "OtherFormats/Ac3 audio"
	 * 		for gcs : Configuration.accessConfiguration().getCloudLocationPath("GCS")+"OtherFormats/Ac3 audio"
	 * 		for azure : Configuration.accessConfiguration().getCloudLocationPath("Azure")+"smart-hls"
	 */
	public void copyContentForCloudLocation(String location, String sourcePath, String destinationPath) {
	switch (location) {
	case "S3":
		String[] folderPathArray = destinationPath.split(Configuration.accessConfiguration().getS3LocationCredentials("bucketname") + "/");
		Collections.reverse(Arrays.asList(folderPathArray));
		try {
			AmazonS3 s3client = SuiteUtility.accessSuiteUtility().getS3ClientObject();
			String[] splits = sourcePath.split(Configuration.accessConfiguration().getS3LocationCredentials("bucketname") + "/");
			Collections.reverse(Arrays.asList(splits));
			String delimiter = "";
			String prefix = splits[0];
			if (!prefix.endsWith(delimiter)) {
				prefix += delimiter;
			}

			ListObjectsRequest req = new ListObjectsRequest()
					.withBucketName(Configuration.accessConfiguration().getS3LocationCredentials("bucketname")).withDelimiter(delimiter)
					.withPrefix(prefix);
			ObjectListing listing = s3client.listObjects(req);
			List<String> filenames = listing.getObjectSummaries().stream().map(summary -> summary.getKey())
					.collect(Collectors.toList());
			for (String f : filenames) {
				String n = f;// .replace(prefix, "");
				if (n.startsWith(prefix + "/")) {
					n = n.substring(prefix.length());
				}
				if (n.startsWith("/")) {
					n = n.substring(1);
				}
				if (!n.trim().isEmpty()) {
					String temp = FilenameUtils.getName(n);
					if (!temp.trim().isEmpty() && temp.contains(".")) {
						s3client.copyObject(Configuration.accessConfiguration().getS3LocationCredentials("bucketname"), splits[0]+"/" +n,
								Configuration.accessConfiguration().getS3LocationCredentials("bucketname"), folderPathArray[0] + "/" + n);
					}
				}
			}
		} catch (Exception e) {
			TLM.accessTLM().addReport("Unable to get S3 bucket listing: " + e.getMessage(), 1);
		}
		break;
	case "GCS":
		try {
			Storage storage = Base_State.getstorageObj();
			String bName = sourcePath.split(Configuration.accessConfiguration().getGCSLocationCredentials("bucketname"))[1].substring(1);
			String[] sourceArr = Configuration.accessConfiguration().getCloudLocationPath("GCS").split("/");
			String sourceFolder = sourceArr[sourceArr.length-1];
			String dName = sourcePath.split(Configuration.accessConfiguration().getGCSLocationCredentials("bucketname"))[1].substring(1);
			Page<Bucket> bucks = storage.list(BucketListOption.pageSize(100));
			for (Bucket b : bucks.getValues()) {
				if (b.getName().equalsIgnoreCase(Configuration.accessConfiguration().getGCSLocationCredentials("bucketname"))) {
					Page<Blob> blbs = b.list(BlobListOption.prefix(bName + "/"));
					for (Blob bl : blbs.getValues()) {
						String name = bl.getName().replaceAll(sourceFolder, "");
						if (name.endsWith("/")) {
							name = name.substring(0, name.length() - 1);
						}
						if (!name.isEmpty()) {
							if(name.contains(bName.replaceAll(sourceFolder, "")) && name.contains(".")) {
								String[] filenameArr = name.split("/");
								CopyRequest request = CopyRequest.newBuilder()
										.setSource(BlobId.of(Configuration.accessConfiguration().getGCSLocationCredentials("bucketname"), sourceFolder + name))
										.setTarget(BlobId.of(Configuration.accessConfiguration().getGCSLocationCredentials("bucketname"),
												dName +name.replaceAll(bName.replaceAll(sourceFolder, ""), "")))
										.build();
								Blob destinationBlob = storage.copy(request).getResult();
							}
						}
					}
					break;
				}
			}
		} catch (Exception e) {
			TLM.accessTLM().addReport("Unable to get GCS bucket listing: " + e.getMessage(), 1);
		}
		break;
	case "Azure":
		String accountName = Configuration.accessConfiguration().getAZURELocationCredentials("accountname");
		String destinationPathsplits[] = destinationPath.split("/");
		String folderName = destinationPathsplits[destinationPathsplits.length-1];
		try {
			CloudBlobClient blobClient = SuiteUtility.accessSuiteUtility().getAZUREClientObject();
			String[] splits = sourcePath.split(accountName + "/", 2);
			Collections.reverse(Arrays.asList(splits));
			CloudBlobContainer container = blobClient
					.getContainerReference(sourcePath.replace("\\", "/").replace("azure://", "").split("/", 3)[1]);
			Iterable<ListBlobItem> listBlobs = container.listBlobs();
			CloudBlobContainer containerNew = null;
			for(ListBlobItem singleblob: listBlobs) {
				containerNew = blobClient.getContainerReference(folderName);
				String[] splitblob = singleblob.getUri().getPath().toString().split("/");
				CloudBlockBlob blobNew = null;
				CloudBlockBlob blobDirNew = null;
				if(splitblob[splitblob.length-1].contains(".")) {
					String fileName = splitblob[splitblob.length-1];
					blobNew = containerNew.getBlockBlobReference(fileName);
				} else {
					if(singleblob instanceof CloudBlobDirectory){
						Iterable<ListBlobItem> listDirBlobs = container.listBlobs(splitblob[splitblob.length - 1],true);
						for (ListBlobItem singleDirblob : listDirBlobs) {
							containerNew = blobClient.getContainerReference(folderName);
							String[] splitDirblob = singleDirblob.getUri().getPath().toString().split("/");
							if(splitDirblob[splitDirblob.length-1].contains(".")) {
								blobDirNew = containerNew.getBlockBlobReference(singleDirblob.getUri().getPath().substring(singleDirblob.getUri().getPath().replaceFirst("/", "0").indexOf("/") + 1));
								CloudBlockBlob blobdirOld = (CloudBlockBlob) singleDirblob;
								blobDirNew.startCopy(blobdirOld);
								while (!blobDirNew.getCopyState().getStatus().toString().equalsIgnoreCase("SUCCESS")) {
									Thread.sleep(1000);
								}
							} else {
								continue;
							}
						}
						continue;
					}
				}
				CloudBlockBlob blobOld = (CloudBlockBlob)singleblob;
				blobNew.startCopy(blobOld);
				while (!blobNew.getCopyState().getStatus().toString().equalsIgnoreCase("SUCCESS")) {
					Thread.sleep(1000);
				}
			}
        } catch (Exception e) {
			TLM.accessTLM().addReport("Unable to get Azure blob listing: " + e.getMessage(), 1);
		}
		break;
	default:
		break;
	}
	}
		
		/****
	 * This Method is used to return BATON Version Number
	 * @Usage : SuiteUtility.accessSuiteUtility().getBatonVersion();
	 */
	public String getBatonVersion() {
		XmlRpcClient AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		/** Get Baton Edition. */
		Object BatonEdition = null;
		try {
			BatonEdition = AdminBaton.execute("majorVersion", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		int Major =  (int) BatonEdition;
		try {
			BatonEdition = AdminBaton.execute("minorVersion", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		int Minor =  (int) BatonEdition;
		try {
			BatonEdition = AdminBaton.execute("patchVersion", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		int patch =  (int) BatonEdition;
		String Version="";
		if(patch == 0) {
			 Version = Major+"."+Minor;
		}
		else {
			 Version = Major+"."+Minor+"."+patch;
		}
		return Version;
	}

		public void validateOnlyTaskInfoAttributes(String taskID, TreeMap<String, String> infoMap) {
			
			
			TreeMap<String, String> taskinfoAttributes = SuiteUtility.accessSuiteUtility().getTaskInfoAttributes(taskID);
			
			for(String key : infoMap.keySet()){
				try{
				if(taskinfoAttributes.get(key).equals(infoMap.get(key))){
					
					TLM.accessTLM().addReport("Attribute " + key + " succesfully found in TaskInfo output"  , 1, "EQ", 1, 1);
					
				}
				else{
					
					TLM.accessTLM().addReport("Attribute match fail ::: Found >>"+taskinfoAttributes.get(key) +" ::Expected >>"+ infoMap.get(key) +" for attribute >> "+ key  , 1, "EQ", 0, 1);
				}}
				catch(Exception e){
					TLM.accessTLM().addReport("Exception occurred while validating attribute ::: Found >>"+taskinfoAttributes.get(key) +" ::Expected >>"+ infoMap.get(key) +" for attribute >> "+ key , 1, "EQ", 0, 1);
				}
				
			}
			
			
			
		}
		public void selectOtionFromComboBox(String option) {
			int flag = 0;
			String xpath = "//div[@role='region']";
			// System.out.println("XP>"+ xpath);
			try {
				ArrayList<WebElement> elements = (ArrayList<WebElement>) Browser.getBrowserInstance().getDriverInstance()
						.findElements(By.xpath(xpath));
				// System.out.println("Total ELememnts" + elements.size());
				for (WebElement elem : elements) { // System.out.println("in for
													// elem " + elem.getText());
					if (elem.isDisplayed()) {
						Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[text()=\""+SuiteUtility.accessSuiteUtility().getValue(option)+"\"]"));
						flag = 1;
						break;
					}
				}
			} catch (Exception e) {
				TLM.accessTLM().addReport("[ SELECTOPTIONINDROPDOWN ] || EXCEPTION " + e.getMessage(), 1, "EQ", 1, 0);
				flag = 0;
			}

			TLM.accessTLM().addReport("[ SELECT VALUE IN DROPDOWN ] VALUE >" + option + " selected.", 1, "EQ", flag, 1);
		}
		
		/***
		 * This function is used for check on anchor tag exist 
		 * @param buttonID
		 * data-dojo-attach-point  of anchor-tag
		 * Author:Garima
		 */
		public int  checkAnchorTagExist(String buttonID) { 
			int flg =0;
			String xPath = "//a[@data-dojo-attach-point=\""+buttonID+"\"]";
			WebElement buttonExist = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xPath));
			if(buttonExist.isDisplayed() ) {
				flg++;
				return flg;						
					}
			else {
				return flg;
				}
		}
		
		/***
		 * This function is used for get anchor tag exist 
		 * @param buttonID
		 * data-dojo-attach-point  of anchor-tag
		 * Author:Garima
		 */
		public WebElement  getAnchorTag(String buttonID) { 
		
			String xPath = "//a[@data-dojo-attach-point=\""+buttonID+"\"]";
			WebElement buttonExist = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xPath));
			if(buttonExist.isDisplayed() ) {
				return buttonExist;						
					}
			else {
				return null;
				}
		}
		
		public WebElement  getAnchorTagwithText(String text) { 
			
			String xPath = "//a[text()=\""+text+"\"]";
			try {
				WebElement returnel = null;

  				List<WebElement> anchorExist = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xPath));
  				for(WebElement spantag : anchorExist){
  					if(spantag.isDisplayed()){
  						returnel = spantag;
  						break;
  					}
  				}
  				return returnel;		
				
			}
			catch(Exception e) {
				return null;
			}
		}
		
		public WebElement  getInputTag(String InputId) { 
			
			String xPath = "//input[@data-dojo-attach-point=\""+InputId+"\"]";
			WebElement checkBoxExist = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xPath));
			if(checkBoxExist.isDisplayed() ) {
				return checkBoxExist;						
					}
			else {
				return null;
				}
		}
		

		/***
		 * This function is used for check div text displayed
		 *  * @param text
		 * 
		 * Author:Garima
		 */
		public void CheckDivTextExist(String text) {
			String xPath = "//div[contains(text(),\""+SuiteUtility.accessSuiteUtility().getValue(text)+"\")]";
			WebElement buttonExist = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xPath));
			if(buttonExist.isDisplayed() ) {
				TLM.accessTLM().addReport("[Testcase |  Report] : MESSAGE VISIBLE", 1, "EQ", 1, 1);
				
			}
			else {
				TLM.accessTLM().addReport("[Testcase |  Report] : MESSAGE VISIBLE ", 1, "EQ", 0, 1);			
			}
		}
		
		
		
		public int expandDropdownAfterTextNew(String label) {
			int flag=0;
			String xpath = "//*[contains(text(),\"" + SuiteUtility.accessSuiteUtility().getValue(label) + "\")]//following::span[@role='option'][1]";
			for(WebElement dropDownExist: Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath))){
			if(dropDownExist.isDisplayed()) {
				TLM.accessTLM().addReport("Clicking on dropDown", 1, "EQ", WebUtility.accessWebUtility().clickElement(dropDownExist), 1);
				flag++;
		        }
			}
				return flag;
		
			}
		
		public int expandDropdownAfterTextUsingListBox(String label, int pos) {
			String xpath = "//*[normalize-space(text())=\"" + SuiteUtility.accessSuiteUtility().getValue(label) + "\"]//following::table[@role='listbox']["+pos+"]";
			int flag =0;
			WebElement dropdown = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
			if(dropdown.isDisplayed() && dropdown.isEnabled()){
			 WebUtilityNew.accessWebUtilityNew().clickElement(dropdown);
			 flag++;
		}
			return flag;
		}
		
		public int setTextInFieldAfterLabelNew(String label, String value) {
			int flag = 0;
			String xpath = "//*[contains(text(),\"" + SuiteUtility.accessSuiteUtility().getValue(label) + "\")]//following::input[@aria-disabled='false'][1]";

			for(WebElement PassValue: Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath))){
			if(PassValue.isDisplayed() ) {
				try {
					flag = WebUtilityNew.accessWebUtilityNew().setElementText(PassValue, value);
				} catch (Exception e) {
					flag = 0;
					TLM.accessTLM().addReport("Exception in setting value next to label " + label + e.getMessage(), 1, "EQ", 1,
							0);
				}
			}
			}
				return flag;

		}

		/***
		 * This function is used for checking button exist on page
		 * @param buttonID
		 * data-dojo-attach-point  of button
		 * Author:Garima
		 */
		public int checkButtonExist(String buttonID) {	
			int btnFlg = 0;
			String xPath = "//div[@data-dojo-attach-point=\""+buttonID+"\"]";
			try {
				WebElement buttonExist = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xPath));		
				btnFlg = btnFlg +1;
				return 	btnFlg;			
				
			}
			catch(Exception e) {
				return btnFlg;
			}
			
		}
		
		
		/***
		 * This function is used for checking button exist on page
		 * @param buttonID
		 * data-dojo-attach-point  of button
		 * Author:Garima
		 */
		public int checkButtonText(String buttonID) {	
			int btnFlg = 0;
			String xPath = "//button[contains(text(),\""+buttonID+"\")]";
			try {
				WebElement buttonExist = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xPath));		
				btnFlg = btnFlg +1;
				return 	btnFlg;			
				
			}
			catch(Exception e) {
				return btnFlg;
			}
			
		}
		
		/***
		 * This function is used for get div Element on page
		 * @param 
		 * data-dojo-attach-point  of div
		 * Author:Garima
		 */
		public WebElement getDivElement(String text) {	
			String xPath = "//div[@data-dojo-attach-point=\""+text+"\"]";
			try {
				WebElement DivExist = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xPath));		
				return 	DivExist;			
				
			}
			catch(Exception e) {
				return null;
			}
			
		}
		
		/***
		 * This function is used for get div Element on page
		 * @param 
		 * text of div
		 * Author:Garima
		 */
		public WebElement getDivElementText(String text) {	
			String xPath = "//div[contains(text(),\""+text+"\")]";
			try {
				WebElement DivExist = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xPath));		
				return 	DivExist;			
				
			}
			catch(Exception e) {
				return null;
			}
			
		}
		
		/***
		 * This function is used for check span in tablist
		 * @param 
		 * class of span
		 * Author:Garima
		 */
		public WebElement getSpanWithtitle(String text) {	
			String xPath = "//span[@title=\""+getValue(text)+"\"]";
			try {
				WebElement returnel = null;

  				List<WebElement> SpanExist = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xPath));
  				for(WebElement spantag : SpanExist){
  					if(spantag.isDisplayed()){
  						returnel = spantag;
  						break;
  					}
  				}
  				return returnel;		
				
			}
			catch(Exception e) {
				return null;
			}
			
		}

		/***
		 * This function is used for checking anchor text exist on page
		 * @param 
		 * text with anchor tag
		 * Author:Garima
		 */
		public int checkAnchorTagWithText(String text) {	
			int textFlg = 0;
			String xPath = "//a[contains(text(),\""+SuiteUtility.accessSuiteUtility().getValue(text)+"\")]";
			try {
				WebElement textExist = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xPath));		
				textFlg = textFlg +1;
				return 	textFlg;			
				
			}
			catch(Exception e) {
				return textFlg;
			}
			
		}
				
		public List<WebElement> getlinkText(String label) {
			
			String xpath = "//a[contains(text(),\""+ SuiteUtility.accessSuiteUtility().getValue(label) +"\")]";
			List<WebElement> elem = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath));
			if(elem.size() > 0){
				return elem;
			}
			return null;
		}
		
		/**
		 * Author : Garima
		 * Function : multiple  span in div 
		 */
		
		public List<WebElement> getspanDOJO(String datadojoattachPoint) {
			List<WebElement> xpath = Browser.getBrowserInstance().getDriverInstance().
					findElements(By.xpath("//span[@data-dojo-attach-point='"+datadojoattachPoint+"']"));
	        return xpath;
	    }
		
		public List<WebElement> getSpanElementsInDiv(String datadojoattachPoint) {
	        WebElement divElement = getDivElement(datadojoattachPoint);
	        return divElement.findElements(By.xpath(".//span"));
	    }
		
		public void freeTCPUDPHTTPPorts() {
			
			ProcessBuilder builder = new ProcessBuilder("cmd.exe", "/c", "netstat -ano -p tcp |find \"8088\"");
			builder.redirectErrorStream(true);
			Process process;
			try {
			process = builder.start();
			InputStream is = process.getInputStream();
			BufferedReader reader = new BufferedReader(new InputStreamReader(is));
			String line = null;
			String pid = "";
			while ((line = reader.readLine()) != null) {
			   line = line.split(" ")[line.split(" ").length-1];
			   System.out.println(line);
			   pid = line;
			}
			this.killProcessUsingPID(pid);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				TLM.accessTLM().addReport("EXCEPTION OCCURED IN GETTING LISTENER "+ e.getMessage(), true);
			}
			
			// killing pid for second process
			builder = new ProcessBuilder("cmd.exe", "/c", "netstat -ano -p udp |find \"1234\"");
			builder.redirectErrorStream(true);
			try {
			process = builder.start();
			InputStream is = process.getInputStream();
			BufferedReader reader = new BufferedReader(new InputStreamReader(is));
			String line = null;
			String pid = "";
			while ((line = reader.readLine()) != null) {
			   line = line.split(" ")[line.split(" ").length-1];
			   System.out.println(line);
			   pid = line;
			}
			this.killProcessUsingPID(pid);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				TLM.accessTLM().addReport("EXCEPTION OCCURED IN GETTING LISTENER "+ e.getMessage(), true);
			}
			
			// killing pid for third process
			builder = new ProcessBuilder("cmd.exe", "/c", "netstat -ano -p tcp |find \"1729\"");
			builder.redirectErrorStream(true);
			try {
			process = builder.start();
			InputStream is = process.getInputStream();
			BufferedReader reader = new BufferedReader(new InputStreamReader(is));
			String line = null;
			String pid = "";
			while ((line = reader.readLine()) != null) {
			   line = line.split(" ")[line.split(" ").length-1];
			   System.out.println(line);
			   pid = line;
			}
			this.killProcessUsingPID(pid);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				TLM.accessTLM().addReport("EXCEPTION OCCURED IN GETTING LISTENER "+ e.getMessage(), true);
			}
		}
		
		public void killProcessUsingPID(String pid) throws IOException{
			
			ProcessBuilder builder = new ProcessBuilder("cmd.exe", "/c", "taskkill /F /PID "+pid);
			builder.redirectErrorStream(true);
			Process process = builder.start();
			try{
			InputStream is = process.getInputStream();
			BufferedReader reader = new  BufferedReader(new InputStreamReader(is));
			String line = null;
			while ((line = reader.readLine()) != null) {
				TLM.accessTLM().addReport(line,true);
			}
			} catch (Exception e) {
				TLM.accessTLM().addReport("EXCEPTION OCCURED IN KILLING PROCESS  "+ e.getMessage(), false);
			}
		}
		
		public String get88Location() {
			if (this.getMachinePlatform() == "Win") {
				return "\\\\192.168.4.88";
			} 
			return null;
		}
		/***
		 * Function : getEthernetAddress
		 * Author : Garima
		 * Param : No need
		 * 
		 */
		
		public String getEthernetAddress() {
			InetAddress ip;
			StringBuilder sb = new StringBuilder();
			try {           
		        ip = InetAddress.getLocalHost();
		        System.out.println("Current IP address : " + ip.getHostAddress());	        
		        NetworkInterface network = NetworkInterface.getByInetAddress(ip);	            
		        byte[] mac = network.getHardwareAddress();	            
		        System.out.print("Current MAC address : ");	            
		        for (int i = 0; i < mac.length; i++) {
		            sb.append(String.format("%02X%s", mac[i], (i < mac.length - 1) ? ":" : ""));		
		        }
		        System.out.println(sb.toString());
		       
		            
		    } catch (UnknownHostException e) {
		        
		        e.printStackTrace();
		        
		    } catch (SocketException e){
		            
		        e.printStackTrace();
		            
		    }
			 return sb.toString();
		}
		
		public int clickonsliderbtnaftertext(String text, String currentstate){
			int flag = 0;
			String xpath = "//*[text()='"+text+"']//following-sibling::td//div[@title='"+currentstate+"'][1]";
			try {
				flag = WebUtilityNew.accessWebUtilityNew().clickElement(driver.findElement(By.xpath(xpath)));
				TLM.accessTLM().addReport(currentstate+" "+ text, 1, "EQ", 1,
						1);
			} catch (Exception e) {
				flag = 0;
				TLM.accessTLM().addReport("Already "+currentstate+" "+ text + e.getMessage(), 1, "EQ", 1,
						1);
			}

			return flag;
		}
		
		

//		public TreeMap<String, String> getLanguageData() throws IOException {
//
//			
////	TODO- 1. have to put this method inside TRM. Will give option from UI to select language . Once the language is selected from Master, it willread the correesponding pot file to load the data.
////		  2. When selected English it will return null. As there is no need to create Map for English.
//			String language = "hfhvh";
//			if (language == "English"){
//				return null;
//			}
//			
//			//	read po file
//			File file = new File("D:\\WorkSpace_MLS\\AutomatedBatonSuite\\src\\com\\interra\\baton\\doc\\vtask.po");
//			FileReader fr=new FileReader(file);   //reads the file  
//			BufferedReader br=new BufferedReader(fr);  //creates a buffering character input stream  
//			StringBuffer sb=new StringBuffer();    //constructs a string buffer with no characters  
//			String line; 
//			String key = null;
//			String value = null;
//			int flag = 0 ;
//			String tmp="";
//			while((line=br.readLine())!=null)  
//			{ 
//				System.out.println(line);
//				if(flag == 0 && line.contains("msgid \""))
//				{
//					tmp = line;
//					key = line.replace("msgid ", "");
//					flag++;
//				}
//				else if( flag==1 && line.contains("msgstr \"")){
//					
//					tmp = line;
//					value = line.replace("msgstr ", "");
//					flag=0;
//					
//				}
//				else if(tmp.contains("msgid") && line.startsWith("\"")){
//					key = "\""+ key.replace("\"", "") + line.replace("\"", "")+"\""; 
//				}
//				else if(tmp.contains("msgstr") && line.startsWith("\"")){
//					value = "\""+ value.replace("\"", "") + line.replace("\"", "")+"\""; 
//				}
//				else if(line.trim().equals("")){
//					dataLanguageP.put(key, value);
//				}
//			
//			}  
//			fr.close();
////			File file = new File("D:\\WorkSpace_MultiLanguage_Support\\AutomatedBatonSuite\\src\\com\\interra\\baton\\doc\\vtask.po");
////			FileReader fr=new FileReader(file);   //reads the file  
////			BufferedReader br=new BufferedReader(fr);  //creates a buffering character input stream  
////			StringBuffer sb=new StringBuffer();    //constructs a string buffer with no characters  
////			String line; 
////			String key = "";
////			String value = "";
////			int flag = 0 ;
////			
////			while((line=br.readLine())!=null)  
////			{ 
////				System.out.println(line);
////				if(flag == 0 && line.contains("msgid")) {
////					while(true) {
////						key =key + line.trim();
////						if(line.contains("msgstr")) {
////							break;
////						}
////						else {
////							line= br.readLine();							
////							if(line.contains("msgstr")) {
////								break;
////							}
////						}
////					}
////					flag++;
////					key = key.replace("\"", "");
////					key = key.replace("msgid", "").trim();
////					key = "\""+key+"\"";
////				
////				}				
////				if(flag == 1 && line.contains("msgstr")) {
////					while(true) {
////						value = value + line;
////						if(line.contains("#") || line.contains("msgid")) {
////							break;
////						}
////						else {
////							line = br.readLine();
////							if(line.contains("#") || line.contains("msgid")) {
////								break;
////							}
////						}
////					}
////					
////					value = value.replace("\"", "");
////					value = value.replace("msgstr", "").trim();
////					value = value.replace("\\r\\n|\\r|\\n", "");
////					key = key.replace("\\r\\n|\\r|\\n", "");
////					value= "\""+value+"\"";
////					flag = 0;
////					if(key == "" || key == null || key.isEmpty()) {
////						
////					}
////					else {
////						dataLanguageP.put(key, value);	
////					}
////					key = "";
////					value = "";
////				}				
////			}  
////			fr.close();    //closes 
//			
////			Read JS File
//			file = new File("D:\\WorkSpace_MLS\\AutomatedBatonSuite\\src\\com\\interra\\baton\\doc\\BatonMessage.js");
//			fr=new FileReader(file);   //reads the file  
//			br=new BufferedReader(fr);  //creates a buffering character input stream  
//			sb=new StringBuffer();    //constructs a string buffer with no characters  
//			line = null; 
//			key = "";
//			value = "";
//			flag = 0 ;
//			while((line=br.readLine())!=null)  
//			{ 
//				if(flag == 0 && line.contains("//"))
//				{
//					key = line.replace("//", "").trim();
//					flag++;
//				}
//				else if(flag==1 && !line.contains(":")){
//					flag = 0;
//					continue;
//				}
//				else if( flag==1){
//					value = line.split(":")[1].trim().replace("\",", "\"").replace("\"", "");
//					flag=0;
//					dataLanguageP.put(key, value);
//				}
//			}  
//			fr.close(); 
//			return dataLanguageP;
//		}
		
		public String getValue( String valueTogetFromMap){
			  try{
//                System.out.println(dataLanguageP);
                if (dataLanguageP.isEmpty()){
                    if(valueTogetFromMap.contains("%")){
                        String value = valueTogetFromMap;
                        while(value.contains("%"))
                        {
                            String dyn_str = value.substring(value.indexOf("%"), value.indexOf(")s")+2);
                            if(dyn_values.isEmpty() || dyn_values.containsValue("null")){
                                dyn_values.put(dyn_str, "null");
                                value = value.replace(dyn_str, dyn_values.get(dyn_str));
                                break;
                            }
                            value = value.replace(dyn_str, dyn_values.get(dyn_str));
                        }
                        return value.replace("\"", "");
                    }
                    else
                        return valueTogetFromMap.replace("\"", "");
                }
                else{
                    try{
                        if( dataLanguageP.get(valueTogetFromMap)==null){
                            if(dataLanguageP.get(valueTogetFromMap.replace("\"", ""))!=null)
                                return dataLanguageP.get(valueTogetFromMap.replace("\"", "")).replace("\"", "");
                            return valueTogetFromMap.replace("\"", "");
                        }
                        else{
                            if(dataLanguageP.get(valueTogetFromMap).contains("%")){
                                String value = dataLanguageP.get(valueTogetFromMap);
                                while(value.contains("%"))
                                {
                                    String dyn_str = value.substring(value.indexOf("%"), value.indexOf(")s")+2);
                                    value = value.replace(dyn_str, SuiteUtility.accessSuiteUtility().getValue("\""+dyn_values.get(dyn_str)+"\""));
                                }
                                TRM.messagescovered.put(valueTogetFromMap, value);
                                return value.replace("\"", "");
                            }
                            else{
                                TRM.messagescovered.put(valueTogetFromMap, dataLanguageP.get(valueTogetFromMap));
                                return dataLanguageP.get(valueTogetFromMap).replace("\"", "");
                            }
                        }
                    }
                    catch(Exception e){
                        return valueTogetFromMap.replace("\"", "");
                    }

                }
            }
            catch(Exception e){

                return valueTogetFromMap.replace("\"", "");
            }		}
		
		public List<WebElement> selectvalueUsingDataDojo(String DataDojoAttachPoint){
			String xpathofDropdown = "//select[@data-dojo-attach-point=\"" + DataDojoAttachPoint + "\"]";
			List<WebElement> elem = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpathofDropdown));
			if(elem.size() > 0){
				return elem;
			}
			return null;
		}
		
		public void selectvaluefromDropdownusingDatadojo(WebElement DataDojoAttachPoint, String value){
			List<WebElement>  xpathofSelectValuefromDropdown = DataDojoAttachPoint.findElements(By.xpath(".//following::option[text()=\"" + SuiteUtility.accessSuiteUtility().getValue(value) + "\"]"));
			int valueFromDropdown =0;
			for(WebElement elem:xpathofSelectValuefromDropdown){
				if(elem.isDisplayed()){
					valueFromDropdown =	WebUtilityNew.accessWebUtilityNew().clickElement(elem);
					break;
				}
				
			}
			TLM.accessTLM().addReport("[Report : Test] : Value Selected from dropdown",1, "EQ",valueFromDropdown ,1);
		}
		
		public void setValueusinglabel(String Label, String Value,int pos){
			String xp = "//span[text()=\""+ Label + "\"]//following::input[@name='infoInput'][" + pos + "]";
			WebElement passvalue = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xp));
			passvalue.click();
			passvalue.clear();
			passvalue.sendKeys(Value);
		}
		
		public List<WebElement> getAnchorWithClass(String text) {	
			String xPath = "//a[@class=\""+text+"\"]";
			List<WebElement> anchorTag = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xPath));
			if(anchorTag.size() > 0){
				return anchorTag;
			}
			return null;
		}
		
		public WebElement getSpanWithclass(String classname) {	
			String xPath = "//span[@class=\""+classname+"\"]";
			try {
				WebElement spanExist = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xPath));		
				return 	spanExist;			
				
			}
			catch(Exception e) {
				return null;
			}
			
		}
		public WebElement getDivWithclass(String classname) {	
			String xPath = "//div[@class=\""+classname+"\"]";
			try {
				WebElement spanExist = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xPath));		
				return 	spanExist;			
				
			}
			catch(Exception e) {
				return null;
			}
			
		}

		public TreeMap<String, String> getLanguageDataNew(String language) throws IOException{
//			TODO- 1. have to put this method inside TRM. Will give option from UI to select language . Once the language is selected from Master, it will read the corresponding pot file to load the data.
//				  2. When selected English it will return null. As there is no need to create Map for English.
//					language = "hfhvh";
			String pathsub ="";
			if (language == "English"){
				return null;
			}else if (language =="Spanish"){
				pathsub ="es";
			}else if (language =="French"){
				pathsub ="fr";
			}else if (language =="Hindi"){
				pathsub ="hi";
			}else if (language =="Japanese"){
				pathsub ="ja";
			}else if (language =="Korean"){
				pathsub ="ko";
			}else if (language =="Portuguese"){
				pathsub ="pt";
			}else if (language =="Chinese"){
				pathsub ="zh";
			}
			System.out.println("The language selected for the current run is: " + language);
//					return;
			//	read po file
			
			//File file = new File("C:\\batonSites\\VerificationManager\\lib\\python\\baton\\locales\\"+pathsub+"\\LC_MESSAGES\\vtask.po");
			File file = new File("C:\\Baton\\lib\\bcl\\i18n\\locale\\"+pathsub+"\\LC_MESSAGES\\django.po");
			FileReader fr=new FileReader(file);   //reads the file  
			BufferedReader br=new BufferedReader(fr);  //creates a buffering character input stream  
			StringBuffer sb=new StringBuffer();    //constructs a string buffer with no characters  
			String line; 
			String key = null;
			String value = null;
			int flag = 0 ;
			String tmp="";
			
			while((line=br.readLine())!=null)  
			{ 
				System.out.println(line);
				if(flag == 0 && line.contains("msgid \""))
				{
					tmp = line;
					key = line.replace("msgid ", "");
					flag++;
				}
				else if( flag==1 && line.contains("msgstr \"")){
					
					tmp = line;
					value = line.replace("msgstr ", "");
					flag=0;
					
				}
				else if(tmp.contains("msgid") && line.startsWith("\"")){
					key = "\""+ key.replace("\"", "") + line.replace("\"", "")+"\""; 
				}
				else if(tmp.contains("msgstr") && line.startsWith("\"")){
					value = "\""+ value.replace("\"", "") + line.replace("\"", "")+"\""; 
				}
				else if(line.trim().equals("")){
					dataLanguageP.put(key, value);
				}
			
			}  
			fr.close();
			//C:\Baton\frontend\baton\resource\js\btn\nls
			//file = new File("C:\\batonSites\\VerificationManager\\lib\\python\\baton\\browser\\skin\\resource\\js\\btn\\nls\\"+pathsub+"\\BatonMessage.js");
			
			file = new File("C:\\Baton\\frontend\\baton\\resource\\js\\btn\\nls\\"+pathsub+"\\BatonMessage.js");
			fr=new FileReader(file);   //reads the file  
			br=new BufferedReader(fr);  //creates a buffering character input stream  
			sb=new StringBuffer();    //constructs a string buffer with no characters  
			line = null; 
			key = "";
			value = "";
			flag = 0 ;
			while((line=br.readLine())!=null)  
			{ 
				if(flag == 0 && line.contains("//"))
				{
					key = line.replace("//", "").trim();
					flag++;
				}
				else if(flag==1 && !line.contains(":")){
					flag = 0;
					continue;
				}
				else if( flag==1){
					value = line.split(":")[1].trim().replace("\",", "\"").replace("\"", "");
					flag=0;
					dataLanguageP.put(key, value);
				}
			}  
			fr.close(); 
//					System.out.println(dataLanguageP.toString());
			try {
				System.out.println(Browser.getBrowserInstance().getQuadPath() + "AutomatedBatonSuite/src/com/interra/baton/batonDump/AllMessagesin"+TRM.Language+".txt");
				FileWriter myWriter = new FileWriter(Browser.getBrowserInstance().getQuadPath() + "AutomatedBatonSuite/src/com/interra/baton/batonDump/AllMessagesin"+TRM.Language+".txt");
				for (Map.Entry<String, String> entry : dataLanguageP.entrySet()) {
//						    System.out.println(entry.getKey() + "/" + entry.getValue());
					myWriter.write(entry.toString()+"\n");
				}
//						myWriter.write(SuiteUtility.accessSuiteUtility().dataLanguageP.toString());
				myWriter.close();
				System.out.println("Successfully wrote to the file.");
			} catch (IOException e) {
				System.out.println("An error occurred.");
				e.printStackTrace();
			}
			return dataLanguageP;			
		
		}
		
          public void  clickOnPlusIcon(String text) { 
			
			String xPath = "//*[text()=\"" + SuiteUtility.accessSuiteUtility().getValue(text) + "\"]//following::div[@class='wbPlusIcon']";
			WebElement PlusElem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xPath));
			if(PlusElem.isDisplayed() ) {
				WebUtility.accessWebUtility().clickElement(PlusElem);						
					}
			else {
			    System.out.println("Plus Icon element is not found");
				}
		}
          
          public int getDivTitle(String titleName) {
  			int titleFlg = 0;
  			String xPath = "//div[@title,'"+SuiteUtility.accessSuiteUtility().getValue(titleName)+"']";
  			try {
  				WebElement titleExist = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xPath));		
  				titleFlg = titleFlg +1;
  				return 	titleFlg;			
  				
  			}
  			catch(Exception e) {
  				return titleFlg;
  			}
  		}
          public WebElement getSpanElement(String txt) {
        	  String xpath="//span[normalize-space(text())=\"" + SuiteUtility.accessSuiteUtility().getValue(txt) +"\"]";
        	 return  Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
        	 
        	}
          
          public WebElement getSpanElementText(String text) {	
  			String xPath = "//span[contains(text(),\""+text+"\")]";
  			int flag =0;
  			WebElement returnel = null;

  				List<WebElement> SpanExist = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xPath));
  				for(WebElement spantag : SpanExist){
  					if(spantag.isDisplayed()){
  						flag = 1;
  						returnel = spantag;
  						break;
  					}
  				}
  				return returnel;
  		}
          public void uploadOARjson(String filepath){
        	//Step 1 :Go to Planner->Test Plans->Global Settings->Encrypted OAR.
      		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/EncryptedOAR");
      		Browser.getBrowserInstance().delay(5);
      		SuiteUtility.accessSuiteUtility().getInputTag("jsonFile").sendKeys(filepath);
    		/* Click on upload button */
    	//	SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Upload");
      		WebUtility.accessWebUtility().selectFormButton(null,"Upload");
    		Browser.getBrowserInstance().delay(3);
          }

//          public static TreeMap<String, TreeMap<String, String>> getXmlComparison_DB(String originalfileName,
//        		  String comparefileName) throws ParserConfigurationException, SAXException, IOException {
//        	  DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
//        	  DocumentBuilder builder = factory.newDocumentBuilder();
//        	  Document originalfile = builder.parse(new InputSource(new StringReader(originalfileName)));
//        	  Document comparefile = builder.parse(new InputSource(new StringReader(comparefileName)));
//        	  TreeMap<String, TreeMap<String, String>> map = new TreeMap<String, TreeMap<String, String>>();
//        	  TreeMap<String, String> s = new TreeMap<String, String>();
//        	  TreeMap<String, String> s1 = new TreeMap<String, String>();
//        	  Diff diff = new Diff(originalfile, comparefile);
//        	  DetailedDiff detailedDiff = new DetailedDiff(diff);
//        	  List differenceList = detailedDiff.getAllDifferences();
//        	  System.out.println("The value of xml is  " + differenceList.size());
//        	  System.out.println("The value of xml is  " + differenceList);
//        	  // System.out.println("" + differenceList.size() + " differences:");
//        	  Iterator differences = differenceList.iterator();
//        	  while (differences.hasNext()) {
//        		  Difference difference = (Difference) differences.next();
//
//        		  System.out.println("DIFFERENCE IS ::: " + difference);
//        		  for (int i = 0; i <= differenceList.size(); i++) {
//
//        			  String node1 = difference.getControlNodeDetail().getNode().toString();
//        			  List<String> items = new ArrayList<String>();
//        			  if (node1.contains(":")) {
//        				  items = Arrays.asList(node1.split(":"));
//        			  } else {
//        				  items = Arrays.asList(node1.split("\""));
//        			  }
//        			  System.out.println("the value of the item is   " + items.size());
//        			  System.out.println("The value of the item i s " + items);
//        			  s.put(items.get(0), items.get(1));
//        			  List<String> item = new ArrayList<String>();
//        			  String node2 = difference.getTestNodeDetail().getNode().toString();
//        			  if (node2.contains(":")) {
//        				  item = Arrays.asList(node2.split(":"));
//        			  } else {
//        				  item = Arrays.asList(node2.split("\""));
//        			  }
//        			  s1.put(item.get(0), item.get(1));
//        		  }
//        	  }
//        	  map.put("backupfile", s);
//        	  map.put("restorefile", s1);
//        	  return map;
//          }
	
          
          public String postWithArgs(String url, HashMap<String, String> args) {
        	  
        	  url = SuiteUtility.baseURL + url;
//        	  String encodedArgs = "";
//        	  try {
//        		  for (String key : args.keySet()) {
//        			  if (encodedArgs.equals(""))
//        				  encodedArgs = encodedArgs + key + "=" + args.get(key);
//        			  else
//        				  encodedArgs = encodedArgs + "&" + key + "=" + args.get(key);
//        		  }
//        		  System.out.println("ENDODED ARGS TO BE PASED TO THE FUNCTION " + encodedArgs);
//        	  } catch (Exception e) {
//        		  System.out.println("EXCEPTION IN CREATING ENCODED ARGS FOR VERIFYFILES" + e.getMessage() + e.getStackTrace());
//        	  }
        	  JSONObject checkerJson = new org.json.JSONObject(args);
        	  Response resp =  RestCall.accessRestCall().doPost(url, checkerJson, null);
        	  return resp.getBody().asString();
          }
          
          public TreeMap<String, TreeMap<String, String>> readXMLtogetAttributes(String taskID){
        	  Object TaskReport = null;
        	  AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
        	  Vector verifyFileParams = new Vector();
        	  verifyFileParams.addElement(taskID);
        	  try {
				TaskReport = AdminBaton.execute("Tasks.report", verifyFileParams);
			} catch (XmlRpcException | IOException e2) {
				// TODO Auto-generated catch block
				e2.printStackTrace();
			}
        	  System.out.println(TaskReport);
        	  String report = String.valueOf(TaskReport);

        	  /** Confirm Folder */
        	  String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
        	  File newFile = new File(FolderName);
        	  if (newFile.isDirectory()) {
        		  this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Folder already exist.", 1);
        	  } else {
        		  newFile.mkdir();
        		  this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Folder is created.", 1);
        	  }
        	  /*******************************************************************************/
        	  /** Store TestPlan on Specified Folder */
        	  String first_filename = FolderName + "/" + taskID + ".xml";
        	  File File = new File(first_filename);
        	  if (File.exists()) {
        		  File.delete();
        	  }
        	  Writer writer;
        	  try {
        		  writer = new FileWriter(first_filename);
        		  writer.write(TaskReport.toString());
        		  writer.close();
        	  } catch (IOException e1) {
        		  System.out.println(e1.getMessage());
        	  }      		

        	  try {
        		  File file = new File(first_filename);

        		  DocumentBuilder dBuilder = DocumentBuilderFactory.newInstance()
        				  .newDocumentBuilder();

        		  Document doc = dBuilder.parse(file);

        		  System.out.println("Root element :" + doc.getDocumentElement().getNodeName());

        		  if (doc.hasChildNodes()) {
        			  TreeMap<String, TreeMap<String, String>> attributes = new TreeMap<>();

        			  printNode(doc.getChildNodes(), attributes);
        			  System.out.println(attributes);
        			  return attributes;

        		  }

        	  } catch (Exception e) {
        		  System.out.println(e.getMessage());
        		  return null;

        	  }
        	  return null;
          }
          
          private static void printNode(NodeList nodeList, TreeMap<String, TreeMap<String, String>> attributes) {
  			TreeMap<String, String> childAttributes = new TreeMap<String, String>();
	  		ArrayList<String> values = new ArrayList<String>();
  		    for (int count = 0; count < nodeList.getLength(); count++) {

  			Node tempNode = nodeList.item(count);

  			// make sure it's element node.
  			if (tempNode.getNodeType() == Node.ELEMENT_NODE) {

  				// get node name and value
  				System.out.println("\nNode Name =" + tempNode.getNodeName() + " [OPEN]");
  				System.out.println("Node Value =" + tempNode.getTextContent());
  				if(tempNode.getNodeName().equals("toplevelinfo")){
  					if (tempNode.hasAttributes()) {

  						// get attributes names and values
  						NamedNodeMap nodeMap = tempNode.getAttributes();

  						for (int i = 0; i < nodeMap.getLength(); i++) {

  							Node node = nodeMap.item(i);
  							System.out.println("Main Node name : " + tempNode.getNodeName());
  							System.out.println("attr name : " + node.getNodeName());
  							System.out.println("attr value : " + node.getNodeValue());
  							childAttributes.put(node.getNodeName(),node.getNodeValue());
  							attributes.put(tempNode.getNodeName(), childAttributes);
  							System.out.println(attributes);
  						}

  					}
  				}
  				if(tempNode.getNodeName().equals("streamnode")){
  					if (tempNode.hasAttributes()) {

  						// get attributes names and values
  						NamedNodeMap nodeMap = tempNode.getAttributes();

  						for (int i = 0; i < nodeMap.getLength(); i++) {

  							Node node = nodeMap.item(i);
  				  			TreeMap<String, String> childAttributes_1 = new TreeMap<String, String>();
  							System.out.println("Main Node name : " + tempNode.getNodeName());
  							System.out.println("attr name : " + node.getNodeName());
  							System.out.println("attr value : " + node.getNodeValue());
  							if(node.getNodeName().equals("name")){
  								values.add(node.getNodeValue());
  								childAttributes_1.put(node.getNodeName(),values.toString());
  								attributes.put(tempNode.getNodeName(), childAttributes_1);
  							}
  							System.out.println(attributes);
  						}

  					}
  				}

  				if (tempNode.hasChildNodes()) {

  					// loop again if has child nodes
  					printNode(tempNode.getChildNodes(), attributes);

  				}

  				System.out.println("Node Name =" + tempNode.getNodeName() + " [CLOSE]");

  			}
  			}

//  		    }

  		  }
          
          public TreeMap<String, TreeMap<String, String>> readBVRtogetAttributes(String taskID){
        	  Object TaskReport = null;
        	  AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
        	  Vector verifyFileParams = new Vector();
        	  verifyFileParams.addElement(taskID);
        	  try {
				TaskReport = AdminBaton.execute("Tasks.reportInBVR", verifyFileParams);
			} catch (XmlRpcException | IOException e2) {
				// TODO Auto-generated catch block
				e2.printStackTrace();
			}
        	  System.out.println(TaskReport);
        	  String report = String.valueOf(TaskReport);

        	  /** Confirm Folder */
        	  String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/BVRREPORT";
        	  File newFile = new File(FolderName);
        	  if (newFile.isDirectory()) {
        		  this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Folder already exist.", 1);
        	  } else {
        		  newFile.mkdir();
        		  this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Folder is created.", 1);
        	  }
        	  /*******************************************************************************/
        	  /** Store TestPlan on Specified Folder */
        	  String first_filename = FolderName + "/" + taskID + ".bvr";
        	  File File = new File(first_filename);
        	  if (File.exists()) {
        		  File.delete();
        	  }
        	  Writer writer;
        	  try {
        		  writer = new FileWriter(first_filename);
        		  writer.write(TaskReport.toString());
        		  writer.close();
        	  } catch (IOException e1) {
        		  System.out.println(e1.getMessage());
        	  }      		

        	  try {
        		  File file = new File(first_filename);

        		  DocumentBuilder dBuilder = DocumentBuilderFactory.newInstance()
        				  .newDocumentBuilder();

        		  Document doc = dBuilder.parse(file);

        		  System.out.println("Root element :" + doc.getDocumentElement().getNodeName());

        		  if (doc.hasChildNodes()) {
        			  TreeMap<String, TreeMap<String, String>> attributes = new TreeMap<>();

        			  printNode(doc.getChildNodes(), attributes);
        			  System.out.println(attributes);
        			  return attributes;

        		  }

        	  } catch (Exception e) {
        		  System.out.println(e.getMessage());
        		  return null;

        	  }
        	  return null;
          }
          public WebElement getTDWithclass(String classname) {	
  			String xPath = "//td[@class=\""+classname+"\"]";
  			try {
  				WebElement TDExist = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xPath));		
  				return 	TDExist;			
  				
  			}
  			catch(Exception e) {
  				return null;
  			}
  			
  		}
          public WebElement getTDWithtext(String text) {	
  			String xPath = "//td[contains(text(),\"" + SuiteUtility.accessSuiteUtility().getValue(text) + "\")]";
  			try {
  				WebElement DivExist = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xPath));		
  				return 	DivExist;			
  				
  			}
  			catch(Exception e) {
  				return null;
  			}		
  		}
          
          public WebElement getThWithtext(String text) {
        	  String xpath="//th[normalize-space(text())='"+text+"']";
        	  try {
        	  WebElement elem=Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));       	  
        			  return elem;
        	  }
        	  catch(Exception e) {
        		  return null;
        	  }
          }
          public WebElement getTdText(String text) {
        	  String xPath = "//td[normalize-space(text())='"+text+"']";
    			try {
    				WebElement DivExist = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xPath));		
    				return 	DivExist;			
    				
    			}
    			catch(Exception e) {
    				return null;
    			}
          }
          
          public int clickonlabelwithtext(String text) {
        	  String xpath = "//label[normalize-space(text())=\"" + SuiteUtility.accessSuiteUtility().getValue(text) + "\"]";
        	  return WebUtility.accessWebUtility()
        			  .clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));
          }
          
          public void UnInstallation(String installerPath) throws IOException, InterruptedException {
      		String command = "";
      		if (installerPath.contains("Pre")) {
      			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] Going to Uninstall Prequisites >>> ", 1);
      			command = "msiexec /x " + '"' + installerPath + '"' + " /qn";
      			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Command To UnInstall PreRequisite is >>> " + command, 1);

      			// Check if folder is cleaned.

      		} else {
      			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Going to Uninstall EnterPrise >>> ", 1);
      			command = "msiexec /x " + '"' + installerPath + '"'
      					+ " ADDLOCAL=BatonCheckerServerFeature,BatonVerificationManagerFeature,BatonDBServerFeature /qn";
      			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Command To UnInstall EnterPrise is >>> " + command, 1);
      		}

      		try {
//      			Process p = Runtime.getRuntime().exec(command);
//      			p.waitFor();
      			ProcessBuilder builder = new ProcessBuilder("cmd.exe", "/c", command);
    			builder.redirectErrorStream(true);
    			Process p = builder.start();
    			BufferedReader r = new BufferedReader(new InputStreamReader(p.getInputStream()));
    			String line;
    			while (true) {
    				line = r.readLine();
    				System.out.println(line);
    				if (line == null) {
    					break;
    				}
    			}
      			
      		} catch (Exception e) {
      			System.out.println(e.getMessage());

      		}
      		if (installerPath.contains("Pre")) {
      			String pathOfBatonSites = "C:\\batonSites";
      			File filepathOfBatonSites = new File(pathOfBatonSites);
      			if (filepathOfBatonSites.exists() && filepathOfBatonSites.list().length > 0) {
      				this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Baton Sites folder exists even after uninstallation. Hence deleting the folder.", 1);
      				FileUtils.deleteDirectory(filepathOfBatonSites);
      				this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Baton Sites folder deleted successfully", 1);
      			} else {
      				this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Baton Sites folder does not exist.", 1);
      			}
      		}


      	}
          
          public ArrayList<String> Fresh_Install(String installerPath) throws IOException, InterruptedException {
      		int maxTime = 300;
      		int maxTime1 = maxTime;
      		String command = "";
      		ArrayList<String> ret = new ArrayList<String>();

      		if (installerPath.contains("Pre")) {
      			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] :Going to install Prequisites >>> ", 1);
      			command = "msiexec /i " + '"' + installerPath + '"' + " /qn";
      			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] :Command To Install PreRequisite is >>> " + command, 1);
      		} else {
      			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] :Going to install EnterPrise >>> ", 1);
      			command = "msiexec /i " + '"' + installerPath + '"'
      					+ " ADDLOCAL=BatonCheckerServerFeature,BatonVerificationManagerFeature,BatonDBServerFeature /qn";
      			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] :Command To Install EnterPrise is >>> " + command, 1);
      		}

      		try {
      			ProcessBuilder builder = new ProcessBuilder("cmd.exe", "/c", command);
    			builder.redirectErrorStream(true);
    			Process p = builder.start();
    			BufferedReader r = new BufferedReader(new InputStreamReader(p.getInputStream()));
    			String line;
    			while (true) {
    				line = r.readLine();
    				System.out.println(line);
    				if (line == null) {
    					break;
    				}
    			}
      		} catch (Exception e) {
      			System.out.println(e.getMessage());
      		}
      		return ret;

      	} 
          
          public void mountLocation(String drive, String Location, String username, String password) {
      		// String command ="Net use K: \\\\192.168.4.66\\sas /persistent:yes";
      		String command2 = "Net use " + drive + ": " + Location + " /user:" + username + " " + password;
      		try {
      			// Process p = Runtime.getRuntime().exec(command);
      			// p.waitFor();
      			Process p1 = Runtime.getRuntime().exec(command2);
      			p1.waitFor();
      		} catch (Exception e) {
      			System.out.println(e.getMessage());
      		}
      	}

      	public void log_storage(String pathofFolderToSaveLogs) {
      		// TODO Auto-generated method stub

      		try {

      			String currentWorkingDirectory = System.getProperty("user.dir");
      			System.out.println("Working Directory = " + currentWorkingDirectory);
      			String myDir = currentWorkingDirectory + "\\BatonLogs\\" + pathofFolderToSaveLogs;
      			File fileBatonLogsDirectory = new File(myDir);
      			fileBatonLogsDirectory.mkdirs();

      			System.out.println("The directory location is " + myDir);
      			try {
      				FileUtils.copyFileToDirectory(new File(currentWorkingDirectory + "\\out.txt"), fileBatonLogsDirectory);
      			} catch (Exception e) {
      				System.out.println(e.getMessage());
      			}
      			try {
      				FileUtils.copyDirectoryToDirectory(new File("C:\\batonSites\\DBServer\\var\\blobs"),
      						fileBatonLogsDirectory);
      			} catch (Exception e) {
      				System.out.println(e.getMessage());
      			}
      			try {
      				FileUtils.copyFileToDirectory(new File("C:\\batonSites\\VerificationManager\\log\\log_backgroundd.log"),
      						fileBatonLogsDirectory);
      			} catch (Exception e) {
      				System.out.println(e.getMessage());
      			}
      			try {
      				FileUtils.copyFileToDirectory(
      						new File("C:\\batonSites\\VerificationManager\\log\\log_smartfoldersd.log"),
      						fileBatonLogsDirectory);
      			} catch (Exception e) {
      				System.out.println(e.getMessage());
      			}
      			try {
      				FileUtils.copyFileToDirectory(
      						new File("C:\\batonSites\\VerificationManager\\log\\log_taskschedulerd.log"),
      						fileBatonLogsDirectory);
      			} catch (Exception e) {
      				System.out.println(e.getMessage());
      			}
      			try {
      				FileUtils.copyFileToDirectory(
      						new File("C:\\batonSites\\VerificationManager\\log\\log_watchfoldersd.log"),
      						fileBatonLogsDirectory);
      			} catch (Exception e) {
      				System.out.println(e.getMessage());
      			}
      			try {
      				FileUtils.copyFileToDirectory(new File("C:\\batonSites\\VerificationManager\\log\\z3.log"),
      						fileBatonLogsDirectory);
      			} catch (Exception e) {
      				System.out.println(e.getMessage());
      			}
      		} catch (Exception e) {
      			System.out.println("Problem in copy");
      			System.out.println(e.getMessage());
      		}

      	}
      	public void replaceDatabase(String dataFSPath, String drive) throws IOException, InterruptedException {
    		try {
    			this.StopBatonServices();
    			try {
    				Thread.sleep(60000);
    			} catch (InterruptedException e) {
    				// TODO Auto-generated catch block
    				e.printStackTrace();
    			}

    			// Deleting Blobs Folder.
    			String pathOfFolderOfDatabase = drive + "batonSites/DBServer/var";
    			File filedatabasePath = new File(pathOfFolderOfDatabase);
    			FileUtils.cleanDirectory(filedatabasePath);

    			// Check if folder is cleaned.
    			if (filedatabasePath.isDirectory() && filedatabasePath.list().length == 0) {
    				TLM.accessTLM().addReport("Database Folder of Baton is Cleaned.", 1);
    			} else {
    				TLM.accessTLM().addReport("Database Folder of Baton is Not Cleaned And Again Trying to empty the folder.", 1);
    				filedatabasePath = new File(pathOfFolderOfDatabase);
    				FileUtils.cleanDirectory(filedatabasePath);
    				if (filedatabasePath.isDirectory() && filedatabasePath.list().length == 0) {
    					TLM.accessTLM().addReport("Database Folder of Baton is Cleaned.", 1);
    				}
    			}

    			// Database replace/copy logic
    			// copy Data.fs
    			String dbToBeCopiedToFolder = drive + "batonSites/DBServer/var";
    			File filedataFSPath = new File(dataFSPath);
    			File filedbToBeCopiedToFolder = new File(dbToBeCopiedToFolder);
    			FileUtils.copyFileToDirectory(filedataFSPath, filedbToBeCopiedToFolder);
    			// Copy Blobs to installed drive
    			// Creating path of blobs
    			dbToBeCopiedToFolder = drive + "batonSites/DBServer/var/blobs";
    			filedbToBeCopiedToFolder = new File(dbToBeCopiedToFolder);
    			File fileBlobsFolderpath = new File(filedataFSPath.getParent() + "/blobs");
    			FileUtils.copyDirectory(fileBlobsFolderpath, filedbToBeCopiedToFolder);

    			this.StartBatonServices();
    			try {
    				Thread.sleep(120000);
    			} catch (InterruptedException e) {
    				// TODO Auto-generated catch block
    				e.printStackTrace();
    			}

    		} catch (Exception e) {
    			System.out.println(e.getMessage());
    		}
    	}

    	public void StopBatonServices() throws IOException {
    		System.out.println("Going to Stop the services.");

    		// String powerShellCommand = "Get-Service Baton* | stop-service";
    		String command = "powershell.exe  Get-Service Baton* | stop-service";
    		// Executing the command
    		Process powerShellProcess = Runtime.getRuntime().exec(command);
    		// Getting the results
    		powerShellProcess.getOutputStream().close();
    		String line;
    		System.out.println("Standard Output:");
    		BufferedReader stdout = new BufferedReader(new InputStreamReader(powerShellProcess.getInputStream()));
    		while ((line = stdout.readLine()) != null) {
    			System.out.println(line);
    		}
    		stdout.close();
    		System.out.println("Standard Error:");
    		BufferedReader stderr = new BufferedReader(new InputStreamReader(powerShellProcess.getErrorStream()));
    		while ((line = stderr.readLine()) != null) {
    			System.out.println(line);
    		}
    		stderr.close();
    		System.out.println("Done");

    		System.out.println("Services Has Been Stopped.");
    	}

    	public void StartBatonServices() throws IOException {
    		System.out.println("Going to Stop the services.");

    		// String powerShellCommand = "Get-Service Baton* | stop-service";
    		String command = "powershell.exe  Get-Service Baton* | start-service";
    		// Executing the command
    		Process powerShellProcess = Runtime.getRuntime().exec(command);
    		// Getting the results
    		powerShellProcess.getOutputStream().close();
    		String line;
    		System.out.println("Standard Output:");
    		BufferedReader stdout = new BufferedReader(new InputStreamReader(powerShellProcess.getInputStream()));
    		while ((line = stdout.readLine()) != null) {
    			System.out.println(line);
    		}
    		stdout.close();
    		System.out.println("Standard Error:");
    		BufferedReader stderr = new BufferedReader(new InputStreamReader(powerShellProcess.getErrorStream()));
    		while ((line = stderr.readLine()) != null) {
    			System.out.println(line);
    		}
    		stderr.close();
    		System.out.println("Done");

    		System.out.println("Services Has Been Stopped.");
    	}

    	public void extractFileUsing7Zip(String bimPath, String finalBatonFolderPath) throws IOException {

    		String installed_path_7zip = System.getenv("ProgramFiles") + "\\7-Zip\\7z.exe";
    		String pathToExtractFilesAt = bimPath.substring(0, bimPath.lastIndexOf("\\"));
    		String command = installed_path_7zip + " x " + bimPath + " -o" + pathToExtractFilesAt;
    		try {
    			Process p = Runtime.getRuntime().exec(command);
    			p.waitFor();
    		} catch (Exception e) {
    			System.out.println(e.getMessage());

    		}
    		String[] pathnames;
    		String pathofInstallers = bimPath.substring(0, bimPath.lastIndexOf("_"));
    		File f = new File(pathofInstallers);
    		pathnames = f.list();
    		for (String path : pathnames) {
    			if (path.contains("PreRequisites")) {

    				File filePreReq = new File(pathofInstallers + "\\" + path);
    				File filedbToBeCopiedToFolder = new File(finalBatonFolderPath);
    				FileUtils.copyFileToDirectory(filePreReq, filedbToBeCopiedToFolder);
    			}
    			if (path.contains("Enterprise")) {
    				File fileEnterprise = new File(pathofInstallers + "\\" + path);
    				File filedbToBeCopiedToFolder = new File(finalBatonFolderPath);
    				FileUtils.copyFileToDirectory(fileEnterprise, filedbToBeCopiedToFolder);
    			}
    		}

    	}
    	
    	public String getreporttemplateIDusingAPI(String templateName) {
    		ArrayList<String> arr = new ArrayList<String>();
    		HashMap<String,String> hm = new HashMap<String,String>();
    		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
    		Object TemplateList = null;
    		Vector parameters = new Vector();
    		try{
    			TemplateList = AdminBaton.execute("Setup.Settings.ReportSettings.getReportTemplateList", parameters);
    		}catch(Exception e){
    			e.printStackTrace();
    		}
			JSONArray jsonarr = new JSONArray(TemplateList.toString());
			for(Object template : jsonarr) {
				try {
					hm = new ObjectMapper().readValue(template.toString(), HashMap.class);
				} catch (JSONException | IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				if(hm.get("templateName").equals(templateName))
					return hm.get("id");
			}
			return null;
			
    	}
    	
    	public String getemailtemplateIDusingRESTAPI(String templateName) {
    		Response response = null;
    		String url = Configuration.accessConfiguration().getRestAPIBaseURL();
			response = RestCall.accessRestCall().doGet(url+"Setup/Settings/EmailSettings/index.json?command=list", null);
			JSONArray jsonarr = new JSONArray(response.getBody().asString());
			for(Object obj : jsonarr) {
				HashMap<Object,Object> result = new HashMap<Object,Object>();
				try {
					result = new ObjectMapper().readValue(obj.toString(), HashMap.class);
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				for(Map.Entry<Object, Object> templ : result.entrySet()) {
					if(templ.getValue().toString().equals(templateName)) {
//						System.out.println(result.get("id").toString());
						return result.get("id").toString();
					}
				}
			}

    		return null;
    	}
    	
    	public int selectTextFromOptions(WebElement DataDojoAttachPoint, String value){
			List<WebElement>  xpathofSelectValuefromDropdown = DataDojoAttachPoint.findElements(By.xpath(".//following::option[text()=\"" + SuiteUtility.accessSuiteUtility().getValue(value) + "\"]"));
			int valueFromDropdown =0;
			for(WebElement elem:xpathofSelectValuefromDropdown){
				if(elem.isDisplayed()){
					valueFromDropdown =	WebUtilityNew.accessWebUtilityNew().clickElement(elem);
					break;
				}
				
			}
			return valueFromDropdown;
		}
    	
    	public void EnabledisableAlwaysReattemptAbortedTask(int state) {
    // Go To Baton System settings
    		Navigator.navigateTo("Baton System Settings");
    		SuiteUtility.accessSuiteUtility().waitForPageLoading();
    		Browser.getBrowserInstance().delay(5);
    // click on edit button		
 //   		this.clickOnSpanTagWithText("Edit");
    		this.clickOnButtonWithDOJO("edit");
    		WebElement elem = this.getCheckBoxAfterText("Always re-attempt aborted tasks");
    // Disabe Always reattemp Aborted task
    		SuiteUtility.accessSuiteUtility().setCheckBox(elem,state);
    		Browser.getBrowserInstance().delay(3);
    // Click on save button
 //   		this.clickOnSpanTagWithText("Save");
    		this.clickOnButtonWithDOJO("save");
    		
    	}
    	
    	/* This function is used to give permission to any file or folder in linux */
    	public void grantPermissionLinux(String path) {
    		if(! System.getProperty("os.name").startsWith("Windows")){
	    		try {
	    			ProcessBuilder processBuilder = new ProcessBuilder();
	    			processBuilder.command("bash", "-c", "chmod 777 -R " + path);
	    			Process process = processBuilder.start();
	    		} catch (IOException e) {
	    			e.printStackTrace();
	    		}
    		}
    	}
    	
    	public void deleteDir(File dir) {
    		File[] files = dir.listFiles();
    		if (files != null) {
    			for (final File file : files) {
    				deleteDir(file);
    				file.delete();
    			}
    		}
    		dir.delete();
    	}

    	public void deleteAllfilesOfDir(String dirPath) {
    		File dir = new File(dirPath);
    		File[] files = dir.listFiles();
    		if (files != null) {
    			for (File file : files) {
    				file.delete();
    			}
    		}
    	}
    	
    	public static String getTempLocationPath() {
    		Random r = new Random();
    		int number = r.nextInt(9999 - 1000) + 1000;
    		String currentPath = System.getProperty("user.dir");
    		String chromePath = currentPath + File.separator + "ChromeTemp";
    		String tmpPath = chromePath + File.separator + String.valueOf(number);
    		String path = null;
    		if (!new File(tmpPath).exists()) {
    			if (new File(tmpPath).mkdirs()) {
    				path = tmpPath;
    			} else {
    				if (!new File(chromePath).exists()) {
    					if (new File(chromePath).mkdirs()) {
    						path = chromePath;
    					}
    				} else {
    					path = chromePath;
    				}
    			}
    		} else {
    			path = tmpPath;
    		}
    		String os = System.getProperty("os.name").toLowerCase();
    		if (!os.contains("win")) {
    			try {
    				ProcessBuilder processBuilder = new ProcessBuilder();
    				processBuilder.command("bash", "-c", "chmod 777 -R " + path);
    				Process process = processBuilder.start();
    			} catch (IOException e) {
    				e.printStackTrace();
    			}
    		}
    		return path;
    	}
    	
    	public WebElement getbuttonwithtext(String text) {	
			String xPath = "//button[text() =\""+getValue(text)+"\"]";
			try {
				WebElement returnel = null;

  				List<WebElement> buttonExist = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xPath));
  				for(WebElement spantag : buttonExist){
  					if(spantag.isDisplayed()){
  						returnel = spantag;
  						break;
  					}
  				}
  				return returnel;		
				
			}
			catch(Exception e) {
				return null;
			}
			
		}
    	
    	public Map<String,String> getDashboardInfo(){
    		Map<String, String> DashMap = new HashMap<String, String>();
    		String data = null;
    		String header = null;
    		List<WebElement> elList = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//div[@class='v-card__text pa-2']"));
    		for (WebElement elem :elList ) {
    			data = null;
    			if (!elem.getText().equals(null)) {
    				header = elem.findElement(By.xpath(".//div[1]")).getText();
    				if(elem.getText().contains("Finished Tasks")) {
    					WebElement e = elem.findElement(By.xpath(".//div[2]"));
    					data = e.getText();
    				}
    				else {
    					WebElement el = elem.findElement(By.xpath(".//div[3]"));
    					data = el.getText();
    				}

    			}
    			DashMap.put(header, data);
    			}
    		return DashMap;
    	}
    	public WebElement getSpanElementID(String text) {	
			String xPath = "//span[@id=\""+text+"\"]";
			try {
				WebElement returnel = null;
 
  				List<WebElement> SpanExist = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xPath));
  				for(WebElement spantag : SpanExist){
  					if(spantag.isDisplayed()){
  						returnel = spantag;
  						break;
  					}
  				}
  				return returnel;		
			}
			catch(Exception e) {
				return null;
			}
		}

    	
    	
    	
    	public boolean checkAndAbortTask(String mediaFilePath) {
    	    String taskId = RestApiCaller.accessRestApiCaller().getIdOftask(mediaFilePath, null);
    	    System.out.println("Task ID: " + taskId);
    	    if (taskId == null || taskId.isEmpty()) {
    	        System.out.println("Error: Task ID not found.");
    	        return false;
    	    }

    	    Object taskDetails = RestApiCaller.accessRestApiCaller().GetDataOfPerticularTaskid(taskId, null);
    	    if (taskDetails == null) {
    	        System.out.println("Error: Task details not found for Task ID: " + taskId);
    	        return false;
    	    }

    	    int taskProgress = extractTaskProgress(taskDetails);

    	    AdminBaton  = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");

    	    long startTime = System.currentTimeMillis();
    	    long waitTime = 20000; 

    	    // Loop to check task progress until it's in progress or the 15 seconds are up - removed 15seond up condition
    	    //&& System.currentTimeMillis() - startTime < waitTime
    	    while (taskProgress <= 0   ) {
    	        System.out.println("Task not in progress yet, waiting...");

    	        try {
    	            Thread.sleep(2000); // Check progress every 2 seconds
    	            taskDetails = RestApiCaller.accessRestApiCaller().GetDataOfPerticularTaskid(taskId, null);
    	            if (taskDetails == null) {
    	                System.out.println("Error: Task details- progress not found for Task ID: " + taskId);
    	                return false;
    	            }
    	            taskProgress = extractTaskProgress(taskDetails);
    	            
    	            

    	        } catch (InterruptedException e) {
    	            System.out.println("Error: Interrupted while waiting for task progress.");
    	            return false;
    	        }
    	    }

    	    System.out.println("Task progress = " + taskProgress);
    	    // Check if the task is in progress (between 1% and 100%)
    	    if (taskProgress > 0 && taskProgress < 100) {
    	        try {
    	            System.out.println("Task is in progress, aborting...");
    	            AdminBaton.execute("Tasks.abortAllTasksInProgress", new Vector());
    	            System.out.println("Task aborted successfully.");
    	            return true; // Task aborted successfully
    	        } catch (Exception e) {
    	            e.printStackTrace();
    	            TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Error aborting task: " + e.getMessage(), 1, "EQ", 0, 1);
    	            return false; // Error while aborting task
    	        }
    	    } else {
    	        System.out.println("Task did not enter in progress within the given time.");
    	        return false; // Task was not in progress within the timeout period
    	    }
    	}

    	public boolean checkTaskInProgress(String mediaFilePath) {
    	    String taskId = RestApiCaller.accessRestApiCaller().getIdOftask(mediaFilePath, null);
    	    System.out.println("Task ID: " + taskId);
    	    if (taskId == null || taskId.isEmpty()) {
    	        System.out.println("Error: Task ID not found.");
    	        return false;
    	    }

    	    Object taskDetails = RestApiCaller.accessRestApiCaller().GetDataOfPerticularTaskid(taskId, null);
    	    if (taskDetails == null) {
    	        System.out.println("Error: Task details not found for Task ID: " + taskId);
    	        return false;
    	    }

    	    int taskProgress = extractTaskProgress(taskDetails);

    	    AdminBaton  = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");

    	    long startTime = System.currentTimeMillis();
    	    long waitTime = 20000; 

    	    // Loop to check task progress until it's in progress or the 15 seconds are up - removed 15seond up condition
    	    //&& System.currentTimeMillis() - startTime < waitTime
    	    while (taskProgress <= 0   ) {
    	        System.out.println("Task not in progress yet, waiting...");

    	        try {
    	            Thread.sleep(2000); // Check progress every 2 seconds
    	            taskDetails = RestApiCaller.accessRestApiCaller().GetDataOfPerticularTaskid(taskId, null);
    	            if (taskDetails == null) {
    	                System.out.println("Error: Task details- progress not found for Task ID: " + taskId);
    	                return false;
    	            }
    	            taskProgress = extractTaskProgress(taskDetails);
    	            
    	            

    	        } catch (InterruptedException e) {
    	            System.out.println("Error: Interrupted while waiting for task progress.");
    	            return false;
    	        }
    	    }

    	    System.out.println("Task progress = " + taskProgress);
    	    // Check if the task is in progress (between 1% and 100%)
    	    if (taskProgress > 0 && taskProgress < 100) {
    	        try {
    	            System.out.println("Task aborted successfully.");
    	            return true; // Task aborted successfully
    	        } catch (Exception e) {
    	            e.printStackTrace();
    	            TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Error aborting task: " + e.getMessage(), 1, "EQ", 0, 1);
    	            return false; // Error while aborting task
    	        }
    	    } else {
    	        System.out.println("Task did not enter in progress within the given time.");
    	        return false; // Task was not in progress within the timeout period
    	    }
    	}

    	private  int extractTaskProgress(Object taskDetails) {
    	    Integer progress = 0;

    	    if (taskDetails instanceof Map) {
    	        Map<String, Object> taskDetailsMap = (Map<String, Object>) taskDetails;
    	        if (taskDetailsMap.containsKey("progress")) {
    	            progress = (Integer) taskDetailsMap.get("progress");
    	        }
    	    } else {
    	        System.out.println("Error: Task details format is not recognized.");
    	    }

    	    return progress;
    	}

		public ArrayList<String> getListOfDomainMachines() {
			String filePath = this.getLocalDumpPath()+"doc"+ File.separator + "domainMachines.txt";
			ArrayList<String> lines = new ArrayList<>();

	        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
	            String line;
	            while ((line = reader.readLine()) != null) {
	                lines.add(line); // Add each line to the ArrayList
	            }
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	        
	        return lines;
		}
		
		public void waitForPageToLoad(int timeInSeconds) {
	        WebDriverWait wait = new WebDriverWait(Browser.getBrowserInstance().getDriverInstance(), Duration.ofSeconds(timeInSeconds));
	        wait.until(new ExpectedCondition<Boolean>() {
	            public Boolean apply(WebDriver driver) {
	                return ((JavascriptExecutor) driver).executeScript("return document.readyState").equals("complete");
	            }
	        });
	    }

		/* Author : Garima
		 * Method :  Search text from Log File
		 * Param : File Path, Text search 
		 */
		 public static boolean searchLogFile(String filePath, String searchText) {
		        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
		            String line;
		            
		          
		            while ((line = br.readLine()) != null) {
		                if (line.contains(searchText)) {
		                    return true;  
		                }
		            }
		        } catch (IOException e) {
		            System.err.println("Error reading the log file: " + e.getMessage());
		        }
		        
		        return false;  
		    }
	public Map<String, java.util.List<String>> getPathOfItemsForUpgrade(String upgradeFrom) {
			
//			String directoryPath = get88Location()+ File.separator+ "Baton_Automation" + File.separator+"UI_Upgrade_Data";
//			String FinalInstallerPath = directoryPath+ File.separator +upgradeFrom  + File.separator +"Installer\\Enterprise";
//			String FinalDBPath = directoryPath+ File.separator + upgradeFrom  + File.separator +"Database\\Enterprise";
//			File folder = new File(FinalInstallerPath);
//			List<String> absolutePaths = null;
//	        if (folder.exists() && folder.isDirectory()) {
//	            File[] files = folder.listFiles();
//	            
//	            if (files != null) {
//	                // Collect the absolute paths into a List
//	                absolutePaths = Arrays.stream(files)
//	                        .map(File::getAbsolutePath)
//	                        .collect(Collectors.toList());
//	                
//	                // Print the list of absolute paths
//	                absolutePaths.forEach(System.out::println);
//	            } else {
//	                System.out.println("The folder is empty or an I/O error occurred.");
//	            }
//	        } else {
//	            System.out.println("Invalid directory path!");
//	        }
//	        String prerequisitePath = null;
//	        String entorStdPath = null;
//	        String dbPath = null;
//	        for(String item : absolutePaths) {
//	        	if (item.contains("PreRequisites")) {
////	        		Create PreRquisite Path
//	        		prerequisitePath = item;
//	        	}
//	        	else {
////					Create Enterprise Installer Path
//	        		entorStdPath = item;
//	        	}
//	        }
			
	        
	        Map<String, List<String>> filePathsMap = new HashMap<>();

	        // Construct directory paths
	        String directoryPath = get88Location() + File.separator + "Baton_Automation" + File.separator + "UI_Upgrade_Data";
	        String finalInstallerPath = directoryPath + File.separator + upgradeFrom + File.separator + "Installer" + File.separator + "Enterprise";
	        String finalDBPath = directoryPath + File.separator + upgradeFrom + File.separator + "Database" + File.separator + "Enterprise";
	        
	        String  pathof_installer_Folder = Configuration.accessConfiguration().pathToCopyInstallersFrom88Location();
	        String  pathof_DB_ToCopy_Folder = Configuration.accessConfiguration().pathToCopyDatabaseFrom88Location();
		    SuiteUtility.accessSuiteUtility().deleteFileAndFolder(pathof_installer_Folder);
		    SuiteUtility.accessSuiteUtility().deleteFileAndFolder(pathof_DB_ToCopy_Folder);
	        SuiteUtility.accessSuiteUtility().directorycontentcopy(finalInstallerPath, pathof_installer_Folder);
	        SuiteUtility.accessSuiteUtility().directorycontentcopy(finalDBPath, pathof_DB_ToCopy_Folder);
	        
	        
	        
	        
	        // Retrieve absolute paths for Installer and Prerequisites
	        List<String> installerPaths = getAbsolutePaths(pathof_installer_Folder);
	        List<String> prerequisitePaths = installerPaths.stream()
	                .filter(path -> path.toLowerCase().contains("prerequisites"))
	                .collect(Collectors.toList());

	        // Remove prerequisite paths from installer paths list
	        installerPaths.removeAll(prerequisitePaths);

	        // Retrieve absolute paths for Database
	        List<String> dbPaths = getAbsolutePaths(pathof_DB_ToCopy_Folder);

	        // Store categorized paths in the HashMap
	        filePathsMap.put("MsiInstallerPaths", installerPaths);
	        filePathsMap.put("PrerequisitePaths", prerequisitePaths);
	        filePathsMap.put("DBPaths", dbPaths);

	        // Print paths (for debugging)
	        filePathsMap.forEach((key, value) -> {
	            System.out.println(key + ": " + value);
	        });

	        return filePathsMap;
	        
	        
		}
		
		private List<String> getAbsolutePaths(String directoryPath) {
	        File folder = new File(directoryPath);
	        if (folder.exists() && folder.isDirectory()) {
	            File[] files = folder.listFiles();
	            if (files != null && files.length > 0) {
	                return Arrays.stream(files)
	                        .map(File::getAbsolutePath)
	                        .collect(Collectors.toList());
	            }
	        }
	        return new ArrayList<>(); // Return empty list if no files found
	    }

		   
    	
		public void killExe(String processName) {
		    if (System.getProperty("os.name").startsWith("Win")) {
		        try {
		            // Sanitize and construct the full process name
		            String exeName = processName.endsWith(".exe") ? processName : processName + ".exe";

		            // Attempt to kill the process
		            Process killProcess = Runtime.getRuntime().exec("taskkill /f /im " + exeName);

		            // Optional: Wait for the process to finish
		            killProcess.waitFor();

		            // Log success
		            TLM.accessTLM().addReport("REPORT | TestCases ] : Process '" + exeName + "' killed successfully.", 1, "EQ", 1, 1);
		        } catch (IOException | InterruptedException e) {
		            TLM.accessTLM().addReport("REPORT | TestCases ] : Unable to kill task '" + processName + "': " + e.getMessage(), 1);
		        }
		    } else {
		        TLM.accessTLM().addReport("REPORT | TestCases ] : OS not supported for this operation.", 1);
		    }

		    Browser.getBrowserInstance().delay(3);
		}
		
		/**
		 * Deletes a folder and all its contents (files + subfolders).
		 *
		 * @param folderPath The path of the folder to delete
		 * @return true if deletion was successful, false otherwise
		 */
		public boolean deleteFolder(String folderPath) {
			File folder = new File(folderPath);

			// Check if folder exists
			if (!folder.exists()) {
				System.out.println("Folder does not exist: " + folderPath);
				return false;
			}

			// Recursively delete all files/subfolders
			return deleteRecursively(folder);
		}

		private static boolean deleteRecursively(File file) {
			if (file.isDirectory()) {
				File[] files = file.listFiles();
				if (files != null) {
					for (File f : files) {
						if (!deleteRecursively(f)) {
							return false;
						}
					}
				}
			}
			return file.delete();
		}
		
		
		/**
	     * Restarts a Windows service using PowerShell commands.
	     * @param serviceName The name of the service to restart
	     * @throws Exception If an error occurs while executing the command
	     */
	    public void restartService(String serviceName) {
	        // PowerShell command to restart service
	        String command = "powershell.exe Restart-Service -Name \"" + serviceName + "\" -Force";

	        Process process = null;
			try {
				process = Runtime.getRuntime().exec(command);
				// Optional: read output and error streams from PowerShell
		        try (BufferedReader stdInput = new BufferedReader(new InputStreamReader(process.getInputStream()));
		             BufferedReader stdError = new BufferedReader(new InputStreamReader(process.getErrorStream()))) {

		            String s;
		            while ((s = stdInput.readLine()) != null) {
		                System.out.println(s);
		            }
		            while ((s = stdError.readLine()) != null) {
		                System.err.println(s);
		            }
		        }
			} catch (IOException e) {
				e.printStackTrace();
			}
	        int exitCode = 1;
			try {
				exitCode = process.waitFor();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
	        if (exitCode == 0) {
	            System.out.println("Service " + serviceName + " restarted successfully.");
	        } else {
	            System.err.println("Failed to restart service " + serviceName + ". Exit code: " + exitCode);
	        }
	    }
	    
	    /**Read pdf data and return as map*/
	    public HashMap<String, String> readPdfToMap(String filePath) {
	        HashMap<String, String> result = new HashMap<>();

	        try (PDDocument document = PDDocument.load(new File(filePath))) {
	            PDFTextStripper stripper = new PDFTextStripper();
	            String text = stripper.getText(document);
	            result.put("text", text);
	        } catch (IOException e) {
				e.printStackTrace();
			}
	        return result;
	    }

	    /**Read pdf data and return as JSON*/
	    public String readPdfToJson(String filePath) throws IOException {
	        HashMap<String, String> map = readPdfToMap(filePath);
	        ObjectMapper mapper = new ObjectMapper();
	        return mapper.writerWithDefaultPrettyPrinter().writeValueAsString(map);
	    }
	    
	    public Map<String, Map<Integer, List<Object>>> readExcelAsMap(String filePath) {
	        Map<String, Map<Integer, List<Object>>> allSheetsData = new LinkedHashMap<>();

	        try (FileInputStream fis = new FileInputStream(filePath)) {
	            Workbook workbook;
	            if (filePath.toLowerCase().endsWith("xlsx")) {
	                workbook = new XSSFWorkbook(fis);
	            } else if (filePath.toLowerCase().endsWith("xls")) {
	                workbook = new HSSFWorkbook(fis);
	            } else {
	                throw new IllegalArgumentException("The specified file is not Excel file");
	            }

	            // Iterate through all sheets
	            for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
	                Sheet sheet = workbook.getSheetAt(i);
	                String sheetName = sheet.getSheetName();
	                Map<Integer, List<Object>> sheetData = new LinkedHashMap<>();

	                for (Row row : sheet) {
	                    List<Object> rowData = new ArrayList<>();
	                    for (Cell cell : row) {
	                        switch (cell.getCellType()) {
	                            case STRING:
	                                rowData.add(cell.getStringCellValue());
	                                break;
	                            case NUMERIC:
	                                if (DateUtil.isCellDateFormatted(cell)) {
	                                    rowData.add(cell.getDateCellValue());
	                                } else {
	                                    rowData.add(cell.getNumericCellValue());
	                                }
	                                break;
	                            case BOOLEAN:
	                                rowData.add(cell.getBooleanCellValue());
	                                break;
	                            case FORMULA:
	                                rowData.add(cell.getCellFormula());
	                                break;
	                            case BLANK:
	                                rowData.add("");
	                                break;
	                            default:
	                                rowData.add(null);
	                        }
	                    }
	                    sheetData.put(row.getRowNum() + 1, rowData);
	                }

	                allSheetsData.put(sheetName, sheetData);
	            }
	            workbook.close();
	        } catch (FileNotFoundException e) {
				e.printStackTrace();
			} catch (IOException e) {
				e.printStackTrace();
			}
	        return allSheetsData;
	    }

	    public String checkStatusOfGivenServiceName(String serviceName) {
	    	String line = null;
	        Process process;
			try {
				process = Runtime.getRuntime().exec("sc query " + serviceName);
		        BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
		        while ((line = reader.readLine()) != null) {
		            if (line.trim().startsWith("STATE")) {
		                line = line.trim();
		                break;
		            }
		        }
		        reader.close();
		        process.waitFor();
			} catch (Exception e) {
				e.printStackTrace();
			}
			return line.trim();
	    }
	    
	    public String actionOnBatonServices(String ServiceName, String action) {
			TLM.accessTLM().addReport("[SuiteUtility : actionOnBatonServices] Going to "+action+" the services.", 1);
			// String powerShellCommand = "Get-Service Baton* | stop-service";
			String command = "powershell.exe -Command \"Get-Service -Name '" + ServiceName + "' | " + action + "-Service\"";
			System.out.println(command);
			// Executing the command
			Process powerShellProcess;
			try {
				powerShellProcess = Runtime.getRuntime().exec(command);
				// Getting the results
				powerShellProcess.getOutputStream().close();
				String line;
				System.out.println("Standard Output:");
				BufferedReader stdout = new BufferedReader(new InputStreamReader(powerShellProcess.getInputStream()));
				while ((line = stdout.readLine()) != null) {
					System.out.println(line);
				}
				stdout.close();
				System.out.println("Standard Error:");
				BufferedReader stderr = new BufferedReader(new InputStreamReader(powerShellProcess.getErrorStream()));
				while ((line = stderr.readLine()) != null) {
					System.out.println(line);
				}
				stderr.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return ServiceName+" has Been "+action;
		}
	    
	    
	    public String getInstallationInfoValue(String key) {
		    String value = null;
 
		    try (BufferedReader reader = new BufferedReader(new FileReader("installationInfo.txt"))) {
		        String line;
		        while ((line = reader.readLine()) != null) {
		            if (line.contains("=")) {
		                String[] parts = line.split("=");
		                if (parts.length > 1 && parts[0].trim().equalsIgnoreCase(key)) {
		                    value = parts[1].trim();
		                    break;
		                }
		            }
		        }
		    } catch (IOException e) {
		        e.printStackTrace();
		    }
 
		    return value;
		}
	    
	    
	    public boolean searchFromBottom(String logFilePath, String searchText) {
		    try (RandomAccessFile raf = new RandomAccessFile(logFilePath, "r")) {
 
		        long pointer = raf.length() - 1;
		        StringBuilder line = new StringBuilder();
 
		        while (pointer >= 0) {
		            raf.seek(pointer);
		            char c = (char) raf.read();
		            if (c == '\n') {
		                String finalLine = line.reverse().toString();
		                if (finalLine.contains(searchText)) {
		                    return true; 
		                }
		                line.setLength(0); 
		            } else {
		                line.append(c); 
		            }
		            pointer--;
		        }
		        if (line.length() > 0) {
		            String finalLine = line.reverse().toString();
		            if (finalLine.contains(searchText)) {
		                return true;
		            }
		        }
 
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
 
		    return false; 
		}
	    
		public WebElement getAnchorInsideDiv(String mainDiv, String anchorText) {
		    try {       
		       
		        WebElement parentDiv = this.getDivElement(mainDiv);
		        if (parentDiv == null) {
		            System.out.println("[SuiteUtility] Main div '" + mainDiv + "' not found.");
		            return null;
		        }
		        String anchorXPath = ".//a[normalize-space(text())='" + anchorText + "']";		  
		        WebElement anchor = parentDiv.findElement(By.xpath(anchorXPath));

		        if (anchor != null && anchor.isDisplayed()) {
		        	TLM.accessTLM().addReport("[SuiteUtility] Anchor '" + anchorText + "' found inside '" + mainDiv + "'.", 1   );
		            return anchor;
		        } else {
		        	 TLM.accessTLM().addReport( "[SuiteUtility] Anchor '" + anchorText + "' NOT visible inside '" + mainDiv + "'.", 0 );
		            return null;
		        }

		    } catch (NoSuchElementException e) {
		        System.out.println("[SuiteUtility] NoSuchElementException: Anchor '" + anchorText 
		                           + "' not found inside '" + mainDiv + "'.");
		        return null;
		    } catch (Exception e) {
		        System.out.println("[SuiteUtility] Exception: " + e.getMessage());
		        return null;
		    }
		}
		
		public WebElement getButtonDOJOAttachPoint(String attachPoint) {
		    try {
		        WebElement btn = Browser.getBrowserInstance().getDriverInstance()
		            .findElement(By.xpath("//button[@data-dojo-attach-point='" + attachPoint + "']"));
		        return btn.isDisplayed() ? btn : null;
		    } catch (Exception e) { return null; }
		}
		
		public String clearSilkDB() {
			String silkURL = Browser.getBrowserInstance().getBrowserURL()+"/Baton/silk/requests/";
			System.out.println(silkURL);
			Browser.getBrowserInstance().getDriverInstance().get(silkURL);
			WebElement elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[text()='Clear DB']"));
			WebUtility.accessWebUtility().clickElement(elem);
			Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//input[@name='clear_all']")).click();
			Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//button[text()='Clear']")).click();
			Browser.getBrowserInstance().delay(4);
			return "All silk data is cleared";
		}
		

		public WebElement getInputElementValue(String name, String value) {
			WebDriver driver = Browser.getBrowserInstance().getDriverInstance();
		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		    WebElement popup = wait.until(ExpectedConditions.visibilityOf(getBatonPopupNew()));
		    String xpath = ".//input[@name='" + name + "' and contains(@value,'" + value + "')]";
		    WebElement element = wait.until(ExpectedConditions.presenceOfNestedElementLocatedBy(popup, By.xpath(xpath)));
		    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
		    return element;
		}
		
		public Map<String, List<List<String>>> extractTablesToJson(String pdfPath) throws Exception {

	        PDDocument document = PDDocument.load(new File(pdfPath));
	        ObjectExtractor extractor = new ObjectExtractor(document);
	        SpreadsheetExtractionAlgorithm algorithm = new SpreadsheetExtractionAlgorithm();
	        Map<String, List<List<String>>> allTables = new LinkedHashMap<>();
	        int tableIndex = 1;

	        for (int pageNum = 1; pageNum <= document.getNumberOfPages(); pageNum++) {
	            technology.tabula.Page page = extractor.extract(pageNum);
	            java.util.List<technology.tabula.Table> tables = algorithm.extract(page);
	            for (technology.tabula.Table table : tables) {
	                List<List<String>> rows = new ArrayList<>();
	                for (List<RectangularTextContainer> row : table.getRows()) {
	                    List<String> cells = new ArrayList<>();
	                    for (RectangularTextContainer cell : row) {
	                        cells.add(cell.getText());
	                    }
	                    rows.add(cells);
	                }
	                allTables.put("table_" + tableIndex++, rows);
	            }
	        }

	        document.close();
			return allTables;
		}
		
		
		public void directorycontentcopyToDirectory(String source, String destination) {

			/*
			 * Parameters: String source : Address from where user need to copy
			 * files String destination :Address where user need to copy that file
			 * 
			 * Usage:Webutility.accessWebUtility.filecopy(
			 * "\\\\192.168.4.150\\Data1\\TestStreams\\MP3\\GeneratedStreams\\MP3_Mono_8bps16KLow",
			 * "D:\\Work_Space\\AutomatedBatonSuite\\BatonDump\\WatchDump\\watch_1")
			 * ;
			 * 
			 */
			File source1 = new File(source);
			File dest1 = new File(destination);
			try {
//				if (!source1.canRead()) {
//		            System.out.println("Cannot read source directory: " + source1.getAbsolutePath());
//		            return;
//		        }
				FileUtils.copyDirectoryToDirectory(source1, dest1);
				this.objBrowser.objTLM
	     		.addReport("Successfully copied all the files to destination ", 1,"EQ",1,1);
			} catch (IOException e) {
				this.objBrowser.objTLM
	     		.addReport("Successfully copied all the files to destination >>>> Failure Reason >>>> " + e.getMessage(), 1,"EQ",0,1);
			}
		}
	        

}

