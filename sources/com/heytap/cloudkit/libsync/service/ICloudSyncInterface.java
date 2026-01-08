package com.heytap.cloudkit.libsync.service;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.heytap.cloudkit.libsync.bean.CloudApplySpaceRequest;
import com.heytap.cloudkit.libsync.service.ICloudApplySpaceInterface;
import com.heytap.cloudkit.libsync.service.ICloudBackupMetaDataInterface;
import com.heytap.cloudkit.libsync.service.ICloudIOFileInterface;
import com.heytap.cloudkit.libsync.service.ICloudQueryIOInterface;
import com.heytap.cloudkit.libsync.service.ICloudRecoveryMetaDataInterface;
import com.heytap.cloudkit.libsync.service.ICloudSpaceInfoInterface;

/* loaded from: classes6.dex */
public interface ICloudSyncInterface extends IInterface {
    void applySpace(String str, String str2, CloudDataType cloudDataType, CloudApplySpaceRequest cloudApplySpaceRequest, ICloudApplySpaceInterface iCloudApplySpaceInterface);

    void cancelIOSpeedLimiter();

    void clearSysVersion(String str, String str2, CloudDataType cloudDataType);

    void clearSysVersionByDataType(CloudDataType cloudDataType);

    void clearSysVersionByModule(String str, CloudDataType cloudDataType);

    void clearUserStatus();

    void completeRecoveryMetaData(String str, String str2, boolean z, CloudDataType cloudDataType, long j);

    void deleteAllTransferFiles();

    void deleteMetaDataBackupResponseFile(CloudDataType cloudDataType, String str, String str2);

    void deleteMetaDataRecoveryResponseFile(CloudDataType cloudDataType, String str, String str2);

    void deleteRepeatRecords(CloudDataType cloudDataType);

    void deleteTransferFile(CloudIOFile cloudIOFile, CloudDataType cloudDataType);

    void deleteTransferFilesByDataType(CloudDataType cloudDataType);

    void deleteTransferFilesByModule(String str);

    void deleteTransferFilesByModuleZone(String str, String str2);

    void getCloudSpaceInfo(ICloudSpaceInfoInterface iCloudSpaceInfoInterface);

    CloudMetaDataServerCount getMetaDataServerCount(String str, String str2, String str3, CloudDataType cloudDataType, int i);

    int getProcessId();

    void initCloud(String str, String str2);

    void queryTransferFilesLimited(String str, String str2, CloudDataType cloudDataType, ICloudQueryIOInterface iCloudQueryIOInterface);

    void registerPush(String str);

    void setAppLifeCycleState(int i);

    void setEnableRequest(boolean z);

    void setForceSyncMark(boolean z);

    void setIOSpeedLimiter(double d, double d2, double d3);

    void setParallelFileCount(int i);

    void setParallelSliceCount(int i);

    void setTraceId(String str);

    void startBackupMetaData(String str, String str2, String str3, CloudDataType cloudDataType, int i, String str4, ICloudBackupMetaDataInterface iCloudBackupMetaDataInterface);

    void startRecoveryMetaData(String str, String str2, String str3, CloudDataType cloudDataType, int i, ICloudRecoveryMetaDataInterface iCloudRecoveryMetaDataInterface);

    void stopAllBackupAndRecoveryMetaData(int i, int i2);

    void stopAllBackupMetaData(int i, int i2);

    void stopAllRecoveryMetaData(int i, int i2);

    void stopAllTransferFiles(int i, int i2);

    void stopBackupMetaData(CloudDataType cloudDataType, String str, String str2, int i, int i2);

    void stopBackupMetaDataByDataType(CloudDataType cloudDataType, int i, int i2);

    void stopBackupMetaDataByModule(CloudDataType cloudDataType, String str, int i, int i2);

    void stopRecoveryMetaData(CloudDataType cloudDataType, String str, String str2, int i, int i2);

    void stopRecoveryMetaDataByDataType(CloudDataType cloudDataType, int i, int i2);

    void stopRecoveryMetaDataByModule(CloudDataType cloudDataType, String str, int i, int i2);

    void stopTransferFile(CloudIOFile cloudIOFile, CloudDataType cloudDataType, int i, int i2);

    void stopTransferFilesByDataType(CloudDataType cloudDataType, int i, int i2);

    void stopTransferFilesByModule(String str, int i, int i2);

    void stopTransferFilesByModuleZone(String str, String str2, int i, int i2);

    void transferFile(String str, CloudIOFile cloudIOFile, CloudDataType cloudDataType, ICloudIOFileInterface iCloudIOFileInterface);

