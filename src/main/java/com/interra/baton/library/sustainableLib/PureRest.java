package com.interra.baton.library.sustainableLib;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.concurrent.TimeUnit;

import javax.net.ssl.SSLContext;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.httpclient.util.URIUtil;
import org.apache.commons.io.IOUtils;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.NameValuePair;
import org.apache.http.StatusLine;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.HttpClient;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpPut;
import org.apache.http.conn.ssl.NoopHostnameVerifier;
import org.apache.http.entity.ContentType;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.ssl.SSLContextBuilder;
import org.apache.http.util.EntityUtils;
import org.json.JSONObject;
import org.json.simple.JSONValue;

import com.interra.baton.DBManager_AutomationSuite.configuration.Configuration;

import io.restassured.RestAssured;
import io.restassured.authentication.PreemptiveBasicAuthScheme;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.config.SSLConfig;
import io.restassured.response.Response;
import io.restassured.response.ResponseOptions;
import io.restassured.specification.RequestSpecification;

/**
 * @author ssinha
 *
 */



public class PureRest {


	public static String RestAPIBaseURL = com.interra.baton.library.appSpecificLib.Configuration.accessConfiguration().getRestAPIBaseURL();
		//	Configuration.accessConfiguration().getRestAPIBaseURL();
	String baseURL = Configuration.accessConfiguration().getBaseURL(); 
	private static volatile PureRest objPureRest = null;
	
	public static PureRest accessPureRest() {
		if(null == objPureRest) {
			synchronized (PureRest.class) {
				if(null == objPureRest) {
					objPureRest = new PureRest();
				}
			}
		}
		return objPureRest;
	}
	
	
	/************************************************************************************************
	 * {@value}
	 *
	 ************************************************************************************************/
	public String doGet(String urlToRead) throws ClientProtocolException, IOException {
		String result = "";
		
		HttpGet httpGet = new HttpGet(URIUtil.encodeQuery(baseURL+urlToRead));
		HttpClient httpclient = null;
		httpclient = getHttpClient(baseURL);
		 
		JSONObject json = new JSONObject();
		HttpResponse response = null;
		StatusLine code = null;
		try {
			httpGet.setHeader("Content-type", "application/x-www-form-urlencoded");
			httpGet.setHeader("Authorization" , "Basic " + new String(Base64.encodeBase64(("admin" + ":" + "admin").getBytes())));
			response = httpclient.execute(httpGet);
			HttpEntity httpEntity = response.getEntity();
			code = response.getStatusLine();
			System.out.println("Status line" + code);
			InputStream inputStream = httpEntity.getContent();
			
			result = IOUtils.toString(inputStream);
			System.out.println(result);
   			if (!code.toString().contains("HTTP/1.1 200 OK")) {
				json.put("RETURN CODE", code);
				json.put("RESPONSE", result);
				result = json.toString();
			}
		} catch (Exception e) {
			json.put("RETURN CODE", code);
			json.put("EXCEPTION", e.getMessage() + " at " + e.getStackTrace()[0].toString());
			json.put("RESPONSE", result);
			result = json.toString();
		}
		return result;
	}

	private HttpClient getHttpClient(String baseURL2) {
		HttpClient httpclient = null;
		if (baseURL.contains("https")) {
			SSLContext sslContext = null;
			try {
				sslContext = new SSLContextBuilder().loadTrustMaterial(null, (certificate, authType) -> true).build();
			} catch (Exception e) {
				System.out.println("error in ssl");
			}

			httpclient = HttpClients.custom().setSSLContext(sslContext).setSSLHostnameVerifier(new NoopHostnameVerifier())
					.setConnectionManagerShared(true).build();
			return httpclient;
		} else {
			httpclient = HttpClientBuilder.create().build();
			return httpclient;
		}
		
	}


	/***
	 * 
	 * @param urlToRead send url after the base url
	 * @return json with respnse and retun code
	 * @throws ClientProtocolException 
	 * @throws IOException
	 */
	
