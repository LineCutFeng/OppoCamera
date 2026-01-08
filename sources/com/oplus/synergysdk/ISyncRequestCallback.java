package com.oplus.synergysdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes9.dex */
public interface ISyncRequestCallback extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.synergysdk.ISyncRequestCallback";

    void replySyncSelectedResult(boolean z);

    /* loaded from: classes9.dex */
    public static abstract class Stub extends Binder implements ISyncRequestCallback {
        static final int TRANSACTION_replySyncSelectedResult = 1;

        /* loaded from: classes9.dex */
        public static class Proxy implements ISyncRequestCallback {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ISyncRequestCallback.DESCRIPTOR;
            }

            @Override // com.oplus.synergysdk.ISyncRequestCallback
            public void replySyncSelectedResult(boolean z) {
                int i;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISyncRequestCallback.DESCRIPTOR);
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    obtain.writeInt(i);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, ISyncRequestCallback.DESCRIPTOR);
        }

        public static ISyncRequestCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(ISyncRequestCallback.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof ISyncRequestCallback)) {
                return new Proxy(iBinder);
            }
            return (ISyncRequestCallback) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            boolean z;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(ISyncRequestCallback.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(ISyncRequestCallback.DESCRIPTOR);
                return true;
            } else if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                replySyncSelectedResult(z);
                parcel2.writeNoException();
                return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* loaded from: classes9.dex */
    public static class Default implements ISyncRequestCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.synergysdk.ISyncRequestCallback
        public void replySyncSelectedResult(boolean z) {
        }
    }
}
