package com.heytap.accessory.nfc.sdk;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes6.dex */
public interface INfcEventIpcCallback extends IInterface {
    public static final String DESCRIPTOR = "com.heytap.accessory.nfc.sdk.INfcEventIpcCallback";

    /* loaded from: classes6.dex */
    public static class Default implements INfcEventIpcCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.heytap.accessory.nfc.sdk.INfcEventIpcCallback
        public boolean callback(String str, Bundle bundle) {
            return false;
        }
    }

    boolean callback(String str, Bundle bundle);

    /* loaded from: classes6.dex */
    public static abstract class Stub extends Binder implements INfcEventIpcCallback {

        /* loaded from: classes6.dex */
        public static class Proxy implements INfcEventIpcCallback {
            public static INfcEventIpcCallback sDefaultImpl;

            /* renamed from: a  reason: collision with root package name */
            private IBinder f1483a;

            public Proxy(IBinder iBinder) {
                this.f1483a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f1483a;
            }

            @Override // com.heytap.accessory.nfc.sdk.INfcEventIpcCallback
            public boolean callback(String str, Bundle bundle) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(INfcEventIpcCallback.DESCRIPTOR);
                    obtain.writeString(str);
                    boolean z = true;
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.f1483a.transact(1, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().callback(str, bundle);
                    }
                    obtain2.readException();
                    if (obtain2.readInt() == 0) {
                        z = false;
                    }
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return INfcEventIpcCallback.DESCRIPTOR;
            }
        }

        public Stub() {
            attachInterface(this, INfcEventIpcCallback.DESCRIPTOR);
        }

        public static INfcEventIpcCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(INfcEventIpcCallback.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof INfcEventIpcCallback)) {
                return new Proxy(iBinder);
            }
            return (INfcEventIpcCallback) queryLocalInterface;
        }

        public static INfcEventIpcCallback getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(INfcEventIpcCallback iNfcEventIpcCallback) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            } else if (iNfcEventIpcCallback == null) {
                return false;
            } else {
                Proxy.sDefaultImpl = iNfcEventIpcCallback;
                return true;
            }
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            Bundle bundle;
            if (i == 1598968902) {
                parcel2.writeString(INfcEventIpcCallback.DESCRIPTOR);
                return true;
            } else if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel.enforceInterface(INfcEventIpcCallback.DESCRIPTOR);
                String readString = parcel.readString();
                if (parcel.readInt() != 0) {
                    bundle = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                } else {
                    bundle = null;
                }
                boolean callback = callback(readString, bundle);
                parcel2.writeNoException();
                parcel2.writeInt(callback ? 1 : 0);
                return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
