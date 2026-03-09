package resources;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Properties;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Utils {
	
public static RequestSpecification req;
	
	public RequestSpecification requestspecification() throws IOException {
		
	// To print all tests in log file use if condition and make variable static
		if(req==null) {
		
		PrintStream log= new PrintStream(new FileOutputStream("logging.txt"));
		

		req= new RequestSpecBuilder().setBaseUri(getglobalproperties("baseurl")).setContentType(ContentType.JSON)
				.addFilter(RequestLoggingFilter.logRequestTo(log))
				.addFilter(ResponseLoggingFilter.logResponseTo(log)).build();
                //.addQueryParam("key", "qaclick123").build();
		
		return req;
		}
		return req;
	}
	
	public static String getglobalproperties(String key) throws IOException {
		
		Properties prop=new Properties();
		
		FileInputStream file= new FileInputStream ("C:\\Users\\siddharth.dere\\eclipse-workspace\\Rest_Assured_Framework\\src\\test\\java\\resources\\global.properties");
		prop.load(file);
		return prop.getProperty(key);
		
	}
	
	public String getjsonpath(Response ress,String key) {
		
          String getresponse=ress.asString();
		System.out.println(getresponse);
		JsonPath js = new JsonPath(getresponse);
		
	
		return js.get(key).toString();
		
	}

}
