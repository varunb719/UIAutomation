package com.interra.baton.library.sustainableLib;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

import org.apache.commons.httpclient.util.URIUtil;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.NameValuePair;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.HttpClient;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpDelete;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpPut;
import org.apache.http.conn.ClientConnectionManager;
import org.apache.http.conn.scheme.Scheme;
import org.apache.http.conn.scheme.SchemeRegistry;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.apache.http.entity.StringEntity;
import org.apache.http.entity.mime.HttpMultipartMode;
import org.apache.http.entity.mime.MultipartEntity;
import org.apache.http.entity.mime.MultipartEntityBuilder;
import org.apache.http.entity.mime.content.FileBody;
import org.apache.http.entity.mime.content.StringBody;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.EntityUtils;
import org.json.JSONObject;
import org.json.simple.JSONValue;


@SuppressWarnings("deprecation")
public class ImplStdWeb {
	
	
	private static DefaultHttpClient getDefaultHttpClient()
    {   
        DefaultHttpClient httpClient = new DefaultHttpClient();
        try{
            SSLContext ssl_ctx = SSLContext.getInstance("TLS");
            TrustManager[] certs = new TrustManager[] { new X509TrustManager() {
                public X509Certificate[] getAcceptedIssuers() {
                    return null;
                }
         
                public void checkClientTrusted(X509Certificate[] certs, String t) {
                }
         
                public void checkServerTrusted(X509Certificate[] certs, String t) {
                }
            } };
            ssl_ctx.init(null, certs, new SecureRandom());
            SSLSocketFactory ssf = new SSLSocketFactory(ssl_ctx, SSLSocketFactory.ALLOW_ALL_HOSTNAME_VERIFIER);
            ClientConnectionManager ccm = httpClient.getConnectionManager();
            SchemeRegistry sr = ccm.getSchemeRegistry();
            sr.register(new Scheme("https", 443, ssf));
            return new DefaultHttpClient(ccm, httpClient.getParams());
        } catch(Exception e) {           
            return new DefaultHttpClient();
        }
    }

	@SuppressWarnings("deprecation")
	
	public static String doPost(String urlToRead, String jsonString, String cookie) {
		cookie.trim();
		String retVal = null;
		DefaultHttpClient httpclient = null;
		String sessionIDType = null;
		
		sessionIDType="Bearer";
		
        if(urlToRead.startsWith("http://"))
        {
            httpclient = new DefaultHttpClient();
        }else {
            httpclient = getDefaultHttpClient();
        }
		HttpPost httpPost = new HttpPost(urlToRead);
		HttpResponse response = null;
		try {
			httpPost.setEntity(new StringEntity(jsonString, "UTF8"));
			httpPost.setHeader("Content-Type", "application/json");
			cookie = sessionIDType+" " + cookie;
			httpPost.setHeader("Authorization", cookie);
			response = httpclient.execute(httpPost);
			HttpEntity httpEntity = response.getEntity();
			InputStream inputStream = httpEntity.getContent();
			retVal = IOUtils.toString(inputStream);
		} catch (Exception e) {

		}
		return retVal;
	}
	
