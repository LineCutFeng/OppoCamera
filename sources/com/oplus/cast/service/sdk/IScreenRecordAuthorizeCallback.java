package com.oplus.cast.service.sdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes7.dex */
public interface IScreenRecordAuthorizeCallback extends IInterface {
    void onAllow();

    void onDisAllow();

    /* loaded from: classes7.dex */
    public static class Default implements IScreenRecordAuthorizeCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.cast.service.sdk.IScreenRecordAuthorizeCallback
        public void onAllow() {
        }

        @Override // com.oplus.cast.service.sdk.IScreenRecordAuthorizeCallback
        public void onDisAllow() {
        }
    }

    /* loaded from: classes7.dex */
    public static abstract class Stub extends Binder implements IScreenRecordAuthorizeCallback {
        private static final String DESCRIPTOR = "com.oplus.cast.service.sdk.IScreenRecordAuthorizeCallback";
        static final int TRANSACTION_onAllow = 1;
        static final int TRANSACTION_onDisAllow = 2;

        /* loaded from: classes7.dex */
        public static class Proxy implements IScreenRecordAuthorizeCallback {
            public static IScreenRecordAuthorizeCallback sDefaultImpl;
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

            @Override // com.oplus.cast.service.sdk.IScreenRecordAuthorizeCallback
            public void onAllow() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(1, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onAllow();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IScreenRecordAuthorizeCallback
            public void onDisAllow() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(2, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onDisAllow();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IScreenRecordAuthorizeCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IScreenRecordAuthorizeCallback)) {
                return new Proxy(iBinder);
            }
            return (IScreenRecordAuthorizeCallback) queryLocalInterface;
        }

        public static IScreenRecordAuthorizeCallback getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IScreenRecordAuthorizeCallback iScreenRecordAuthorizeCallback) {
            if (Proxy.sDefaultImpl != null || iScreenRecordAuthorizeCallback == null) {
                return false;
            }
            Proxy.sDefaultImpl = iScreenRecordAuthorizeCallback;
            return true;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1) {
                parcel.enforceInterface(DESCRIPTOR);
                onAllow();
                parcel2.writeNoException();
                return true;
            } else if (i == 2) {
                parcel.enforceInterface(DESCRIPTOR);
                onDisAllow();
                parcel2.writeNoException();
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
