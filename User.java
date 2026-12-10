// CLASS: User (parent class)
// SYSTEM FLOW: Customer and Staff both inherit from this class.
// It holds what they share (userName) and requires each of them
// to show its own menu through displayMenu().
public abstract class User {

    private String userName;

    public User(String userName) {
        this.userName = userName;
    }

    // Setter methods.

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserName() {
        return userName;
    }

    // Requires both Customer and Staff provide their own implementations.
    // Additionally, abstract method is used to make sure that the concrete class
    // implements it. For example, the Customer and Employee has different version
    // of the method.
    public abstract void displayMenu();

}