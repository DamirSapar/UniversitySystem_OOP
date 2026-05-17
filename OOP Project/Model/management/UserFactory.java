package management;
import java.io.Serializable;

import research.ResearcherDecorator;
import users.Admin;
import users.Student;
import users.Teacher;
import users.User;
import utils.ManagerType;
import utils.TeacherTitle;
import utils.UserType;

/**
 * Implements the Factory Method pattern to centralize User creation.
 * Handles the instantiation of various user types: Student, Teacher, Manager, and Admin.
 * Automatically wraps specific users (like Professors) into ResearcherDecorators.
 */

public class UserFactory implements Serializable {
    private static final long serialVersionUID = 1L;
    
    public UserFactory() {}

    public User createUser(UserType type, String id, String password, String firstName, String lastName, String email) {
        if (type == null) return null;
        
        User newUser = null;

        switch (type) {
            case STUDENT:
                newUser = new Student(id, password, firstName, lastName, email);
                break;
            case TEACHER:
                newUser = new Teacher(id, password, firstName, lastName, email, TeacherTitle.TUTOR);
                break;
            case MANAGER:
                newUser = new Manager(id, password, firstName, lastName, email, ManagerType.OR);
                break;
            case ADMIN:
                newUser = new Admin(id, password, firstName, lastName, email);
                break;
            case RESEARCHER_EMPLOYEE:
                Teacher baseTeacher = new Teacher(id, password, firstName, lastName, email, TeacherTitle.LECTOR);
                newUser = new ResearcherDecorator(baseTeacher);
                break;
            default:
                throw new IllegalArgumentException("Unknown user type: " + type);
        }

        if (newUser instanceof Teacher) {
            if (((Teacher) newUser).getTitle() == TeacherTitle.PROFESSOR) {
                newUser = new ResearcherDecorator(newUser);
            }
        }

        return newUser;
    }
}