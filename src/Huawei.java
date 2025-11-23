
public class Huawei extends Smartphone {
    
    public Huawei(String model) {
        super("Huawei", model);
    }
    
    @Override
    public void makeCall(String number) {
        System.out.println("Huawei: Calling " + number + " with hd audio...");
    }
    
    @Override
    public void takePhoto() {
        System.out.println("Huawei: Taking photo with Huawei camera...");
    }
    
    @Override
    public void openCamera() {
        System.out.println("Huawei: Opening Camera with AI face detection...");
    }
    
    @Override
    public void playMusic(String song) {
        System.out.println("Huawei: Playing " + song + " with loseless audio...");
    }
    
    @Override
    public void installApp(String appName) {
        System.out.println("Huawei: Installing " + appName + " from Store...");
    }
    
    @Override
    public void unlockPhone() {
        System.out.println("Huawei: Unlocking with face unlock...");
    }
    
    @Override
    public void chargeBattery() {
        batteryLevel = Math.min(100, batteryLevel + 40);
        System.out.println("Huawei: FastCharge active... Battery at " + batteryLevel + "%");
    }
    
    // Huawei-specific feature
    public void useCelia() {
        System.out.println("Hey Celia! Open the camera.");
    }
}

