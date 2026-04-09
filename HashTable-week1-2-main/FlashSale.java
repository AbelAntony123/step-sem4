import java.util.*;

public class FlashSale {

    HashMap<String,Integer> stock = new HashMap<>();
    LinkedHashMap<Integer,Integer> waitingList = new LinkedHashMap<>();

    synchronized String purchaseItem(String product,int userId){

        int s = stock.getOrDefault(product,0);

        if(s>0){
            stock.put(product,s-1);
            return "Success. Remaining: "+(s-1);
        }

        waitingList.put(userId,1);
        return "Added to waiting list";
    }

    int checkStock(String product){
        return stock.getOrDefault(product,0);
    }

    public static void main(String[] args){

        FlashSale fs = new FlashSale();
        fs.stock.put("IPHONE15_256GB",100);

        System.out.println(fs.checkStock("IPHONE15_256GB"));
        System.out.println(fs.purchaseItem("IPHONE15_256GB",12345));
    }
}