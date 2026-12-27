package patterns;

public final class ChainOfResponsibility {
    private ChainOfResponsibility() {
    }

    public static final class Request {
        private final int amount;
        private final boolean trusted;

        public Request(int amount, boolean trusted) {
            this.amount = amount;
            this.trusted = trusted;
        }

        public int getAmount() {
            return amount;
        }

        public boolean isTrusted() {
            return trusted;
        }
    }

    public interface Handler {
        Handler setNext(Handler next);

        boolean handle(Request request);
    }

    public static abstract class AbstractHandler implements Handler {
        private Handler next;

        @Override
        public Handler setNext(Handler next) {
            this.next = next;
            return next;
        }

        @Override
        public boolean handle(Request request) {
            if (canHandle(request)) {
                return process(request);
            }
            return next != null && next.handle(request);
        }

        protected abstract boolean canHandle(Request request);

        protected abstract boolean process(Request request);
    }

    public static final class SmallAmountHandler extends AbstractHandler {
        @Override
        protected boolean canHandle(Request request) {
            return request.getAmount() <= 1000;
        }

        @Override
        protected boolean process(Request request) {
            System.out.println("Запрос на " + request.getAmount() + " руб. обработан автоматически");
            return true;
        }
    }

    public static final class TrustedAmountHandler extends AbstractHandler {
        @Override
        protected boolean canHandle(Request request) {
            return request.isTrusted();
        }

        @Override
        protected boolean process(Request request) {
            System.out.println("Запрос доверенного клиента на " + request.getAmount() + " руб. одобрен");
            return true;
        }
    }

    public static final class ManagerHandler extends AbstractHandler {
        @Override
        protected boolean canHandle(Request request) {
            return true;
        }

        @Override
        protected boolean process(Request request) {
            System.out.println("Менеджер рассмотрел запрос на " + request.getAmount() + " руб.");
            return true;
        }
    }

}
