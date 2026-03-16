import java.util.ArrayList;
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        HashMap<String, ArrayList<SWSystem>> allSystems = SWSystemData.getAllSystems();
        ArrayList<SWSystem> webSystems = allSystems.get("Web");

        SWSystem shopSphere = null;
        int i;

        for (i = 0; i < webSystems.size(); i++) {
            if (webSystems.get(i).getSystemName().equalsIgnoreCase("ShopSphere")) {
                shopSphere = webSystems.get(i);
                break;
            }
        }

        if (shopSphere == null) {
            System.out.println("ShopSphere system not found.");
            return;
        }

        shopSphere.findDimensionByName("Functional Suitability")
                .findCriterionByName("Functional Completeness Ratio")
                .setMeasuredValue(94);

        shopSphere.findDimensionByName("Functional Suitability")
                .findCriterionByName("Functional Correctness Ratio")
                .setMeasuredValue(91);

        shopSphere.findDimensionByName("Reliability")
                .findCriterionByName("Availability Ratio")
                .setMeasuredValue(99.2);

        shopSphere.findDimensionByName("Reliability")
                .findCriterionByName("Defect Density")
                .setMeasuredValue(2.1);

        shopSphere.findDimensionByName("Performance Efficiency")
                .findCriterionByName("Response Time")
                .setMeasuredValue(220);

        shopSphere.findDimensionByName("Performance Efficiency")
                .findCriterionByName("CPU Utilisation Ratio")
                .setMeasuredValue(38);

        shopSphere.findDimensionByName("Maintainability")
                .findCriterionByName("Test Coverage Ratio")
                .setMeasuredValue(72);

        shopSphere.findDimensionByName("Maintainability")
                .findCriterionByName("Cyclomatic Complexity")
                .setMeasuredValue(8.5);

        shopSphere.printReport();
    }
}