/* database access object service가 회원 저장해줘 dao가 mysql에 insert를 생성 */
package com.minicy.dao; // 이 클래스는 dao폴더에 있다는 것을 알려줌

import com.minicy.dto.MemberDTO; // DTO 

public interface MemberDAO {
// interface 설계 규칙 MemberDAO라는 interface(설계규칙)은  회원가입, 로그인, 회원 조회, 정보수정, 탈퇴(삭제) 기능이 있어야함
	
	int insertMember(MemberDTO memberDTO); // int를 반환 ex) insert에 성공하면 1 실패하면 0

	MemberDTO login(MemberDTO memberDTO); // 

	MemberDTO SelectMember(int memberNo);

	int updateMember(MemberDTO memberDTO);

	int deleteMember(int memberNo);
}