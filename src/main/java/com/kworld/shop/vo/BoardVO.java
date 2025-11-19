package com.kworld.shop.vo;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Repository;

import lombok.Data;
import lombok.Getter;

@Data  //Getter, Setter, ToString 다 포함
public class BoardVO {
	private Integer id;  // Integer는 int의 클래스객체 자료형
	private String typeName;
	private String userName;
	private String pass;
	private String title;
	private String content;
	private LocalDateTime indate;  // String -> LocalDateTime으로 변경
	private List<FileVO> fileList;
}
