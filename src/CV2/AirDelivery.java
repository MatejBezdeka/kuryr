package CV2;

public class AirDelivery extends ShippingMethod{
    @Override
    public double CalculateCost(double weigth) {
        return 300 + weigth*25;
    }
}
