package com.kworld.shop.dao;

import org.apache.ibatis.session.SqlSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.kworld.shop.vo.UserVO;

@Repository
public class UserDAO {
	
	@Autowired  //필드 주입 방식
	SqlSession sqlsession;
	private static String mapper = "com.kworld.shop.dao.UserDAO";
	
	public void insert(UserVO uservo) {
		sqlsession.insert(mapper+".insert", uservo);
	}
	
	public UserVO getByUsername(String username) {
		UserVO user = sqlsession.selectOne(mapper+".getByUsername", username);
		return user;
	}
}
