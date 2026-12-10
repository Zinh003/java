package bt_oop4;

public class Main {
    public static void main(String[] args) {
        Laptop laptop = new Laptop("LT01", 80);
        Desktop desktop = new Desktop("D02", 2);

        System.out.println("Laptop - Ma: " + laptop.getAssetCode() + ", Pin: " + laptop.getBatteryPercent() + "%");
        System.out.println("Desktop - Ma: " + desktop.getAssetCode() + ", Man Hinh: " + desktop.getMonitorCount());
    }
}