    /* loaded from: classes6.dex */
    public static class Default implements ICloudSyncInterface {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public CloudMetaDataServerCount getMetaDataServerCount(String str, String str2, String str3, CloudDataType cloudDataType, int i) {
            return null;
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public int getProcessId() {
            return 0;
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void cancelIOSpeedLimiter() {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void clearUserStatus() {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void deleteAllTransferFiles() {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void clearSysVersionByDataType(CloudDataType cloudDataType) {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void deleteRepeatRecords(CloudDataType cloudDataType) {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void deleteTransferFilesByDataType(CloudDataType cloudDataType) {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void deleteTransferFilesByModule(String str) {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void getCloudSpaceInfo(ICloudSpaceInfoInterface iCloudSpaceInfoInterface) {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void registerPush(String str) {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void setAppLifeCycleState(int i) {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void setEnableRequest(boolean z) {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void setForceSyncMark(boolean z) {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void setParallelFileCount(int i) {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void setParallelSliceCount(int i) {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void setTraceId(String str) {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void clearSysVersionByModule(String str, CloudDataType cloudDataType) {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void deleteTransferFile(CloudIOFile cloudIOFile, CloudDataType cloudDataType) {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void deleteTransferFilesByModuleZone(String str, String str2) {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void initCloud(String str, String str2) {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void stopAllBackupAndRecoveryMetaData(int i, int i2) {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void stopAllBackupMetaData(int i, int i2) {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void stopAllRecoveryMetaData(int i, int i2) {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void stopAllTransferFiles(int i, int i2) {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void clearSysVersion(String str, String str2, CloudDataType cloudDataType) {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void deleteMetaDataBackupResponseFile(CloudDataType cloudDataType, String str, String str2) {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void deleteMetaDataRecoveryResponseFile(CloudDataType cloudDataType, String str, String str2) {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void setIOSpeedLimiter(double d, double d2, double d3) {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void stopBackupMetaDataByDataType(CloudDataType cloudDataType, int i, int i2) {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void stopRecoveryMetaDataByDataType(CloudDataType cloudDataType, int i, int i2) {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void stopTransferFilesByDataType(CloudDataType cloudDataType, int i, int i2) {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void stopTransferFilesByModule(String str, int i, int i2) {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void queryTransferFilesLimited(String str, String str2, CloudDataType cloudDataType, ICloudQueryIOInterface iCloudQueryIOInterface) {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void stopBackupMetaDataByModule(CloudDataType cloudDataType, String str, int i, int i2) {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void stopRecoveryMetaDataByModule(CloudDataType cloudDataType, String str, int i, int i2) {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void stopTransferFile(CloudIOFile cloudIOFile, CloudDataType cloudDataType, int i, int i2) {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void stopTransferFilesByModuleZone(String str, String str2, int i, int i2) {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void transferFile(String str, CloudIOFile cloudIOFile, CloudDataType cloudDataType, ICloudIOFileInterface iCloudIOFileInterface) {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void startBackupMetaData(String str, String str2, String str3, CloudDataType cloudDataType, int i, String str4, ICloudBackupMetaDataInterface iCloudBackupMetaDataInterface) {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void applySpace(String str, String str2, CloudDataType cloudDataType, CloudApplySpaceRequest cloudApplySpaceRequest, ICloudApplySpaceInterface iCloudApplySpaceInterface) {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void completeRecoveryMetaData(String str, String str2, boolean z, CloudDataType cloudDataType, long j) {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void stopBackupMetaData(CloudDataType cloudDataType, String str, String str2, int i, int i2) {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void stopRecoveryMetaData(CloudDataType cloudDataType, String str, String str2, int i, int i2) {
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void startRecoveryMetaData(String str, String str2, String str3, CloudDataType cloudDataType, int i, ICloudRecoveryMetaDataInterface iCloudRecoveryMetaDataInterface) {
        }
    }

    /* loaded from: classes6.dex */
    public static abstract class Stub extends Binder implements ICloudSyncInterface {
        private static final String DESCRIPTOR = "com.heytap.cloudkit.libsync.service.ICloudSyncInterface";
        static final int TRANSACTION_applySpace = 44;
        static final int TRANSACTION_cancelIOSpeedLimiter = 40;
        static final int TRANSACTION_clearSysVersion = 15;
        static final int TRANSACTION_clearSysVersionByDataType = 17;
        static final int TRANSACTION_clearSysVersionByModule = 16;
        static final int TRANSACTION_clearUserStatus = 4;
        static final int TRANSACTION_completeRecoveryMetaData = 14;
        static final int TRANSACTION_deleteAllTransferFiles = 38;
        static final int TRANSACTION_deleteMetaDataBackupResponseFile = 12;
        static final int TRANSACTION_deleteMetaDataRecoveryResponseFile = 13;
        static final int TRANSACTION_deleteRepeatRecords = 43;
        static final int TRANSACTION_deleteTransferFile = 34;
        static final int TRANSACTION_deleteTransferFilesByDataType = 37;
        static final int TRANSACTION_deleteTransferFilesByModule = 35;
        static final int TRANSACTION_deleteTransferFilesByModuleZone = 36;
        static final int TRANSACTION_getCloudSpaceInfo = 9;
        static final int TRANSACTION_getMetaDataServerCount = 27;
        static final int TRANSACTION_getProcessId = 1;
        static final int TRANSACTION_initCloud = 3;
        static final int TRANSACTION_queryTransferFilesLimited = 45;
        static final int TRANSACTION_registerPush = 8;
        static final int TRANSACTION_setAppLifeCycleState = 7;
        static final int TRANSACTION_setEnableRequest = 2;
        static final int TRANSACTION_setForceSyncMark = 5;
        static final int TRANSACTION_setIOSpeedLimiter = 39;
        static final int TRANSACTION_setParallelFileCount = 41;
        static final int TRANSACTION_setParallelSliceCount = 42;
        static final int TRANSACTION_setTraceId = 6;
        static final int TRANSACTION_startBackupMetaData = 10;
        static final int TRANSACTION_startRecoveryMetaData = 11;
        static final int TRANSACTION_stopAllBackupAndRecoveryMetaData = 26;
        static final int TRANSACTION_stopAllBackupMetaData = 21;
        static final int TRANSACTION_stopAllRecoveryMetaData = 25;
        static final int TRANSACTION_stopAllTransferFiles = 33;
        static final int TRANSACTION_stopBackupMetaData = 18;
        static final int TRANSACTION_stopBackupMetaDataByDataType = 20;
        static final int TRANSACTION_stopBackupMetaDataByModule = 19;
        static final int TRANSACTION_stopRecoveryMetaData = 22;
        static final int TRANSACTION_stopRecoveryMetaDataByDataType = 24;
        static final int TRANSACTION_stopRecoveryMetaDataByModule = 23;
        static final int TRANSACTION_stopTransferFile = 29;
        static final int TRANSACTION_stopTransferFilesByDataType = 32;
        static final int TRANSACTION_stopTransferFilesByModule = 30;
        static final int TRANSACTION_stopTransferFilesByModuleZone = 31;
        static final int TRANSACTION_transferFile = 28;

        /* loaded from: classes6.dex */
        public static class Proxy implements ICloudSyncInterface {
            public static ICloudSyncInterface sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void applySpace(String str, String str2, CloudDataType cloudDataType, CloudApplySpaceRequest cloudApplySpaceRequest, ICloudApplySpaceInterface iCloudApplySpaceInterface) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    if (cloudDataType != null) {
                        obtain.writeInt(1);
                        cloudDataType.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (cloudApplySpaceRequest != null) {
                        obtain.writeInt(1);
                        cloudApplySpaceRequest.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (iCloudApplySpaceInterface != null) {
                        iBinder = iCloudApplySpaceInterface.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (this.mRemote.transact(44, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().applySpace(str, str2, cloudDataType, cloudApplySpaceRequest, iCloudApplySpaceInterface);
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

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void cancelIOSpeedLimiter() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(40, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().cancelIOSpeedLimiter();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void clearSysVersion(String str, String str2, CloudDataType cloudDataType) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    if (cloudDataType != null) {
                        obtain.writeInt(1);
                        cloudDataType.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.mRemote.transact(15, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().clearSysVersion(str, str2, cloudDataType);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void clearSysVersionByDataType(CloudDataType cloudDataType) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (cloudDataType != null) {
                        obtain.writeInt(1);
                        cloudDataType.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.mRemote.transact(17, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().clearSysVersionByDataType(cloudDataType);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void clearSysVersionByModule(String str, CloudDataType cloudDataType) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    if (cloudDataType != null) {
                        obtain.writeInt(1);
                        cloudDataType.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.mRemote.transact(16, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().clearSysVersionByModule(str, cloudDataType);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void clearUserStatus() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(4, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().clearUserStatus();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void completeRecoveryMetaData(String str, String str2, boolean z, CloudDataType cloudDataType, long j) {
                int i;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    obtain.writeInt(i);
                    if (cloudDataType != null) {
                        obtain.writeInt(1);
                        cloudDataType.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeLong(j);
                    if (this.mRemote.transact(14, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().completeRecoveryMetaData(str, str2, z, cloudDataType, j);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void deleteAllTransferFiles() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(38, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().deleteAllTransferFiles();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void deleteMetaDataBackupResponseFile(CloudDataType cloudDataType, String str, String str2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (cloudDataType != null) {
                        obtain.writeInt(1);
                        cloudDataType.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    if (this.mRemote.transact(12, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().deleteMetaDataBackupResponseFile(cloudDataType, str, str2);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void deleteMetaDataRecoveryResponseFile(CloudDataType cloudDataType, String str, String str2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (cloudDataType != null) {
                        obtain.writeInt(1);
                        cloudDataType.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    if (this.mRemote.transact(13, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().deleteMetaDataRecoveryResponseFile(cloudDataType, str, str2);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void deleteRepeatRecords(CloudDataType cloudDataType) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (cloudDataType != null) {
                        obtain.writeInt(1);
                        cloudDataType.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.mRemote.transact(43, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().deleteRepeatRecords(cloudDataType);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void deleteTransferFile(CloudIOFile cloudIOFile, CloudDataType cloudDataType) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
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
                    if (this.mRemote.transact(34, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().deleteTransferFile(cloudIOFile, cloudDataType);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void deleteTransferFilesByDataType(CloudDataType cloudDataType) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (cloudDataType != null) {
                        obtain.writeInt(1);
                        cloudDataType.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.mRemote.transact(37, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().deleteTransferFilesByDataType(cloudDataType);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void deleteTransferFilesByModule(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    if (this.mRemote.transact(35, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().deleteTransferFilesByModule(str);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void deleteTransferFilesByModuleZone(String str, String str2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    if (this.mRemote.transact(36, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().deleteTransferFilesByModuleZone(str, str2);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void getCloudSpaceInfo(ICloudSpaceInfoInterface iCloudSpaceInfoInterface) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iCloudSpaceInfoInterface != null) {
                        iBinder = iCloudSpaceInfoInterface.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (this.mRemote.transact(9, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().getCloudSpaceInfo(iCloudSpaceInfoInterface);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public CloudMetaDataServerCount getMetaDataServerCount(String str, String str2, String str3, CloudDataType cloudDataType, int i) {
                CloudMetaDataServerCount cloudMetaDataServerCount;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    if (cloudDataType != null) {
                        obtain.writeInt(1);
                        cloudDataType.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeInt(i);
                    if (!this.mRemote.transact(27, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getMetaDataServerCount(str, str2, str3, cloudDataType, i);
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        cloudMetaDataServerCount = CloudMetaDataServerCount.CREATOR.createFromParcel(obtain2);
                    } else {
                        cloudMetaDataServerCount = null;
                    }
                    return cloudMetaDataServerCount;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public int getProcessId() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(1, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getProcessId();
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void initCloud(String str, String str2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    if (this.mRemote.transact(3, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().initCloud(str, str2);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void queryTransferFilesLimited(String str, String str2, CloudDataType cloudDataType, ICloudQueryIOInterface iCloudQueryIOInterface) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    if (cloudDataType != null) {
                        obtain.writeInt(1);
                        cloudDataType.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (iCloudQueryIOInterface != null) {
                        iBinder = iCloudQueryIOInterface.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (this.mRemote.transact(45, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().queryTransferFilesLimited(str, str2, cloudDataType, iCloudQueryIOInterface);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void registerPush(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    if (this.mRemote.transact(8, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().registerPush(str);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void setAppLifeCycleState(int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    if (this.mRemote.transact(7, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().setAppLifeCycleState(i);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void setEnableRequest(boolean z) {
                int i;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    obtain.writeInt(i);
                    if (this.mRemote.transact(2, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().setEnableRequest(z);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void setForceSyncMark(boolean z) {
                int i;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    obtain.writeInt(i);
                    if (this.mRemote.transact(5, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().setForceSyncMark(z);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void setIOSpeedLimiter(double d, double d2, double d3) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeDouble(d);
                    obtain.writeDouble(d2);
                    obtain.writeDouble(d3);
                    if (this.mRemote.transact(39, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().setIOSpeedLimiter(d, d2, d3);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void setParallelFileCount(int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    if (this.mRemote.transact(41, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().setParallelFileCount(i);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void setParallelSliceCount(int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    if (this.mRemote.transact(42, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().setParallelSliceCount(i);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void setTraceId(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    if (this.mRemote.transact(6, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().setTraceId(str);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void startBackupMetaData(String str, String str2, String str3, CloudDataType cloudDataType, int i, String str4, ICloudBackupMetaDataInterface iCloudBackupMetaDataInterface) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    if (cloudDataType != null) {
                        obtain.writeInt(1);
                        cloudDataType.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeInt(i);
                    obtain.writeString(str4);
                    if (iCloudBackupMetaDataInterface != null) {
                        iBinder = iCloudBackupMetaDataInterface.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (this.mRemote.transact(10, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().startBackupMetaData(str, str2, str3, cloudDataType, i, str4, iCloudBackupMetaDataInterface);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void startRecoveryMetaData(String str, String str2, String str3, CloudDataType cloudDataType, int i, ICloudRecoveryMetaDataInterface iCloudRecoveryMetaDataInterface) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    if (cloudDataType != null) {
                        obtain.writeInt(1);
                        cloudDataType.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeInt(i);
                    if (iCloudRecoveryMetaDataInterface != null) {
                        iBinder = iCloudRecoveryMetaDataInterface.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (this.mRemote.transact(11, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().startRecoveryMetaData(str, str2, str3, cloudDataType, i, iCloudRecoveryMetaDataInterface);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void stopAllBackupAndRecoveryMetaData(int i, int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    if (this.mRemote.transact(26, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().stopAllBackupAndRecoveryMetaData(i, i2);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void stopAllBackupMetaData(int i, int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    if (this.mRemote.transact(21, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().stopAllBackupMetaData(i, i2);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void stopAllRecoveryMetaData(int i, int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    if (this.mRemote.transact(25, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().stopAllRecoveryMetaData(i, i2);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void stopAllTransferFiles(int i, int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    if (this.mRemote.transact(33, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().stopAllTransferFiles(i, i2);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void stopBackupMetaData(CloudDataType cloudDataType, String str, String str2, int i, int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (cloudDataType != null) {
                        obtain.writeInt(1);
                        cloudDataType.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    if (this.mRemote.transact(18, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().stopBackupMetaData(cloudDataType, str, str2, i, i2);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void stopBackupMetaDataByDataType(CloudDataType cloudDataType, int i, int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (cloudDataType != null) {
                        obtain.writeInt(1);
                        cloudDataType.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    if (this.mRemote.transact(20, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().stopBackupMetaDataByDataType(cloudDataType, i, i2);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void stopBackupMetaDataByModule(CloudDataType cloudDataType, String str, int i, int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (cloudDataType != null) {
                        obtain.writeInt(1);
                        cloudDataType.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    if (this.mRemote.transact(19, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().stopBackupMetaDataByModule(cloudDataType, str, i, i2);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void stopRecoveryMetaData(CloudDataType cloudDataType, String str, String str2, int i, int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (cloudDataType != null) {
                        obtain.writeInt(1);
                        cloudDataType.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    if (this.mRemote.transact(22, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().stopRecoveryMetaData(cloudDataType, str, str2, i, i2);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void stopRecoveryMetaDataByDataType(CloudDataType cloudDataType, int i, int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (cloudDataType != null) {
                        obtain.writeInt(1);
                        cloudDataType.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    if (this.mRemote.transact(24, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().stopRecoveryMetaDataByDataType(cloudDataType, i, i2);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void stopRecoveryMetaDataByModule(CloudDataType cloudDataType, String str, int i, int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (cloudDataType != null) {
                        obtain.writeInt(1);
                        cloudDataType.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    if (this.mRemote.transact(23, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().stopRecoveryMetaDataByModule(cloudDataType, str, i, i2);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void stopTransferFile(CloudIOFile cloudIOFile, CloudDataType cloudDataType, int i, int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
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
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    if (this.mRemote.transact(29, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().stopTransferFile(cloudIOFile, cloudDataType, i, i2);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void stopTransferFilesByDataType(CloudDataType cloudDataType, int i, int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (cloudDataType != null) {
                        obtain.writeInt(1);
                        cloudDataType.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    if (this.mRemote.transact(32, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().stopTransferFilesByDataType(cloudDataType, i, i2);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void stopTransferFilesByModule(String str, int i, int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    if (this.mRemote.transact(30, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().stopTransferFilesByModule(str, i, i2);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void stopTransferFilesByModuleZone(String str, String str2, int i, int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    if (this.mRemote.transact(31, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().stopTransferFilesByModuleZone(str, str2, i, i2);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
            public void transferFile(String str, CloudIOFile cloudIOFile, CloudDataType cloudDataType, ICloudIOFileInterface iCloudIOFileInterface) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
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
                    if (iCloudIOFileInterface != null) {
                        iBinder = iCloudIOFileInterface.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (this.mRemote.transact(28, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().transferFile(str, cloudIOFile, cloudDataType, iCloudIOFileInterface);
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

        public static ICloudSyncInterface asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof ICloudSyncInterface)) {
                return new Proxy(iBinder);
            }
            return (ICloudSyncInterface) queryLocalInterface;
        }

        public static ICloudSyncInterface getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(ICloudSyncInterface iCloudSyncInterface) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            } else if (iCloudSyncInterface == null) {
                return false;
            } else {
                Proxy.sDefaultImpl = iCloudSyncInterface;
                return true;
            }
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i != 1598968902) {
                boolean z = false;
                CloudDataType cloudDataType = null;
                CloudDataType cloudDataType2 = null;
                CloudApplySpaceRequest cloudApplySpaceRequest = null;
                CloudDataType cloudDataType3 = null;
                CloudDataType cloudDataType4 = null;
                CloudDataType cloudDataType5 = null;
                CloudDataType cloudDataType6 = null;
                CloudDataType cloudDataType7 = null;
                CloudDataType cloudDataType8 = null;
                CloudDataType cloudDataType9 = null;
                CloudDataType cloudDataType10 = null;
                CloudDataType cloudDataType11 = null;
                CloudDataType cloudDataType12 = null;
                CloudDataType cloudDataType13 = null;
                CloudDataType cloudDataType14 = null;
                CloudDataType cloudDataType15 = null;
                CloudDataType cloudDataType16 = null;
                CloudDataType cloudDataType17 = null;
                CloudDataType cloudDataType18 = null;
                CloudDataType cloudDataType19 = null;
                CloudDataType cloudDataType20 = null;
                switch (i) {
                    case 1:
                        parcel.enforceInterface(DESCRIPTOR);
                        int processId = getProcessId();
                        parcel2.writeNoException();
                        parcel2.writeInt(processId);
                        return true;
                    case 2:
                        parcel.enforceInterface(DESCRIPTOR);
                        if (parcel.readInt() != 0) {
                            z = true;
                        }
                        setEnableRequest(z);
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        parcel.enforceInterface(DESCRIPTOR);
                        initCloud(parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        parcel.enforceInterface(DESCRIPTOR);
                        clearUserStatus();
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        parcel.enforceInterface(DESCRIPTOR);
                        if (parcel.readInt() != 0) {
                            z = true;
                        }
                        setForceSyncMark(z);
                        parcel2.writeNoException();
                        return true;
                    case 6:
                        parcel.enforceInterface(DESCRIPTOR);
                        setTraceId(parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    case 7:
                        parcel.enforceInterface(DESCRIPTOR);
                        setAppLifeCycleState(parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 8:
                        parcel.enforceInterface(DESCRIPTOR);
                        registerPush(parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    case 9:
                        parcel.enforceInterface(DESCRIPTOR);
                        getCloudSpaceInfo(ICloudSpaceInfoInterface.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 10:
                        parcel.enforceInterface(DESCRIPTOR);
                        String readString = parcel.readString();
                        String readString2 = parcel.readString();
                        String readString3 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            cloudDataType = CloudDataType.CREATOR.createFromParcel(parcel);
                        }
                        startBackupMetaData(readString, readString2, readString3, cloudDataType, parcel.readInt(), parcel.readString(), ICloudBackupMetaDataInterface.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 11:
                        parcel.enforceInterface(DESCRIPTOR);
                        String readString4 = parcel.readString();
                        String readString5 = parcel.readString();
                        String readString6 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            cloudDataType20 = CloudDataType.CREATOR.createFromParcel(parcel);
                        }
                        startRecoveryMetaData(readString4, readString5, readString6, cloudDataType20, parcel.readInt(), ICloudRecoveryMetaDataInterface.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 12:
                        parcel.enforceInterface(DESCRIPTOR);
                        if (parcel.readInt() != 0) {
                            cloudDataType19 = CloudDataType.CREATOR.createFromParcel(parcel);
                        }
                        deleteMetaDataBackupResponseFile(cloudDataType19, parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    case 13:
                        parcel.enforceInterface(DESCRIPTOR);
                        if (parcel.readInt() != 0) {
                            cloudDataType18 = CloudDataType.CREATOR.createFromParcel(parcel);
                        }
                        deleteMetaDataRecoveryResponseFile(cloudDataType18, parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    case 14:
                        parcel.enforceInterface(DESCRIPTOR);
                        String readString7 = parcel.readString();
                        String readString8 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            z = true;
                        }
                        if (parcel.readInt() != 0) {
                            cloudDataType17 = CloudDataType.CREATOR.createFromParcel(parcel);
                        }
                        completeRecoveryMetaData(readString7, readString8, z, cloudDataType17, parcel.readLong());
                        parcel2.writeNoException();
                        return true;
                    case 15:
                        parcel.enforceInterface(DESCRIPTOR);
                        String readString9 = parcel.readString();
                        String readString10 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            cloudDataType16 = CloudDataType.CREATOR.createFromParcel(parcel);
                        }
                        clearSysVersion(readString9, readString10, cloudDataType16);
                        parcel2.writeNoException();
                        return true;
                    case 16:
                        parcel.enforceInterface(DESCRIPTOR);
                        String readString11 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            cloudDataType15 = CloudDataType.CREATOR.createFromParcel(parcel);
                        }
                        clearSysVersionByModule(readString11, cloudDataType15);
                        parcel2.writeNoException();
                        return true;
                    case 17:
                        parcel.enforceInterface(DESCRIPTOR);
                        if (parcel.readInt() != 0) {
                            cloudDataType14 = CloudDataType.CREATOR.createFromParcel(parcel);
                        }
                        clearSysVersionByDataType(cloudDataType14);
                        parcel2.writeNoException();
                        return true;
                    case 18:
                        parcel.enforceInterface(DESCRIPTOR);
                        stopBackupMetaData(parcel.readInt() != 0 ? CloudDataType.CREATOR.createFromParcel(parcel) : null, parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 19:
                        parcel.enforceInterface(DESCRIPTOR);
                        if (parcel.readInt() != 0) {
                            cloudDataType13 = CloudDataType.CREATOR.createFromParcel(parcel);
                        }
                        stopBackupMetaDataByModule(cloudDataType13, parcel.readString(), parcel.readInt(), parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 20:
                        parcel.enforceInterface(DESCRIPTOR);
                        if (parcel.readInt() != 0) {
                            cloudDataType12 = CloudDataType.CREATOR.createFromParcel(parcel);
                        }
                        stopBackupMetaDataByDataType(cloudDataType12, parcel.readInt(), parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 21:
                        parcel.enforceInterface(DESCRIPTOR);
                        stopAllBackupMetaData(parcel.readInt(), parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 22:
                        parcel.enforceInterface(DESCRIPTOR);
                        stopRecoveryMetaData(parcel.readInt() != 0 ? CloudDataType.CREATOR.createFromParcel(parcel) : null, parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 23:
                        parcel.enforceInterface(DESCRIPTOR);
                        if (parcel.readInt() != 0) {
                            cloudDataType11 = CloudDataType.CREATOR.createFromParcel(parcel);
                        }
                        stopRecoveryMetaDataByModule(cloudDataType11, parcel.readString(), parcel.readInt(), parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 24:
                        parcel.enforceInterface(DESCRIPTOR);
                        if (parcel.readInt() != 0) {
                            cloudDataType10 = CloudDataType.CREATOR.createFromParcel(parcel);
                        }
                        stopRecoveryMetaDataByDataType(cloudDataType10, parcel.readInt(), parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 25:
                        parcel.enforceInterface(DESCRIPTOR);
                        stopAllRecoveryMetaData(parcel.readInt(), parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 26:
                        parcel.enforceInterface(DESCRIPTOR);
                        stopAllBackupAndRecoveryMetaData(parcel.readInt(), parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 27:
                        parcel.enforceInterface(DESCRIPTOR);
                        String readString12 = parcel.readString();
                        String readString13 = parcel.readString();
                        String readString14 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            cloudDataType9 = CloudDataType.CREATOR.createFromParcel(parcel);
                        }
                        CloudMetaDataServerCount metaDataServerCount = getMetaDataServerCount(readString12, readString13, readString14, cloudDataType9, parcel.readInt());
                        parcel2.writeNoException();
                        if (metaDataServerCount != null) {
                            parcel2.writeInt(1);
                            metaDataServerCount.writeToParcel(parcel2, 1);
                        } else {
                            parcel2.writeInt(0);
                        }
                        return true;
                    case 28:
                        parcel.enforceInterface(DESCRIPTOR);
                        String readString15 = parcel.readString();
                        CloudIOFile createFromParcel = parcel.readInt() != 0 ? CloudIOFile.CREATOR.createFromParcel(parcel) : null;
                        if (parcel.readInt() != 0) {
                            cloudDataType8 = CloudDataType.CREATOR.createFromParcel(parcel);
                        }
                        transferFile(readString15, createFromParcel, cloudDataType8, ICloudIOFileInterface.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 29:
                        parcel.enforceInterface(DESCRIPTOR);
                        CloudIOFile createFromParcel2 = parcel.readInt() != 0 ? CloudIOFile.CREATOR.createFromParcel(parcel) : null;
                        if (parcel.readInt() != 0) {
                            cloudDataType7 = CloudDataType.CREATOR.createFromParcel(parcel);
                        }
                        stopTransferFile(createFromParcel2, cloudDataType7, parcel.readInt(), parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 30:
                        parcel.enforceInterface(DESCRIPTOR);
                        stopTransferFilesByModule(parcel.readString(), parcel.readInt(), parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 31:
                        parcel.enforceInterface(DESCRIPTOR);
                        stopTransferFilesByModuleZone(parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 32:
                        parcel.enforceInterface(DESCRIPTOR);
                        if (parcel.readInt() != 0) {
                            cloudDataType6 = CloudDataType.CREATOR.createFromParcel(parcel);
                        }
                        stopTransferFilesByDataType(cloudDataType6, parcel.readInt(), parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 33:
                        parcel.enforceInterface(DESCRIPTOR);
                        stopAllTransferFiles(parcel.readInt(), parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 34:
                        parcel.enforceInterface(DESCRIPTOR);
                        CloudIOFile createFromParcel3 = parcel.readInt() != 0 ? CloudIOFile.CREATOR.createFromParcel(parcel) : null;
                        if (parcel.readInt() != 0) {
                            cloudDataType5 = CloudDataType.CREATOR.createFromParcel(parcel);
                        }
                        deleteTransferFile(createFromParcel3, cloudDataType5);
                        parcel2.writeNoException();
                        return true;
                    case 35:
                        parcel.enforceInterface(DESCRIPTOR);
                        deleteTransferFilesByModule(parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    case 36:
                        parcel.enforceInterface(DESCRIPTOR);
                        deleteTransferFilesByModuleZone(parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    case 37:
                        parcel.enforceInterface(DESCRIPTOR);
                        if (parcel.readInt() != 0) {
                            cloudDataType4 = CloudDataType.CREATOR.createFromParcel(parcel);
                        }
                        deleteTransferFilesByDataType(cloudDataType4);
                        parcel2.writeNoException();
                        return true;
                    case 38:
                        parcel.enforceInterface(DESCRIPTOR);
                        deleteAllTransferFiles();
                        parcel2.writeNoException();
                        return true;
                    case 39:
                        parcel.enforceInterface(DESCRIPTOR);
                        setIOSpeedLimiter(parcel.readDouble(), parcel.readDouble(), parcel.readDouble());
                        parcel2.writeNoException();
                        return true;
                    case 40:
                        parcel.enforceInterface(DESCRIPTOR);
                        cancelIOSpeedLimiter();
                        parcel2.writeNoException();
                        return true;
                    case 41:
                        parcel.enforceInterface(DESCRIPTOR);
                        setParallelFileCount(parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 42:
                        parcel.enforceInterface(DESCRIPTOR);
                        setParallelSliceCount(parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 43:
                        parcel.enforceInterface(DESCRIPTOR);
                        if (parcel.readInt() != 0) {
                            cloudDataType3 = CloudDataType.CREATOR.createFromParcel(parcel);
                        }
                        deleteRepeatRecords(cloudDataType3);
                        parcel2.writeNoException();
                        return true;
                    case 44:
                        parcel.enforceInterface(DESCRIPTOR);
                        String readString16 = parcel.readString();
                        String readString17 = parcel.readString();
                        CloudDataType createFromParcel4 = parcel.readInt() != 0 ? CloudDataType.CREATOR.createFromParcel(parcel) : null;
                        if (parcel.readInt() != 0) {
                            cloudApplySpaceRequest = CloudApplySpaceRequest.CREATOR.createFromParcel(parcel);
                        }
                        applySpace(readString16, readString17, createFromParcel4, cloudApplySpaceRequest, ICloudApplySpaceInterface.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 45:
                        parcel.enforceInterface(DESCRIPTOR);
                        String readString18 = parcel.readString();
                        String readString19 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            cloudDataType2 = CloudDataType.CREATOR.createFromParcel(parcel);
                        }
                        queryTransferFilesLimited(readString18, readString19, cloudDataType2, ICloudQueryIOInterface.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    default:
                        return super.onTransact(i, parcel, parcel2, i2);
                }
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
}
