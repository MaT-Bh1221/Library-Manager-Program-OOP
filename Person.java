import java.io.Serializable;

public abstract class Person implements Serializable{
    private String firstName;
    private String lastName;
    private int id;

    public Person(String fName, String lName, int id){
        this.firstName = fName;
        this.lastName = lName;
        this.id = id;
    }

// setters
    public void fNameSetter(String fName){
        this.firstName = fName;
    }
    public void lNameSetter(String lName){
        this.firstName = lName;
    }
// getters
    public String fNameGetter(){
        return firstName;
    }
    public String lNameGetter(){
        return lastName;
    }
    public int IdGetter(){
        return id;
    }

    abstract public void userInfo();
}
