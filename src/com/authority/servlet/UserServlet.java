package com.authority.servlet;

import com.authority.service.RoleService;
import com.authority.service.UserService;
import com.authority.service.impl.RoleServiceImpl;
import com.authority.service.impl.UserServiceImpl;
import com.authority.vo.Role;
import com.authority.vo.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class UserServlet extends HttpServlet {

    UserService userService;
    RoleService roleService;

    @Override
    public void init() throws ServletException {
        userService = new UserServiceImpl();
        roleService = new RoleServiceImpl();
    }

    @Override
    public void destroy() {
        userService = null;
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
            case "1"://追加
                addUser(req, resp);
                break;
            case "2"://編集
                editUser(req, resp);
                break;
            case "3"://削除
                deleteUser(req, resp);
                break;
            case "4"://チェック
                verifyUser(req, resp);
                break;
            default://クエリ
                queryUsers(req, resp);
        }
    }

    private void editUser(HttpServletRequest req, HttpServletResponse resp) {
        try {
            String userId = req.getParameter("userId");
            List<Role> roleList = roleService.queryRolesBy(new Role(),0,0);
            req.setAttribute("roleList",roleList);
            if (userId == null || "".equals(userId)) {

            } else {
                User user = userService.queryUserById(userId);
                req.setAttribute("user", user);
                req.setAttribute("flag", "1");
            }

            req.getRequestDispatcher("/pages/user/addUser.jsp").forward(req, resp);

        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ServletException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void queryUsers(HttpServletRequest req, HttpServletResponse resp) {
        try {
            User user2 = new User();
            user2.setUserId(req.getParameter("uId"));
            user2.setUserName(req.getParameter("uName"));
            String gender = req.getParameter("gdr");
            if (gender == null) {
                user2.setGender(0);
            } else {
                user2.setGender(Integer.parseInt(gender));
            }
            String pageNum = req.getParameter("pageNum");
            String changeNum = req.getParameter("changeNum");
            int pl = 10, pn = 1, cn = 0, tn = userService.queryUserCount(user2);

            int tp = tn / pl + (tn % pl == 0 ? 0 : 1);
            if (pageNum != null) {
                pn = Integer.parseInt(pageNum);
            }
            if (changeNum != null) {
                cn = Integer.parseInt(changeNum);
            }

            if (!(pn == 1 && cn == -1) && !(tp == pn && cn == 1)) {
                pn = pn + cn;
            }

            if (pn > tp) {
                pn = tp;
            }

            List<User> list = userService.queryUsers(user2, pn, pl);
            req.setAttribute("user", user2);
            req.setAttribute("pageNum", pn);
            req.setAttribute("totalPageNum", tp);
            req.setAttribute("totalNum", tn);
            req.setAttribute("userList", list);
            req.getRequestDispatcher("/pages/user/userList.jsp").forward(req, resp);
        } catch (ServletException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void verifyUser(HttpServletRequest req, HttpServletResponse resp) {
        try {
            String userId = req.getParameter("userId");
            User user1 = userService.queryUserById(userId);
            if (user1 == null) {
                resp.getWriter().print("1");
            } else {
                resp.getWriter().print("2");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void addUser(HttpServletRequest req, HttpServletResponse resp) {
        try {
            User user = new User();
            user.setUserId(req.getParameter("userId"));
            user.setUserName(req.getParameter("userName"));
            user.setUserPassword(req.getParameter("userPassword"));
            String genderStr = req.getParameter("gender");
            String flag = req.getParameter("flag");
            if (genderStr != null) {
                user.setGender(Integer.valueOf(genderStr));
            }
            String roleIdStr = req.getParameter("roleId");
            if (roleIdStr == null) {
                user.setRoleId(2);
            } else {
                user.setRoleId(Integer.valueOf(roleIdStr));
            }
            if ("1".equals(flag)) {
                userService.editUser(user);
            } else {
                userService.addUser(user);
            }

            req.getRequestDispatcher("/userServlet?type=0").forward(req, resp);
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ServletException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void deleteUser(HttpServletRequest req, HttpServletResponse resp) {
        try {
            String userId = req.getParameter("userId");
            if (userId != null && !"".equals(userId)) {
                userService.deleteUser(userId);
            }
            req.getRequestDispatcher("/userServlet?type=0").forward(req, resp);
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ServletException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
