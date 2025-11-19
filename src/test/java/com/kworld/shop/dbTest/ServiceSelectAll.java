package com.kworld.shop.dbTest;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.kworld.shop.service.BoardService;
import com.kworld.shop.vo.BoardVO;

@SpringBootTest
public class ServiceSelectAll {
	
	@Autowired
	BoardService boardservice;
	
	@Test
	public void ttt() {
		List<BoardVO> m = boardservice.selectList(0, 10);
		System.out.println(m);
	}
}
