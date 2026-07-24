public class Main {

    public static void main(String[] args) {

        QuRadar radar = new QuRadar();

        Car car = new Car("ABC1234","24/7/2026","Private",94,false);



        radar.observe(car);

        radar.getAllPossibleFines();
        radar.getViolatedRulesCount();

    }
}
