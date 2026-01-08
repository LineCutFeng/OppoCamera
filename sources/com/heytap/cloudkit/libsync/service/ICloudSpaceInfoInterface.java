package com.heytap.cloudkit.libsync.service;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes6.dex */
public interface ICloudSpaceInfoInterface extends IInterface {
    void onResult(CloudSpaceInfo cloudSpaceInfo);

    /* loaded from: classes6.dex */
    public static abstract class Stub extends Binder implements ICloudSpaceInfoInterface {
        private static final String DESCRIPTOR = "com.heytap.cloudkit.libsync.service.ICloudSpaceInfoInterface";
        static final int TRANSACTION_onResult = 1;

        /* loaded from: classes6.dex */
        public static class Proxy implements ICloudSpaceInfoInterface {
            public static ICloudSpaceInfoInterface sDefaultImpl;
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

            @Override // com.heytap.cloudkit.libsync.service.ICloudSpaceInfoInterface
            public void onResult(CloudSpaceInfo cloudSpaceInfo) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (cloudSpaceInfo != null) {
                        obtain.writeInt(1);
                        cloudSpaceInfo.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(1, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onResult(cloudSpaceInfo);
                    }
                } finally {
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static ICloudSpaceInfoInterface asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof ICloudSpaceInfoInterface)) {
                return new Proxy(iBinder);
            }
            return (ICloudSpaceInfoInterface) queryLocalInterface;
        }

        public static ICloudSpaceInfoInterface getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(ICloudSpaceInfoInterface iCloudSpaceInfoInterface) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            } else if (iCloudSpaceInfoInterface == null) {
                return false;
            } else {
                Proxy.sDefaultImpl = iCloudSpaceInfoInterface;
                return true;
            }
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            CloudSpaceInfo cloudSpaceInfo;
            if (i == 1) {
                parcel.enforceInterface(DESCRIPTOR);
                if (parcel.readInt() != 0) {
                    cloudSpaceInfo = CloudSpaceInfo.CREATOR.createFromParcel(parcel);
                } else {
                    cloudSpaceInfo = null;
                }
                onResult(cloudSpaceInfo);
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

    /* loaded from: classes6.dex */
    public static class Default implements ICloudSpaceInfoInterface {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSpaceInfoInterface
        public void onResult(CloudSpaceInfo cloudSpaceInfo) {
        }
    }
}
