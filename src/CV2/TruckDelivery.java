package CV2;

public class TruckDelivery extends ShippingMethod {

    @Override
    public double CalculateCost(double weigth) {
        return 100 + weigth*10;
    }
}
