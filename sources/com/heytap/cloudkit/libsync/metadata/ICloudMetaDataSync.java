package com.heytap.cloudkit.libsync.metadata;

import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.metadata.adapter.ICloudMetaDataBackupAction;
import com.heytap.cloudkit.libsync.metadata.adapter.ICloudMetaDataRecoveryAction;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudMetaDataServerCount;

/* loaded from: classes6.dex */
public interface ICloudMetaDataSync {
    CloudKitError clearSysVersion(String str, String str2, CloudDataType cloudDataType);

    void clearSysVersionByDataType(CloudDataType cloudDataType);

    void clearSysVersionByModule(String str, CloudDataType cloudDataType);

    void completeRecovery(String str, String str2, boolean z, CloudDataType cloudDataType, long j);

    CloudMetaDataServerCount getServerCount(String str, String str2, String str3, CloudDataType cloudDataType, int i);

    void startBackup(String str, String str2, String str3, CloudDataType cloudDataType, int i, ICloudMetaDataBackupAction iCloudMetaDataBackupAction);

    void startRecovery(String str, String str2, String str3, CloudDataType cloudDataType, int i, ICloudMetaDataRecoveryAction iCloudMetaDataRecoveryAction);

    void stopAllBackup(int i, int i2);

    void stopAllBackupAndRecovery(int i, int i2);

    void stopAllRecovery(int i, int i2);

    void stopBackup(CloudDataType cloudDataType, String str, String str2, int i, int i2);

    void stopBackupByDataType(CloudDataType cloudDataType, int i, int i2);

    void stopBackupByModule(CloudDataType cloudDataType, String str, int i, int i2);

    void stopRecovery(CloudDataType cloudDataType, String str, String str2, int i, int i2);

    void stopRecoveryByDataType(CloudDataType cloudDataType, int i, int i2);

    void stopRecoveryByModule(CloudDataType cloudDataType, String str, int i, int i2);
}