	public String get(String urlToRead) throws ClientProtocolException, IOException {
		String result = "";
		HttpGet httpGet = new HttpGet(URIUtil.encodeQuery(baseURL+urlToRead));
//		HttpClient httpclient = HttpClientBuilder.create().build();
		HttpClient httpclient = null;
		httpclient = getHttpClient(baseURL);
		JSONObject json = new JSONObject();
		HttpResponse response = null;
		StatusLine code = null;
		try {
			httpGet.setHeader("Content-type", "application/x-www-form-urlencoded");
			httpGet.setHeader("Authorization" , "Basic " + new String(Base64.encodeBase64(("admin" + ":" + "admin").getBytes())));
			response = httpclient.execute(httpGet);
			HttpEntity httpEntity = response.getEntity();
			code = response.getStatusLine();
			System.out.println("Status line" + code);
			InputStream inputStream = httpEntity.getContent();
			result = IOUtils.toString(inputStream);
			System.out.println(result);
			json.put("RETURN CODE", code);
			json.put("RESPONSE", result);
			result = json.toString();

		} catch (Exception e) {
			json.put("EXCEPTION", e.getMessage() + " at " + e.getStackTrace()[0].toString());
			result = json.toString();
		}
		return result;
	}
	
	
	/***
	 * 
	 * @param urlToRead send url after the base url
	 * @encodedArgs arguments to be passed along with the 
	 * @return json with respnse and retun code
	 * @throws ClientProtocolException 
	 * @throws IOException
	 */
	public String put(String urlToRead, String encodedArgs) throws ClientProtocolException, IOException {
		String result = "";
//		HttpClient httpclient = HttpClientBuilder.create().build();
		HttpClient httpclient = null;
		httpclient = getHttpClient(urlToRead);
		
		String temp = urlToRead.toString() + encodedArgs.toString();
		System.out.println(urlToRead.toString() + encodedArgs.toString());
		
		HttpPut httpPut = new HttpPut(URIUtil.encodeQuery(temp));
		HttpResponse response = null;
		StatusLine code = null;
		JSONObject json = new JSONObject();
		try {
			httpPut.setHeader("Content-type", "application/x-www-form-urlencoded");
			httpPut.setHeader("Authorization" , "Basic " + new String(Base64.encodeBase64(("admin" + ":" + "admin").getBytes())));
			response = httpclient.execute(httpPut);
			HttpEntity httpEntity = response.getEntity();
			code = response.getStatusLine();
			InputStream inputStream = httpEntity.getContent();
			result = IOUtils.toString(inputStream);
			json.put("RETURN CODE", code);
			json.put("RESPONSE", result);
			result = json.toString();
		} catch (Exception e) {
			json.put("RETURN CODE", code);
			json.put("EXCEPTION", e.getMessage() + " at " + e.getStackTrace()[0].toString());
			json.put("RESPONSE", result);
			result = json.toString();
		}
		return result;
	}
	/************************************************************************************************
	 * {@value}
	 *
	 ************************************************************************************************/
	public String doPost(String urlToRead , String encodedArgs )
	{
		JSONObject json = new JSONObject();		
		String result = null;
		StatusLine code = null;
		try{
//			HttpClient httpclient = HttpClientBuilder.create().build();
			
			HttpClient httpclient = null;
			httpclient = getHttpClient(urlToRead);
			
			HttpPost httpPost = new HttpPost(urlToRead);
			HttpResponse response = null;
			httpPost.setEntity(new StringEntity(encodedArgs, "UTF8"));
			httpPost.setHeader("Authorization" , "Basic " + new String(Base64.encodeBase64(("admin" + ":" + "admin").getBytes())));
			httpPost.setHeader("Content-type", "application/x-www-form-urlencoded");
			response = httpclient.execute(httpPost);
			HttpEntity httpEntity = response.getEntity();
			code = response.getStatusLine();
			System.out.println("status code" + response.getStatusLine());
			InputStream inputStream = httpEntity.getContent();
			result = IOUtils.toString(inputStream);
			
			if (!code.toString().contains("HTTP/1.1 201 OK")) {
				json.put("RETURN CODE", code);
				json.put("RESPONSE", result);
				result = json.toString();
				
			}
		} catch (Exception e) {
			json.put("RETURN CODE", code);
			json.put("EXCEPTION", e.getMessage() + " at " + e.getStackTrace()[0].toString());
			json.put("RESPONSE", result);
			result = json.toString();
		}
		return result;
	}

