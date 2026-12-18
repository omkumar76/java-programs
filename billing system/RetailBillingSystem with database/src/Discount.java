public class Discount {

    public double calculateDiscount(double subtotal, String category) {

        double discount = 0;

        if (category.equalsIgnoreCase("Premium")) {

            discount = subtotal * 0.10;

        } else if (category.equalsIgnoreCase("Regular")) {

            discount = subtotal * 0.05;
        }

        return discount;
    }
}