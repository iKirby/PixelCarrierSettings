package android.app;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

public interface IUiAutomationConnection extends IInterface {

    abstract class Stub extends Binder implements IUiAutomationConnection {
        public static IUiAutomationConnection asInterface(IBinder obj) {
            throw new RuntimeException("Stub!");
        }
    }
}
