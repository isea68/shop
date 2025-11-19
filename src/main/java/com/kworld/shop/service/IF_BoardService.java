package com.kworld.shop.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.kworld.shop.vo.BoardVO;
import com.kworld.shop.vo.FileVO;

public interface IF_BoardService {
	public void insert(BoardVO boardvo, List<MultipartFile> files);
	public List<BoardVO> selectList(int offset, int size);
	public void delete(Integer id) ;
	public BoardVO mod (Integer id);
	public void update(BoardVO boardvo);
	public BoardVO viewDetail(Integer id);
	public int getTotalBoardCount();
}
