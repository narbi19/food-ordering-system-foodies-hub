package model;

public class Member {
	int member_id;
	String member_name;
	Long phone_number;
	String ucsy_mail;
	String password;
	
	public int getMember_id() {
		return member_id;
	}
	
	public void setMember_id(int member_id) {
		this.member_id = member_id;
	}
	
	public String getMember_name() {
		return member_name;
	}


	public void setMember_name(String member_name) {
		this.member_name = member_name;
	}


	public Long getPhone_number() {
		return phone_number;
	}


	public void setPhone_number(Long phone_number) {
		this.phone_number = phone_number;
	}


	public String getUcsy_mail() {
		return ucsy_mail;
	}


	public void setUcsy_mail(String ucsy_mail) {
		this.ucsy_mail = ucsy_mail;
	}


	public String getPassword() {
		return password;
	}


	public void setPassword(String password) {
		this.password = password;
	}


	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}