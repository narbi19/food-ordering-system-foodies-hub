package model;

import java.io.InputStream;

public class Restaurant_Owner {
	String owner_name;
	int owner_id;
	long phone_number;
	long res_phone;
	String owner_mail;
	String owner_password;
	int restaurant_id;
	String restaurant_name;
	InputStream restaurant_photo;
	String operating_hour;
	
	public String getOwner_name() {
		return owner_name;
	}
	public void setOwner_name(String owner_name) {
		this.owner_name = owner_name;
	}
	public int getOwner_id() {
		return owner_id;
	}
	public void setOwner_id(int string) {
		this.owner_id = string;
	}
	public String getOwner_mail() {
		return owner_mail;
	}
	public void setOwner_mail(String owner_mail) {
		this.owner_mail = owner_mail;
	}
	public String getOwner_password() {
		return owner_password;
	}
	public void setOwner_password(String owner_password) {
		this.owner_password = owner_password;
	}
	public int getRestaurant_id() {
		return restaurant_id;
	}
	public void setRestaurant_id(int i) {
		this.restaurant_id = i;
	}
	public String getRestaurant_name() {
		return restaurant_name;
	}
	public void setRestaurant_name(String restaurant_name) {
		this.restaurant_name = restaurant_name;
	}
	public InputStream getRestaurant_photo() {
		return restaurant_photo;
	}
	public void setRestaurant_photo(InputStream restaurant_photo) {
		this.restaurant_photo = restaurant_photo;
	}
	public long getPhone_number() {
		return phone_number;
	}
	public void setPhone_number(long phone_number) {
		this.phone_number = phone_number;
	}
	public String getOperating_hour() {
		return operating_hour;
	}
	public void setOperating_hour(String operating_hour) {
		this.operating_hour = operating_hour;
	}
	public long getRes_phone() {
		return res_phone;
	}
	public void setRes_phone(long res_phone) {
		this.res_phone = res_phone;
	}

}
