public class TrafficLightDemo {
    public static void main(String[] args) {
        TrafficLightSimulator simulator = new TrafficLightSimulator();

        System.out.println("=== TRAFFIC LIGHT SIMULATION ===\n");

        // Simulate 10 light changes
        for (int i = 1; i <= 10; i++) {
            System.out.println("Cycle " + i + ":");
            System.out.println(simulator.toString());
            System.out.println();

            try {
                Thread.sleep(1000); // 1 second delay
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            simulator.changeColor();
        }

        System.out.println("Simulation completed!");
    }
}
