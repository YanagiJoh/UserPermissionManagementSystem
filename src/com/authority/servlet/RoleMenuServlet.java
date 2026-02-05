package com.authority.servlet;

import com.authority.service.MenuService;
import com.authority.service.RoleService;
import com.authority.service.impl.MenuServiceImpl;
import com.authority.service.impl.RoleServiceImpl;
import com.authority.vo.Menu;
import com.authority.vo.Role;
import com.authority.vo.RoleMenu;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class RoleMenuServlet extends HttpServlet {

    RoleService roleService = null;
    MenuService menuService = null;

    @Override
    public void init() throws ServletException {
        roleService = new RoleServiceImpl();
        menuService = new MenuServiceImpl();
    }

    @Override
    public void destroy() {
        roleService = null;
        menuService = null;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String type = req.getParameter("type");
        switch (type) {
            case "1":
                queryRoleMenu(req, resp);
                break;
            case "2":
                saveRoleMenu(req, resp);
                break;
            default:
                queryMenu(req, resp);
        }
    }

    private void queryRoleMenu(HttpServletRequest req, HttpServletResponse resp) {
        String roleId = req.getParameter("roleId");
        try {
            List<Menu> menuList = menuService.queryMenusBy(roleId);
            req.setAttribute("menuList", menuList);
            req.setAttribute("roleId", roleId);
            req.getRequestDispatcher("/pages/roleMenu/addRoleMenu.jsp").forward(req, resp);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        } catch (ServletException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void queryMenu(HttpServletRequest req, HttpServletResponse resp) {

        try {
            Role role = new Role();
            role.setRoleName(req.getParameter("rName"));
            String pageNum = req.getParameter("pageNum");
            String changeNum = req.getParameter("changeNum");
            int pl = 10, pn = 1, cn = 0, tn = roleService.queryRoleCountBy(role);

            int tp = tn / pl + (tn % pl == 0 ? 0 : 1);

            if (tp == 0) {
                tp = 1;
            }
            if (pageNum != null && !"".equals(pageNum)) {
                pn = Integer.parseInt(pageNum);
            }
            if (changeNum != null && !"".equals(changeNum)) {
                cn = Integer.parseInt(changeNum);
            }

            if (!(pn == 1 && cn == -1) && !(tp == pn && cn == 1)) {
                pn = pn + cn;
            }

            if (pn > tp) {
                pn = tp;
            }

            List<Role> list = roleService.queryRolesBy(role, pn, pl);
            req.setAttribute("role", role);
            req.setAttribute("pageNum", pn);
            req.setAttribute("totalPageNum", tp);
            req.setAttribute("totalNum", tn);
            req.setAttribute("roleList", list);
            req.getRequestDispatcher("/pages/roleMenu/roleMenuList.jsp").forward(req, resp);
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ServletException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void saveRoleMenu(HttpServletRequest req, HttpServletResponse resp) {
        String[] menus = req.getParameterValues("roleMenu");
        String roleId = req.getParameter("roleId");
        try {
            menuService.deleteRoleMenuBy(roleId);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        for (String menuId : menus) {
            RoleMenu roleMenu = new RoleMenu();
            roleMenu.setRoleId(Integer.valueOf(roleId));
            roleMenu.setMenuId(Integer.valueOf(menuId));

            try {
                menuService.save(roleMenu);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        try {
            req.getRequestDispatcher("/roleMenuServlet?type=0").forward(req, resp);
        } catch (ServletException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
