public class DeluxePizza extends Pizza 
{
    public DeluxePizza(boolean veg) 
    {
        super(veg, veg ? 550 : 650); 
        super.addExtraCheese();
        super.addExtraToppings();
    }
}
