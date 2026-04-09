import java.util.*;

public class UsernameChecker {

    HashMap<String,Integer> users = new HashMap<>();
    HashMap<String,Integer> attempts = new HashMap<>();

    boolean checkAvailability(String username){
        attempts.put(username, attempts.getOrDefault(username,0)+1);
        return !users.containsKey(username);
    }

    List<String> suggestAlternatives(String username){
        List<String> suggestions = new ArrayList<>();
        suggestions.add(username+"1");
        suggestions.add(username+"2");
        suggestions.add(username.replace("_","."));
        return suggestions;
    }

    String getMostAttempted(){
        return Collections.max(attempts.entrySet(),
                Map.Entry.comparingByValue()).getKey();
    }

    public static void main(String[] args){
        UsernameChecker uc = new UsernameChecker();

        uc.users.put("john_doe",101);

        System.out.println(uc.checkAvailability("john_doe"));
        System.out.println(uc.checkAvailability("jane_smith"));
        System.out.println(uc.suggestAlternatives("john_doe"));
    }
}