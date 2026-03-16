import java.util.ArrayList;

public class SWSystem {
    private String systemName;
    private String category;
    private String version;
    private ArrayList<QualityDimension> dimensions;

    public SWSystem(String systemName, String category, String version) {
        this.systemName = systemName;
        this.category = category;
        this.version = version;
        this.dimensions = new ArrayList<QualityDimension>();
    }

    public String getSystemName() {
        return systemName;
    }

    public String getCategory() {
        return category;
    }

    public String getVersion() {
        return version;
    }

    public ArrayList<QualityDimension> getDimensions() {
        return dimensions;
    }

    public void addDimension(QualityDimension dimension) {
        dimensions.add(dimension);
    }

    public QualityDimension findDimensionByName(String dimensionName) {
        int i;

        for (i = 0; i < dimensions.size(); i++) {
            if (dimensions.get(i).getName().equalsIgnoreCase(dimensionName)) {
                return dimensions.get(i);
            }
        }

        return null;
    }

    public double calculateOverallScore() {
        double totalWeightedScore = 0.0;
        double totalWeight = 0.0;
        int i;

        for (i = 0; i < dimensions.size(); i++) {
            totalWeightedScore += dimensions.get(i).calculateDimensionScore() * dimensions.get(i).getWeight();
            totalWeight += dimensions.get(i).getWeight();
        }

        if (totalWeight == 0) {
            return 0.0;
        }

        return Math.round((totalWeightedScore / totalWeight) * 10.0) / 10.0;
    }

    public String getOverallQualityLabel() {
        double score = calculateOverallScore();

        if (score >= 4.5) {
            return "Excellent Quality";
        } else if (score >= 3.5) {
            return "Good Quality";
        } else if (score >= 2.5) {
            return "Needs Improvement";
        } else {
            return "Poor Quality";
        }
    }

    public QualityDimension findWeakestDimension() {
        if (dimensions.size() == 0) {
            return null;
        }

        QualityDimension weakest = dimensions.get(0);
        int i;

        for (i = 1; i < dimensions.size(); i++) {
            if (dimensions.get(i).calculateDimensionScore() < weakest.calculateDimensionScore()) {
                weakest = dimensions.get(i);
            }
        }

        return weakest;
    }

    public void printReport() {
        int i, j;
        QualityDimension dimension;
        Criterion criterion;
        QualityDimension weakest;

        System.out.println("========================================");
        System.out.println("SOFTWARE QUALITY EVALUATION REPORT (ISO/IEC 25010)");
        System.out.println("System: " + systemName + " v" + version + " (" + category + ")");
        System.out.println("========================================");

        for (i = 0; i < dimensions.size(); i++) {
            dimension = dimensions.get(i);

            System.out.println("--- " + dimension.getName() + " [" + dimension.getIsoCode() +
                    "] (Weight: " + (int)dimension.getWeight() + ") ---");

            for (j = 0; j < dimension.getCriteria().size(); j++) {
                criterion = dimension.getCriteria().get(j);

                System.out.println(criterion.getName() + ": " +
                        criterion.getMeasuredValue() + " " +
                        criterion.getUnit() + " -> Score: " +
                        criterion.calculateScore() + " (" +
                        (criterion.getDirection().equalsIgnoreCase("higher")
                                ? "Higher is better"
                                : "Lower is better") + ")");
            }

            System.out.println(">> Dimension Score: " + dimension.calculateDimensionScore() +
                    "/5 [" + dimension.getQualityLabel() + "]");
        }

        System.out.println("========================================");
        System.out.println("OVERALL QUALITY SCORE: " + calculateOverallScore() +
                "/5 [" + getOverallQualityLabel() + "]");
        System.out.println("========================================");

        weakest = findWeakestDimension();

        if (weakest != null) {
            System.out.println("GAP ANALYSIS (ISO/IEC 25010)");
            System.out.println("========================================");
            System.out.println("Weakest Characteristic : " + weakest.getName() +
                    " [" + weakest.getIsoCode() + "]");
            System.out.println("Score: " + weakest.calculateDimensionScore() +
                    "/5 | Gap: " + weakest.getQualityGap());
            System.out.println("Level: " + weakest.getQualityLabel());
            System.out.println(">> This characteristic requires the most improvement.");
            System.out.println("========================================");
        }
    }
}