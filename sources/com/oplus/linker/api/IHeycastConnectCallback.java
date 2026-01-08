package com.oplus.linker.api;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes11.dex */
public interface IHeycastConnectCallback extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.linker.api.IHeycastConnectCallback";

    void alterDeviceInfo(Bundleable bundleable);

    void onBinderDied();

    void onConnect(Bundleable bundleable);

    void onDisconnect(Bundleable bundleable);

    /* loaded from: classes11.dex */
    public static class Default implements IHeycastConnectCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.linker.api.IHeycastConnectCallback
        public void onBinderDied() {
        }

        @Override // com.oplus.linker.api.IHeycastConnectCallback
        public void alterDeviceInfo(Bundleable bundleable) {
        }

        @Override // com.oplus.linker.api.IHeycastConnectCallback
        public void onConnect(Bundleable bundleable) {
        }

        @Override // com.oplus.linker.api.IHeycastConnectCallback
        public void onDisconnect(Bundleable bundleable) {
        }
    }

    /* loaded from: classes11.dex */
    public static abstract class Stub extends Binder implements IHeycastConnectCallback {
        static final int TRANSACTION_alterDeviceInfo = 3;
        static final int TRANSACTION_onBinderDied = 4;
        static final int TRANSACTION_onConnect = 1;
        static final int TRANSACTION_onDisconnect = 2;

        /* loaded from: classes11.dex */
        public static class Proxy implements IHeycastConnectCallback {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.oplus.linker.api.IHeycastConnectCallback
            public void alterDeviceInfo(Bundleable bundleable) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IHeycastConnectCallback.DESCRIPTOR);
                    if (bundleable != null) {
                        obtain.writeInt(1);
                        bundleable.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.mRemote.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IHeycastConnectCallback.DESCRIPTOR;
            }

            @Override // com.oplus.linker.api.IHeycastConnectCallback
            public void onBinderDied() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IHeycastConnectCallback.DESCRIPTOR);
                    this.mRemote.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.linker.api.IHeycastConnectCallback
            public void onConnect(Bundleable bundleable) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IHeycastConnectCallback.DESCRIPTOR);
                    if (bundleable != null) {
                        obtain.writeInt(1);
                        bundleable.writeToParcel(obtain, 0);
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

            @Override // com.oplus.linker.api.IHeycastConnectCallback
            public void onDisconnect(Bundleable bundleable) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IHeycastConnectCallback.DESCRIPTOR);
                    if (bundleable != null) {
                        obtain.writeInt(1);
                        bundleable.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.mRemote.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IHeycastConnectCallback.DESCRIPTOR);
        }

        public static IHeycastConnectCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IHeycastConnectCallback.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IHeycastConnectCallback)) {
                return new Proxy(iBinder);
            }
            return (IHeycastConnectCallback) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IHeycastConnectCallback.DESCRIPTOR);
            }
            if (i != 1598968902) {
                Bundleable bundleable = null;
                if (i == 1) {
                    Parcelable.Creator<Bundleable> creator = Bundleable.CREATOR;
                    if (parcel.readInt() != 0) {
                        bundleable = creator.createFromParcel(parcel);
                    }
                    onConnect(bundleable);
                } else if (i == 2) {
                    Parcelable.Creator<Bundleable> creator2 = Bundleable.CREATOR;
                    if (parcel.readInt() != 0) {
                        bundleable = creator2.createFromParcel(parcel);
                    }
                    onDisconnect(bundleable);
                } else if (i == 3) {
                    Parcelable.Creator<Bundleable> creator3 = Bundleable.CREATOR;
                    if (parcel.readInt() != 0) {
                        bundleable = creator3.createFromParcel(parcel);
                    }
                    alterDeviceInfo(bundleable);
                } else if (i != 4) {
                    return super.onTransact(i, parcel, parcel2, i2);
                } else {
                    onBinderDied();
                }
                parcel2.writeNoException();
                return true;
            }
            parcel2.writeString(IHeycastConnectCallback.DESCRIPTOR);
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
