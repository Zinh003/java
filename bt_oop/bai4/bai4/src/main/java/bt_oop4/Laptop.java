package bt_oop4;

public class Laptop extends Computer {
    private final int batteryPercent;
    
    public Laptop(String assetCode, int batteryPercent) {
        super(assetCode);
        this.batteryPercent = batteryPercent;
    }

    public int getBatteryPercent() {
        return batteryPercent;
    }

}
