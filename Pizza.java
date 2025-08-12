public class Pizza {
    private boolean veg;
    private int basePrice;
    private int price;
    private boolean extraCheeseAdded;
    private boolean extraToppingsAdded;
    private boolean takeAway;

    
    private final int extraCheesePrice = 100;
    private final int extraToppingsPrice = 150;
    private final int takeAwayPrice = 20;

    
    public Pizza(boolean veg) {
        this.veg = veg;
        if (veg) 
        {
            this.basePrice = 300; 
        } 
        else 
        {
            this.basePrice = 400; 
        }
        this.price = this.basePrice;
    }

    
    public Pizza(boolean veg, int customBasePrice) 
    {
        this.veg = veg;
        this.basePrice = customBasePrice;
        this.price = this.basePrice;
    }

    public void addExtraCheese() 
    {
        if (!extraCheeseAdded) 
        {
            this.price += extraCheesePrice;
            extraCheeseAdded = true;
        }
    }

    public void addExtraToppings()
     {
        if (!extraToppingsAdded) 
        {
            this.price += extraToppingsPrice;
            extraToppingsAdded = true;
        }
    }

    public void takeAway() 
    {
        if (!takeAway) 
        {
            this.price += takeAwayPrice;
            takeAway = true;
        }
    }

    public void getBill() 
    {
        System.out.println("\n-------- BILL --------");
        System.out.println("Base Price: ₹" + basePrice);
        if (extraCheeseAdded) {
            System.out.println("Extra Cheese: ₹" + extraCheesePrice);
        }
        if (extraToppingsAdded) {
            System.out.println("Extra Toppings: ₹" + extraToppingsPrice);
        }
        if (takeAway) {
            System.out.println("Take Away: ₹" + takeAwayPrice);
        }
        System.out.println("----------------------");
        System.out.println("Total: ₹" + price);
        System.out.println("----------------------\n");
    }
}