	public static String doPostMultiFileAttachment(String urlToRead, 
			List<NameValuePair> fileDataList, List<NameValuePair> textDataList, String cookie) throws IOException {
		cookie.trim();
		String retVal = null;
		DefaultHttpClient httpclient = null;
		String sessionIDType = null;
		if(urlToRead.contains("rest/ott")) {
			sessionIDType="OTTSMSESSIONID";
		}
		else {
			sessionIDType="OTTSESSIONID";
		}
		cookie = sessionIDType+"=" + cookie;
        if(urlToRead.startsWith("http://"))
        {
            httpclient = new DefaultHttpClient();
        }else {
            httpclient = getDefaultHttpClient();
        }
//		HttpPost httpPost = new HttpPost(urlToRead);
//		HttpResponse response = null;
//		try {
//			httpPost.setEntity(new StringEntity(jsonString, "UTF8"));
//			httpPost.setHeader("Content-Type", "application/json");
			
//			httpPost.setHeader("Authorization", cookie);
//			response = httpclient.execute(httpPost);
//			HttpEntity httpEntity = response.getEntity();
//			InputStream inputStream = httpEntity.getContent();
//			retVal = IOUtils.toString(inputStream);
//		} catch (Exception e) {
//
//		}
        
//        OkHttpClient client = new OkHttpClient().newBuilder()
//        		  .build();
//        		MediaType mediaType = MediaType.parse("text/plain");
//        		RequestBody body = new MultipartBody.Builder().setType(MultipartBody.FORM)
//        		  .addFormDataPart("uploadFile","QoEMonitoringTemplate.json",
//        		    RequestBody.create(MediaType.parse("application/octet-stream"),
//        		    new File("/net/172.16.0.190/export/home/users/ujjwalp/WorkSpace/AutomatedOTTSuite/Downloads/QoEMonitoringTemplate.json")))
//        		  .addFormDataPart("uploadFile","QoSMonitoringTemplate.json",
//        		    RequestBody.create(MediaType.parse("application/octet-stream"),
//        		    new File("/net/172.16.0.190/export/home/users/ujjwalp/WorkSpace/AutomatedOTTSuite/Downloads/QoSMonitoringTemplate.json")))
//        		  .build();
//        		Request request = new Request.Builder()
//        		  .url("http://192.168.4.160:2029/rest/api/monitoringtemplates/upload")
//        		  .method("POST", body)
//        		  .addHeader("Authorization", cookie)
//        		  .build();
//        		Response response = client.newCall(request).execute();
			try {
				CloseableHttpClient client = HttpClientBuilder.create().build();
				HttpPost httpPost = new HttpPost(urlToRead);

				MultipartEntityBuilder builder = MultipartEntityBuilder.create();
				builder.setMode(HttpMultipartMode.BROWSER_COMPATIBLE);
				
				if(fileDataList.size() != 0) {
					for(NameValuePair fileData : fileDataList) {
						String key = fileData.getName();
						String filePath = fileData.getValue();
						builder.addPart(key, new FileBody(new File(filePath)));
					}
				}

				if(textDataList.size() != 0) {
					for(NameValuePair textData : textDataList) {
						String key = textData.getName();
						String value = textData.getValue();
						builder.addTextBody(key, value);
					}
				}	

				HttpEntity entity = builder.build();
				httpPost.setEntity(entity);

				httpPost.setHeader("Authorization", cookie);

				CloseableHttpResponse response = client.execute(httpPost);
				retVal = EntityUtils.toString(response.getEntity());
			}
			catch(Exception e) {
				System.out.println(e);
			}

		return retVal;
	}
	
