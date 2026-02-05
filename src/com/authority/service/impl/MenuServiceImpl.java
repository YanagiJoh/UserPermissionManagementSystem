package com.authority.service.impl;

import com.authority.dao.MenuDao;
import com.authority.dao.impl.MenuDaoImpl;
import com.authority.service.MenuService;
import com.authority.vo.Menu;
import com.authority.vo.RoleMenu;

import java.sql.SQLException;
import java.util.List;

public class MenuServiceImpl implements MenuService {

    MenuDao menuDao = new MenuDaoImpl();

    @Override
    public List<Menu> queryMenusBy(Menu menu, int pageNum, int lineNum) throws SQLException {
        return menuDao.queryMenusBy(menu, pageNum, lineNum);
    }

    @Override
    public int queryMenuCountBy(Menu menu) throws SQLException {
        return menuDao.queryMenuCountBy(menu);
    }

    @Override
    public Menu queryMenuBy(String menuId) throws SQLException {
        return menuDao.queryMenuBy(menuId);
    }

    @Override
    public void add(Menu menu) throws SQLException {
        menuDao.add(menu);
    }

    @Override
    public void edit(Menu menu) throws SQLException {
        menuDao.edit(menu);
    }

    @Override
    public void deleteMenuBy(String menuId) throws SQLException {
        menuDao.deleteMenuBy(menuId);
    }

    @Override
    public List<Menu> queryMenusBy(String roleId) throws SQLException {
        return menuDao.queryMenusBy(roleId);
    }

    @Override
    public void save(RoleMenu roleMenu) throws SQLException {
        menuDao.save(roleMenu);
    }

    @Override
    public void deleteRoleMenuBy(String roleId) throws SQLException {
        menuDao.deleteRoleMenuBy(roleId);
    }
}
