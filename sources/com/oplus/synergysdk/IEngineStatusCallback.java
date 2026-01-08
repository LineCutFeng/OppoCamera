package com.oplus.synergysdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes9.dex */
public interface IEngineStatusCallback extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.synergysdk.IEngineStatusCallback";

    /* loaded from: classes9.dex */
    public static class Default implements IEngineStatusCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.synergysdk.IEngineStatusCallback
        public boolean onEngineStatusChanged(String str, int i) {
            return false;
        }
    }

    boolean onEngineStatusChanged(String str, int i);

    /* loaded from: classes9.dex */
    public static abstract class Stub extends Binder implements IEngineStatusCallback {
        static final int TRANSACTION_onEngineStatusChanged = 1;

        /* loaded from: classes9.dex */
        public static class Proxy implements IEngineStatusCallback {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IEngineStatusCallback.DESCRIPTOR;
            }

            @Override // com.oplus.synergysdk.IEngineStatusCallback
            public boolean onEngineStatusChanged(String str, int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IEngineStatusCallback.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeInt(i);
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
        }

        public Stub() {
            attachInterface(this, IEngineStatusCallback.DESCRIPTOR);
        }

        public static IEngineStatusCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IEngineStatusCallback.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IEngineStatusCallback)) {
                return new Proxy(iBinder);
            }
            return (IEngineStatusCallback) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IEngineStatusCallback.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IEngineStatusCallback.DESCRIPTOR);
                return true;
            } else if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                boolean onEngineStatusChanged = onEngineStatusChanged(parcel.readString(), parcel.readInt());
                parcel2.writeNoException();
                parcel2.writeInt(onEngineStatusChanged ? 1 : 0);
                return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
