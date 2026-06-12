@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    protected void doPost(
    HttpServletRequest request,
    HttpServletResponse response) {

        String name =
        request.getParameter("name");

        String email =
        request.getParameter("email");

        String password =
        request.getParameter("password");

        String phone =
        request.getParameter("phone");

        User user = new User();

        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);
        user.setPhone(phone);

        UserDAO dao = new UserDAO();

        if(dao.register(user)) {

            response.sendRedirect("login.jsp");

        } else {

            response.sendRedirect("register.jsp");
        }
    }
}
