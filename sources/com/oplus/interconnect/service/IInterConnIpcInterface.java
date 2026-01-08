package com.oplus.interconnect.service;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes11.dex */
public interface IInterConnIpcInterface extends IInterface {

    /* loaded from: classes11.dex */
    public static class Default implements IInterConnIpcInterface {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.interconnect.service.IInterConnIpcInterface
        public byte[] request(String str, String str2, byte[] bArr, Bundle bundle) {
            return null;
        }
    }

    byte[] request(String str, String str2, byte[] bArr, Bundle bundle);

    /* loaded from: classes11.dex */
    public static abstract class Stub extends Binder implements IInterConnIpcInterface {
        private static final String DESCRIPTOR = "com.oplus.interconnect.service.IInterConnIpcInterface";
        static final int TRANSACTION_request = 1;

        /* loaded from: classes11.dex */
        public static class Proxy implements IInterConnIpcInterface {
            public static IInterConnIpcInterface sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            @Override // com.oplus.interconnect.service.IInterConnIpcInterface
            public byte[] request(String str, String str2, byte[] bArr, Bundle bundle) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeByteArray(bArr);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(1, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().request(str, str2, bArr, bundle);
                    }
                    obtain2.readException();
                    byte[] createByteArray = obtain2.createByteArray();
                    obtain2.readByteArray(bArr);
                    if (obtain2.readInt() != 0) {
                        bundle.readFromParcel(obtain2);
                    }
                    return createByteArray;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IInterConnIpcInterface asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IInterConnIpcInterface)) {
                return new Proxy(iBinder);
            }
            return (IInterConnIpcInterface) queryLocalInterface;
        }

        public static IInterConnIpcInterface getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IInterConnIpcInterface iInterConnIpcInterface) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            } else if (iInterConnIpcInterface == null) {
                return false;
            } else {
                Proxy.sDefaultImpl = iInterConnIpcInterface;
                return true;
            }
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            Bundle bundle;
            if (i == 1) {
                parcel.enforceInterface(DESCRIPTOR);
                String readString = parcel.readString();
                String readString2 = parcel.readString();
                byte[] createByteArray = parcel.createByteArray();
                if (parcel.readInt() != 0) {
                    bundle = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                } else {
                    bundle = null;
                }
                byte[] request = request(readString, readString2, createByteArray, bundle);
                parcel2.writeNoException();
                parcel2.writeByteArray(request);
                parcel2.writeByteArray(createByteArray);
                if (bundle != null) {
                    parcel2.writeInt(1);
                    bundle.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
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
