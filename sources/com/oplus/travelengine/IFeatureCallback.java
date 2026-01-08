package com.oplus.travelengine;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes4.dex */
public interface IFeatureCallback extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.travelengine.IFeatureCallback";

    void featureAvailable(boolean z);

    /* loaded from: classes4.dex */
    public static abstract class Stub extends Binder implements IFeatureCallback {
        static final int TRANSACTION_featureAvailable = 1;

        /* loaded from: classes4.dex */
        public static class Proxy implements IFeatureCallback {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.oplus.travelengine.IFeatureCallback
            public void featureAvailable(boolean z) {
                int i;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IFeatureCallback.DESCRIPTOR);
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

            public String getInterfaceDescriptor() {
                return IFeatureCallback.DESCRIPTOR;
            }
        }

        public Stub() {
            attachInterface(this, IFeatureCallback.DESCRIPTOR);
        }

        public static IFeatureCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IFeatureCallback.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IFeatureCallback)) {
                return new Proxy(iBinder);
            }
            return (IFeatureCallback) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            boolean z;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IFeatureCallback.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IFeatureCallback.DESCRIPTOR);
                return true;
            } else if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                featureAvailable(z);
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
    public static class Default implements IFeatureCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.travelengine.IFeatureCallback
        public void featureAvailable(boolean z) {
        }
    }
}
