package com.library.service.impl;

import com.library.entity.Manager;
import com.library.mapper.UserMapper;
import com.library.service.UserService;
import com.library.utils.MybatisUtil;
import jakarta.servlet.http.HttpSession;
import org.apache.ibatis.session.SqlSession;

public class ManagerLoginServiceImpl implements UserService {
    @Override
    public boolean auth(String username, String password, HttpSession session) {
        try(SqlSession sqlSession = MybatisUtil.getSession()) {
            UserMapper mapper = sqlSession.getMapper(UserMapper.class);
            Manager manager = mapper.getAdmin(username, password);
            if(manager == null) return false;
            session.setAttribute("manager",manager);
            return true;
        }
    }
}
