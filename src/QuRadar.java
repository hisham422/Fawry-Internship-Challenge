import java.util.ArrayList;
import java.util.HashMap;

public class QuRadar {
    ArrayList<Fine> fines = new ArrayList<>() ;
    HashMap<String, Integer> rulesCount = new HashMap<>();
    public void observe (Car car){
        Fine fine = new Fine();
        fine.plateNumber = car.plateNumber ;
        if(car.carType.equals("Truck") && car.speed > 60){
            fine.violations.add(new Rule("Speed of " + car.speed + " exceeded max allowed 60", 300));
            rulesCount.put("Truck Speed Rule", rulesCount.getOrDefault("Truck Speed Rule", 0) + 1);
        }
        if(car.carType.equals("Private") && car.speed > 80){
            fine.violations.add(new Rule("Speed of " + car.speed + " exceeded max allowed 80", 300));
            rulesCount.put("Private Speed Rule", rulesCount.getOrDefault("Private Speed Rule", 0) + 1);
        }
        if(!car.seatbelt){
            fine.violations.add(new Rule("Seatbelt not fastned",100));
            rulesCount.put("Seatbelt Rule", rulesCount.getOrDefault("Seatbelt Rule", 0) + 1);
        }
        if(!fine.violations.isEmpty()){
            fines.add(fine);
        }
        if(car.carType.equals("Bus") && car.speed > 70){
            fine.violations.add(new Rule("Speed of " + car.speed + " exceeded max allowed 70",300));
            rulesCount.put("Bus Speed Rule", rulesCount.getOrDefault("Bus Speed Rule",0)+1);

        }

    }

    public void getAllPossibleFines() {
        for (Fine fine : fines) {
            System.out.println("Traffic for car " + fine.plateNumber);
            System.out.println("Total amount: " + fine.getTotal() + " EGP");
            System.out.println("Violations:");
            for (Rule rule : fine.violations) {
                System.out.println("- " + rule.message + " : " + rule.fee + " EGP");
            }
            System.out.println();
        }
    }
    public void getViolatedRulesCount() {
        System.out.println("Violated Rules:");
        for (String rule : rulesCount.keySet()) {
            System.out.println(rule + " : " + rulesCount.get(rule));
        }
    }
}



