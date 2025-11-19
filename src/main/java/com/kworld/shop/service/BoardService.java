package com.kworld.shop.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.kworld.shop.dao.BoardDAO;
import com.kworld.shop.util.FileUtils;
import com.kworld.shop.vo.BoardVO;
import com.kworld.shop.vo.FileVO;

@Service
public class BoardService implements IF_BoardService {

	@Autowired
	BoardDAO boarddao;
	@Autowired
	FileUtils fileUtils;
	@Override
	@Transactional  //작업이 취소되면 데이터베이스 롤백
	public void insert(BoardVO boardvo, List<MultipartFile> files) {
		//업로드 된 파일을 디렉토리에 저장
		//업로드 파일을 디렉토리에 저장 FileVO
		//게시글의 정보를 저장할 때는 BoardVO 사용
		System.out.println("insert 전 : "+boardvo.getId());
		boarddao.insert(boardvo);
		System.out.println("insert 후 : "+ boardvo.getId());
		
		if(files.size()!=0) {
			//files에 있는 첨부파일을 하나씩 가져와서 디렉토리에 저장 및 FileVO로 DB에도 저장
			for(MultipartFile file:files) {
				if(file.getOriginalFilename()!="") {
					//System.out.println("> :"+file.getOriginalFilename());
					String originalName = file.getOriginalFilename();
					String saveName = fileUtils.saveFile(file);
					//System.out.println(saveName);
					FileVO filevo = new FileVO();
					filevo.setBoardId(boardvo.getId());
					filevo.setOriginalName(originalName);
					filevo.setSaveName(saveName);
					
					boarddao.insertAttach(filevo);
				}
			}
		}
	}
	@Override
	@Transactional(readOnly=true)
	public List<BoardVO> selectList(int offset, int size) {
		List<BoardVO> boards = boarddao.selectAll(offset, size);
		return boards;
	}
	@Override
	@Transactional
	public void delete(Integer id) {
		boarddao.delete(id);
	}
	
	//dao를 콜하고 컨트롤러에게 리턴, 수정할 글은 콜할 때 인자값으로 글번호, 리턴으로 글 내용
	@Override
	@Transactional
	public BoardVO mod (Integer id) {
		BoardVO board=boarddao.getBoardById(id);
		return board;
	}
	@Override
	public void update(BoardVO boardvo) {
		boarddao.update(boardvo);
	}
	// 서비스 정의 : 글을 자세히 보는 서비스를 정의하는 것
	@Override
	@Transactional(readOnly=true)
	public BoardVO viewDetail(Integer id) {
		BoardVO board = boarddao.getBoardById(id);
		if(board==null) {
			return null;
		} else {
			List<FileVO> files = boarddao.getAttach(id);
			board.setFileList(files);
		}
		return board;
	}
	public List<FileVO> getAttach(Integer id) {
		return boarddao.getAttach(id);
	}
	@Override
	public int getTotalBoardCount() {
		return boarddao.getTotalBoardCount();
	}

}
