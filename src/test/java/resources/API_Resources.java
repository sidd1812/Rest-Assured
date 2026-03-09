package resources;

public enum API_Resources {
	

	
	AddPlaceAPI ("/maps/api/place/add/json"),
   GetPlaceAPI ("/maps/api/place/get/json"),
   DeletePlaceAPI ("/maps/api/place/delete/json"),
	AddmacbookAPI ("/objects"),
	GetmacbookAPI ("/objects/{id}");
	
	private String resources;
	

	API_Resources (String resources){
		this.resources=resources;
		
	}
	
	public String getresources() {
		return resources;
	}

}
