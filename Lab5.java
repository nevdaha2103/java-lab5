import java.util.List;

public class Lab5 {
    
    public static void main(String[] args) {
        try {
            System.out.println("=== LABORATORY WORK #5 ===");
            System.out.println("Topic: Inheritance and Polymorphism");
            System.out.println("Variant: C13 = 3 - Vegetable Hierarchy");
            System.out.println("====================================\n");
            
            // Створюємо салат
            Salad summerSalad = new Salad("Summer Fresh Salad");
            
            // Додаємо заправки
            summerSalad.addDressing("Olive Oil");
            summerSalad.addDressing("Lemon Juice");
            summerSalad.addDressing("Salt");
            summerSalad.addDressing("Pepper");
            
            // Створюємо та додаємо овочі різних типів
            // Листкові овочі
            summerSalad.addVegetable(new LeafyVegetable("Lettuce", 100, 15, "Green", true, true, 2.5));
            summerSalad.addVegetable(new LeafyVegetable("Spinach", 80, 23, "Dark Green", true, false, 3.2));
            summerSalad.addVegetable(new LeafyVegetable("Arugula", 50, 25, "Green", false, true, 2.8));
            
            // Коренеплоди
            summerSalad.addVegetable(new RootVegetable("Carrot", 120, 41, "Orange", true, 5.2, true));
            summerSalad.addVegetable(new RootVegetable("Radish", 60, 16, "Red", true, 2.1, true));
            summerSalad.addVegetable(new RootVegetable("Beetroot", 150, 43, "Purple", true, 8.7, false));
            
            // Плодові овочі
            summerSalad.addVegetable(new FruitVegetable("Tomato", 200, 18, "Red", true, 50, true));
            summerSalad.addVegetable(new FruitVegetable("Cucumber", 180, 15, "Green", true, 100, true));
            summerSalad.addVegetable(new FruitVegetable("Bell Pepper", 150, 31, "Yellow", true, 120, true));
            
            // Хрестоцвіті овочі
            summerSalad.addVegetable(new CruciferousVegetable("Broccoli", 200, 34, "Green", true, true, 89.2));
            summerSalad.addVegetable(new CruciferousVegetable("Cauliflower", 180, 25, "White", true, true, 48.2));
            
            // 1. Виводимо інформацію про салат
            System.out.println("1. SALAD INFORMATION:");
            summerSalad.printSaladInfo();
            
            // 2. Сортуємо овочі за калорійністю (за зростанням)
            System.out.println("2. SORTING VEGETABLES BY CALORIES (ASCENDING):");
            summerSalad.sortByCalories(true);
            summerSalad.printSaladInfo();
            
            // 3. Сортуємо овочі за вагою (за спаданням)
            System.out.println("3. SORTING VEGETABLES BY WEIGHT (DESCENDING):");
            summerSalad.sortByWeight(false);
            summerSalad.printSaladInfo();
            
            // 4. Сортуємо овочі за свіжістю
            System.out.println("4. SORTING VEGETABLES BY FRESHNESS:");
            summerSalad.sortByFreshness();
            summerSalad.printSaladInfo();
            
            // 5. Знаходимо овочі у діапазоні калорійності
            System.out.println("5. FINDING VEGETABLES IN CALORIE RANGE (20-40 cal/100g):");
            double minCal = 20;
            double maxCal = 40;
            List<Vegetable> vegetablesInRange = summerSalad.findVegetablesByCalorieRange(minCal, maxCal);
            
            if (vegetablesInRange.isEmpty()) {
                System.out.println("No vegetables found in range " + minCal + "-" + maxCal + " cal/100g");
            } else {
                System.out.println("Found " + vegetablesInRange.size() + " vegetables:");
                for (Vegetable veg : vegetablesInRange) {
                    System.out.println("  - " + veg.getName() + " (" + veg.getCalories() + " cal/100g)");
                }
            }
            
            // 6. Додаткові операції з поліморфізмом
            System.out.println("\n6. POLYMORPHISM DEMONSTRATION:");
            System.out.println("Vegetable types in salad:");
            
            int leafyCount = 0, rootCount = 0, fruitCount = 0, cruciferousCount = 0;
            for (Vegetable veg : summerSalad.getVegetables()) {
                switch (veg.getType()) {
                    case "Leafy Vegetable": leafyCount++; break;
                    case "Root Vegetable": rootCount++; break;
                    case "Fruit Vegetable": fruitCount++; break;
                    case "Cruciferous Vegetable": cruciferousCount++; break;
                }
            }
            
            System.out.println("  Leafy Vegetables: " + leafyCount);
            System.out.println("  Root Vegetables: " + rootCount);
            System.out.println("  Fruit Vegetables: " + fruitCount);
            System.out.println("  Cruciferous Vegetables: " + cruciferousCount);
            
            // 7. Розрахунок загальної інформації
            System.out.println("\n7. NUTRITIONAL INFORMATION:");
            System.out.printf("Total salad weight: %.0f grams\n", summerSalad.getTotalWeight());
            System.out.printf("Total calories: %.1f calories\n", summerSalad.calculateTotalCalories());
            System.out.printf("Average calories per 100g: %.1f cal\n", 
                (summerSalad.calculateTotalCalories() / summerSalad.getTotalWeight()) * 100);
            
            // 8. Перевірка на свіжість овочів
            System.out.println("\n8. FRESHNESS CHECK:");
            int freshCount = 0;
            for (Vegetable veg : summerSalad.getVegetables()) {
                if (veg.isFresh()) freshCount++;
            }
            System.out.println("Fresh vegetables: " + freshCount + "/" + summerSalad.getVegetableCount());
            System.out.printf("Freshness percentage: %.1f%%\n", 
                (freshCount * 100.0 / summerSalad.getVegetableCount()));
            
        } catch (Exception e) {
            System.err.println("Error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }
}