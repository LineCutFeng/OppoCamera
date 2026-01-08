package com.oplus.tingle.ipc;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.system.Os;
import com.heytap.tingle.ipc.IMaster;
import com.oplus.aiunit.vision.jbn;
import com.oplus.aiunit.vision.n0c;
import com.oplus.aiunit.vision.qve;

/* loaded from: classes4.dex */
public class MasterCompat extends IMaster.Stub {
    private static final String TAG = "Master";
    private static final Object mLock = new Object();
    private static volatile MasterCompat sInstance;

    private MasterCompat() {
    }

    public static MasterCompat getInstance() {
        if (sInstance == null) {
            synchronized (mLock) {
                if (sInstance == null) {
                    sInstance = new MasterCompat();
                }
            }
        }
        return sInstance;
    }

    private void transactRemote(Parcel parcel, Parcel parcel2, int i) {
        IBinder readStrongBinder = parcel.readStrongBinder();
        int readInt = parcel.readInt();
        parcel.readStringArray();
        qve.a().getClass();
        if (!qve.b() || qve.a().c(readInt, readStrongBinder.getInterfaceDescriptor())) {
            Parcel obtain = Parcel.obtain();
            try {
                obtain.appendFrom(parcel, parcel.dataPosition(), parcel.dataAvail());
                try {
                    long clearCallingIdentity = Binder.clearCallingIdentity();
                    readStrongBinder.transact(readInt, obtain, parcel2, i);
                    Binder.restoreCallingIdentity(clearCallingIdentity);
                } finally {
                    obtain.recycle();
                }
            } catch (Throwable th) {
                n0c.c(TAG, "appendFrom failed: " + th.toString(), new Object[0]);
            }
        } else {
            throw new SecurityException("Tingle Authentication Failed.");
        }
    }

    @Override // com.heytap.tingle.ipc.IMaster
    public int getUid() {
        return Os.getuid();
    }

    @Override // com.heytap.tingle.ipc.IMaster.Stub, android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        String str;
        if (i != 1) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        if (jbn.a()) {
            str = "com.oplus.epona.binder";
        } else {
            str = "com.heytap.epona.binder";
        }
        parcel.enforceInterface(str);
        transactRemote(parcel, parcel2, i2);
        return true;
    }
}
