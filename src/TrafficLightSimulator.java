enum TrafficLight {
    RED,
    YELLOW,
    GREEN
}

// Simulation class containing the logic
class TrafficLightSimulator {
    private TrafficLight currentLight;

    // Constructor initializes with RED light
    public TrafficLightSimulator() {
        this.currentLight = TrafficLight.RED;
    }

    // Method to change the color based on current state
    public void changeColor() {
        switch (currentLight) {
            case RED:
                currentLight = TrafficLight.GREEN;
                break;
            case GREEN:
                currentLight = TrafficLight.YELLOW;
                break;
            case YELLOW:
                currentLight = TrafficLight.RED;
                break;
        }
    }

    // Overridden toString()
    @Override
    public String toString() {
        String lightBar = "";

        switch (currentLight) {
            case RED:
                lightBar = "RED LIGHT";
                break;
            case YELLOW:
                lightBar = "YELLOW LIGHT";
                break;
            case GREEN:
                lightBar = "GREEN LIGHT";
                break;
        }

        return  "╔═══════════════════════════════╗\n" +
                "║   TRAFFIC LIGHT STATUS        ║\n" +
                "║                               ║\n" +
                "║   " + lightBar + "       ║\n" +
                "║                               ║\n" +
                "╚═══════════════════════════════╝";
    }
    public TrafficLight getCurrentLight() {
        return currentLight;
    }
}

