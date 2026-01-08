package com.heytap.cloudkit.libsync.metadata.adapter;

import android.os.RemoteException;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.metadata.helper.MetaDataFileHelper;
import com.heytap.cloudkit.libsync.metadata.helper.Utils;
import com.heytap.cloudkit.libsync.metadata.track.CloudMetaDataTrack;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudBackupResponseData;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudMetaDataRecord;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.ICloudBackupMetaDataInterface;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.tsb;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.List;

/* loaded from: classes6.dex */
public class CloudMetaDataBackupIpcAdapter implements ICloudMetaDataBackupAction {
    private static final String TAG = "CloudMetaDataBackupIpcAdapter";
    private final ICloudBackupMetaDataInterface mBackupCallback;
    private int mBatchUploadCount;
    private final CloudDataType mCloudDataType;
    private final String mInputDataSource;
    private boolean mIsFirstBatch;
    private JsonReader mJsonReader;
    private final String mModule;
    private String mOutputDataSource;
    private final int mRecordTypeVersion;
    private final String mRequestSource;
    private final String mZone;

    public CloudMetaDataBackupIpcAdapter(String str, String str2, String str3, CloudDataType cloudDataType, int i, String str4, ICloudBackupMetaDataInterface iCloudBackupMetaDataInterface) {
        this.mModule = str;
        this.mZone = str2;
        this.mRequestSource = str3;
        this.mCloudDataType = cloudDataType;
        this.mRecordTypeVersion = i;
        this.mInputDataSource = str4;
        this.mBackupCallback = iCloudBackupMetaDataInterface;
    }

    private CloudKitError finishBatchUpload(CloudBackupResponseData cloudBackupResponseData, boolean z) {
        if (cloudBackupResponseData == null) {
            return CloudKitError.ERROR_BACKUP_RESPONSE_DATA_NULL;
        }
        el3.d(TAG, String.format("finishBatchUpload, module = %s, zone = %s, isFirstBatch = %b, isLastBatch = %b", this.mModule, this.mZone, Boolean.valueOf(this.mIsFirstBatch), Boolean.valueOf(z)));
        el3.d(TAG, "finishBatchUpload CloudBackupResponseData content = " + cloudBackupResponseData);
        el3.d(TAG, "finishBatchUpload backup response filepath = " + this.mOutputDataSource);
        MetaDataFileHelper.createFileIfNotExist(this.mOutputDataSource);
        try {
            MetaDataFileHelper.writeMetaDataBatchList(this.mOutputDataSource, cloudBackupResponseData, new TypeToken<CloudBackupResponseData>() { // from class: com.heytap.cloudkit.libsync.metadata.adapter.CloudMetaDataBackupIpcAdapter.2
            }.getType(), this.mIsFirstBatch, z, true);
            return CloudKitError.NO_ERROR;
        } catch (IOException e) {
            e.printStackTrace();
            el3.d(TAG, "finishBatchUpload exception = " + e.toString());
            return CloudKitError.createByFormat(CloudKitError.ERROR_BACKUP_RESPONSE_FILE_IO_EXCEPTION, e.toString());
        }
    }

    private CloudKitError prepareUploadBatchData(List<CloudMetaDataRecord> list) {
        CloudKitError cloudKitError = CloudKitError.NO_ERROR;
        if (!list.isEmpty()) {
            list.clear();
        }
        el3.d(TAG, "prepareUploadBatchData isFirstBatch = " + this.mIsFirstBatch);
        Gson create = new GsonBuilder().create();
        try {
            if (this.mIsFirstBatch) {
                this.mJsonReader.beginArray();
            }
            Type type = new TypeToken<CloudMetaDataRecord>() { // from class: com.heytap.cloudkit.libsync.metadata.adapter.CloudMetaDataBackupIpcAdapter.1
            }.getType();
            int i = 0;
            while (this.mJsonReader.hasNext() && i < this.mBatchUploadCount) {
                list.add((CloudMetaDataRecord) create.fromJson(this.mJsonReader, type));
                i++;
            }
            if (this.mIsFirstBatch && list.isEmpty()) {
                cloudKitError = CloudKitError.ERROR_BACKUP_FILE_CONTENT_EMPTY;
            }
            if (this.mJsonReader.hasNext() || !list.isEmpty()) {
                return cloudKitError;
            }
            this.mJsonReader.endArray();
            this.mJsonReader.close();
            return cloudKitError;
        } catch (JsonSyntaxException e) {
            e.printStackTrace();
            el3.d(TAG, "prepareUploadBatchData exception = " + e.toString());
            return CloudKitError.createByFormat(CloudKitError.ERROR_BACKUP_FILE_CONTENT_PARSE, e.toString());
        } catch (IOException e2) {
            e2.printStackTrace();
            el3.d(TAG, "prepareUploadBatchData exception = " + e2.toString());
            return CloudKitError.createByFormat(CloudKitError.ERROR_BACKUP_FILE_IO_EXCEPTION, e2.toString());
        }
    }

