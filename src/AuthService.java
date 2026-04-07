import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class AuthService {

    private HashMap<String, String> userDB = new HashMap<>();

    public void register(String username, String password){
        if(userDB.containsKey(username)){
            System.out.println("User Already Exist");
            return;
        }
//        else{
//            userDB.put(username, password);
//            System.out.println("Registration Successful!");
//        }
        String hashesPassword = PasswordUtil.hashPassword(password);
        userDB.put(username, hashesPassword);

        System.out.println("Registration Successful!");
    }

    public boolean login(String username, String password){
        if(!userDB.containsKey(username)){
            System.out.println("User not found");
            return false;
        }

        String hashedInputPassword = PasswordUtil.hashPassword(password);
        String storedHashedPassword = userDB.get(username);

        if(hashedInputPassword.equals(storedHashedPassword)){
            System.out.println("Login Successful!");
            return true;
        }else{
            System.out.println("Incorrect password/username");
            return false;
        }
//        return hashedInputPassword.equals(storedHashedPassword);

//        if(userDB.get(username).equals(password)){
//            System.out.println("Login Successful");
//            return true;
//        }else{
//            System.out.println("Incorrect Password!");
//            return false;
//        }
    }
}
