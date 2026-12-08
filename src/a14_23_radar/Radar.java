package a14_23_radar;

public class Radar {

    public float speed(int distanceMeters, int durationSeconds) {
        float km = distanceMeters / 1000f;
        float hours = durationSeconds / 3600f;
        return km / hours;
    }

    public float fine(int distanceMeters, int durationSeconds, int maxSpeed) {
        float excess = speed(distanceMeters, durationSeconds) - maxSpeed;

        if (excess < 1) return 0f;
        if (excess < 31) return 100f;
        if (excess < 51) return 300f;
        if (excess < 61) return 400f;
        if (excess < 71) return 500f;
        return 600f;
    }

    public byte points(int distanceMeters, int durationSeconds, int maxSpeed) {
        float excess = speed(distanceMeters, durationSeconds) - maxSpeed;

        if (excess < 31) return 0;
        if (excess < 51) return 2;
        if (excess < 61) return 4;
        return 6;
    }
}