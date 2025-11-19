package com.kworld.shop.dao;

import java.util.HashMap;
import java.util.List;

import org.apache.ibatis.session.SqlSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.kworld.shop.vo.BoardVO;
import com.kworld.shop.vo.FileVO;

@Repository
public class BoardDAO {
	//비즈니스 로직으로 비즈니스 셔비스를 처리
	//간단하게 이해하려면 클라이언트가 사용하는 서비스를 처리한다.
	@Autowired
	SqlSession sqlsession;
	private static final String MAPPER="com.kworld.shop.dao.BoardDAO";
	
	//System.out.println(boardvo.toString());
	public void insert(BoardVO boardvo) {
		sqlsession.insert(MAPPER+".insert", boardvo);
	}
	//select * from board1을 실행하는 기능
	public List<BoardVO> selectAll(int offset, int size) {
		// sqlsession에서는 변수 한개만 보내도록 되어 있음
		// offset과 size를 한개의 변수로 만들어 보내면 됨 : 1.객체, 2.List, 3.hashmap -> 3번
		HashMap<String, Integer> params = new HashMap<>();
		params.put("offset", offset);
		params.put("size", size);
		List<BoardVO> boards = sqlsession.selectList(MAPPER+".selectAll", params);
		return boards;
	}
	public void delete(Integer id) {
		sqlsession.delete(MAPPER+".delete", id);
	}
	public BoardVO getBoardById(Integer id) {
		BoardVO boardvo = sqlsession.selectOne(MAPPER+".getBoardById", id);
			return boardvo;
	}
	public void update(BoardVO boardvo) {
		sqlsession.update(MAPPER+".update", boardvo);
	}
	public void insertAttach(FileVO filevo) {
		sqlsession.insert(MAPPER+".insert_attach", filevo);
	}
	public List<FileVO> getAttach(Integer id) {
		return sqlsession.selectList(MAPPER+".select_attach", id);
	}
	public int getTotalBoardCount() {
		return sqlsession.selectOne(MAPPER+".getTotalBoardCount");
	}
}
