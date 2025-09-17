/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Date;
import java.util.Properties;
import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

/**
 *
 * @author songl
 */
@WebServlet(name = "EmailServlet", urlPatterns = {"/email"})
public class EmailServlet extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try ( PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet EmailServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet EmailServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String productName = request.getParameter("productName");
        String fullName = request.getParameter("fullName");
        String phone = request.getParameter("phone");
        String province = request.getParameter("province");
        String district = request.getParameter("district");
        String address = request.getParameter("address");

        

        final String username = "usertestreview@gmail.com";
        final String password = "ummrseivjrkwlvpf";

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, password);
            }
        });

        final String to = "lanshe176078@fpt.edu.vn";
        MimeMessage msg = new MimeMessage(session);
        String resultMessage = "Lỗi khi gửi email.";

        try {
            msg.addHeader("Content-type", "text/HTML;charst=UTF-8");
            msg.setFrom(new InternetAddress(username));
            msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to, false));
            msg.setSubject("Xử lí đơn hàng", "UTF-8");
            msg.setSentDate(new Date());

            // Bổ sung thông tin khách hàng vào nội dung email
            String emailContent = "Thông tin khách hàng:\n";

            emailContent += "Họ và tên: " + fullName + "\n";
            emailContent += "Số điện thoại: " + phone + "\n";
            emailContent += "Tỉnh/Thành phố: " + province + "\n";
            emailContent += "Quận/Huyện: " + district + "\n";
            emailContent += "Địa chỉ: " + address + "\n";

            msg.setText(emailContent, "UTF-8");
            Transport.send(msg);
            resultMessage = "Email đã được gửi thành công!";
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            response.setCharacterEncoding("UTF-8");
            response.getWriter().write("Your purchase request has been approved!");
            response.setHeader("Refresh", "2;URL=http://localhost:9999/project/home");
        }
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String rating = request.getParameter("rating");
        String comment = request.getParameter("comment");
        String author = request.getParameter("author");
        String email = request.getParameter("email");
        final String username = "usertestreview@gmail.com";
        final String password = "ummrseivjrkwlvpf";

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, password);
            }
        });

        final String to = "lanshe176078@fpt.edu.vn";
        MimeMessage msg = new MimeMessage(session);
        String resultMessage = "Lỗi khi gửi email.";

        try {
            msg.addHeader("Content-type", "text/HTML;charst=UTF-8");
            msg.setFrom(new InternetAddress(username));
            msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to, false));
            msg.setSubject("Đánh giá sản phẩm của khách hàng", "UTF-8");
            msg.setSentDate(new Date());

            // Send an email containing the review data
            String emailContent = "Product: " + author + "\n";
            emailContent += "Comment: " + comment + "\n";
            emailContent += "Rating: " + rating + " sao"+"\n";
            emailContent += "Email: " + email ;

            msg.setText(emailContent, "UTF-8");
            Transport.send(msg);
            resultMessage = "Email đã được gửi thành công!";
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            response.setCharacterEncoding("UTF-8");
            response.getWriter().write("Thank you for the product review!");
            response.setHeader("Refresh", "2;URL=http://localhost:9999/project/home");
        }
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
