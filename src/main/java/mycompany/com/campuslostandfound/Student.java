package campuslostfound;

public final class Student extends User {
    public Student(String id, String name, String contact) {
        super(id, name, contact);
    }

    @Override
    public String getDescription() {
        return "Student " + getName() + " (" + getId() + ")";
    }
}
