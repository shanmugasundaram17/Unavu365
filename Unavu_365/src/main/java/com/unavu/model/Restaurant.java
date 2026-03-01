package com.unavu.model;

public class Restaurant {
    private int restaurant_id;
    private String name;
    private int admin_id;
    private String address;
    private String cuisineType;
    private boolean available;
    private String image_url;
    private String eta;
    private String rating;

    public Restaurant() {
    }

	public Restaurant(int restaurant_id, String name, int admin_id, String address, String cuisineType,
			boolean available, String image_url, String eta, String rating) {
		super();
		this.restaurant_id = restaurant_id;
		this.name = name;
		this.admin_id = admin_id;
		this.address = address;
		this.cuisineType = cuisineType;
		this.available =available;
		this.image_url = image_url;
		this.eta = eta;
		this.rating = rating;
	}
	public Restaurant(String name, int admin_id, String address, String cuisineType,
			boolean available, String image_url, String eta, String rating) {
		super();
		this.name = name;
		this.admin_id = admin_id;
		this.address = address;
		this.cuisineType = cuisineType;
		this.available = available;
		this.image_url = image_url;
		this.eta = eta;
		this.rating = rating;
	}

	public int getRestaurant_id() {
		return restaurant_id;
	}

	public void setRestaurant_id(int restaurant_id) {
		this.restaurant_id = restaurant_id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAdmin_id() {
		return admin_id;
	}

	public void setAdmin_id(int admin_id) {
		this.admin_id = admin_id;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getCuisineType() {
		return cuisineType;
	}

	public void setCuisineType(String cuisineType) {
		this.cuisineType = cuisineType;
	}

	public boolean getAvailable() {
		return available;
	}

	public void setAvailable(boolean available) {
		this.available =available;
	}

	public String getImage_url() {
		return image_url;
	}

	public void setImage_url(String image_url) {
		this.image_url = image_url;
	}

	public String getEta() {
		return eta;
	}

	public void setEta(String eta) {
		this.eta = eta;
	}

	public String getRating() {
		return rating;
	}

	public void setRating(String rating) {
		this.rating = rating;
	}

	@Override
	public String toString() {
		return "Restaurant [restaurant_id=" + restaurant_id + ", name=" + name + ", admin_id=" + admin_id + ", address="
				+ address + ", cuisineType=" + cuisineType + ", is_available=" + available + ", image_url="
				+ image_url + ", eta=" + eta + ", rating=" + rating + "]";
	}
	
    

}

    