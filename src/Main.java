public class Main {
    
    public static void main(String[] args) {
        
        System.out.println("[Smartphone Interface Lab Demo]\n");
        
        // Create different smartphone objects
        iPhone iphone = new iPhone("iPhone SE3");
        Samsung samsung = new Samsung("Galaxy S24 Ultra");
        Huawei huawei = new Huawei("Mate 60");
        Pixel pixel = new Pixel("Pixel 8");
        OnePlus onePlus = new OnePlus("OnePlus 10");
        
        // Array to hold all smartphones
        Smartphone[] phones = {iphone, samsung, huawei, pixel, onePlus};
        
        // Display info for each phone
        for (Smartphone phone : phones) {
            System.out.println("Phone: " + phone.getBrand() + " " + phone.getModel());
            System.out.println("Battery: " + phone.getBatteryLevel() + "%");
            
            // Test
            phone.unlockPhone();
            phone.makeCall("33123412");
            phone.sendMessage("Ali", "Hey, I'll be there soon!");
            phone.takePhoto();
            phone.openCamera();
            phone.playMusic("My Song");
            phone.connectToWifi("bibf-wifi");
            phone.installApp("Instagram");
            phone.chargeBattery();
            
            System.out.println();
        }
        
        // Show unique features of each phone
        System.out.println("[Unique Features Demo]\n");
        
        System.out.println("iPhone Features:");
        iphone.useSiri();
        System.out.println();
        
        System.out.println("Samsung Features:");
        samsung.useBixby();
        System.out.println();
        
        System.out.println("Huawei Features:");
        huawei.useCelia();
        System.out.println();
        
        System.out.println("Pixel Features:");
        pixel.useGoogleAssistant();
        System.out.println();
        
        System.out.println("OnePlus Features:");
        onePlus.enableGamingMode();
        System.out.println();
        
        // method overriding with unlockPhone
        System.out.println("[Method Overriding Example]\n");
        System.out.println("Each phone unlocks differently:");
        System.out.println();
        
        for (Smartphone phone : phones) {
            System.out.print(phone.getBrand() + ": ");
            phone.unlockPhone();
        }
    }
}

