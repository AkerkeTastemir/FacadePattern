// Main.java
// Client code demonstrating the Facade Pattern

public class Main {
    public static void main(String[] args) {

        // Create subsystems
        LightSystem lights = new LightSystem();
        AirConditioner air = new AirConditioner();
        MusicSystem music = new MusicSystem();
        Curtains curtains = new Curtains();

        // Create Facade
        SmartHomeFacade smartHome = new SmartHomeFacade(lights, air, music, curtains);

        // Use the facade interface
        smartHome.startMorningMode();
        smartHome.startRelaxMode();
        smartHome.shutdownHouse();
    }
}