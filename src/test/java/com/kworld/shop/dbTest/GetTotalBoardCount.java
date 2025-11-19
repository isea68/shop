package com.kworld.shop.dbTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.kworld.shop.dao.BoardDAO;

@SpringBootTest
public class GetTotalBoardCount {
	
	@Autowired
	BoardDAO boarddao;
	
	@Test
	public void test() {
		assertEquals(boarddao.getTotalBoardCount(), 13);  //성공
		assertEquals(boarddao.getTotalBoardCount(), 14);  //실패
		System.out.println(boarddao.getTotalBoardCount());
	}
}
