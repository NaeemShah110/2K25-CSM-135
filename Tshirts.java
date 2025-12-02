// Abstract base class for TShirt, demonstrating encapsulation and inheritance
abstract class TShirt {
    // Encapsulated fields
    private String brand;
    private String size;
    private String color;
    private double basePrice; // Price in Pakistani Rupees (PKR)

    // Constructor
    public TShirt(String brand, String size, String color, double basePrice) {
        this.brand = brand;
        this.size = size;
        this.color = color;
        this.basePrice = basePrice;
    }

    // Getters and setters for encapsulation
    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }

    // Abstract method for polymorphism
    public abstract double calculatePrice();

    // Common method
    public void displayInfo() {
        System.out.println("Brand: " + brand + ", Size: " + size + ", Color: " + color + ", Price: Rs. " + calculatePrice());
    }
}

// Subclass for Normal Price TShirt, inheriting from TShirt
class NormalPriceTShirt extends TShirt {
    public NormalPriceTShirt(String brand, String size, String color, double basePrice) {
        super(brand, size, color, basePrice);
    }

    // Polymorphism: overriding calculatePrice for normal pricing
    @Override
    public double calculatePrice() {
        return getBasePrice(); // No discount
    }
}

// Subclass for Premium TShirt, inheriting from TShirt
class PremiumTShirt extends TShirt {
    private double premiumMultiplier;

    public PremiumTShirt(String brand, String size, String color, double basePrice, double premiumMultiplier) {
        super(brand, size, color, basePrice);
        this.premiumMultiplier = premiumMultiplier;
    }

    // Polymorphism: overriding calculatePrice for premium pricing
    @Override
    public double calculatePrice() {
        return getBasePrice() * premiumMultiplier; // Higher price
    }
}

// Main class to demonstrate the mini project
public class TShirtBrand {
    public static void main(String[] args) {
        // Create instances using polymorphism (prices in PKR)
        TShirt normalTShirt = new NormalPriceTShirt("BrandX", "M", "Blue", 2000.0); // Base price in PKR
        TShirt premiumTShirt = new PremiumTShirt("BrandX", "L", "Red", 2000.0, 1.5); // Premium multiplier

        // Display info, demonstrating polymorphism
        normalTShirt.displayInfo();
        premiumTShirt.displayInfo();
    }
}