	/************************************************************************************************
	 * to test once
	 *
	 ************************************************************************************************/
	public String doPut(String urlToRead, String encodedArgs) {
		String result = "";
//		HttpClient httpclient = HttpClientBuilder.create().build();
		
		HttpClient httpclient = null;
		httpclient = getHttpClient(urlToRead);
		
		HttpPut httpPut = new HttpPut(urlToRead+encodedArgs);
		HttpResponse response = null;
		StatusLine code = null;
		JSONObject json = new JSONObject();
		try {
			httpPut.setHeader("Content-type", "application/x-www-form-urlencoded");
			httpPut.setHeader("Authorization" , "Basic " + new String(Base64.encodeBase64(("admin" + ":" + "admin").getBytes())));
			response = httpclient.execute(httpPut);
			HttpEntity httpEntity = response.getEntity();
			code = response.getStatusLine();
			InputStream inputStream = httpEntity.getContent();
			result = IOUtils.toString(inputStream);
			if (!code.toString().contains("HTTP/1.1 200 OK")) {
				json.put("RETURN CODE", code);
				json.put("RESPONSE", result);
				result = json.toString();
			}
		} catch (Exception e) {
			json.put("RETURN CODE", code);
			json.put("EXCEPTION", e.getMessage() + " at " + e.getStackTrace()[0].toString());
			json.put("RESPONSE", result);
			result = json.toString();
		}
		return result;
	}

	/*
	 **** OVERIDING THE METHOD FOR PUT FOR SINGLE PARAMTER WITH TASK ID IN URL. TO BE USED FROM APIUTILS
	 */
	
	public String doPut(String urlToRead) {
		System.out.println(urlToRead);
		String result = "";
//		HttpClient httpclient = HttpClientBuilder.create().build();
		
		HttpClient httpclient = null;
		httpclient = getHttpClient(baseURL);
		
		HttpPut httpPut = new HttpPut(baseURL+urlToRead);
		HttpResponse response = null;
		JSONObject json = new JSONObject();
		try {
			httpPut.setHeader("Content-type", "application/x-www-form-urlencoded");
			httpPut.setHeader("Authorization" , "Basic " + new String(Base64.encodeBase64(("admin" + ":" + "admin").getBytes())));
			response = httpclient.execute(httpPut);
			HttpEntity httpEntity = response.getEntity();
			// System.out.println(encodedArgs);
			InputStream inputStream = httpEntity.getContent();
			result = IOUtils.toString(inputStream);
			if (!result.contains("\"code\"") && !result.contains("\"message\"")) {
				if (response.toString().equals("") || response.toString().contains("500")
						|| response.toString().contains("404") || response.toString().contains("302")) {
					json.put("code", "-1");
					json.put("EXCEPTION", response.toString());
					result = json.toString();
				}
			}
		} catch (Exception e) {
			json.put("code", "-1");
			json.put("EXCEPTION", e.getMessage() + " at " + e.getStackTrace()[0].toString());
			result = json.toString();
		}
		return result;
	}
	
	/************************************************************************************************
	 * {@value}
	 *
	 ************************************************************************************************/
	
	public String alternateGet()
	{
		StringBuilder sb = new StringBuilder();
		String finalstring = null;
		try{
		URL url = new URL(Configuration.accessConfiguration().getBaseURL()+"edition");
		HttpURLConnection httpCon = (HttpURLConnection) url.openConnection();
		httpCon.setDoOutput(true);
		httpCon.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
		httpCon.setRequestProperty("Authorization" , "Basic " + new String(Base64.encodeBase64(("admin" + ":" + "admin").getBytes())));
		httpCon.setRequestMethod("GET");
		BufferedReader reader = new BufferedReader(new InputStreamReader(httpCon.getInputStream()));
		String line;
		while ((line = reader.readLine()) != null) {
			sb.append(line);
		}
		reader.close();
		
		finalstring = sb.toString();
//		out.close();
		httpCon.disconnect();
		}catch(Exception e)
		{
			System.out.println("EXCEPTION " + e.getMessage());
		}
		return finalstring;
	}
	
//	public String sendDelete(String URL, String PARAMS) throws IOException {
//	    String[] restResponse = new String[2];
//	    JSONObject json = new JSONObject();		
////	        CloseableHttpClient httpclient = HttpClients.createDefault();
//	        
//	        CloseableHttpClient httpclient = null;
//			if (URL.contains("https")) {
//				SSLContext sslContext = null;
//				try {
//					sslContext = new SSLContextBuilder().loadTrustMaterial(null, (certificate, authType) -> true).build();
//				} catch (Exception e) {
//					System.out.println("error in ssl");
//				}
//
//				httpclient = HttpClients.custom().setSSLContext(sslContext).setSSLHostnameVerifier(new NoopHostnameVerifier())
//						.setConnectionManagerShared(true).build();
//			} else {
//				httpclient = HttpClientBuilder.create().build();
//			}
//
//	        HttpDeleteWithBody httpDelete = new HttpDeleteWithBody(URL);
//	       StringEntity input = new StringEntity(PARAMS, ContentType.APPLICATION_FORM_URLENCODED);
//			httpDelete.setHeader("Content-type", "application/x-www-form-urlencoded");
//			httpDelete.setHeader("Authorization" , "Basic " + new String(Base64.encodeBase64(("admin" + ":" + "admin").getBytes())));
//	        httpDelete.setEntity(input);  
//	        org.apache.http.Header[] requestHeaders = httpDelete.getAllHeaders();
//	        CloseableHttpResponse response = httpclient.execute(httpDelete);
//	        restResponse[0] = Integer.toString((response.getStatusLine().getStatusCode()));
//        	json.put("RETURN CODE",  restResponse[0]);
//
//	        if(response.getEntity()==null){
//	        	restResponse[1]="";
//	        }
//	        else{
//	        	restResponse[1] = EntityUtils.toString(response.getEntity());  
//	        }
//
//	        json.put("RESPONSE", restResponse[1]);
//	        return json.toString();
//	       
//	    }
	
