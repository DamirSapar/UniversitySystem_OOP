import java.io.*;
import java.util.*;

public class UserDecorator extends User {

    protected User decoratedUser;

    public UserDecorator() {
    }

    public UserDecorator(User decoratedUser) {
        this.decoratedUser = decoratedUser;
    }

    @Override
    public String getId() { return decoratedUser.getId(); }

    @Override
    public String getPassword() { return decoratedUser.getPassword(); }

    @Override
    public String getUsername() { return decoratedUser.getUsername(); }

    @Override
    public String getEmail() { return decoratedUser.getEmail(); }

    @Override
    public void update(String message) { decoratedUser.update(message); }

    @Override
    public void viewNotifications() { decoratedUser.viewNotifications(); }

    @Override
    public void logout() { decoratedUser.logout(); }

    @Override
    public boolean login(String id, String password) { return decoratedUser.login(id, password); }

    @Override
    public void showMenu() { decoratedUser.showMenu(); }

    @Override
    public String getRoleInfo() { return decoratedUser.getRoleInfo(); }

    @Override
    public String toString() { return decoratedUser.toString(); }
}
