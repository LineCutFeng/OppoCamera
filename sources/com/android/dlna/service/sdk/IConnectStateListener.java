package com.android.dlna.service.sdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes.dex */
public interface IConnectStateListener extends IInterface {
    void onConnect(DeviceInfo deviceInfo);

    void onDisconnect(DeviceInfo deviceInfo);

    /* loaded from: classes.dex */
    public static abstract class Stub extends Binder implements IConnectStateListener {
        private static final String DESCRIPTOR = "com.android.dlna.service.sdk.IConnectStateListener";
        static final int TRANSACTION_onConnect = 1;
        static final int TRANSACTION_onDisconnect = 2;

        /* loaded from: classes.dex */
        public static class Proxy implements IConnectStateListener {
            public static IConnectStateListener sDefaultImpl;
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

            @Override // com.android.dlna.service.sdk.IConnectStateListener
            public void onConnect(DeviceInfo deviceInfo) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (deviceInfo != null) {
                        obtain.writeInt(1);
                        deviceInfo.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.mRemote.transact(1, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onConnect(deviceInfo);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.android.dlna.service.sdk.IConnectStateListener
            public void onDisconnect(DeviceInfo deviceInfo) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (deviceInfo != null) {
                        obtain.writeInt(1);
                        deviceInfo.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.mRemote.transact(2, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onDisconnect(deviceInfo);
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

        public static IConnectStateListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IConnectStateListener)) {
                return new Proxy(iBinder);
            }
            return (IConnectStateListener) queryLocalInterface;
        }

        public static IConnectStateListener getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IConnectStateListener iConnectStateListener) {
            if (Proxy.sDefaultImpl != null || iConnectStateListener == null) {
                return false;
            }
            Proxy.sDefaultImpl = iConnectStateListener;
            return true;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            DeviceInfo deviceInfo = null;
            if (i == 1) {
                parcel.enforceInterface(DESCRIPTOR);
                if (parcel.readInt() != 0) {
                    deviceInfo = DeviceInfo.CREATOR.createFromParcel(parcel);
                }
                onConnect(deviceInfo);
                parcel2.writeNoException();
                return true;
            } else if (i == 2) {
                parcel.enforceInterface(DESCRIPTOR);
                if (parcel.readInt() != 0) {
                    deviceInfo = DeviceInfo.CREATOR.createFromParcel(parcel);
                }
                onDisconnect(deviceInfo);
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

    /* loaded from: classes.dex */
    public static class Default implements IConnectStateListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.android.dlna.service.sdk.IConnectStateListener
        public void onConnect(DeviceInfo deviceInfo) {
        }

        @Override // com.android.dlna.service.sdk.IConnectStateListener
        public void onDisconnect(DeviceInfo deviceInfo) {
        }
    }
}
