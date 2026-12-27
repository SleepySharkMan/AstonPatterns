package patterns;

public final class Proxy {
    private Proxy() {
    }

    public interface ReportService {
        String generate(String name);
    }

    public static final class RealReportService implements ReportService {
        @Override
        public String generate(String name) {
            return "Отчёт для " + name;
        }
    }

    public static final class CachedReportService implements ReportService {
        private final ReportService target;
        private String cachedName;
        private String cachedReport;

        public CachedReportService(ReportService target) {
            this.target = target;
        }

        @Override
        public String generate(String name) {
            if (name.equals(cachedName)) {
                System.out.println("Прокси: результат взят из кэша");
                return cachedReport;
            }
            cachedName = name;
            cachedReport = target.generate(name);
            System.out.println("Прокси: результат получен от реального объекта");
            return cachedReport;
        }
    }

}
