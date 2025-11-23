public class Pixel extends Smartphone {
    
    public Pixel(String model) {
        super("Google", model);
    }
    
    @Override
    public void makeCall(String number) {
        System.out.println("Pixel: Calling " + number + " with Google Voice...");
    }
    
    @Override
    public void takePhoto() {
        System.out.println("Pixel: Taking photo with ai photography...");
    }
    
    @Override
    public void openCamera() {
        System.out.println("Pixel: Opening Camera with Filter ready...");
    }
    
    @Override
    public void playMusic(String song) {
        System.out.println("Pixel: Playing " + song + " on YouTube Music...");
    }
    
    @Override
    public void installApp(String appName) {
        System.out.println("Pixel: Installing " + appName + " from Google Play Store...");
    }
    
    @Override
    public void unlockPhone() {
        System.out.println("Pixel: Unlocking with fingerprint sensor on the back...");
    }
    
    @Override
    public void chargeBattery() {
        batteryLevel = Math.min(100, batteryLevel + 22);
        System.out.println("Pixel: Fast charging... Battery at " + batteryLevel + "%");
    }
    
    // Pixel-specific feature
    public void useGoogleAssistant() {
        System.out.println("Hey Google! What's the weather like?");
    }
}

