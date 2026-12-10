package bt_oop4;

public class Desktop extends Computer {

    private final int monitorCount;

    public Desktop(String assetCode, int monitorCount) {
        super(assetCode);
        this.monitorCount = monitorCount;
    }

    public int getMonitorCount() {
        return monitorCount;
    }

}
