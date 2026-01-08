package com.heytap.cloudkit.libsync.service;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import java.util.List;

/* loaded from: classes6.dex */
public interface ICloudQueryIOInterface extends IInterface {
    void onResult(String str, CloudKitError cloudKitError, List<CloudIOFile> list);

    /* loaded from: classes6.dex */
    public static abstract class Stub extends Binder implements ICloudQueryIOInterface {
        private static final String DESCRIPTOR = "com.heytap.cloudkit.libsync.service.ICloudQueryIOInterface";
        static final int TRANSACTION_onResult = 1;

        /* loaded from: classes6.dex */
        public static class Proxy implements ICloudQueryIOInterface {
            public static ICloudQueryIOInterface sDefaultImpl;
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

            @Override // com.heytap.cloudkit.libsync.service.ICloudQueryIOInterface
            public void onResult(String str, CloudKitError cloudKitError, List<CloudIOFile> list) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    if (cloudKitError != null) {
                        obtain.writeInt(1);
                        cloudKitError.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeTypedList(list);
                    if (this.mRemote.transact(1, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onResult(str, cloudKitError, list);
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

        public static ICloudQueryIOInterface asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof ICloudQueryIOInterface)) {
                return new Proxy(iBinder);
            }
            return (ICloudQueryIOInterface) queryLocalInterface;
        }

        public static ICloudQueryIOInterface getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(ICloudQueryIOInterface iCloudQueryIOInterface) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            } else if (iCloudQueryIOInterface == null) {
                return false;
            } else {
                Proxy.sDefaultImpl = iCloudQueryIOInterface;
                return true;
            }
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            CloudKitError cloudKitError;
            if (i == 1) {
                parcel.enforceInterface(DESCRIPTOR);
                String readString = parcel.readString();
                if (parcel.readInt() != 0) {
                    cloudKitError = CloudKitError.CREATOR.createFromParcel(parcel);
                } else {
                    cloudKitError = null;
                }
                onResult(readString, cloudKitError, parcel.createTypedArrayList(CloudIOFile.CREATOR));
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

    /* loaded from: classes6.dex */
    public static class Default implements ICloudQueryIOInterface {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudQueryIOInterface
        public void onResult(String str, CloudKitError cloudKitError, List<CloudIOFile> list) {
        }
    }
}
