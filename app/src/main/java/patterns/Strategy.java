package patterns;

public final class Strategy {
    private Strategy() {
    }

    public interface PaymentStrategy {
        void pay(int amount);
    }

    public static final class CardPayment implements PaymentStrategy {
        @Override
        public void pay(int amount) {
            System.out.println("Оплата картой: " + amount + " руб.");
        }
    }

    public static final class CashPayment implements PaymentStrategy {
        @Override
        public void pay(int amount) {
            System.out.println("Оплата наличными: " + amount + " руб.");
        }
    }

    public static final class PaymentService {
        private PaymentStrategy strategy;

        public PaymentService(PaymentStrategy strategy) {
            this.strategy = strategy;
        }

        public void setStrategy(PaymentStrategy strategy) {
            this.strategy = strategy;
        }

        public void checkout(int amount) {
            strategy.pay(amount);
        }
    }

}
