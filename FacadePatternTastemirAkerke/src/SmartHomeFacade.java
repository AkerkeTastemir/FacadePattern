// SmartHomeFacade.java
// Demonstrates the Facade Design Pattern
// Clean Code principles: meaningful names, short methods, single responsibility

// === Subsystem 1 ===
class LightSystem {
    public void on() {
        System.out.println("Lights turned ON 💡");
    }

    public void off() {
        System.out.println("Lights turned OFF 💡");
    }
}

// === Subsystem 2 ===
class AirConditioner {
    public void coolOn() {
        System.out.println("Air Conditioner started ❄️");
    }

    public void off() {
        System.out.println("Air Conditioner stopped ❄️");
    }
}

// === Subsystem 3 ===
class MusicSystem {
    public void playMusic() {
        System.out.println("Music is playing 🎵");
    }

    public void stopMusic() {
        System.out.println("Music stopped 🎵");
    }
}

// === Subsystem 4 ===
class Curtains {
    public void open() {
        System.out.println("Curtains opened 🌅");
    }

    public void close() {
        System.out.println("Curtains closed 🌃");
    }
}

// === Facade Class ===
public class SmartHomeFacade {

    private final LightSystem lights;
    private final AirConditioner air;
    private final MusicSystem music;
    private final Curtains curtains;

    // Constructor: connects all subsystems
    public SmartHomeFacade(LightSystem lights, AirConditioner air, MusicSystem music, Curtains curtains) {
        this.lights = lights;
        this.air = air;
        this.music = music;
        this.curtains = curtains;
    }

    // Morning mode: open curtains, lights on, AC on, music on
    public void startMorningMode() {
        System.out.println("\n🌞 Starting MORNING MODE...");
        curtains.open();
        lights.on();
        air.coolOn();
        music.playMusic();
        System.out.println("Morning mode ready!\n");
    }

    // Relax mode: dim lights, play soft music
    public void startRelaxMode() {
        System.out.println("\n🛋️ Starting RELAX MODE...");
        lights.on();
        music.playMusic();
        System.out.println("Relax mode activated!\n");
    }

    // Shutdown house: turn off everything
    public void shutdownHouse() {
        System.out.println("\n🌙 Shutting down house...");
        music.stopMusic();
        air.off();
        lights.off();
        curtains.close();
        System.out.println("House is now in sleep mode.\n");
    }
}