package resources;

import java.util.ArrayList;
import java.util.List;

import POJOClasses.Add_Place;
import POJOClasses.Location;

public class Test_Data_Build {

	public Add_Place addPlacePayload(String name, String language, String address) {
		Add_Place p = new  Add_Place();
		List<String> list = new ArrayList<String>();
		
		p.setAccuracy(50);
		p.setAddress(address);
		p.setName(name);
		p.setPhone_number("(+91) 983 893 3937");
		p.setWebsite("http://google.com");
		p.setLanguage(language);
		
		list.add("shoe park");
		list.add("shop");
		p.setTypes(list);
		
		Location loc = new Location();
		loc.setLat(-38.383494);
		loc.setLng(33.427362);
		
		p.setLocation(loc);
		
		return p;
	}
	
	public String deletePlacePayload(String placeId) {
		return "{\r\n    \"place_id\":\""+placeId+"\"\r\n}\r\n";
	}
	
	
	
	
	
}
