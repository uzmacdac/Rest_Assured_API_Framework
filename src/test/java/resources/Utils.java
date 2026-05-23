package resources;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Properties;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class Utils {
	
	// this share across all test so that it help in capture all log of test cases
	public static RequestSpecification reqSpec;
	ResponseSpecification resSpec;
	
	public RequestSpecification requestSpecification() throws IOException {
		
		//RestAssured.baseURI = "https://rahulshettyacademy.com";
		
		// for the first time this block executed 
		// if this block is not there then logging.txt file overwrittern all test cases that were executed
		if(reqSpec == null) {
			PrintStream log = new PrintStream(new FileOutputStream("logging.txt"));
			
			reqSpec = new RequestSpecBuilder()
							.setBaseUri(getGlobalProperty("baseUrl"))
							.addQueryParam("key", "qaclick123")
							.addFilter(RequestLoggingFilter.logRequestTo(log))
							.addFilter(ResponseLoggingFilter.logResponseTo(log))
							.setContentType(ContentType.JSON)
							.build();
			return reqSpec;
		}
		
		
		return reqSpec;
	}
	
	
	public ResponseSpecification responseSpecification() {
		resSpec = new ResponseSpecBuilder()
						.expectStatusCode(200)
						.expectContentType(ContentType.JSON)
						.build();
		
		return resSpec;
	}
	
	public static String getGlobalProperty(String key) throws IOException {
		
		Properties property = new Properties();
		
		FileInputStream fis = new FileInputStream("D:\\REST_Assured_API_Testing\\Rest_API_Framework\\src\\test\\java\\resources\\Global.properties");
		
		property.load(fis);
		
		return property.getProperty(key);
	}
	
	public static String getJsonPath(Response response, String key) {
		String res = response.asString();
	    JsonPath jpath = new JsonPath(res);
	    
	    return jpath.get(key).toString();
	}
	
	
	
	
}
