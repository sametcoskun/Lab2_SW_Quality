import java.util.ArrayList;

public class QualityDimension {
    private String name;
    private String isoCode;
    private double weight;
    private ArrayList<Criterion> criteria;

    public QualityDimension(String name, String isoCode, double weight) {
        this.name = name;
        this.isoCode = isoCode;
        this.weight = weight;
        this.criteria = new ArrayList<Criterion>();
    }

    public String getName() {
        return name;
    }

    public String getIsoCode() {
        return isoCode;
    }

    public double getWeight() {
        return weight;
    }

    public ArrayList<Criterion> getCriteria() {
        return criteria;
    }

    public void addCriterion(Criterion criterion) {
        criteria.add(criterion);
    }

    public double calculateDimensionScore() {
        double totalWeightedScore = 0.0;
        double totalWeight = 0.0;
        int i;

        for (i = 0; i < criteria.size(); i++) {
            totalWeightedScore += criteria.get(i).calculateScore() * criteria.get(i).getWeight();
            totalWeight += criteria.get(i).getWeight();
        }

        if (totalWeight == 0) {
            return 0.0;
        }

        return Math.round((totalWeightedScore / totalWeight) * 10.0) / 10.0;
    }

    public String getQualityLabel() {
        double score = calculateDimensionScore();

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

    public double getQualityGap() {
        return Math.round((5.0 - calculateDimensionScore()) * 10.0) / 10.0;
    }

    public Criterion findCriterionByName(String criterionName) {
        int i;

        for (i = 0; i < criteria.size(); i++) {
            if (criteria.get(i).getName().equalsIgnoreCase(criterionName)) {
                return criteria.get(i);
            }
        }

        return null;
    }

    @Override
    public String toString() {
        return name + " [" + isoCode + "] (Weight: " + weight + ")";
    }
}