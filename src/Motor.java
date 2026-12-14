public class Motor {
    private double speed;

    public void setSpeed(double speed) {
        this.speed = Math.max(-1.0, Math.min(1.0, speed));
    }

    public double getSpeed() {
        return speed;
    }

    public void stop() {
        setSpeed(0.0);
    }
}
