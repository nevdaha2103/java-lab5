public class CruciferousVegetable extends Vegetable {
    private boolean hasFlorets;
    private double vitaminCContent;
    
    public CruciferousVegetable(String name, double weight, double calories, 
                               String color, boolean isFresh, boolean hasFlorets, double vitaminCContent) {
        super(name, weight, calories, color, isFresh);
        this.hasFlorets = hasFlorets;
        this.vitaminCContent = vitaminCContent;
    }
    
    @Override
    public String getType() {
        return "Cruciferous Vegetable";
    }
    
    public boolean hasFlorets() {
        return hasFlorets;
    }
    
    public double getVitaminCContent() {
        return vitaminCContent;
    }
    
    @Override
    public String toString() {
        return super.toString() + String.format(", Vitamin C: %.1fmg", vitaminCContent);
    }
}