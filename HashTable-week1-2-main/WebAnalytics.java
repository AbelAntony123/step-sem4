import java.util.*;

public class WebAnalytics {

    HashMap<String,Integer> pageViews = new HashMap<>();
    HashMap<String,Set<String>> uniqueVisitors = new HashMap<>();
    HashMap<String,Integer> sourceCount = new HashMap<>();

    void processEvent(String url,String userId,String source){

        pageViews.put(url,pageViews.getOrDefault(url,0)+1);

        uniqueVisitors.computeIfAbsent(url,k->new HashSet<>()).add(userId);

        sourceCount.put(source,sourceCount.getOrDefault(source,0)+1);
    }

    void showDashboard(){

        System.out.println("Page Views: "+pageViews);
        System.out.println("Sources: "+sourceCount);
    }

    public static void main(String[] args){

        WebAnalytics wa = new WebAnalytics();

        wa.processEvent("/news","user1","google");
        wa.processEvent("/news","user2","facebook");

        wa.showDashboard();
    }
}