import java.io.Serializable;

public class User extends Person implements Serializable{

    private int membershipNumber;
    private userType userRole;

    public User(String fName, String lName, int id, int membershipNum, userType userRole){
        super(fName, lName, id);
        this.membershipNumber = membershipNum;
        this.userRole = userRole;
    }

// setters
    public void userRoleSetter(userType UR){
        this.userRole = UR;
    }
    public void studentNumberSetter(int memNum){
        this.membershipNumber = memNum;
    }
// getters
    public userType UserRoleGetter(){
        return userRole;
    }
    public int studentNumberGetter(){
        return membershipNumber;
    }

    @Override
    public void userInfo(){
        System.out.println("User ID : " + IdGetter());
        System.out.println("First Name : " + fNameGetter());
        System.out.println("Last Name : " + lNameGetter());
        System.out.println("User Role : " + userRole);
        System.out.println("Membership Number : " + membershipNumber);
    }
}