	public static String doPut(String urlToRead, String jsonString) {
		String retVal = null;
		DefaultHttpClient httpclient = null;
        if(urlToRead.startsWith("http://"))
        {
            httpclient = new DefaultHttpClient();
        }else {
            httpclient = getDefaultHttpClient();
        }
		
		HttpPut httpPut = new HttpPut(urlToRead);
		HttpResponse response = null;
		try {
			httpPut.setEntity(new StringEntity(jsonString, "UTF8"));
			httpPut.setHeader("Content-Type", "application/json");
			response = httpclient.execute(httpPut);
			HttpEntity httpEntity = response.getEntity();
			InputStream inputStream = httpEntity.getContent();
			retVal = IOUtils.toString(inputStream);
		} catch (Exception e) {

		}
		return retVal;
	}
	public static String doPostUploadBackup(String urlToRead, String OTTSessionID, String file, StringBody selectedTables)
			throws FileNotFoundException {
		String result = null;

		try {
			StringBody isRestoreRequest = new StringBody("true");
			DefaultHttpClient httpclient = new DefaultHttpClient();
			HttpPost httppost = new HttpPost(urlToRead);
			httppost.setHeader("Authorization", "Bearer" + OTTSessionID);

			// String fileName variable has the fully qualified path of the backup file.
			FileBody bin = new FileBody(new File(file));
			MultipartEntity reqEntity = new MultipartEntity();
			reqEntity.addPart("bin", bin);
			reqEntity.addPart("isRestoreRequest", isRestoreRequest);
			reqEntity.addPart("selectedTables", selectedTables);
			reqEntity.addPart("bin", bin);
			httppost.setEntity(reqEntity);

			// you can use the response as per your need.
			HttpResponse response = httpclient.execute(httppost);
			HttpEntity httpEntity = response.getEntity();
			InputStream inputStream = httpEntity.getContent();
			result = IOUtils.toString(inputStream);
		} catch (Exception e) {
		}

		return result;

	}

	
	public static String doPost(String urlToRead) {
		String retVal = null;
		DefaultHttpClient httpclient = null;
        if(urlToRead.startsWith("http://"))
        {
            httpclient = new DefaultHttpClient();
        }else {
            httpclient = getDefaultHttpClient();
        }
		HttpPost httpPost = new HttpPost(urlToRead);
		HttpResponse response = null;
		try {
			response = httpclient.execute(httpPost);
			HttpEntity httpEntity = response.getEntity();
			InputStream inputStream = httpEntity.getContent();
			retVal = IOUtils.toString(inputStream);
		} catch (Exception e) {

		}
		return retVal;
	}
	
