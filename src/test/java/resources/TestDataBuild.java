package resources;

import java.util.ArrayList;
import java.util.List;

import pojo_class.Addmacbookpayload;
import pojo_class.Addplacepayload;
import pojo_class.Location;
import pojo_class.macdata;

public class TestDataBuild {

	
	public Addplacepayload addPlacePlayload(String name,String language,String address) {
		
		Addplacepayload ap=new Addplacepayload();
		ap.setAccuracy(50);
		ap.setName(name);
		ap.setPhone_number("(+91) 983 893 3937");
		ap.setAddress(address);
		ap.setWebsite("http://rahulshettyacademy.com");
		ap.setLanguage(language);
		
		Location loc=new Location ();
		loc.setLat(-38.383494);
		loc.setLng(33.427362);
		
		ap.setLocation(loc);
		
		List<String> mylist= new ArrayList<String>();
		mylist.add("shoe park");
		mylist.add("shop");
			
		ap.setTypes(mylist);
		return ap;
	}
	
	public String deletepayload(String placId) {
		
		return "{\n    \"place_id\":\""+placId+"\"\n}";
	}
	
	public Addmacbookpayload addmacbookpayload(String name, String model) {
		
		Addmacbookpayload amac=new Addmacbookpayload();
		
		amac.setName(name);
		
		
		macdata data=new macdata ();
		data.setYear(1990);
		data.setPrice(120.90);
		data.setModel(model);
		data.setSize("1.5TB");
		
		amac.setData(data);
		
		return amac;
		
		
	}
}
