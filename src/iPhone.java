public class iPhone extends Smartphone {
    
    public iPhone(String model) {
        super("Apple", model);
    }
    
    @Override
    public void makeCall(String number) {
        System.out.println("iPhone: Calling " + number + " via FaceTime Audio...");
    }
    
    @Override
    public void takePhoto() {
        System.out.println("iPhone: Taking photo with Camera App...");
    }
    
    @Override
    public void openCamera() {
        System.out.println("iPhone: Opening Camera app with Live Photos enabled...");
    }
    
    @Override
    public void playMusic(String song) {
        System.out.println("iPhone: Playing " + song + " on Spotify Music...");
    }
    
    @Override
    public void installApp(String appName) {
        System.out.println("iPhone: Installing " + appName + " from App Store...");
    }
    
    @Override
    public void unlockPhone() {
        System.out.println("iPhone: Unlocking with Face ID...");
    }
    
    @Override
    public void chargeBattery() {
        batteryLevel = Math.min(100, batteryLevel + 25);
        System.out.println("iPhone: Wireless charging... Battery at " + batteryLevel + "%");
    }
    
    // iPhone-specific method
    public void useSiri() {
        System.out.println("Hey Siri! What can you do?");
    }
}

