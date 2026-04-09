import java.util.*;

class DNSEntry{
    String ip;
    long expiry;

    DNSEntry(String ip,long ttl){
        this.ip = ip;
        this.expiry = System.currentTimeMillis()+ttl;
    }
}

public class DNSCache {

    HashMap<String,DNSEntry> cache = new HashMap<>();

    String resolve(String domain){

        DNSEntry entry = cache.get(domain);

        if(entry!=null && System.currentTimeMillis()<entry.expiry){
            return "Cache HIT → "+entry.ip;
        }

        String newIp = "172.217.14."+new Random().nextInt(255);

        cache.put(domain,new DNSEntry(newIp,5000));

        return "Cache MISS → "+newIp;
    }

    public static void main(String[] args){

        DNSCache dns = new DNSCache();

        System.out.println(dns.resolve("google.com"));
        System.out.println(dns.resolve("google.com"));
    }
}