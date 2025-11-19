package com.kworld.shop.dbTest;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.kworld.shop.dao.UserDAO;
import com.kworld.shop.vo.UserVO;

//서비스는 클라이언트의 요청 > 컨트롤러 > 서비스 > dao > mapper로 동작한다.
//개발 중에 데이터베이스 부분만 테스트하고자 할 때 (단위테스트)
//별도의 테스트 파일을 만들어서 테스트하고 동작을 확인한다.
@SpringBootTest
public class InsertUserTest {
	
	@Autowired
	private UserDAO userdao;  //테스트용도로 가져옴
	@Test
	public void insertTest() {
		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
		String pass = "11";  // 평문암호
		String encodePass = encoder.encode(pass);  // 암호화된 암호
		
		UserVO user = UserVO.builder()
				.username("11")
				.password(encodePass)
				.role("ROLE_USER")
				.build();
		userdao.insert(user);
	}
	
}
