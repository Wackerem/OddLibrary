package com.library.service.impl;

import com.library.mapper.UserMapper;
import com.library.service.UserService;
import com.library.utils.MybatisUtil;
import jakarta.servlet.http.HttpSession;
import org.apache.ibatis.session.SqlSession;

public class UserRegisterServiceImpl implements UserService {
    @Override
    public boolean auth(String username, String password, HttpSession session) {
        try(SqlSession sqlSession = MybatisUtil.getSession()) {
            UserMapper mapper = sqlSession.getMapper(UserMapper.class);
            int i = mapper.addUser(username, password);
            return i > 0;
        }
    }
}
