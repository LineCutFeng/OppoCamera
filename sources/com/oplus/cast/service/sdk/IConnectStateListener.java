package com.oplus.cast.service.sdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes7.dex */
public interface IConnectStateListener extends IInterface {
    void alterDeviceInfo(DeviceInfo deviceInfo);

    void onConnect(DeviceInfo deviceInfo);

    void onDisconnect(DeviceInfo deviceInfo);

    void onError(ErrorInfo errorInfo);

    void onTalkbackStatus(int i);

    /* loaded from: classes7.dex */
    public static abstract class Stub extends Binder implements IConnectStateListener {
        private static final String DESCRIPTOR = "com.oplus.cast.service.sdk.IConnectStateListener";
        static final int TRANSACTION_alterDeviceInfo = 3;
        static final int TRANSACTION_onConnect = 1;
        static final int TRANSACTION_onDisconnect = 2;
        static final int TRANSACTION_onError = 4;
        static final int TRANSACTION_onTalkbackStatus = 5;

        /* loaded from: classes7.dex */
        public static class Proxy implements IConnectStateListener {
            public static IConnectStateListener sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.oplus.cast.service.sdk.IConnectStateListener
            public void alterDeviceInfo(DeviceInfo deviceInfo) {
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
                    if (this.mRemote.transact(3, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().alterDeviceInfo(deviceInfo);
                    }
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
                return Stub.DESCRIPTOR;
            }

            @Override // com.oplus.cast.service.sdk.IConnectStateListener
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

            @Override // com.oplus.cast.service.sdk.IConnectStateListener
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

            @Override // com.oplus.cast.service.sdk.IConnectStateListener
            public void onError(ErrorInfo errorInfo) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (errorInfo != null) {
                        obtain.writeInt(1);
                        errorInfo.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.mRemote.transact(4, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onError(errorInfo);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IConnectStateListener
            public void onTalkbackStatus(int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    if (this.mRemote.transact(5, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onTalkbackStatus(i);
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
            ErrorInfo errorInfo = null;
            DeviceInfo deviceInfo2 = null;
            DeviceInfo deviceInfo3 = null;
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
                    deviceInfo3 = DeviceInfo.CREATOR.createFromParcel(parcel);
                }
                onDisconnect(deviceInfo3);
                parcel2.writeNoException();
                return true;
            } else if (i == 3) {
                parcel.enforceInterface(DESCRIPTOR);
                if (parcel.readInt() != 0) {
                    deviceInfo2 = DeviceInfo.CREATOR.createFromParcel(parcel);
                }
                alterDeviceInfo(deviceInfo2);
                parcel2.writeNoException();
                return true;
            } else if (i == 4) {
                parcel.enforceInterface(DESCRIPTOR);
                if (parcel.readInt() != 0) {
                    errorInfo = ErrorInfo.CREATOR.createFromParcel(parcel);
                }
                onError(errorInfo);
                parcel2.writeNoException();
                return true;
            } else if (i == 5) {
                parcel.enforceInterface(DESCRIPTOR);
                onTalkbackStatus(parcel.readInt());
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

    /* loaded from: classes7.dex */
    public static class Default implements IConnectStateListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.cast.service.sdk.IConnectStateListener
        public void alterDeviceInfo(DeviceInfo deviceInfo) {
        }

        @Override // com.oplus.cast.service.sdk.IConnectStateListener
        public void onConnect(DeviceInfo deviceInfo) {
        }

        @Override // com.oplus.cast.service.sdk.IConnectStateListener
        public void onDisconnect(DeviceInfo deviceInfo) {
        }

        @Override // com.oplus.cast.service.sdk.IConnectStateListener
        public void onError(ErrorInfo errorInfo) {
        }

        @Override // com.oplus.cast.service.sdk.IConnectStateListener
        public void onTalkbackStatus(int i) {
        }
    }
}
