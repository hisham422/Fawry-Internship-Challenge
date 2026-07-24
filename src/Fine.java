import java.util.ArrayList;

public class Fine {
    String plateNumber ;
    ArrayList<Rule> violations = new ArrayList<>() ;
    public int getTotal(){
        int total = 0 ;
        for (Rule rule : violations){
            total += rule.fee ;
        }
        return total ;
    }
}
