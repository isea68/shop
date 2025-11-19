package com.kworld.shop.config;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.kworld.shop.dao.UserDAO;
import com.kworld.shop.vo.UserVO;

//import com.example.security.mapper.UserMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserDAO userdao;
	//loginProcessingUrl에서 요청을 찹아서 이쪽으로 보내준다.
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserVO user = userdao.getByUsername(username);
        //System.out.println(username +"dddddddddddddddddddddddddddd");
        if (username == null) {
            throw new UsernameNotFoundException("사용자를 찾을 수 없습니다: " + username);
        }
        return new CustomUserDetails(user);
    }
}
