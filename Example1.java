public class Example1 {
    public static void main(String[] args) {
        //creating nissan supra
        Car nissanSupra = new Car ();
        nissanSupra.color = "black";
        nissanSupra.engineSize = 2.4;
        nissanSupra.gear = "Mechanic";
        
        nissanSupra.moveForward();
        //creating bugatti tourbillon 
        Car bugattiTourbillon = new Car ();
        bugattiTourbillon.color = "Light gray";
        bugattiTourbillon.engineSize = 8.3;
        bugattiTourbillon.gear = "Automatic";

        bugattiTourbillon.changeDirection();
    }
}
