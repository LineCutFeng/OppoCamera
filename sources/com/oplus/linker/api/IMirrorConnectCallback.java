package com.oplus.linker.api;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes11.dex */
public interface IMirrorConnectCallback extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.linker.api.IMirrorConnectCallback";

    void onMirrorStarted(DisplayDevice displayDevice);

    /* loaded from: classes11.dex */
    public static abstract class Stub extends Binder implements IMirrorConnectCallback {
        static final int TRANSACTION_onMirrorStarted = 1;

        /* loaded from: classes11.dex */
        public static class Proxy implements IMirrorConnectCallback {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IMirrorConnectCallback.DESCRIPTOR;
            }

            @Override // com.oplus.linker.api.IMirrorConnectCallback
            public void onMirrorStarted(DisplayDevice displayDevice) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IMirrorConnectCallback.DESCRIPTOR);
                    if (displayDevice != null) {
                        obtain.writeInt(1);
                        displayDevice.writeToParcel(obtain, 0);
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
        }

        public Stub() {
            attachInterface(this, IMirrorConnectCallback.DESCRIPTOR);
        }

        public static IMirrorConnectCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IMirrorConnectCallback.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IMirrorConnectCallback)) {
                return new Proxy(iBinder);
            }
            return (IMirrorConnectCallback) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            DisplayDevice displayDevice;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IMirrorConnectCallback.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IMirrorConnectCallback.DESCRIPTOR);
                return true;
            } else if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                Parcelable.Creator<DisplayDevice> creator = DisplayDevice.CREATOR;
                if (parcel.readInt() != 0) {
                    displayDevice = creator.createFromParcel(parcel);
                } else {
                    displayDevice = null;
                }
                onMirrorStarted(displayDevice);
                parcel2.writeNoException();
                return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* loaded from: classes11.dex */
    public static class Default implements IMirrorConnectCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.linker.api.IMirrorConnectCallback
        public void onMirrorStarted(DisplayDevice displayDevice) {
        }
    }
}
