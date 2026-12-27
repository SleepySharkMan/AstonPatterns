package patterns;

public final class Decorator {
    private Decorator() {
    }

    public interface Notifier {
        void send(String message);
    }

    public static final class EmailNotifier implements Notifier {
        @Override
        public void send(String message) {
            System.out.println("Email: " + message);
        }
    }

    public static abstract class NotifierDecorator implements Notifier {
        protected final Notifier wrapped;

        protected NotifierDecorator(Notifier wrapped) {
            this.wrapped = wrapped;
        }
    }

    public static final class SmsNotifierDecorator extends NotifierDecorator {
        public SmsNotifierDecorator(Notifier wrapped) {
            super(wrapped);
        }

        @Override
        public void send(String message) {
            wrapped.send(message);
            System.out.println("SMS: " + message);
        }
    }

    public static final class PushNotifierDecorator extends NotifierDecorator {
        public PushNotifierDecorator(Notifier wrapped) {
            super(wrapped);
        }

        @Override
        public void send(String message) {
            wrapped.send(message);
            System.out.println("Push: " + message);
        }
    }

}
