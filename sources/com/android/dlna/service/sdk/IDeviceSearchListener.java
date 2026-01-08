package com.android.dlna.service.sdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.List;

/* loaded from: classes.dex */
public interface IDeviceSearchListener extends IInterface {
    void onDeviceSearched(int i, List<DeviceInfo> list);

    /* loaded from: classes.dex */
    public static abstract class Stub extends Binder implements IDeviceSearchListener {
        private static final String DESCRIPTOR = "com.android.dlna.service.sdk.IDeviceSearchListener";
        static final int TRANSACTION_onDeviceSearched = 1;

        /* loaded from: classes.dex */
        public static class Proxy implements IDeviceSearchListener {
            public static IDeviceSearchListener sDefaultImpl;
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

            @Override // com.android.dlna.service.sdk.IDeviceSearchListener
            public void onDeviceSearched(int i, List<DeviceInfo> list) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeTypedList(list);
                    if (this.mRemote.transact(1, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onDeviceSearched(i, list);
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

        public static IDeviceSearchListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IDeviceSearchListener)) {
                return new Proxy(iBinder);
            }
            return (IDeviceSearchListener) queryLocalInterface;
        }

        public static IDeviceSearchListener getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IDeviceSearchListener iDeviceSearchListener) {
            if (Proxy.sDefaultImpl != null || iDeviceSearchListener == null) {
                return false;
            }
            Proxy.sDefaultImpl = iDeviceSearchListener;
            return true;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1) {
                parcel.enforceInterface(DESCRIPTOR);
                onDeviceSearched(parcel.readInt(), parcel.createTypedArrayList(DeviceInfo.CREATOR));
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
    public static class Default implements IDeviceSearchListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.android.dlna.service.sdk.IDeviceSearchListener
        public void onDeviceSearched(int i, List<DeviceInfo> list) {
        }
    }
}
