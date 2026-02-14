package controller;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.Registration;

@WebServlet("/RegistrationServlet")
public class RegistrationServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private static final Pattern USERNAME_PATTERN = Pattern.compile("^.{1,10}$");

    private static final Pattern PASSWORD_PATTERN = Pattern.compile("^[A-Za-z0-9$_]{1,10}$");

    private static final Pattern MOBILE_PATTERN = Pattern.compile("^\\d{10}$");

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String userName = trim(request.getParameter("userName"));
        String password = trim(request.getParameter("password"));
        String retypePassword = trim(request.getParameter("retypePassword"));
        String mobileNumber = trim(request.getParameter("mobileNumber"));
        String emailId = trim(request.getParameter("emailId"));

        Registration reg = new Registration();
        reg.setUserName(userName);
        reg.setPassword(password);
        reg.setRetypePassword(retypePassword);
        reg.setMobileNumber(mobileNumber);
        reg.setEmailId(emailId);

        Map<String, String> errors = new HashMap<>();

        if (userName.isEmpty()) {
            errors.put("userName", "UserName can not be Blank");
        } else if (!USERNAME_PATTERN.matcher(userName).matches()) {
            errors.put("userName", "UserName must not exceed 10 characters");
        }

        if (password.isEmpty()) {
            errors.put("password", "Password should not be Blank");
        } else if (!PASSWORD_PATTERN.matcher(password).matches()) {
            errors.put("password", "Password max 10, only digits/letters and $,_ allowed");
        }
        
        if (retypePassword.isEmpty()) {
            errors.put("retypePassword", "ReType Password can not be Blank");
        } else if (!retypePassword.equals(password)) {
            errors.put("retypePassword", "Enter correct password");
        }

        if (mobileNumber.isEmpty()) {
            errors.put("mobileNumber", "Mobile Number can not be Blank");
        } else if (!MOBILE_PATTERN.matcher(mobileNumber).matches()) {
            errors.put("mobileNumber", "Enter Valid Number (10 digits only)");
        }

        if (emailId.isEmpty()) {
            errors.put("emailId", "Email Field can not be Blank");
        } else if (!EMAIL_PATTERN.matcher(emailId).matches()) {
            errors.put("emailId", "Enter valid Email Id");
        }

        request.setAttribute("errors", errors);

        request.setAttribute("userName", userName);
        request.setAttribute("mobileNumber", mobileNumber);
        request.setAttribute("emailId", emailId);

        if (errors.isEmpty()) {

            dao.RegisterDAO dao = new dao.RegisterDAO();
            boolean saved = dao.insertRegistration(reg);

            if (saved) {
                request.setAttribute("success", "Saved to database!");
            } else {
                request.setAttribute("success", "Database insert failed.");
            }
        }

        RequestDispatcher rd = request.getRequestDispatcher("registration.jsp");
        rd.forward(request, response);
    }

    private String trim(String s) {
        return (s == null) ? "" : s.trim();
    }
}
