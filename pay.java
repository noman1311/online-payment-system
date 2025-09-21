public class pay {
    interface Payment
    {
        double makePayment(double amount);
    }
    static class CreditCardPayment implements Payment
    {
        @Override
        public double makePayment(double amount) {
            System.out.println("Processing credit card payment of: $" + amount);
            return amount;
        }
    }
    static class PayPalPayment implements Payment
    {
        @Override
        public double makePayment(double amount) {
            System.out.println("Processing PayPal payment of: $" + amount);
            return amount;
        }
    }
    static class MobileBanking implements Payment{
        @Override
        public double makePayment(double amount) {
            System.out.println("Processing mobile banking payment of: $" + amount);
            return amount;
        }
    }
    public class WebApplication {
        private Payment paymentMethod;

        public WebApplication(Payment paymentMethod) {
            this.paymentMethod = paymentMethod;
        }

        public void processPayment(double amount) {
            paymentMethod.makePayment(amount);
        }
    }
    public class MobileApplication {
        private Payment paymentMethod;

        public MobileApplication(Payment paymentMethod) {
            this.paymentMethod = paymentMethod;
        }

        public void processPayment(double amount) {
            paymentMethod.makePayment(amount);
        }
    }
}
