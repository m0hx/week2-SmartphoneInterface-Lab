public class OnePlus extends Smartphone {
    
    public OnePlus(String model) {
        super("OnePlus", model);
    }
    
    @Override
    public void makeCall(String number) {
        System.out.println("OnePlus: Calling " + number + " with HD Voice...");
    }
    
    @Override
    public void takePhoto() {
        System.out.println("OnePlus: Taking photo with front camera...");
    }
    
    @Override
    public void openCamera() {
        System.out.println("OnePlus: Opening Camera with filters...");
    }
    
    @Override
    public void playMusic(String song) {
        System.out.println("OnePlus: Playing " + song + " with Dolby Atmos...");
    }
    
    @Override
    public void installApp(String appName) {
        System.out.println("OnePlus: Installing " + appName + " from Google Play...");
    }
    
    @Override
    public void unlockPhone() {
        System.out.println("OnePlus: Unlocking with fingerprint scanner...");
    }
    
    @Override
    public void chargeBattery() {
        batteryLevel = Math.min(100, batteryLevel + 50);
        System.out.println("OnePlus: Fast Charge active! Battery at " + batteryLevel + "%");
    }
    
    // OnePlus-specific feature
    public void enableGamingMode() {
        System.out.println("Game mode activated - maximum performance!");
    }
}

