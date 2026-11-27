package model;

public class BookingNoti {
	int bookingNoti_id;
	int booking_voucher_id;
	int member_id;
	String back_description;
	int res_id;
	int actual_money;
	public int getBookingNoti_id() {
		return bookingNoti_id;
	}
	public void setBookingNoti_id(int bookingNoti_id) {
		this.bookingNoti_id = bookingNoti_id;
	}
	public int getBooking_voucher_id() {
		return booking_voucher_id;
	}
	public void setBooking_voucher_id(int booking_voucher_id) {
		this.booking_voucher_id = booking_voucher_id;
	}
	public int getMember_id() {
		return member_id;
	}
	public void setMember_id(int member_id) {
		this.member_id = member_id;
	}
	public String getBack_description() {
		return back_description;
	}
	public void setBack_description(String back_description) {
		this.back_description = back_description;
	}
	public int getRes_id() {
		return res_id;
	}
	public void setRes_id(int res_id) {
		this.res_id = res_id;
	}
	public int getActual_money() {
		return actual_money;
	}
	public void setActual_money(int actual_money) {
		this.actual_money = actual_money;
	}
	
}
