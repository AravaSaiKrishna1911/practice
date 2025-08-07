import java.util.*;

public class TestClass {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read components
        String[] componentsList = sc.nextLine().split(",");
        List<String> components = Arrays.asList(componentsList);

        Map<String, Integer> componentValues = new HashMap<>();
        Map<String, String> componentRelations = new HashMap<>();

        // Track dependencies
        for (int i = 0; i < components.size() - 1; i++) {
            String line = sc.nextLine();
            String[] parts = line.split(" is ");
            String component = parts[0].trim();
            String[] valueAndUnit = parts[1].trim().split(" ");
            int value = Integer.parseInt(valueAndUnit[0].trim());
            String baseUnit = valueAndUnit[1].trim();

            componentValues.put(component, value);
            componentRelations.put(component, baseUnit);
        }

        // Find the base unit: one not used on the left side
        String baseComponent = null;
        for (String comp : components) {
            if (!componentRelations.containsKey(comp)) {
                baseComponent = comp;
                break;
            }
        }

        if (baseComponent == null) {
            System.out.println("Error: Could not determine base unit.");
            return;
        }

        // Step 1: Get absolute values
        Map<String, Integer> absoluteValues = new HashMap<>();
        absoluteValues.put(baseComponent, 1);

        boolean updated;
        do {
            updated = false;
            for (Map.Entry<String, String> entry : componentRelations.entrySet()) {
                String component = entry.getKey();
                String baseUnit = entry.getValue();

                if (absoluteValues.containsKey(baseUnit) && !absoluteValues.containsKey(component)) {
                    int multiplier = componentValues.get(component);
                    absoluteValues.put(component, absoluteValues.get(baseUnit) * multiplier);
                    updated = true;
                }
            }
        } while (updated);

        // Step 2: Normalize to highest unit (max value)
        String highestComponent = null;
        int maxValue = 0;
        for (Map.Entry<String, Integer> entry : absoluteValues.entrySet()) {
            if (entry.getValue() > maxValue) {
                maxValue = entry.getValue();
                highestComponent = entry.getKey();
            }
        }

        // Step 3: Normalize all values by dividing by maxValue
        Map<String, Integer> normalized = new HashMap<>();
        for (Map.Entry<String, Integer> entry : absoluteValues.entrySet()) {
            normalized.put(entry.getKey(), maxValue / entry.getValue());
        }

        // Step 4: Sort by descending normalized values
        List<Map.Entry<String, Integer>> sorted = new ArrayList<>(normalized.entrySet());
        sorted.sort((a, b) -> Integer.compare(a.getValue(), b.getValue())); // Smaller unit at end

        // Step 5: Build output
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < sorted.size(); i++) {
            if (i > 0) result.append(" equals ");
            result.append(sorted.get(i).getValue()).append(sorted.get(i).getKey());
        }

        System.out.println(result.toString());
        sc.close();
    }
}
