package com.kworld.shop.config;

import java.util.Collection;
import java.util.List;
import com.kworld.shop.vo.UserVO;
import lombok.*;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import lombok.Getter;

@Getter
public class CustomUserDetails implements UserDetails {
	
	/* 
	* UserDetails 인터페이스는  디비에서 가져온  UserVO를 시큐리티가 포장한 객체
	 * '가' 라인이  로그인한 사용자를 데이터베이스에 가져와서 저장할 변수
	 * getAuthorities 메서드에서 데이터에서 가져온 로그인 사용자의 권한만
	 * 가져가서 권한만  userDetails 객체로 포장한다
	 * UserDetails는 아이디, 패스워드, 권한(role), 계정만료, 계정잠김, 비번만료 등 관리 
	*/

    private final UserVO user;

    public CustomUserDetails(UserVO user) {
        this.user = user;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority(user.getRole()));
    }

    @Override
    public String getPassword() {
        return user.getPassword();
    }

    @Override
    public String getUsername() {
        return user.getUsername();
    }

    @Override
    public boolean isAccountNonExpired() { return true; }

    @Override
    public boolean isAccountNonLocked() { return true; }

    @Override
    public boolean isCredentialsNonExpired() { return true; }

    @Override
    public boolean isEnabled() { return true; }
}