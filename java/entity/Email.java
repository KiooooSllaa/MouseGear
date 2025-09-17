/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

/**
 *
 * @author songl
 */
import java.util.Date;
import java.util.Properties;
import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

public class Email {
    public static void main(String[] args) {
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
        
        // Gui email
        final String to = "lanshe176078@fpt.edu.vn";
        //tao 1 tin nhan
        MimeMessage msg = new MimeMessage(session);
        try {
            //Kieu noi dung
            msg.addHeader("Content-type", "text/HTML;charst=UTF-8");
            //Nguoigui
            msg.setFrom(username);
            //Nguoi nhan
            msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to,false));
            //TIeu de
            msg.setSubject("Đánh giá sản phẩm");
            //QQUy dinh ngay gui
            msg.setSentDate(new Date());
            //Noi dung
            msg.setText("La","UTF-8");
            //Gui emali
            Transport.send(msg);
        } catch (Exception e) {
        }
        
        
    }
}