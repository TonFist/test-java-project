public class ChainOfResponsibilityDemo {
    private static abstract class Handler {
        private Handler next;

        public Handler setNext(Handler next) {
            this.next = next;
            return next;
        }

        public final void handle(Request request) {
            if (!process(request) && next != null) {
                next.handle(request);
            }
        }

        protected abstract boolean process(Request request);
    }

    private static final class Request {
        private final int level;
        private final String message;

        private Request(int level, String message) {
            this.level = level;
            this.message = message;
        }
    }

    private static final class InfoHandler extends Handler {
        @Override
        protected boolean process(Request request) {
            if (request.level == 1) {
                System.out.println("INFO: " + request.message);
                return true;
            }
            return false;
        }
    }

    private static final class WarningHandler extends Handler {
        @Override
        protected boolean process(Request request) {
            if (request.level == 2) {
                System.out.println("WARNING: " + request.message);
                return true;
            }
            return false;
        }
    }

    private static final class ErrorHandler extends Handler {
        @Override
        protected boolean process(Request request) {
            if (request.level >= 3) {
                System.out.println("ERROR: " + request.message);
                return true;
            }
            return false;
        }
    }

    public static void main(String[] args) {
        Handler chain = new InfoHandler();
        chain.setNext(new WarningHandler()).setNext(new ErrorHandler());

        chain.handle(new Request(1, "Load configuration"));
        chain.handle(new Request(2, "Cache is almost full"));
        chain.handle(new Request(3, "Database connection failed"));
        chain.handle(new Request(4, "Disk read error"));
    }
}
