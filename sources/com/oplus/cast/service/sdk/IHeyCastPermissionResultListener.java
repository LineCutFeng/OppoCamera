package com.oplus.cast.service.sdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes7.dex */
public interface IHeyCastPermissionResultListener extends IInterface {
    void onPermissionAllowed();

    void onPermissionCanceled();

    void onPermissionDisallowed();

    /* loaded from: classes7.dex */
    public static class Default implements IHeyCastPermissionResultListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastPermissionResultListener
        public void onPermissionAllowed() {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastPermissionResultListener
        public void onPermissionCanceled() {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastPermissionResultListener
        public void onPermissionDisallowed() {
        }
    }

    /* loaded from: classes7.dex */
    public static abstract class Stub extends Binder implements IHeyCastPermissionResultListener {
        private static final String DESCRIPTOR = "com.oplus.cast.service.sdk.IHeyCastPermissionResultListener";
        static final int TRANSACTION_onPermissionAllowed = 1;
        static final int TRANSACTION_onPermissionCanceled = 3;
        static final int TRANSACTION_onPermissionDisallowed = 2;

        /* loaded from: classes7.dex */
        public static class Proxy implements IHeyCastPermissionResultListener {
            public static IHeyCastPermissionResultListener sDefaultImpl;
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

            @Override // com.oplus.cast.service.sdk.IHeyCastPermissionResultListener
            public void onPermissionAllowed() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(1, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onPermissionAllowed();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastPermissionResultListener
            public void onPermissionCanceled() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(3, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onPermissionCanceled();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastPermissionResultListener
            public void onPermissionDisallowed() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(2, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onPermissionDisallowed();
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

        public static IHeyCastPermissionResultListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IHeyCastPermissionResultListener)) {
                return new Proxy(iBinder);
            }
            return (IHeyCastPermissionResultListener) queryLocalInterface;
        }

        public static IHeyCastPermissionResultListener getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IHeyCastPermissionResultListener iHeyCastPermissionResultListener) {
            if (Proxy.sDefaultImpl != null || iHeyCastPermissionResultListener == null) {
                return false;
            }
            Proxy.sDefaultImpl = iHeyCastPermissionResultListener;
            return true;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1) {
                parcel.enforceInterface(DESCRIPTOR);
                onPermissionAllowed();
                parcel2.writeNoException();
                return true;
            } else if (i == 2) {
                parcel.enforceInterface(DESCRIPTOR);
                onPermissionDisallowed();
                parcel2.writeNoException();
                return true;
            } else if (i == 3) {
                parcel.enforceInterface(DESCRIPTOR);
                onPermissionCanceled();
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
