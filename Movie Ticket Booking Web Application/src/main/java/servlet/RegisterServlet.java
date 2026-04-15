package servlet;

import java.io.IOException;

import dao.UserDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.User;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		String name = req.getParameter("name");
		String email = req.getParameter("email");
		String password = req.getParameter("password");

		User user = new User();
		user.setName(name);
		user.setEmail(email);
		user.setPassword(password);

		UserDAO dao = new UserDAO();
		boolean status = dao.registerUser(user);

		if (status) {

			res.sendRedirect("jsp/login.jsp");
		} else {

			res.getWriter().println("Registration Failed");
		}
	}
}