import java.util.*;

public class AutoComplete {

    HashMap<String,Integer> queries = new HashMap<>();

    void addQuery(String q){

        queries.put(q,queries.getOrDefault(q,0)+1);
    }

    List<String> search(String prefix){

        List<String> res = new ArrayList<>();

        for(String q:queries.keySet())
            if(q.startsWith(prefix))
                res.add(q);

        return res;
    }

    public static void main(String[] args){

        AutoComplete ac = new AutoComplete();

        ac.addQuery("java tutorial");
        ac.addQuery("javascript");

        System.out.println(ac.search("jav"));
    }
}