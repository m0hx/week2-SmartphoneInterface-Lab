public class Samsung extends Smartphone {
    
    public Samsung(String model) {
        super("Samsung", model);
    }
    
    @Override
    public void makeCall(String number) {
        System.out.println("Samsung: Calling " + number + " with WifiHD Voice...");
    }
    
    @Override
    public void takePhoto() {
        System.out.println("Samsung: Taking photo with camera...");
    }
    
    @Override
    public void openCamera() {
        System.out.println("Samsung: Opening Camera with Pro mode...");
    }
    
    @Override
    public void playMusic(String song) {
        System.out.println("Samsung: Playing " + song + " on Spotify...");
    }
    
    @Override
    public void installApp(String appName) {
        System.out.println("Samsung: Installing " + appName + " from Galaxy Store...");
    }
    
    @Override
    public void unlockPhone() {
        System.out.println("Samsung: Unlocking with fingerprint scanner...");
    }
    
    @Override
    public void chargeBattery() {
        batteryLevel = Math.min(100, batteryLevel + 30);
        System.out.println("Samsung: Super fast charging... Battery at " + batteryLevel + "%");
    }
    
    // Samsung-specific feature
    public void useBixby() {
        System.out.println("Hi Bixby! Show me the weather.");
    }
}

