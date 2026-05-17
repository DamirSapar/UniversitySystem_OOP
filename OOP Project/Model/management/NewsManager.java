package management;
import java.io.Serializable;
import java.util.*;

import users.User;

public class NewsManager implements Serializable {
    private static final long serialVersionUID = 1L;
    private static NewsManager instance;

    private List<User> observers = new ArrayList<>();
    private List<News> newsList = new ArrayList<>();

    private NewsManager() {}

    public static synchronized NewsManager getInstance() {
        if (instance == null) instance = new NewsManager();
        return instance;
    }

    public void subscribe(User user) {
        if (user != null && !observers.contains(user)) observers.add(user);
    }

    public void unsubscribe(User user) {
        observers.remove(user);
    }

    public void addNews(News news) {
        if (news == null) return;
        newsList.add(news);
        notifyObservers(news);
        UniversityDatabase.getInstance().addLog("News published: " + news.getTitle());
    }

    private void notifyObservers(News news) {
        for (User user : observers) user.update("New news: [" + news.getTopic() + "] " + news.getTitle());
    }

    public List<News> getNewsList() { return newsList; }
    public List<User> getObservers() { return observers; }
}
