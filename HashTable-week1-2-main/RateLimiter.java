import java.util.*;

class TokenBucket{
    int tokens;
    long lastRefill;

    TokenBucket(int max){
        tokens=max;
        lastRefill=System.currentTimeMillis();
    }
}

public class RateLimiter {

    HashMap<String,TokenBucket> clients = new HashMap<>();

    boolean check(String client){

        clients.putIfAbsent(client,new TokenBucket(1000));

        TokenBucket tb = clients.get(client);

        if(tb.tokens>0){
            tb.tokens--;
            return true;
        }

        return false;
    }

    public static void main(String[] args){

        RateLimiter rl = new RateLimiter();

        System.out.println(rl.check("abc123"));
    }
}