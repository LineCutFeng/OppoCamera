package com.oplus.travelengine;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes4.dex */
public interface IRoamNotionCallback extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.travelengine.IRoamNotionCallback";

    void roamResult(int i);

    /* loaded from: classes4.dex */
    public static abstract class Stub extends Binder implements IRoamNotionCallback {
        static final int TRANSACTION_roamResult = 1;

        /* loaded from: classes4.dex */
        public static class Proxy implements IRoamNotionCallback {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IRoamNotionCallback.DESCRIPTOR;
            }

            @Override // com.oplus.travelengine.IRoamNotionCallback
            public void roamResult(int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IRoamNotionCallback.DESCRIPTOR);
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
            attachInterface(this, IRoamNotionCallback.DESCRIPTOR);
        }

        public static IRoamNotionCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IRoamNotionCallback.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IRoamNotionCallback)) {
                return new Proxy(iBinder);
            }
            return (IRoamNotionCallback) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IRoamNotionCallback.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IRoamNotionCallback.DESCRIPTOR);
                return true;
            } else if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                roamResult(parcel.readInt());
                parcel2.writeNoException();
                return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* loaded from: classes4.dex */
    public static class Default implements IRoamNotionCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.travelengine.IRoamNotionCallback
        public void roamResult(int i) {
        }
    }
}