	public String sendDelete(String URL) throws IOException {

		String[] restResponse = new String[2];
//	        CloseableHttpClient httpclient = HttpClients.createDefault();
	        CloseableHttpClient httpclient = null;
			if (URL.contains("https")) {
				SSLContext sslContext = null;
				try {
					sslContext = new SSLContextBuilder().loadTrustMaterial(null, (certificate, authType) -> true).build();
				} catch (Exception e) {
					System.out.println("error in ssl");
				}

				httpclient = HttpClients.custom().setSSLContext(sslContext).setSSLHostnameVerifier(new NoopHostnameVerifier())
						.setConnectionManagerShared(true).build();
			} else {
				httpclient = HttpClientBuilder.create().build();
			}
	        
	        
	        
	        HttpDeleteWithBody httpDelete = new HttpDeleteWithBody(URIUtil.encodeQuery(URL));
			httpDelete.setHeader("Authorization" , "Basic " + new String(Base64.encodeBase64(("admin" + ":" + "admin").getBytes())));

	        org.apache.http.Header[] requestHeaders = httpDelete.getAllHeaders();
	        CloseableHttpResponse response = httpclient.execute(httpDelete);
	        restResponse[0] = Integer.toString((response.getStatusLine().getStatusCode()));
	        System.out.println(response.getEntity());
	        if(response.getEntity()==null){
	        	restResponse[1]="";
	        }
	        else{
	        	restResponse[1] = EntityUtils.toString(response.getEntity());  
	        }
	          
	        System.out.println(restResponse[0] + " "+ restResponse[1]);
	        return restResponse[0] + " "+ restResponse[1];
	    }
	
	public String doGetXml(String urlToRead, String token) throws ClientProtocolException, IOException {
		String result = "";
		HttpGet httpGet = new HttpGet(URIUtil.encodeQuery(baseURL+urlToRead));
//		HttpClient httpclient = HttpClientBuilder.create().build();
		HttpClient httpclient = null;
		httpclient = getHttpClient(baseURL);
		JSONObject json = new JSONObject();
		HttpResponse response = null;
		StatusLine code = null;
		try {
			httpGet.setHeader("Content-type", "application/json");
			httpGet.setHeader("Authorization" , "Basic " + new String(Base64.encodeBase64(("admin" + ":" + "admin").getBytes())));
			response = httpclient.execute(httpGet);
			HttpEntity httpEntity = response.getEntity();
			code = response.getStatusLine();
			System.out.println("Status line" + code);
			InputStream inputStream = httpEntity.getContent();
			result = IOUtils.toString(inputStream);
			if (!code.toString().contains("HTTP/1.1 200 OK")) {
				json.put("RETURN CODE", code);
				json.put("RESPONSE", result);
				result = json.toString();
			}
		} catch (Exception e) {
			json.put("RETURN CODE", code);
			json.put("EXCEPTION", e.getMessage() + " at " + e.getStackTrace()[0].toString());
			json.put("RESPONSE", result);
			result = json.toString();
		}
		return result;
	}
	
	
	public static  String postWithFormData(String APIURL ,  List<NameValuePair> postParameters) {
		
		JSONObject json = new JSONObject();		
		String result = null;
		StatusLine code = null;
		try{
			HttpClient httpclient = HttpClientBuilder.create().build();
			HttpPost httpPost = new HttpPost(URIUtil.encodeQuery(APIURL));
			HttpResponse response = null;
			httpPost.setEntity(new UrlEncodedFormEntity(postParameters, "UTF-8"));
			httpPost.setHeader("Authorization" , "Basic " + new String(Base64.encodeBase64(("admin" + ":" + "admin").getBytes())));
			httpPost.setHeader("Content-Type", "application/x-www-form-urlencoded");
//			httpPost.setParams("");
			response = httpclient.execute(httpPost);
			HttpEntity httpEntity = response.getEntity();
			code = response.getStatusLine();
			System.out.println("status code" + response.getStatusLine());
			
			InputStream inputStream = httpEntity.getContent();
			result = IOUtils.toString(inputStream);
			
		} catch (Exception e) {
			json.put("RETURN CODE", code);
			json.put("EXCEPTION", e.getMessage() + " at " + e.getStackTrace()[0].toString());
			json.put("RESPONSE", result);
			result = json.toString();
		}
		return result;
	}
	
	
	public RequestSpecification getRestRequest()
	{
		
		RestAssured.baseURI = Configuration.accessConfiguration().getBaseURL();
		PreemptiveBasicAuthScheme authScheme = new PreemptiveBasicAuthScheme();
		authScheme.setUserName("admin");
		authScheme.setPassword("admin");
		RestAssured.authentication = authScheme;
		RequestSpecification httpRequest  = RestAssured.given();
		return httpRequest;
	}
	
