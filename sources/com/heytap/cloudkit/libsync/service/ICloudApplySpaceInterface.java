package com.heytap.cloudkit.libsync.service;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.heytap.cloudkit.libsync.bean.CloudApplySpaceResult;

/* loaded from: classes6.dex */
public interface ICloudApplySpaceInterface extends IInterface {
    void onResult(String str, CloudApplySpaceResult cloudApplySpaceResult);

    /* loaded from: classes6.dex */
    public static abstract class Stub extends Binder implements ICloudApplySpaceInterface {
        private static final String DESCRIPTOR = "com.heytap.cloudkit.libsync.service.ICloudApplySpaceInterface";
        static final int TRANSACTION_onResult = 1;

        /* loaded from: classes6.dex */
        public static class Proxy implements ICloudApplySpaceInterface {
            public static ICloudApplySpaceInterface sDefaultImpl;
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

            @Override // com.heytap.cloudkit.libsync.service.ICloudApplySpaceInterface
            public void onResult(String str, CloudApplySpaceResult cloudApplySpaceResult) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    if (cloudApplySpaceResult != null) {
                        obtain.writeInt(1);
                        cloudApplySpaceResult.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(1, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onResult(str, cloudApplySpaceResult);
                    }
                } finally {
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static ICloudApplySpaceInterface asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof ICloudApplySpaceInterface)) {
                return new Proxy(iBinder);
            }
            return (ICloudApplySpaceInterface) queryLocalInterface;
        }

        public static ICloudApplySpaceInterface getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(ICloudApplySpaceInterface iCloudApplySpaceInterface) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            } else if (iCloudApplySpaceInterface == null) {
                return false;
            } else {
                Proxy.sDefaultImpl = iCloudApplySpaceInterface;
                return true;
            }
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            CloudApplySpaceResult cloudApplySpaceResult;
            if (i == 1) {
                parcel.enforceInterface(DESCRIPTOR);
                String readString = parcel.readString();
                if (parcel.readInt() != 0) {
                    cloudApplySpaceResult = CloudApplySpaceResult.CREATOR.createFromParcel(parcel);
                } else {
                    cloudApplySpaceResult = null;
                }
                onResult(readString, cloudApplySpaceResult);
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
    public static class Default implements ICloudApplySpaceInterface {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudApplySpaceInterface
        public void onResult(String str, CloudApplySpaceResult cloudApplySpaceResult) {
        }
    }
}
