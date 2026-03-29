package Question3;

class Food {
    protected String name;
    protected int basePrice;
    protected int finalPrice;

    public Food(String name, int basePrice) {
        this.name = name;
        
        if (basePrice >= 1000000) {
            System.out.println("Error: Harga dasar " + name + " tidak boleh mencapai 1.000.000!");
            this.basePrice = 0; 
        } else {
            this.basePrice = basePrice;
        }
    }

    public void calcPrice() {
        this.finalPrice = this.basePrice + 5000;
    }

    public void getInfo() {
        calcPrice();
        System.out.println("Name: " + this.name);
        System.out.println("Price: " + this.finalPrice + "\n");
    }
}

class RegularMenu extends Food {
    public RegularMenu(String name, int basePrice) {
        super(name, basePrice);
    }

    @Override
    public void calcPrice() {
        super.calcPrice();
        this.finalPrice += 10000;
    }
}

class SpecialMenu extends Food {
    public SpecialMenu(String name, int basePrice) {
        super(name, basePrice);
    }

    @Override
    public void calcPrice() {
        super.calcPrice();
        this.finalPrice += 20000;
    }
}

public class CodeQ3 {
    public static void main(String[] args) {
        Food food1 = new Food("Beef Rendang", 15000);
        RegularMenu food2 = new RegularMenu("Chicken Ramen", 20000);
        SpecialMenu food3 = new SpecialMenu("Fiery Fried Rice", 80000);

        food1.getInfo();
        food2.getInfo();
        food3.getInfo();
    }
}