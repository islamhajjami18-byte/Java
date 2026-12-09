package a14_23_radar;

public class Radar {

    public float speed(int distanceMeters, int durationSeconds) {
        float km = distanceMeters / 1000f;
        float hours = durationSeconds / 3600f;
        return km / hours;
    }

    public float fine(int distanceMeters, int durationSeconds, int maxSpeed) {
        float speed = speed(distanceMeters, durationSeconds);

        if (speed < maxSpeed + 1) {
            return 0;
        } else if (speed < maxSpeed + 31) {
            return 100;
        } else if (speed < maxSpeed + 51) {
            return 300;
        } else if (speed < maxSpeed + 61) {
            return 400;
        } else if (speed < maxSpeed + 71) {
            return 500;
        } else {
            return 600;
        }
    }

    public byte points(int distanceMeters, int durationSeconds, int maxSpeed) {
        float speed = speed(distanceMeters, durationSeconds);

        if (speed < maxSpeed + 31) {
            return 0;
        } else if (speed < maxSpeed + 51) {
            return 2;
        } else if (speed < maxSpeed + 61) {
            return 4;
        } else {
            return 6;
        }
    }
}