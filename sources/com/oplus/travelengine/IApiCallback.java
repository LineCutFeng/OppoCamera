package com.oplus.travelengine;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes4.dex */
public interface IApiCallback extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.travelengine.IApiCallback";

    void onResult(int i, String str, Bundle bundle);

    /* loaded from: classes4.dex */
    public static abstract class Stub extends Binder implements IApiCallback {
        static final int TRANSACTION_onResult = 1;

        /* loaded from: classes4.dex */
        public static class Proxy implements IApiCallback {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IApiCallback.DESCRIPTOR;
            }

            @Override // com.oplus.travelengine.IApiCallback
            public void onResult(int i, String str, Bundle bundle) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IApiCallback.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IApiCallback.DESCRIPTOR);
        }

        public static IApiCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IApiCallback.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IApiCallback)) {
                return new Proxy(iBinder);
            }
            return (IApiCallback) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            Object obj;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IApiCallback.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IApiCallback.DESCRIPTOR);
                return true;
            } else if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                int readInt = parcel.readInt();
                String readString = parcel.readString();
                Parcelable.Creator creator = Bundle.CREATOR;
                if (parcel.readInt() != 0) {
                    obj = creator.createFromParcel(parcel);
                } else {
                    obj = null;
                }
                onResult(readInt, readString, (Bundle) obj);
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
    public static class Default implements IApiCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.travelengine.IApiCallback
        public void onResult(int i, String str, Bundle bundle) {
        }
    }
}