	public static String doPost(String urlToRead, String key, String licPath, String cookie) {
		cookie.trim();
		String retVal = null;
		String jsonStr = null;
		String sessionIDType = null;
		JSONObject json = new JSONObject();
		sessionIDType="Bearer";
		byte[] bytes;
		DefaultHttpClient httpclient = null;
        if(urlToRead.startsWith("http://"))
        {
            httpclient = new DefaultHttpClient();
        }else {
            httpclient = getDefaultHttpClient();
        }
		HttpPost httpPost = new HttpPost(urlToRead);
		HttpResponse response = null;
		try {
			httpPost.setHeader("Content-Type", "multipart/form-data");
			cookie = sessionIDType+" " + cookie;
			httpPost.setHeader("Authorization", cookie);
			httpPost.addHeader("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/112.0.0.0 Safari/537.36");
			
			bytes = Files.readAllBytes(Paths.get(licPath.substring(1)));		
			json.put("action", key);
			json.put("content",new String(bytes,"ISO-8859-1") );
			jsonStr = JSONValue.toJSONString(json);
			
			httpPost.setEntity(new StringEntity(jsonStr, "UTF8"));
			response = httpclient.execute(httpPost);
			HttpEntity httpEntity = response.getEntity();
			InputStream inputStream = httpEntity.getContent();
			retVal = IOUtils.toString(inputStream);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return retVal;
	}

	public static String doPost(String urlToRead, List<NameValuePair> params, String cookie) {
		cookie.trim();
		String retVal = null;
		DefaultHttpClient httpclient = null;
        if(urlToRead.startsWith("http://"))
        {
            httpclient = new DefaultHttpClient();
        }else {
            httpclient = getDefaultHttpClient();
        }
		HttpPost httpPost = new HttpPost(urlToRead);
		HttpResponse response = null;
		try {
			httpPost.setHeader("Content-Type", "application/x-www-form-urlencoded");
			cookie = "Bearer" + cookie;
			httpPost.setHeader("Authorization", cookie);
			
			HttpEntity entity = new UrlEncodedFormEntity(params, "UTF-8");
			
			httpPost.setEntity(entity);
			
			response = httpclient.execute(httpPost);
			HttpEntity httpEntity = response.getEntity();
			InputStream inputStream = httpEntity.getContent();
			retVal = IOUtils.toString(inputStream);
		} catch (Exception e) {

		}
		return retVal;
	}
	
	public static String doPut(String urlToRead, String jsonString, String cookie) {
		cookie.trim();
		String retVal = null;
		DefaultHttpClient httpclient = null;
		String sessionIDType = null;
		if(urlToRead.contains("rest/ott")) {
			sessionIDType="OTTSMSESSIONID";
		}
		else {
			sessionIDType="OTTSESSIONID";
		}
		cookie = sessionIDType+"=" + cookie;
        if(urlToRead.startsWith("http://"))
        {
            httpclient = new DefaultHttpClient();
        }else {
            httpclient = getDefaultHttpClient();
        }
		
		HttpPut httpPut = new HttpPut(urlToRead);
		HttpResponse response = null;
		try {
			httpPut.setEntity(new StringEntity(jsonString, "UTF8"));
			httpPut.setHeader("Content-Type", "application/json");
			httpPut.setHeader("Authorization", cookie);
			response = httpclient.execute(httpPut);
			HttpEntity httpEntity = response.getEntity();
			InputStream inputStream = httpEntity.getContent();
			retVal = IOUtils.toString(inputStream);
		} catch (Exception e) {

		}
		return retVal;
	}
	
	public static String doGet(String urlToRead, String jsonString, String cookie) {
		cookie.trim();
		String retVal = null;
		DefaultHttpClient httpclient = null;
        if(urlToRead.startsWith("http://"))
        {
            httpclient = new DefaultHttpClient();
        }else {
            httpclient = getDefaultHttpClient();
        }
		
		HttpPut httpGet = new HttpPut(urlToRead);
		HttpResponse response = null;
		try {
			httpGet.setEntity(new StringEntity(jsonString, "UTF8"));
			httpGet.setHeader("Content-Type", "application/json");
			cookie = "Bearer " + cookie;
			httpGet.setHeader("Authorization", cookie);
			response = httpclient.execute(httpGet);
			HttpEntity httpEntity = response.getEntity();
			InputStream inputStream = httpEntity.getContent();
			retVal = IOUtils.toString(inputStream);
		} catch (Exception e) {

		}
		return retVal;
	}

	// doGet method for REST APIs excluding alert report dumping  
	public static String doGet(String urlToRead,String pathOfFile,String cookie, String fileType) {
		 String retVal = null;
			try{
	            DefaultHttpClient httpclient = null;
	            String sessionIDType = null;
	    		if(urlToRead.contains("rest/ott")) {
	    			sessionIDType="OTTSMSESSIONID";
	    		}
	    		else {
	    			sessionIDType="OTTSESSIONID";
	    		}
	            if(urlToRead.startsWith("http://"))
	            {
	                httpclient = new DefaultHttpClient();
	            }else {
	                httpclient = getDefaultHttpClient();
	            }
	            
	            HttpGet httpGet = new HttpGet(urlToRead);
	    		HttpResponse response = null;
	    		try {
	    			cookie = sessionIDType+"=" + cookie;
	    			httpGet.setHeader("Authorization", cookie);
	    			response = httpclient.execute(httpGet);
	    			
	    			if(fileType.equalsIgnoreCase("zip")) {
	    				int responseCode = response.getStatusLine().getStatusCode();
			            File downloadedFile = new File(pathOfFile);
			            FileUtils.copyInputStreamToFile(response.getEntity().getContent(), downloadedFile);
			            response.getEntity().getContent().close();
	    			}
	    			else {
	    				HttpEntity httpEntity = response.getEntity();
		    			InputStream inputStream = httpEntity.getContent();
		    			retVal = IOUtils.toString(inputStream);
		    			if(!pathOfFile.endsWith("pdf") && !pathOfFile.endsWith("xlsx"))
						{
						FileWriter fw=new FileWriter(pathOfFile);    
				           fw.write(retVal);    
				           fw.close();   
						}
						else
						{
							FileOutputStream fos = new FileOutputStream(new File(pathOfFile));
							byte[] buffer = new byte[5000];
							int inByte;
				            while ((inByte = inputStream.read(buffer)) != -1) {
									fos.write(buffer, 0, inByte);
							}
			 				fos.close();
						}
	    			}
   
	    		} catch (Exception e) {
	    			return null;
	    		}    
		    }catch(Exception ex){   
		    	System.out.println(ex);
		        return null;
		    }
			return retVal;         
	}	
	
	// doGet method for REST APIs excluding alert report dumping  
	public final static String doGet(String urlToRead,String cookie) {
		 String retVal = null;
			try{
	            DefaultHttpClient httpclient = null;
	            String sessionIDType = null;
	    		
    			sessionIDType="Bearer";
	            if(urlToRead.startsWith("http://"))
	            {
	                httpclient = new DefaultHttpClient();
	            }else {
	                httpclient = getDefaultHttpClient();
	            }
	            
	            HttpGet httpGet = new HttpGet(urlToRead);
	    		HttpResponse response = null;
	    		try {
	    			cookie = sessionIDType+" " + cookie;
	    			httpGet.addHeader("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/112.0.0.0 Safari/537.36");
	    			httpGet.setHeader("Authorization", cookie);
	    			response = httpclient.execute(httpGet);
	    			HttpEntity httpEntity = response.getEntity();
	    			InputStream inputStream = httpEntity.getContent();
	    			retVal = IOUtils.toString(inputStream);
	    		} catch (Exception e) {
	    			return null;
	    		}    
		    }catch(Exception ex){                    
		        return null;
		    }
			return retVal;         
	}	
	
	// doGet method for REST APIs excluding alert report dumping  
	public static String doGet(String urlToRead) {
		 String retVal = null;
			try{
	            DefaultHttpClient httpclient = null;
	            if(urlToRead.startsWith("http://"))
	            {
	                httpclient = new DefaultHttpClient();
	            }else {
	                httpclient = getDefaultHttpClient();
	            }
	            
	            HttpGet httpGet = new HttpGet(urlToRead);
	    		HttpResponse response = null;
	    		try {
	    			response = httpclient.execute(httpGet);
	    			HttpEntity httpEntity = response.getEntity();
	    			InputStream inputStream = httpEntity.getContent();
	    			retVal = IOUtils.toString(inputStream);
	    		} catch (Exception e) {
	    			return null;
	    		}    
		    }catch(Exception ex){                    
		        return null;
		    }
			return retVal;         
	}
		
	//doGet with Object
	public String doGet(String urlToRead,String cookie,boolean jsonObjectHash) {       
		 String retVal = null;
		try{
            DefaultHttpClient httpclient = null;
            if(urlToRead.startsWith("http://"))
            {
                httpclient = new DefaultHttpClient();
            }else {
                httpclient = getDefaultHttpClient();
            }
            
            
            HttpGet httpGet = new HttpGet(urlToRead);
    		HttpResponse response = null;
    		try {
    			cookie = "Bearer" + cookie;
    			httpGet.setHeader("Authorization", cookie);
    			response = httpclient.execute(httpGet);
    			HttpEntity httpEntity = response.getEntity();
    			InputStream inputStream = httpEntity.getContent();
    			retVal = IOUtils.toString(inputStream);
    		} catch (Exception e) {
    			return null;
    		}    
	    }catch(Exception ex){                    
	        return null;
	    }
		return retVal;            
	}
	
	
	public String doGetForDownload(String urlToRead, String pathOfFile, String cookie)
            throws ClientProtocolException, IOException {
        String result = null;
        HttpGet request = new HttpGet(URIUtil.encodeQuery(urlToRead));
        HttpResponse response = null;
        if (urlToRead.startsWith("http://")) {
//        	HttpClient httpclient = HttpClientBuilder.create().build();
//        	final HttpParams httpParams = new BasicHttpParams();
//        	HttpConnectionParams.setConnectionTimeout(httpParams, 80000);
//        	HttpClient httpclient = new DefaultHttpClient(httpParams);
//            request.addHeader("Content-type", "application/zip");
//			response = httpclient.execute(request);

            while (response == null) {
                RequestConfig.Builder requestBuilder = RequestConfig.custom();
                requestBuilder.setConnectTimeout(200000);
                requestBuilder.setConnectionRequestTimeout(200000);
                HttpClientBuilder builder = HttpClientBuilder.create();
                builder.setDefaultRequestConfig(requestBuilder.build());
                HttpClient httpclient = builder.build();
                request.addHeader("Content-type", "application/zip");
                response = httpclient.execute(request);
            }
        } else {
            DefaultHttpClient httpclient = getDefaultHttpClient();
            request.addHeader("Content-type", "application/zip");
            response = httpclient.execute(request);
        }

        try {
            int responseCode = response.getStatusLine().getStatusCode();
            
            File downloadedFile = new File(pathOfFile);
            try {
                FileUtils.copyInputStreamToFile(response.getEntity().getContent(), downloadedFile);
                if(response.getEntity().getContent() != null && response.getEntity().getContent().toString().length() != 0 ) {
                	result = "true";
                }
            } finally {
                response.getEntity().getContent().close();
            }
            return result;

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;

    }
	
	//doPut method for API to edit data
	public static final String doPut( String urlToRead , Map<String, String> params, String cookie)
	{
		String line = null , resp = null;
		URL url = null;
		BufferedReader rd;
		
		try {
		   url = new URL(urlToRead);
		} catch (MalformedURLException exception) {
		    exception.printStackTrace();
		}
		HttpURLConnection httpURLConnection = null;
		OutputStream dataOutputStream = null;
				
		try {
		    httpURLConnection = (HttpURLConnection) url.openConnection();
		    httpURLConnection.setRequestProperty("Authorization", "Bearer" + cookie);
		    
		    httpURLConnection.setRequestMethod("PUT");
		    httpURLConnection.setDoOutput(true);
		    httpURLConnection.setDoInput(true);

		    httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
		    httpURLConnection.setRequestProperty("Accept-Charset", "UTF-8");
		    httpURLConnection.setConnectTimeout(60000); //60 secs
		    httpURLConnection.setReadTimeout(60000); //60 secs
		    
		    dataOutputStream = httpURLConnection.getOutputStream();
		    dataOutputStream.write(params.toString().getBytes("UTF-8"));
		    
		    resp = line = "";
		    rd = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
        	
        	while ((line = rd.readLine()) != null) {
        		resp = resp + line;
        	}
        	rd.close();
			
		} catch (IOException exception) {
			resp = exception.getMessage();
		}  
		// forcefully flushing and closing the output stream bytes for any unwanted event 
		finally {
		    if (dataOutputStream != null) {
		        try {
		            dataOutputStream.flush();
		            dataOutputStream.close();
		        } catch (IOException exception) {
		            exception.printStackTrace();
		        }
		    }
		    
		}
		
		System.out.println( " Response is : " + resp);
		return resp;
	}
	
	
	
	//doDelete method for API to Delete data
	public static final String doDelete( String urlToRead , String cookie) {
		String resp = null;
		URL url = null;
		
		try {
		   url = new URL(urlToRead);
		} catch (MalformedURLException exception) {
		    exception.printStackTrace();
		}
		HttpURLConnection httpURLConnection = null;
		
		 DefaultHttpClient httpclient = null;
         if(urlToRead.startsWith("http://"))
         {
             httpclient = new DefaultHttpClient();
         }else {
             httpclient = getDefaultHttpClient();
         }
         
         HttpDelete httpDelete = new HttpDelete(urlToRead);
         HttpResponse response = null;
         try {
        	 cookie = "Bearer" + cookie;
        	 httpDelete.setHeader("Authorization", cookie);
        	 response = httpclient.execute(httpDelete);
        	 HttpEntity httpEntity = response.getEntity();
        	 InputStream inputStream = httpEntity.getContent();
        	 resp = IOUtils.toString(inputStream);
         } catch (Exception e) {
        	 return null;
         }    
				
		return resp;
	}
}
