package porsche.service;

import java.sql.SQLException;
import java.util.List;

import porsche.dao.UserDAO;
import porsche.model.User;

public class LoginService {

    private final UserDAO userDAO;

    public LoginService() {
        this.userDAO = new UserDAO();
    }

    public User login(String loginId, String password) throws SQLException {
        if (isBlank(loginId) || isBlank(password)) {
            return null;
        }

        return userDAO.findByLoginIdAndPassword(loginId.trim(), password.trim());
    }

    public List<User> getSampleLoginUsers() throws SQLException {
        return userDAO.findSampleLoginUsers();
    }

    public boolean isAdmin(User user) {
        return user != null && "ADMIN".equals(user.getRole());
    }

    public boolean isSalesman(User user) {
        return user != null && "SALESMAN".equals(user.getRole());
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
