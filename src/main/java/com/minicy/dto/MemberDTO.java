// 데이터를 담는 상자 개인의 id pw name email등 정보를 DTO에 담는다 데이터를 저장하는 객체 
package com.minicy.dto;

import java.time.LocalDateTime;

public class MemberDTO {
	private String memberId;
	private String password;
	private String name;
	private String email;
	private String phine;
	private String birth;
	private LocalDateTime joinDate;
}