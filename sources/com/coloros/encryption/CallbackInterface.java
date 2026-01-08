package com.coloros.encryption;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes5.dex */
public interface CallbackInterface extends IInterface {
    public static final String DESCRIPTOR = "com.coloros.encryption.CallbackInterface";

    void invokCallback(int i);

    /* loaded from: classes5.dex */
    public static abstract class Stub extends Binder implements CallbackInterface {
        static final int TRANSACTION_invokCallback = 1;

        /* loaded from: classes5.dex */
        public static class Proxy implements CallbackInterface {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return CallbackInterface.DESCRIPTOR;
            }

            @Override // com.coloros.encryption.CallbackInterface
            public void invokCallback(int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(CallbackInterface.DESCRIPTOR);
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
            attachInterface(this, CallbackInterface.DESCRIPTOR);
        }

        public static CallbackInterface asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(CallbackInterface.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof CallbackInterface)) {
                return new Proxy(iBinder);
            }
            return (CallbackInterface) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(CallbackInterface.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(CallbackInterface.DESCRIPTOR);
                return true;
            } else if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                invokCallback(parcel.readInt());
                parcel2.writeNoException();
                return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* loaded from: classes5.dex */
    public static class Default implements CallbackInterface {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.coloros.encryption.CallbackInterface
        public void invokCallback(int i) {
        }
    }
}
