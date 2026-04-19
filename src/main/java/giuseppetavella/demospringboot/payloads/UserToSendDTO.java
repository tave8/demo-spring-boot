package giuseppetavella.demospringboot.payloads;

public class UserToSendDTO {
    
    private String firstName;
    private String lastName;
    
    public UserToSendDTO(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }
}
