// Interface for smartphone functionality
public interface Smartphones {
    
    // Basic communication methods
    void makeCall(String number);
    
    void sendMessage(String recipient, String message);
    
    // Media and camera features
    void takePhoto();
    
    void openCamera();
    
    void playMusic(String song);
    
    // Connectivity and apps
    void connectToWifi(String networkName);
    
    void installApp(String appName);
    
    // Common smartphone behaviors
    void unlockPhone();
    
    void chargeBattery();
}

