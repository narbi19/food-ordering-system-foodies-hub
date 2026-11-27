package model;

public class Promotions {
	int promotion_id;
	int res_id;
	String promotion_header;
	String promotion_detail;
	String due_date;
	
	public int getPromotion_id() {
		return promotion_id;
	}
	public void setPromotion_id(int promotion_id) {
		this.promotion_id = promotion_id;
	}
	public int getRes_id() {
		return res_id;
	}
	public void setRes_id(int res_id) {
		this.res_id = res_id;
	}
	public String getPromotion_header() {
		return promotion_header;
	}
	public void setPromotion_header(String promotion_header) {
		this.promotion_header = promotion_header;
	}
	public String getPromotion_detail() {
		return promotion_detail;
	}
	public void setPromotion_detail(String promotion_detail) {
		this.promotion_detail = promotion_detail;
	}
	public String getDue_date() {
		return due_date;
	}
	public void setDue_date(String due_date) {
		this.due_date = due_date;
	}
}
