package com.oplus.linker.api;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes11.dex */
public interface IConnectDeviceCallback extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.linker.api.IConnectDeviceCallback";

    void onConnected(DisplayDevice displayDevice, boolean z);

    void onDisconnected(DisplayDevice displayDevice, boolean z);

    /* loaded from: classes11.dex */
    public static abstract class Stub extends Binder implements IConnectDeviceCallback {
        static final int TRANSACTION_onConnected = 1;
        static final int TRANSACTION_onDisconnected = 2;

        /* loaded from: classes11.dex */
        public static class Proxy implements IConnectDeviceCallback {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IConnectDeviceCallback.DESCRIPTOR;
            }

            @Override // com.oplus.linker.api.IConnectDeviceCallback
            public void onConnected(DisplayDevice displayDevice, boolean z) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IConnectDeviceCallback.DESCRIPTOR);
                    if (displayDevice != null) {
                        obtain.writeInt(1);
                        displayDevice.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.linker.api.IConnectDeviceCallback
            public void onDisconnected(DisplayDevice displayDevice, boolean z) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IConnectDeviceCallback.DESCRIPTOR);
                    if (displayDevice != null) {
                        obtain.writeInt(1);
                        displayDevice.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IConnectDeviceCallback.DESCRIPTOR);
        }

        public static IConnectDeviceCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IConnectDeviceCallback.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IConnectDeviceCallback)) {
                return new Proxy(iBinder);
            }
            return (IConnectDeviceCallback) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IConnectDeviceCallback.DESCRIPTOR);
            }
            if (i != 1598968902) {
                DisplayDevice displayDevice = null;
                boolean z = false;
                if (i == 1) {
                    Parcelable.Creator<DisplayDevice> creator = DisplayDevice.CREATOR;
                    if (parcel.readInt() != 0) {
                        displayDevice = creator.createFromParcel(parcel);
                    }
                    DisplayDevice displayDevice2 = displayDevice;
                    if (parcel.readInt() != 0) {
                        z = true;
                    }
                    onConnected(displayDevice2, z);
                } else if (i != 2) {
                    return super.onTransact(i, parcel, parcel2, i2);
                } else {
                    Parcelable.Creator<DisplayDevice> creator2 = DisplayDevice.CREATOR;
                    if (parcel.readInt() != 0) {
                        displayDevice = creator2.createFromParcel(parcel);
                    }
                    DisplayDevice displayDevice3 = displayDevice;
                    if (parcel.readInt() != 0) {
                        z = true;
                    }
                    onDisconnected(displayDevice3, z);
                }
                parcel2.writeNoException();
                return true;
            }
            parcel2.writeString(IConnectDeviceCallback.DESCRIPTOR);
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* loaded from: classes11.dex */
    public static class Default implements IConnectDeviceCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.linker.api.IConnectDeviceCallback
        public void onConnected(DisplayDevice displayDevice, boolean z) {
        }

        @Override // com.oplus.linker.api.IConnectDeviceCallback
        public void onDisconnected(DisplayDevice displayDevice, boolean z) {
        }
    }
}