	public RequestSpecification getRestRequest(String user,String Password)
	{
		
		RestAssured.baseURI = Configuration.accessConfiguration().getBaseURL();
		PreemptiveBasicAuthScheme authScheme = new PreemptiveBasicAuthScheme();
		authScheme.setUserName(user);
		authScheme.setPassword(Password);
		RestAssured.authentication = authScheme;
		RequestSpecification httpRequest  = RestAssured.given();
		return httpRequest;
	}
	
	public String createNewToken(String user, String Password) {
		
//		String url = PureRest.RestAPIBaseURL + "token";
//		Response response = RestAssured.given().relaxedHTTPSValidation()
//				.contentType(io.restassured.http.ContentType.URLENC)
//				.body("username="+user+"&password="+Password+"")
//				.when()
//				.post(url);
//		
//		String res = response.getBody().asString();
//		return Parser.getKeyValueFromJson(res, "access");
		
		String url = PureRest.RestAPIBaseURL + "token";
		String res = null;
		try {
//		RestAssured.config = RestAssured.config().sslConfig(new SSLConfig().relaxedHTTPSValidation());
	
			
		Response response = RestAssured.given().relaxedHTTPSValidation()
				.contentType(io.restassured.http.ContentType.URLENC)
				.body("username="+user+"&password="+Password+"")
				.when()
				.post(url);
		res = response.getBody().asString();
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
		return ParseObject.getKeyValueFromJson(res, "access");
		
	}
	
	public Response TokenCreate(String user, String Password) {
		
		String url = PureRest.RestAPIBaseURL + "token";
		Response response = RestAssured.given().relaxedHTTPSValidation()
				.contentType(io.restassured.http.ContentType.URLENC)
				.body("username="+user+"&password="+Password+"")
				.when()
				.post(url);	
		
		return response;
		
	}
	
	public Response doPost(String urlToSend, JSONObject smartFolderPreQCSchema, String token, String... credentials)
	{

		Response response = null;		
		String jsonStr = null;
		// Set default credentials to "admin" and "admin"
        String username = "admin";
        String password = "admin";

        // If credentials are provided, override the default "admin" and "admin"
        if (credentials.length == 2) {
            username = credentials[0];
            password = credentials[1];
        }
		try {
			jsonStr = JSONValue.toJSONString(smartFolderPreQCSchema);
			
			response = PureRest.accessPureRest().getRestRequestAuthorization(token).
					contentType(io.restassured.http.ContentType.JSON)
					.body(jsonStr)
					.when()
					.post(urlToSend);
			System.out.println(response.asString());
		        }
		catch (Exception e) {
			// TODO Auto-generated catch block
			System.out.println("License Upload = "+ e.getMessage());
			e.printStackTrace();
		}
		return response;
	}
	
	public RequestSpecification getRestRequestAuthorization(String token)
	{
		RestAssured.baseURI = Configuration.accessConfiguration().getBaseURL();
		RequestSpecification requestSpecification = new RequestSpecBuilder().addHeader("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/112.0.0.0 Safari/537.36").build();
		RequestSpecification httpRequest  = RestAssured.given().relaxedHTTPSValidation().spec(requestSpecification).header("Authorization", "Bearer " + token);	
		return httpRequest;
	}
	
	
	
}
