package com.authority.servlet;

import com.authority.service.RoleService;
import com.authority.service.impl.RoleServiceImpl;
import com.authority.vo.Role;
import com.authority.vo.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class RoleServlet extends HttpServlet {

    RoleService roleService;

    @Override
    public void init() throws ServletException {
        roleService = new RoleServiceImpl();
    }

    @Override
    public void destroy() {
        roleService = null;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String type = req.getParameter("type");
        switch (type) {
            case "1"://保存
                addRole(req, resp);
                break;
            case "2"://編集
                editRole(req, resp);
                break;
            case "3"://削除
                deleteRole(req, resp);
                break;
            default://クエリ
                queryRoles(req, resp);
        }
    }

    private void addRole(HttpServletRequest req, HttpServletResponse resp) {

        try {
            Role role = new Role();
            role.setRoleName(req.getParameter("roleName"));
            String roleId = req.getParameter("roleId");
            if (roleId != null && !"".equals(roleId)){
                role.setRoleId(Integer.parseInt(roleId));
            }
            String flag = req.getParameter("flag");
            if ("1".equals(flag)) {
                roleService.edit(role);
            }else{
                roleService.add(role);
            }

            req.getRequestDispatcher("/roleServlet?type=0").forward(req, resp);
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ServletException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void queryRoles(HttpServletRequest req, HttpServletResponse resp) {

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
            req.getRequestDispatcher("/pages/role/roleList.jsp").forward(req, resp);
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ServletException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void editRole(HttpServletRequest req, HttpServletResponse resp) {
        try {
            String roleId = req.getParameter("roleId");
            Role role = roleService.queryRoleBy(roleId);
            req.setAttribute("role", role);
            req.setAttribute("flag", "1");
            req.getRequestDispatcher("/pages/role/addRole.jsp").forward(req, resp);
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ServletException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void deleteRole(HttpServletRequest req, HttpServletResponse resp){
        try {
            String roleId = req.getParameter("roleId");
            if(roleId != null && !"".equals(roleId)){
                roleService.deleteRoleBy(roleId);
            }
            req.getRequestDispatcher("/roleServlet?type=0").forward(req, resp);
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ServletException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
