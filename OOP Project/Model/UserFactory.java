import java.io.Serializable;

public class UserFactory implements Serializable {
    private static final long serialVersionUID = 1L;
    public UserFactory() {}

    public User createUser(UserType type, String id, String password, String firstName, String lastName, String email) {
        if (type == null) return null;
        switch (type) {
            case STUDENT:
                return new Student(id, password, firstName, lastName, email);
            case TEACHER:
                return new Teacher(id, password, firstName, lastName, email);
            case MANAGER:
                return new Manager(id, password, firstName, lastName, email);
            case ADMIN:
                return new Admin(id, password, firstName, lastName, email);
            case RESEARCHER_EMPLOYEE:
                ResearcherDecorator researcher = new ResearcherDecorator(new Teacher(id, password, firstName, lastName, email));
                UniversityDatabase.getInstance().addResearcher(researcher);
                return researcher;
            default:
                throw new IllegalArgumentException("Unknown user type: " + type);
        }
    }
}
