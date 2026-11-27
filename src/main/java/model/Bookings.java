package model;

import java.util.List;

public class Bookings {
	int book_id;
	int member_id;
	String full_name;
	String description;
	long phone_number;
	int predict_money;
	int actual_money;
	String celebrate_date;
	int res_id;
	List<Item> items;
	
	public int getBook_id() {
		return book_id;
	}
	public void setBook_id(int book_id) {
		this.book_id = book_id;
	}
	public int getMember_id() {
		return member_id;
	}
	public void setMember_id(int member_id) {
		this.member_id = member_id;
	}
	public String getFull_name() {
		return full_name;
	}
	public void setFull_name(String full_name) {
		this.full_name = full_name;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public long getPhone_number() {
		return phone_number;
	}
	public void setPhone_number(long l) {
		this.phone_number = l;
	}
	public int getPredict_money() {
		return predict_money;
	}
	public void setPredict_money(int predict_money) {
		this.predict_money = predict_money;
	}
	public int getActual_money() {
		return actual_money;
	}
	public void setActual_money(int actual_money) {
		this.actual_money = actual_money;
	}
	public String getCelebrate_date() {
		return celebrate_date;
	}
	public void setCelebrate_date(String celebrate_date) {
		this.celebrate_date = celebrate_date;
	}
	public int getRes_id() {
		return res_id;
	}
	public void setRes_id(int res_id) {
		this.res_id = res_id;
	}
	public List<Item> getItems() {
		return items;
	}
	public void setItems(List<Item> items) {
		this.items = items;
	}
}
