class Order 
{

    protected String orderId;
    protected double basePrice;

    // Parent constructor
    public Order(String orderId, double basePrice) 
    {
        this.orderId = orderId;
        this.basePrice = basePrice;
    }

    public double calculateTotal() 
    {
        return basePrice;
    }
}

class StandardOrder extends Order 
{

    public StandardOrder(String orderId, double basePrice) 
    {
        super(orderId, basePrice);
    }

    @Override
    public double calculateTotal() 
    {
        return basePrice * 1.05;
    }
}

class FlashSaleOrder extends Order 
{

    public FlashSaleOrder(String orderId, double basePrice) 
    {
        super(orderId, basePrice);
    }

    @Override
    public double calculateTotal() 
    {
        return (basePrice * 0.90) + 10;
    }
}

public class Task4 
{
    public static void main(String[] args) 
    {

        StandardOrder standardOrder =
                new StandardOrder("1000001", 100);

        FlashSaleOrder flashSaleOrder =
                new FlashSaleOrder("1000002", 100);

        System.out.println("Standard Order");
        System.out.println("Order ID: " + standardOrder.orderId);
        System.out.println("Final Total: $"
                + standardOrder.calculateTotal());

        System.out.println();

        System.out.println("Flash Sale Order");
        System.out.println("Order ID: " + flashSaleOrder.orderId);
        System.out.println("Final Total: $"
                + flashSaleOrder.calculateTotal());
    }
}