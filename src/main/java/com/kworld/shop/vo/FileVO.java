package com.kworld.shop.vo;

import lombok.Data;

@Data
public class FileVO {
	private Integer id;  //기본키
	private Integer boardId;  //해당글의 번호
	private String originalName;  //실제 파일명
	private String saveName;  //변경된 파일명
}
