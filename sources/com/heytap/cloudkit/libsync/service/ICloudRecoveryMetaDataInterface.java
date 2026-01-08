package com.heytap.cloudkit.libsync.service;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;

/* loaded from: classes6.dex */
public interface ICloudRecoveryMetaDataInterface extends IInterface {
    void onError(String str, String str2, CloudKitError cloudKitError, CloudDataType cloudDataType);

    void onSuccess(String str, String str2, String str3, CloudDataType cloudDataType, boolean z, long j, long j2);

    /* loaded from: classes6.dex */
    public static abstract class Stub extends Binder implements ICloudRecoveryMetaDataInterface {
        private static final String DESCRIPTOR = "com.heytap.cloudkit.libsync.service.ICloudRecoveryMetaDataInterface";
        static final int TRANSACTION_onError = 2;
        static final int TRANSACTION_onSuccess = 1;

        /* loaded from: classes6.dex */
        public static class Proxy implements ICloudRecoveryMetaDataInterface {
            public static ICloudRecoveryMetaDataInterface sDefaultImpl;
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

            @Override // com.heytap.cloudkit.libsync.service.ICloudRecoveryMetaDataInterface
            public void onError(String str, String str2, CloudKitError cloudKitError, CloudDataType cloudDataType) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    if (cloudKitError != null) {
                        obtain.writeInt(1);
                        cloudKitError.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (cloudDataType != null) {
                        obtain.writeInt(1);
                        cloudDataType.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(2, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onError(str, str2, cloudKitError, cloudDataType);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudRecoveryMetaDataInterface
            public void onSuccess(String str, String str2, String str3, CloudDataType cloudDataType, boolean z, long j, long j2) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    int i = 0;
                    if (cloudDataType != null) {
                        obtain.writeInt(1);
                        cloudDataType.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (z) {
                        i = 1;
                    }
                    obtain.writeInt(i);
                    obtain.writeLong(j);
                    obtain.writeLong(j2);
                    if (!this.mRemote.transact(1, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onSuccess(str, str2, str3, cloudDataType, z, j, j2);
                    }
                } finally {
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static ICloudRecoveryMetaDataInterface asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof ICloudRecoveryMetaDataInterface)) {
                return new Proxy(iBinder);
            }
            return (ICloudRecoveryMetaDataInterface) queryLocalInterface;
        }

        public static ICloudRecoveryMetaDataInterface getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(ICloudRecoveryMetaDataInterface iCloudRecoveryMetaDataInterface) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            } else if (iCloudRecoveryMetaDataInterface == null) {
                return false;
            } else {
                Proxy.sDefaultImpl = iCloudRecoveryMetaDataInterface;
                return true;
            }
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            boolean z;
            CloudKitError cloudKitError;
            CloudDataType cloudDataType = null;
            if (i == 1) {
                parcel.enforceInterface(DESCRIPTOR);
                String readString = parcel.readString();
                String readString2 = parcel.readString();
                String readString3 = parcel.readString();
                if (parcel.readInt() != 0) {
                    cloudDataType = CloudDataType.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                onSuccess(readString, readString2, readString3, cloudDataType, z, parcel.readLong(), parcel.readLong());
                return true;
            } else if (i == 2) {
                parcel.enforceInterface(DESCRIPTOR);
                String readString4 = parcel.readString();
                String readString5 = parcel.readString();
                if (parcel.readInt() != 0) {
                    cloudKitError = CloudKitError.CREATOR.createFromParcel(parcel);
                } else {
                    cloudKitError = null;
                }
                if (parcel.readInt() != 0) {
                    cloudDataType = CloudDataType.CREATOR.createFromParcel(parcel);
                }
                onError(readString4, readString5, cloudKitError, cloudDataType);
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
    public static class Default implements ICloudRecoveryMetaDataInterface {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudRecoveryMetaDataInterface
        public void onError(String str, String str2, CloudKitError cloudKitError, CloudDataType cloudDataType) {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudRecoveryMetaDataInterface
        public void onSuccess(String str, String str2, String str3, CloudDataType cloudDataType, boolean z, long j, long j2) {
        }
    }
}
