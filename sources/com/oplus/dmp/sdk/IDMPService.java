package com.oplus.dmp.sdk;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.dmp.sdk.IApiCallback;

/* loaded from: classes5.dex */
public interface IDMPService extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.dmp.sdk.IDMPService";

    /* loaded from: classes5.dex */
    public static class _Parcel {
        /* access modifiers changed from: private */
        public static <T> T readTypedObject(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* access modifiers changed from: private */
        public static <T extends Parcelable> void writeTypedObject(Parcel parcel, T t, int i) {
            if (t != null) {
                parcel.writeInt(1);
                t.writeToParcel(parcel, i);
                return;
            }
            parcel.writeInt(0);
        }
    }

    void apiCall(String str, Bundle bundle, IApiCallback iApiCallback);

    /* loaded from: classes5.dex */
    public static abstract class Stub extends Binder implements IDMPService {
        static final int TRANSACTION_apiCall = 1;

        /* loaded from: classes5.dex */
        public static class Proxy implements IDMPService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.oplus.dmp.sdk.IDMPService
            public void apiCall(String str, Bundle bundle, IApiCallback iApiCallback) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IDMPService.DESCRIPTOR);
                    obtain.writeString(str);
                    _Parcel.writeTypedObject(obtain, bundle, 0);
                    obtain.writeStrongInterface(iApiCallback);
                    this.mRemote.transact(1, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IDMPService.DESCRIPTOR;
            }
        }

        public Stub() {
            attachInterface(this, IDMPService.DESCRIPTOR);
        }

        public static IDMPService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IDMPService.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IDMPService)) {
                return new Proxy(iBinder);
            }
            return (IDMPService) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IDMPService.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IDMPService.DESCRIPTOR);
                return true;
            } else if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                apiCall(parcel.readString(), (Bundle) _Parcel.readTypedObject(parcel, Bundle.CREATOR), IApiCallback.Stub.asInterface(parcel.readStrongBinder()));
                return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* loaded from: classes5.dex */
    public static class Default implements IDMPService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.dmp.sdk.IDMPService
        public void apiCall(String str, Bundle bundle, IApiCallback iApiCallback) {
        }
    }
}
