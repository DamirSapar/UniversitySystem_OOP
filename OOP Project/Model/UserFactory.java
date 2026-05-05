public class UserFactory {

    public UserFactory() {}

    public User createUser(UserType type, String id, String password, String firstName, String lastName, String email) {
        if (type == null) return null;

        return switch (type) {
            case STUDENT -> new Student(id, password, firstName, lastName, email); 
            case TEACHER -> new Teacher(id, password, firstName, lastName, email);
            case MANAGER -> new Manager(id, password, firstName, lastName, email);
            case ADMIN   -> new Admin(id, password, firstName, lastName, email);
            default -> throw new IllegalArgumentException("Unknown user type: " + type);
        };
    }
}