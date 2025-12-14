public class LeafyVegetable extends Vegetable {
    private boolean hasStem;
    private double fiberContent;
    
    public LeafyVegetable(String name, double weight, double calories, 
                         String color, boolean isFresh, boolean hasStem, double fiberContent) {
        super(name, weight, calories, color, isFresh);
        this.hasStem = hasStem;
        this.fiberContent = fiberContent;
    }
    
    @Override
    public String getType() {
        return "Leafy Vegetable";
    }
    
    public boolean hasStem() {
        return hasStem;
    }
    
    public double getFiberContent() {
        return fiberContent;
    }
    
    @Override
    public String toString() {
        return super.toString() + String.format(", Fiber: %.1f%%", fiberContent);
    }
}