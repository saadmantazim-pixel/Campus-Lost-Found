package campuslostfound;

public final class Staff extends User {
    public Staff(String id, String name, String contact) {
        super(id, name, contact);
    }

    @Override
    public String getDescription() {
        return "Staff " + getName() + " (" + getId() + ")";
    }
}
