Backend skeleton fixes for UniversitySystem_OOP

How to compile:
  cd "OOP Project"
  javac -d out Main.java Model/*.java

How to run:
  java -cp out Main

Demo accounts:
  admin / admin123
  s1    / 123
  t1    / 123
  m1    / 123

Implemented design patterns:
1. Singleton: UniversityDatabase, NewsManager
2. Factory: UserFactory creates Student, Teacher, Manager, Admin, ResearcherDecorator
3. Decorator: UserDecorator, ResearcherDecorator
4. Strategy: Comparator interface + CitationComparator, DateComparator, LengthComparator
5. Observer: NewsManager subscribes/unsubscribes User observers and notifies them about News
6. State: CourseState + RegistrationOpenState, RegistrationClosedState, CourseStartedState

Main backend features:
- User authentication and logs
- Admin CRUD for users
- Student course registration with 21-credit limit
- Teacher mark assignment
- Transcript and GPA calculation
- Course registration states
- News publishing and notifications
- Research papers, projects, H-index and paper sorting strategies
- Custom exceptions: NotAResearcherException, LowHIndexException
- Serialization: save/load via university_data.ser
