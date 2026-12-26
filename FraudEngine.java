import java.util.*;

public class FraudEngine {
    private static Map<String, List<Long>> txhistory = new HashMap<>();
    private static final int max_Amount = 500000;
    private static final int window_time = 60_000;
    private static final int max_tx_window = 3;

    public static void checktx(String user, int amount){
        long now = System.currentTimeMillis();
        int riskscore = 0;
        List <String> reasons  = new ArrayList<>();

        if(amount > max_Amount){
            riskscore =+ 50;
            reasons.add("This Transactions is Shady Bro let me think before processing it. ........")
        }
        List<Long> times = txhistory.getOrDefault(user, new ArrayList<>());
        times.removeIf(t->(now-t)>window_time);
        times.add(now);
        txhistory.put(user,times);
        if(times.size()>max_tx_window){
            riskscore +=60;
            reasons.add("Chill out bro too many transactions dont make it shady atleast wait ......")
        }
    }
}