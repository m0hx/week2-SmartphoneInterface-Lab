public class Smartphone implements Smartphones {
    
    protected String brand;
    protected String model;
    protected int batteryLevel;
    
    // Constructor
    public Smartphone(String brand, String model) {
        this.brand = brand;
        this.model = model;
        this.batteryLevel = 50; // starting at 50%
    }
    
    // Communication methods
    @Override
    public void makeCall(String number) {
        System.out.println("Calling " + number + "...");
    }
    
    @Override
    public void sendMessage(String recipient, String message) {
        System.out.println("Sending message to " + recipient + ": " + message);
    }
    
    // Camera and media
    @Override
    public void takePhoto() {
        System.out.println("Taking a photo...");
    }
    
    @Override
    public void openCamera() {
        System.out.println("Opening camera app...");
    }
    
    @Override
    public void playMusic(String song) {
        System.out.println("Now playing: " + song);
    }
    
    // Connectivity
    @Override
    public void connectToWifi(String networkName) {
        System.out.println("Connecting to WiFi network: " + networkName);
    }
    
    @Override
    public void installApp(String appName) {
        System.out.println("Installing " + appName + "...");
    }
    
    // Common behaviors
    @Override
    public void unlockPhone() {
        System.out.println("Unlocking phone...");
    }
    
    @Override
    public void chargeBattery() {
        batteryLevel = Math.min(100, batteryLevel + 20);
        System.out.println("Charging... Battery now at " + batteryLevel + "%");
    }
    
    // Getter methods
    public String getBrand() {
        return brand;
    }
    
    public String getModel() {
        return model;
    }
    
    public int getBatteryLevel() {
        return batteryLevel;
    }
}

