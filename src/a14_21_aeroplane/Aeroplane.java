package a14_21_aeroplane;

public class Aeroplane {
    
    public String flightTime(double distance, double speed) {
        String res = "";
        double time = (distance / speed);

		int hours = (int) time;
		int minuts = (int) ((time - hours)*60);

        res = String.format("%02d:%02d", hours, minuts);
        return res;
    }

}
