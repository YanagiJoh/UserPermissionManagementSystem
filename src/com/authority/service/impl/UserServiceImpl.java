package com.authority.service.impl;

import com.authority.dao.UserDao;
import com.authority.dao.impl.UserDaoImpl;
import com.authority.service.UserService;
import com.authority.vo.User;

import java.sql.SQLException;
import java.util.List;

public class UserServiceImpl implements UserService {

    UserDao userDao = new UserDaoImpl();
    @Override
    public List<User> queryUsers(User user, int pageNum, int lineNum) throws SQLException {
        return userDao.queryUsers(user,pageNum,lineNum);
    }

    @Override
    public int queryUserCount(User u) throws SQLException {
        return userDao.queryUserCount(u);
    }

    @Override
    public User queryUserById(String userId) throws SQLException {
        return userDao.queryUserById(userId);
    }

    @Override
    public void addUser(User user) throws SQLException {
        userDao.addUser(user);
    }

    @Override
    public void editUser(User user) throws SQLException {
        userDao.editUser(user);
    }

    @Override
    public void deleteUser(String userId) throws SQLException {
        userDao.deleteUser(userId);
    }
}
