package com.oplus.interconnect.service;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes11.dex */
public interface IInterConnIpcCallback extends IInterface {

    /* loaded from: classes11.dex */
    public static class Default implements IInterConnIpcCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.interconnect.service.IInterConnIpcCallback
        public boolean callback(String str, byte[] bArr, Bundle bundle) {
            return false;
        }
    }

    boolean callback(String str, byte[] bArr, Bundle bundle);

    /* loaded from: classes11.dex */
    public static abstract class Stub extends Binder implements IInterConnIpcCallback {
        private static final String DESCRIPTOR = "com.oplus.interconnect.service.IInterConnIpcCallback";
        static final int TRANSACTION_callback = 1;

        /* loaded from: classes11.dex */
        public static class Proxy implements IInterConnIpcCallback {
            public static IInterConnIpcCallback sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.oplus.interconnect.service.IInterConnIpcCallback
            public boolean callback(String str, byte[] bArr, Bundle bundle) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeByteArray(bArr);
                    boolean z = true;
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(1, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().callback(str, bArr, bundle);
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
                return Stub.DESCRIPTOR;
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IInterConnIpcCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IInterConnIpcCallback)) {
                return new Proxy(iBinder);
            }
            return (IInterConnIpcCallback) queryLocalInterface;
        }

        public static IInterConnIpcCallback getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IInterConnIpcCallback iInterConnIpcCallback) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            } else if (iInterConnIpcCallback == null) {
                return false;
            } else {
                Proxy.sDefaultImpl = iInterConnIpcCallback;
                return true;
            }
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            Bundle bundle;
            if (i == 1) {
                parcel.enforceInterface(DESCRIPTOR);
                String readString = parcel.readString();
                byte[] createByteArray = parcel.createByteArray();
                if (parcel.readInt() != 0) {
                    bundle = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                } else {
                    bundle = null;
                }
                boolean callback = callback(readString, createByteArray, bundle);
                parcel2.writeNoException();
                parcel2.writeInt(callback ? 1 : 0);
                return true;
            } else if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel2.writeString(DESCRIPTOR);
                return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
