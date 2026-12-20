
package entity;

public abstract class Person {

    private String firstName;
    private String lastName;
    private String phone;

    // Default constructor
    public Person() {
        this.firstName = "";
        this.lastName = "";
        this.phone = "N/A";
    }

    // Parameterized constructor
    public Person(String firstName, String lastName, String phone) {
        setFirstName(firstName);
        setLastName(lastName);
        setPhone(phone);
    }

    // Getter for FirstName
    public String getFirstName() {
        return firstName;
    }

    // Setter for FirstName
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    // Getter for LastName
    public String getLastName() {
        return lastName;
    }

    // Setter for LastName
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    // Getter for Phone
    public String getPhone() {
        return phone;
    }

    // Setter for Phone with validation
    public void setPhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Phone number cannot be blank"
            );
        }

        this.phone = phone;
    }

    // Get full name
    public String getFullName() {
        return firstName + " " + lastName;
    }
}
