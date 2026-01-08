package com.oplus.synergysdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.oplus.synergysdk.ISyncRequestCallback;

/* loaded from: classes9.dex */
public interface ISyncSystemStatus extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.synergysdk.ISyncSystemStatus";

    /* loaded from: classes9.dex */
    public static class Default implements ISyncSystemStatus {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.synergysdk.ISyncSystemStatus
        public boolean requestSyncSystemStatus2Gear(int i, ISyncRequestCallback iSyncRequestCallback) {
            return false;
        }

        @Override // com.oplus.synergysdk.ISyncSystemStatus
        public boolean syncSystemStatusResult(boolean z) {
            return false;
        }
    }

    boolean requestSyncSystemStatus2Gear(int i, ISyncRequestCallback iSyncRequestCallback);

    boolean syncSystemStatusResult(boolean z);

    /* loaded from: classes9.dex */
    public static abstract class Stub extends Binder implements ISyncSystemStatus {
        static final int TRANSACTION_requestSyncSystemStatus2Gear = 1;
        static final int TRANSACTION_syncSystemStatusResult = 2;

        /* loaded from: classes9.dex */
        public static class Proxy implements ISyncSystemStatus {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ISyncSystemStatus.DESCRIPTOR;
            }

            @Override // com.oplus.synergysdk.ISyncSystemStatus
            public boolean requestSyncSystemStatus2Gear(int i, ISyncRequestCallback iSyncRequestCallback) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISyncSystemStatus.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeStrongInterface(iSyncRequestCallback);
                    boolean z = false;
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z = true;
                    }
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.synergysdk.ISyncSystemStatus
            public boolean syncSystemStatusResult(boolean z) {
                int i;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISyncSystemStatus.DESCRIPTOR);
                    boolean z2 = true;
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    obtain.writeInt(i);
                    this.mRemote.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() == 0) {
                        z2 = false;
                    }
                    return z2;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, ISyncSystemStatus.DESCRIPTOR);
        }

        public static ISyncSystemStatus asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(ISyncSystemStatus.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof ISyncSystemStatus)) {
                return new Proxy(iBinder);
            }
            return (ISyncSystemStatus) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            boolean z;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(ISyncSystemStatus.DESCRIPTOR);
            }
            if (i != 1598968902) {
                if (i == 1) {
                    boolean requestSyncSystemStatus2Gear = requestSyncSystemStatus2Gear(parcel.readInt(), ISyncRequestCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(requestSyncSystemStatus2Gear ? 1 : 0);
                } else if (i != 2) {
                    return super.onTransact(i, parcel, parcel2, i2);
                } else {
                    if (parcel.readInt() != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    boolean syncSystemStatusResult = syncSystemStatusResult(z);
                    parcel2.writeNoException();
                    parcel2.writeInt(syncSystemStatusResult ? 1 : 0);
                }
                return true;
            }
            parcel2.writeString(ISyncSystemStatus.DESCRIPTOR);
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