    @Override // com.heytap.cloudkit.libsync.metadata.adapter.ICloudMetaDataBackupAction
    public void afterSuccess(String str) {
        CloudMetaDataTrack.startBackupMetaDataImpl(this.mModule, str, this.mRequestSource, this.mCloudDataType.getType(), this.mOutputDataSource);
    }

    @Override // com.heytap.cloudkit.libsync.metadata.adapter.ICloudMetaDataBackupAction
    public CloudKitError checkInputDataSource() {
        if (TextUtils.isEmpty(this.mInputDataSource)) {
            return CloudKitError.ERROR_BACKUP_FILE_URI_EMPTY;
        }
        File file = new File(this.mInputDataSource);
        if (!file.exists()) {
            return CloudKitError.ERROR_BACKUP_FILE_NOT_EXIST;
        }
        if (file.isDirectory()) {
            return CloudKitError.ERROR_BACKUP_FILE_IS_DIRECTORY;
        }
        if (file.length() == 0) {
            return CloudKitError.ERROR_BACKUP_FILE_CONTENT_EMPTY;
        }
        return CloudKitError.NO_ERROR;
    }

    @Override // com.heytap.cloudkit.libsync.metadata.adapter.ICloudMetaDataBackupAction
    public void init(int i) {
        this.mBatchUploadCount = i;
        this.mJsonReader = null;
        this.mIsFirstBatch = false;
        String backupResponseFilePath = MetaDataFileHelper.getBackupResponseFilePath(Utils.getKey(this.mCloudDataType, this.mModule, this.mZone));
        this.mOutputDataSource = backupResponseFilePath;
        MetaDataFileHelper.deleteFile(tsb.b, backupResponseFilePath);
    }

    @Override // com.heytap.cloudkit.libsync.metadata.adapter.ICloudMetaDataBackupAction
    public CloudKitError obtainBatchUploadList(List<CloudMetaDataRecord> list) {
        list.clear();
        if (this.mJsonReader == null) {
            try {
                this.mJsonReader = new JsonReader(new FileReader(this.mInputDataSource));
                this.mIsFirstBatch = true;
            } catch (FileNotFoundException e) {
                e.printStackTrace();
                el3.d(TAG, "json reader exception = " + e.toString());
                return CloudKitError.createByFormat(CloudKitError.ERROR_BACKUP_FILE_NOT_FOUND_OR_INACCESSIBLE, e.toString());
            }
        } else {
            this.mIsFirstBatch = false;
        }
        return prepareUploadBatchData(list);
    }

    @Override // com.heytap.cloudkit.libsync.metadata.adapter.ICloudMetaDataBackupAction
    public void onError(CloudKitError cloudKitError) {
        ICloudBackupMetaDataInterface iCloudBackupMetaDataInterface;
        if (cloudKitError != null && (iCloudBackupMetaDataInterface = this.mBackupCallback) != null) {
            try {
                iCloudBackupMetaDataInterface.onError(this.mModule, this.mZone, cloudKitError, this.mCloudDataType);
            } catch (RemoteException e) {
                el3.b(TAG, "onBackupError RemoteException:" + e.getMessage());
            }
        }
    }

    @Override // com.heytap.cloudkit.libsync.metadata.adapter.ICloudMetaDataBackupAction
    public void onSuccess() {
        ICloudBackupMetaDataInterface iCloudBackupMetaDataInterface = this.mBackupCallback;
        if (iCloudBackupMetaDataInterface != null) {
            try {
                iCloudBackupMetaDataInterface.onSuccess(this.mModule, this.mZone, this.mOutputDataSource, this.mCloudDataType);
            } catch (RemoteException e) {
                el3.b(TAG, "onBackupSuccess RemoteException:" + e.getMessage());
            }
        }
    }

    @Override // com.heytap.cloudkit.libsync.metadata.adapter.ICloudMetaDataBackupAction
    public CloudKitError saveBatchResponseData(CloudBackupResponseData cloudBackupResponseData) {
        boolean z;
        try {
            z = !this.mJsonReader.hasNext();
        } catch (IOException e) {
            e.printStackTrace();
            z = false;
        }
        return finishBatchUpload(cloudBackupResponseData, z);
    }

    @Override // com.heytap.cloudkit.libsync.metadata.adapter.ICloudMetaDataBackupAction
    public void prepareNextBackup() {
    }
}
