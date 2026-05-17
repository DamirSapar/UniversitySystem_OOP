package research;
import java.io.*;
import java.util.*;

import users.User;

public class UserDecorator extends User {
    private static final long serialVersionUID = 1L;
    protected User decoratedUser;

    public UserDecorator() {}

    public UserDecorator(User decoratedUser) {
        this.decoratedUser = decoratedUser;
    }

    public User getDecoratedUser() { return decoratedUser; }

    @Override public String getId() { return decoratedUser.getId(); }
    @Override public String getPassword() { return decoratedUser.getPassword(); }
    @Override public String getFirstName() { return decoratedUser.getFirstName(); }
    @Override public String getLastName() { return decoratedUser.getLastName(); }
    @Override public String getUsername() { return decoratedUser.getUsername(); }
    @Override public String getEmail() { return decoratedUser.getEmail(); }
    @Override public void setPassword(String password) { decoratedUser.setPassword(password); }
    @Override public void setFirstName(String firstName) { decoratedUser.setFirstName(firstName); }
    @Override public void setLastName(String lastName) { decoratedUser.setLastName(lastName); }
    @Override public void setEmail(String email) { decoratedUser.setEmail(email); }
    @Override public void update(String message) { decoratedUser.update(message); }
    @Override public void viewNotifications() { decoratedUser.viewNotifications(); }
    @Override public void logout() { decoratedUser.logout(); }
    @Override public boolean login(String id, String password) { return decoratedUser.login(id, password); }
    @Override public void showMenu() { decoratedUser.showMenu(); }
    @Override public String getRoleInfo() { return decoratedUser.getRoleInfo(); }
    @Override public String toString() { return decoratedUser.toString(); }
}
