package model;

public class Website {
	String website_name;
	String owner_name;
	int restaurant_count;
	int member_count;
	public String getWebsite_name() {
		return website_name;
	}
	public void setWebsite_name(String website_name) {
		this.website_name = website_name;
	}
	public String getOwner_name() {
		return owner_name;
	}
	public void setOwner_name(String owner_name) {
		this.owner_name = owner_name;
	}
	public int getRestaurant_count() {
		return restaurant_count;
	}
	public void setRestaurant_count(int restaurant_count) {
		this.restaurant_count = restaurant_count;
	}
	public int getMember_count() {
		return member_count;
	}
	public void setMember_count(int member_count) {
		this.member_count = member_count;
	}
	
}
