package com.kworld.shop.vo;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor   //기본 생성자로 객체 생성
@AllArgsConstructor  //final 변수를 주입시키면서 객체 생성
@Builder             //개발자가 깆겁 객체를 생성해 보겠다.
public class UserVO {
	private int id;
	private String username;
	private String password;
	private String role;
	private LocalDateTime indate;
}
