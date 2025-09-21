
public class Main {
    pay.WebApplication webApp;
    pay.MobileApplication mobileApp;
    public static void main(String[] args) {
        Main main = new Main();
        main.webApp = main.new WebApplication(new pay.CreditCardPayment());
        main.mobileApp = main.new MobileApplication(new pay.PayPalPayment());

        main.webApp.processPayment(100.0);
        main.mobileApp.processPayment(50.0);
    }
}
