public abstract class Vegetable {
    protected String name;
    protected double weight; // у грамах
    protected double calories; // калорій на 100г
    protected String color;
    protected boolean isFresh;
    
    public Vegetable(String name, double weight, double calories, String color, boolean isFresh) {
        if (weight <= 0) throw new IllegalArgumentException("Weight must be positive");
        if (calories < 0) throw new IllegalArgumentException("Calories cannot be negative");
        
        this.name = name;
        this.weight = weight;
        this.calories = calories;
        this.color = color;
        this.isFresh = isFresh;
    }
    
    public String getName() {
        return name;
    }
    
    public double getWeight() {
        return weight;
    }
    
    public double getCalories() {
        return calories;
    }
    
    public double getTotalCalories() {
        return (weight / 100.0) * calories;
    }
    
    public String getColor() {
        return color;
    }
    
    public boolean isFresh() {
        return isFresh;
    }
    
    public void setFresh(boolean fresh) {
        this.isFresh = fresh;
    }
    
    public abstract String getType();
    
    @Override
    public String toString() {
        return String.format("%s (%.0fg, %.1f cal/100g, %s, Fresh: %s)", 
            name, weight, calories, color, isFresh);
    }
}