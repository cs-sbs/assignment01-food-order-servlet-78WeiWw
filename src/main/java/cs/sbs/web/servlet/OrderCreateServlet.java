package cs.sbs.web.servlet;

import cs.sbs.web.model.Order;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class OrderCreateServlet extends HttpServlet {
    // 模拟订单数据库
    public static final List<Order> orderDB = new ArrayList<>();
    // 线程安全的ID生成器
    private static final AtomicInteger idGenerator = new AtomicInteger(1001);

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/plain; charset=UTF-8");
        PrintWriter out = resp.getWriter();

        // 获取表单参数 (Form Parameter)
        String customer = req.getParameter("customer");
        String food = req.getParameter("food");
        String quantityStr = req.getParameter("quantity");

        // 异常处理：参数为空
        if (customer == null || customer.isEmpty() || food == null || food.isEmpty() || quantityStr == null || quantityStr.isEmpty()) {
            out.println("Error: Parameters cannot be empty");
            return;
        }

        // 异常处理：数量校验
        int quantity;
        try {
            quantity = Integer.parseInt(quantityStr);
        } catch (NumberFormatException e) {
            out.println("Error: quantity must be a valid number");
            return;
        }

        // 创建订单并存入“数据库”
        int orderId = idGenerator.getAndIncrement();
        Order newOrder = new Order(orderId, customer, food, quantity);
        orderDB.add(newOrder);

        out.println("Order Created: " + orderId);
    }
}
