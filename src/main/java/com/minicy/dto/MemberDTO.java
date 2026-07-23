// 데이터를 담는 상자 개인의 id pw name email등 정보를 DTO에 담는다 데이터를 저장하는 객체 
package com.minicy.dto; // class를 보관하는 폴더 

import java.util.Date; // java 제공 class 

public class MemberDTO { // memberDTO class생성, private 해당 class 외 외부에서 접근하지마라
	//변수 선언부
	private int memberNo; // 순번
	private String memberId; // ID
	private String password; // 비밀번호
	private String name; // 이름
	private String email; // 메일
	private String phone; // 전화번호
	private String birth; // 생년월일
	private Date joinDate; // 가입일자
	private String profileImage; // 프로필 이미지 해당 이미지는 경로를 설정할예정
	private String gender; // 성별
	private String status; // 상태

	/* 
	 접근제어자 
	 public : 다른 클래스에서도 호출이 가능
	 private : 해당 클래스 외 외부에서 접근 불가 
	 
	 Int void String 은 반환형 Type 
	 getmemberNo, setMemberNo 기능의 이름을 말함 메서드, 순번을 가져오는 기능, 순번을 입력하는 기능
	*/
	
	public MemberDTO() {   // 생성자, 객체를 만들 때 자동으로 호출 Ex) MemberDTO member = new MemberDTO();코드 실행 하면 먼저 수행

	}

	public int getMemberNo() { // 순번을 주세요
		return memberNo; 
	}

	public void setMemberNo(int memberNo) { // 순번을 저장하겠습니다 
		this.memberNo = memberNo; // this뒤는 class내 변수와 같고 = 뒤의 memberNo class호출에 전달되는 parameter
	}

	public String getMemberId() { 
		return memberId;
	}

	public void setMemberId(String memberId) {
		this.memberId = memberId;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getBirth() {
		return birth;
	}

	public void setBirth(String birth) {
		this.birth = birth;
	}

	public Date getJoinDate() {
		return joinDate;
	}

	public void setJoinDate(Date joinDate) {
		this.joinDate = joinDate;
	}

	public String getProfileImage() {
		return profileImage;
	}

	public void setProfileImage(String profileImage) {
		this.profileImage = profileImage;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String status() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
}
