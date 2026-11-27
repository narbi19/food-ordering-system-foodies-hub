package model;

import java.io.*;
import java.util.*;

public class Ads {
	int ads_id;
	String ads_header;
	String ads_body;
	InputStream ads_photo;
	int ads_profit;
	Date date;
	String due_date;
	public int getAds_id() {
		return ads_id;
	}
	public void setAds_id(int ads_id) {
		this.ads_id = ads_id;
	}
	public String getAds_header() {
		return ads_header;
	}
	public void setAds_header(String ads_header) {
		this.ads_header = ads_header;
	}
	public String getAds_body() {
		return ads_body;
	}
	public void setAds_body(String ads_body) {
		this.ads_body = ads_body;
	}
	public InputStream getAds_photo() {
		return ads_photo;
	}
	public void setAds_photo(InputStream ads_photo) {
		this.ads_photo = ads_photo;
	}
	public int getAds_profit() {
		return ads_profit;
	}
	public void setAds_profit(int ads_profit) {
		this.ads_profit = ads_profit;
	}
	public Date getDate() {
		return date;
	}
	public void setDate(Date date) {
		this.date = date;
	}
	public String getDue_date() {
		return due_date;
	}
	public void setDue_date(String due_date) {
		this.due_date = due_date;
	}
}
