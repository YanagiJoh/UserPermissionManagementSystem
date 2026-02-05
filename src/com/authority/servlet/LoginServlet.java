package com.authority.servlet;

import com.authority.service.MenuService;
import com.authority.service.UserService;
import com.authority.service.impl.MenuServiceImpl;
import com.authority.service.impl.UserServiceImpl;
import com.authority.vo.Menu;
import com.authority.vo.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class LoginServlet extends HttpServlet {

    UserService userService = null;
    MenuService menuService = null;

    @Override
    public void init() throws ServletException {
        userService = new UserServiceImpl();
        menuService = new MenuServiceImpl();
    }

    @Override
    public void destroy() {
        userService = null;
        menuService = null;
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");
        System.out.println("name:" + username);
        System.out.println("password:" + password);

        try {
            User user = userService.queryUserById(username);

            if (user != null && user.getUserPassword().equals(password)) {
                List<Menu> menus = menuService.queryMenusBy(user.getRoleId() + "");
                req.getSession().setAttribute("menus", menus);
                req.getSession().setAttribute("userId", user.getUserId());
                req.getSession().setAttribute("userName", user.getUserName());
                String menuPath = "index.jsp";
                for (Menu menu : menus) {
                    if (menu.getCheckId() != null) {
                        menuPath = menu.getMenuPath();
                        break;
                    }
                }
                req.getRequestDispatcher(menuPath).forward(req, resp);
            } else {
                req.setAttribute("username", username);
                req.setAttribute("error", "ユーザー名やパスワードの入力に誤りがあります。再度入力してください!");
                req.getRequestDispatcher("/").forward(req, resp);
                //resp.sendRedirect("/login.jsp");
            }
        } catch (
                SQLException e) {
            e.printStackTrace();
        }
    }
}
