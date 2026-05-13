package cs.sbs.web.servlet;

import cs.sbs.web.model.Order;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class OrderDetailServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/plain; charset=UTF-8");
        PrintWriter out = resp.getWriter();

        // 获取路径参数 (Path Parameter)，例如 /order/1001 获取到的是 "/1001"
        String pathInfo = req.getPathInfo();

        if (pathInfo == null || pathInfo.length() <= 1) {
            out.println("Error: Order ID is required in path (e.g., /order/1001)");
            return;
        }

        try {
            // 去掉开头的斜杠并转换为整数
            int orderId = Integer.parseInt(pathInfo.substring(1));
            
            // 在模拟数据库中查找订单
            Order foundOrder = null;
            for (Order o : OrderCreateServlet.orderDB) {
                if (o.getOrderId() == orderId) {
                    foundOrder = o;
                    break;
                }
            }

            if (foundOrder != null) {
                out.println("Order Detail");
                out.println("Order ID: " + foundOrder.getOrderId());
                out.println("Customer: " + foundOrder.getCustomer());
                out.println("Food: " + foundOrder.getFood());
                out.println("Quantity: " + foundOrder.getQuantity());
            } else {
                out.println("Error: Order not found");
            }

        } catch (NumberFormatException e) {
            out.println("Error: Invalid Order ID format");
        }
    }
}
