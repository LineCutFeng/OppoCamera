package com.oplus.cast.service.sdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.List;

/* loaded from: classes7.dex */
public interface IPrivacyAndPermissionListener extends IInterface {
    void onPartialPermissionsAllowed(List<String> list);

    void onPartialPermissionsCanceled(List<String> list);

    void onPartialPermissionsDisallowed(List<String> list);

    void onPartialPermissionsGotoGuard(List<String> list);

    void onPrivacyAllowed();

    void onPrivacyCanceled();

    void onPrivacyDisallowed();

    /* loaded from: classes7.dex */
    public static class Default implements IPrivacyAndPermissionListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.cast.service.sdk.IPrivacyAndPermissionListener
        public void onPrivacyAllowed() {
        }

        @Override // com.oplus.cast.service.sdk.IPrivacyAndPermissionListener
        public void onPrivacyCanceled() {
        }

        @Override // com.oplus.cast.service.sdk.IPrivacyAndPermissionListener
        public void onPrivacyDisallowed() {
        }

        @Override // com.oplus.cast.service.sdk.IPrivacyAndPermissionListener
        public void onPartialPermissionsAllowed(List<String> list) {
        }

        @Override // com.oplus.cast.service.sdk.IPrivacyAndPermissionListener
        public void onPartialPermissionsCanceled(List<String> list) {
        }

        @Override // com.oplus.cast.service.sdk.IPrivacyAndPermissionListener
        public void onPartialPermissionsDisallowed(List<String> list) {
        }

        @Override // com.oplus.cast.service.sdk.IPrivacyAndPermissionListener
        public void onPartialPermissionsGotoGuard(List<String> list) {
        }
    }

    /* loaded from: classes7.dex */
    public static abstract class Stub extends Binder implements IPrivacyAndPermissionListener {
        private static final String DESCRIPTOR = "com.oplus.cast.service.sdk.IPrivacyAndPermissionListener";
        static final int TRANSACTION_onPartialPermissionsAllowed = 4;
        static final int TRANSACTION_onPartialPermissionsCanceled = 6;
        static final int TRANSACTION_onPartialPermissionsDisallowed = 5;
        static final int TRANSACTION_onPartialPermissionsGotoGuard = 7;
        static final int TRANSACTION_onPrivacyAllowed = 1;
        static final int TRANSACTION_onPrivacyCanceled = 3;
        static final int TRANSACTION_onPrivacyDisallowed = 2;

        /* loaded from: classes7.dex */
        public static class Proxy implements IPrivacyAndPermissionListener {
            public static IPrivacyAndPermissionListener sDefaultImpl;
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

            @Override // com.oplus.cast.service.sdk.IPrivacyAndPermissionListener
            public void onPartialPermissionsAllowed(List<String> list) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeStringList(list);
                    if (this.mRemote.transact(4, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onPartialPermissionsAllowed(list);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IPrivacyAndPermissionListener
            public void onPartialPermissionsCanceled(List<String> list) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeStringList(list);
                    if (this.mRemote.transact(6, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onPartialPermissionsCanceled(list);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IPrivacyAndPermissionListener
            public void onPartialPermissionsDisallowed(List<String> list) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeStringList(list);
                    if (this.mRemote.transact(5, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onPartialPermissionsDisallowed(list);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IPrivacyAndPermissionListener
            public void onPartialPermissionsGotoGuard(List<String> list) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeStringList(list);
                    if (this.mRemote.transact(7, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onPartialPermissionsGotoGuard(list);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IPrivacyAndPermissionListener
            public void onPrivacyAllowed() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(1, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onPrivacyAllowed();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IPrivacyAndPermissionListener
            public void onPrivacyCanceled() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(3, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onPrivacyCanceled();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IPrivacyAndPermissionListener
            public void onPrivacyDisallowed() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(2, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onPrivacyDisallowed();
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

        public static IPrivacyAndPermissionListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IPrivacyAndPermissionListener)) {
                return new Proxy(iBinder);
            }
            return (IPrivacyAndPermissionListener) queryLocalInterface;
        }

        public static IPrivacyAndPermissionListener getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IPrivacyAndPermissionListener iPrivacyAndPermissionListener) {
            if (Proxy.sDefaultImpl != null || iPrivacyAndPermissionListener == null) {
                return false;
            }
            Proxy.sDefaultImpl = iPrivacyAndPermissionListener;
            return true;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i != 1598968902) {
                switch (i) {
                    case 1:
                        parcel.enforceInterface(DESCRIPTOR);
                        onPrivacyAllowed();
                        parcel2.writeNoException();
                        return true;
                    case 2:
                        parcel.enforceInterface(DESCRIPTOR);
                        onPrivacyDisallowed();
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        parcel.enforceInterface(DESCRIPTOR);
                        onPrivacyCanceled();
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        parcel.enforceInterface(DESCRIPTOR);
                        onPartialPermissionsAllowed(parcel.createStringArrayList());
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        parcel.enforceInterface(DESCRIPTOR);
                        onPartialPermissionsDisallowed(parcel.createStringArrayList());
                        parcel2.writeNoException();
                        return true;
                    case 6:
                        parcel.enforceInterface(DESCRIPTOR);
                        onPartialPermissionsCanceled(parcel.createStringArrayList());
                        parcel2.writeNoException();
                        return true;
                    case 7:
                        parcel.enforceInterface(DESCRIPTOR);
                        onPartialPermissionsGotoGuard(parcel.createStringArrayList());
                        parcel2.writeNoException();
                        return true;
                    default:
                        return super.onTransact(i, parcel, parcel2, i2);
                }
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
