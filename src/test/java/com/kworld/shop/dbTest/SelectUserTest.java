package com.kworld.shop.dbTest;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.kworld.shop.dao.UserDAO;
import com.kworld.shop.vo.UserVO;

@SpringBootTest
public class SelectUserTest {
	
	@Autowired
	UserDAO userdao;
	@Test
	public void getUser() {
		UserVO user = userdao.getByUsername("11");
		System.out.println(user);
	}
}
