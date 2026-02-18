package dealership;

public class Owner {
    private String name;
    private String contactNumber;

    public Owner(String name, String contactNumber) {
        this.name = name;
        this.contactNumber = contactNumber;
    }

    public String getName() {
        return name;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    @Override
    public String toString() {
        return "Owner: " + name + ", Contact: " + contactNumber;
    }
}
