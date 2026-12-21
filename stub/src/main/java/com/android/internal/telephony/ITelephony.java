package com.android.internal.telephony;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;

public interface ITelephony extends IInterface {

    int getImsProvisioningInt(int subId, int key) throws RemoteException;

    int setImsProvisioningInt(int subId, int key, int value) throws RemoteException;

    void resetIms(int slotIndex) throws RemoteException;

    abstract class Stub extends Binder implements ITelephony {
        public static ITelephony asInterface(IBinder obj) {
            throw new RuntimeException("Stub!");
        }
    }
}
