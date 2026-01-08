package com.heytap.cloudkit.libsync.service;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;

/* loaded from: classes6.dex */
public interface ICloudIOFileInterface extends IInterface {
    void onFinish(String str, CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudKitError cloudKitError);

    void onProgress(String str, CloudIOFile cloudIOFile, CloudDataType cloudDataType, double d);

    /* loaded from: classes6.dex */
    public static abstract class Stub extends Binder implements ICloudIOFileInterface {
        private static final String DESCRIPTOR = "com.heytap.cloudkit.libsync.service.ICloudIOFileInterface";
        static final int TRANSACTION_onFinish = 2;
        static final int TRANSACTION_onProgress = 1;

        /* loaded from: classes6.dex */
        public static class Proxy implements ICloudIOFileInterface {
            public static ICloudIOFileInterface sDefaultImpl;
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

            @Override // com.heytap.cloudkit.libsync.service.ICloudIOFileInterface
            public void onFinish(String str, CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudKitError cloudKitError) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    if (cloudIOFile != null) {
                        obtain.writeInt(1);
                        cloudIOFile.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (cloudDataType != null) {
                        obtain.writeInt(1);
                        cloudDataType.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (cloudKitError != null) {
                        obtain.writeInt(1);
                        cloudKitError.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(2, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onFinish(str, cloudIOFile, cloudDataType, cloudKitError);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudIOFileInterface
            public void onProgress(String str, CloudIOFile cloudIOFile, CloudDataType cloudDataType, double d) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    if (cloudIOFile != null) {
                        obtain.writeInt(1);
                        cloudIOFile.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (cloudDataType != null) {
                        obtain.writeInt(1);
                        cloudDataType.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeDouble(d);
                    if (!this.mRemote.transact(1, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onProgress(str, cloudIOFile, cloudDataType, d);
                    }
                } finally {
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static ICloudIOFileInterface asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof ICloudIOFileInterface)) {
                return new Proxy(iBinder);
            }
            return (ICloudIOFileInterface) queryLocalInterface;
        }

        public static ICloudIOFileInterface getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(ICloudIOFileInterface iCloudIOFileInterface) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            } else if (iCloudIOFileInterface == null) {
                return false;
            } else {
                Proxy.sDefaultImpl = iCloudIOFileInterface;
                return true;
            }
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            CloudIOFile cloudIOFile;
            CloudIOFile cloudIOFile2;
            CloudDataType cloudDataType;
            CloudDataType cloudDataType2 = null;
            CloudKitError cloudKitError = null;
            if (i == 1) {
                parcel.enforceInterface(DESCRIPTOR);
                String readString = parcel.readString();
                if (parcel.readInt() != 0) {
                    cloudIOFile = CloudIOFile.CREATOR.createFromParcel(parcel);
                } else {
                    cloudIOFile = null;
                }
                if (parcel.readInt() != 0) {
                    cloudDataType2 = CloudDataType.CREATOR.createFromParcel(parcel);
                }
                onProgress(readString, cloudIOFile, cloudDataType2, parcel.readDouble());
                return true;
            } else if (i == 2) {
                parcel.enforceInterface(DESCRIPTOR);
                String readString2 = parcel.readString();
                if (parcel.readInt() != 0) {
                    cloudIOFile2 = CloudIOFile.CREATOR.createFromParcel(parcel);
                } else {
                    cloudIOFile2 = null;
                }
                if (parcel.readInt() != 0) {
                    cloudDataType = CloudDataType.CREATOR.createFromParcel(parcel);
                } else {
                    cloudDataType = null;
                }
                if (parcel.readInt() != 0) {
                    cloudKitError = CloudKitError.CREATOR.createFromParcel(parcel);
                }
                onFinish(readString2, cloudIOFile2, cloudDataType, cloudKitError);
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
    public static class Default implements ICloudIOFileInterface {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudIOFileInterface
        public void onFinish(String str, CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudKitError cloudKitError) {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudIOFileInterface
        public void onProgress(String str, CloudIOFile cloudIOFile, CloudDataType cloudDataType, double d) {
        }
    }
}
