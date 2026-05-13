package cs.sbs.web.servlet;

import cs.sbs.web.model.MenuItem;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class MenuListServlet extends HttpServlet {
    // 模拟数据库数据
    private static final List<MenuItem> menuDB = new ArrayList<>();

    static {
        menuDB.add(new MenuItem("Fried Rice", 8.0));
        menuDB.add(new MenuItem("Fried Noodles", 9.0));
        menuDB.add(new MenuItem("Burger", 10.0));
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/plain; charset=UTF-8");
        PrintWriter out = resp.getWriter();
        out.println("Menu List:");

        // 获取查询参数 (Query Parameter)
        String searchName = req.getParameter("name");

        for (MenuItem item : menuDB) {
            // 如果没有搜索词，或者菜名包含搜索词，则显示
            if (searchName == null || item.getName().contains(searchName)) {
                out.printf("1. %s - $%.0f%n", item.getName(), item.getPrice());
            }
        }
    }
}
