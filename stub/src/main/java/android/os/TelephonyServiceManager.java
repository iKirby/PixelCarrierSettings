package android.os;

public class TelephonyServiceManager {

    public static final class ServiceRegisterer {
        public IBinder get() {
            throw new RuntimeException("Stub!");
        }
    }

    public ServiceRegisterer getTelephonyServiceRegisterer() {
        throw new RuntimeException("Stub!");
    }

    public ServiceRegisterer getSubscriptionServiceRegisterer() {
        throw new RuntimeException("Stub!");
    }
}
