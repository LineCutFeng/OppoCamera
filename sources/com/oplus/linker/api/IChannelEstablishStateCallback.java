package com.oplus.linker.api;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes11.dex */
public interface IChannelEstablishStateCallback extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.linker.api.IChannelEstablishStateCallback";

    void onChannelDisconnected();

    void onChannelReady(DisplayDevice displayDevice);

    /* loaded from: classes11.dex */
    public static class Default implements IChannelEstablishStateCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.linker.api.IChannelEstablishStateCallback
        public void onChannelDisconnected() {
        }

        @Override // com.oplus.linker.api.IChannelEstablishStateCallback
        public void onChannelReady(DisplayDevice displayDevice) {
        }
    }

    /* loaded from: classes11.dex */
    public static abstract class Stub extends Binder implements IChannelEstablishStateCallback {
        static final int TRANSACTION_onChannelDisconnected = 2;
        static final int TRANSACTION_onChannelReady = 1;

        /* loaded from: classes11.dex */
        public static class Proxy implements IChannelEstablishStateCallback {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IChannelEstablishStateCallback.DESCRIPTOR;
            }

            @Override // com.oplus.linker.api.IChannelEstablishStateCallback
            public void onChannelDisconnected() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IChannelEstablishStateCallback.DESCRIPTOR);
                    this.mRemote.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.linker.api.IChannelEstablishStateCallback
            public void onChannelReady(DisplayDevice displayDevice) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IChannelEstablishStateCallback.DESCRIPTOR);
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
            attachInterface(this, IChannelEstablishStateCallback.DESCRIPTOR);
        }

        public static IChannelEstablishStateCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IChannelEstablishStateCallback.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IChannelEstablishStateCallback)) {
                return new Proxy(iBinder);
            }
            return (IChannelEstablishStateCallback) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            DisplayDevice displayDevice;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IChannelEstablishStateCallback.DESCRIPTOR);
            }
            if (i != 1598968902) {
                if (i == 1) {
                    Parcelable.Creator<DisplayDevice> creator = DisplayDevice.CREATOR;
                    if (parcel.readInt() != 0) {
                        displayDevice = creator.createFromParcel(parcel);
                    } else {
                        displayDevice = null;
                    }
                    onChannelReady(displayDevice);
                } else if (i != 2) {
                    return super.onTransact(i, parcel, parcel2, i2);
                } else {
                    onChannelDisconnected();
                }
                parcel2.writeNoException();
                return true;
            }
            parcel2.writeString(IChannelEstablishStateCallback.DESCRIPTOR);
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
