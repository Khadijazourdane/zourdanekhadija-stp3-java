package tp3;
import java.util.Objects;
public class User {
    private String username;
    private String email;
    public user(String username, String email){
        this.username=username;
        this.email=email;
    }
    public String toString(){
        return "user {username= '"+this.username+"' , email= '"+this.email+"'}";
    }
}
public class Main(){
    public static void main(String[] args){
        User u1 = new User("khadija", "zourdanekhadija@gmail.com");
        System.out.println(u1);
    }

}