package com.heytap.cloudkit.libsync.service;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.baidu.mapapi.SDKInitializer;
import com.heytap.cloudkit.libcommon.bean.io.CloudIOStatus;
import com.heytap.cloudkit.libcommon.bean.io.CloudIOType;
import com.oplus.aiunit.vision.zm7;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppIds;
import com.oplus.tblplayer.misc.IMediaFormat;

@Entity(tableName = "CloudIOFile")
/* loaded from: classes6.dex */
public class CloudIOFile implements Parcelable {
    public static final Parcelable.Creator<CloudIOFile> CREATOR = new Parcelable.Creator<CloudIOFile>() { // from class: com.heytap.cloudkit.libsync.service.CloudIOFile.1
        @Override // android.os.Parcelable.Creator
        public CloudIOFile createFromParcel(Parcel parcel) {
            return new CloudIOFile(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public CloudIOFile[] newArray(int i) {
            return new CloudIOFile[i];
        }
    };
    @ColumnInfo(defaultValue = "", name = "cache_uri")
    private String cacheUri;
    @ColumnInfo(defaultValue = "", name = "check_payload")
    private String checkPayload;
    @ColumnInfo(defaultValue = "", name = "cloud_id")
    private String cloudId;
    @ColumnInfo(defaultValue = "", name = "thumb_info")
    private String cloudThumbInfo;
    @ColumnInfo(defaultValue = "", name = "complete_url")
    private String completeUrl;
    @ColumnInfo(name = SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE)
    private int errorCode;
    @ColumnInfo(defaultValue = "", name = "error_msg")
    private String errorMsg;
    @ColumnInfo(defaultValue = "", name = "extra")
    private String extra;
    @ColumnInfo(defaultValue = "", name = Constants.MessagerConstants.INTENT_GET_FD_FILE_PATH)
    private String filePath;
    @ColumnInfo(name = "file_size")
    private long fileSize;
    @ColumnInfo(defaultValue = "", name = "file_uri")
    private String fileUri;
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "_id")
    private long id;
    @ColumnInfo(defaultValue = "0", name = "ignore_space_logic")
    private int ignoreSpaceLogic;
    @ColumnInfo(defaultValue = "", name = "io_url")
    private String ioUrl;
    @ColumnInfo(defaultValue = "0", name = "download_support_range")
    private int isSupportRange;
    @ColumnInfo(defaultValue = "0", name = "limit_type")
    private int limitType;
    @ColumnInfo(defaultValue = "", name = "md5")
    private String md5;
    @ColumnInfo(defaultValue = "", name = "module")
    private String module;
    @ColumnInfo(defaultValue = "0", name = IMediaFormat.KEY_PRIORITY)
    private int priority;
    @ColumnInfo(defaultValue = "", name = "record_id")
    private String recordId;
    @ColumnInfo(defaultValue = "", name = "server_extra")
    private String serverExtra;
    @ColumnInfo(defaultValue = "", name = "server_md5")
    private String serverMd5;
    @ColumnInfo(defaultValue = "", name = "share_info")
    private String shareInfo;
    @ColumnInfo(defaultValue = "", name = "slice_rule_id")
    private String sliceRuleId;
    @ColumnInfo(defaultValue = "", name = "space_id")
    private String spaceId;
    @ColumnInfo(name = "status")
    private int status;
    @ColumnInfo(defaultValue = "0", name = "sub_download_type")
    private int subDownloadType;
    @ColumnInfo(name = "sub_error_code")
    private int subErrorCode;
    @ColumnInfo(name = "type")
    private int type;
    @ColumnInfo(defaultValue = "0", name = AppIds.UPDATE_TIME)
    private long updateTime;
    @ColumnInfo(defaultValue = "", name = "zone")
    private String zone;

    public CloudIOFile() {
        this.recordId = "";
        this.module = "";
        this.zone = "";
        this.type = CloudIOType.UPLOAD.getType();
        this.fileUri = "";
        this.cloudId = "";
        this.filePath = "";
        this.shareInfo = "";
        this.cacheUri = "";
        this.cloudThumbInfo = "";
        this.priority = 0;
        this.extra = "";
        this.serverExtra = "";
        this.checkPayload = "";
        this.limitType = 0;
        this.id = 0;
        this.fileSize = 0;
        this.status = CloudIOStatus.INIT.getStatus();
        this.sliceRuleId = "";
        this.spaceId = "";
        this.ioUrl = "";
        this.completeUrl = "";
        this.errorCode = 0;
        this.subErrorCode = 0;
        this.errorMsg = "";
        this.ignoreSpaceLogic = 0;
        this.subDownloadType = CloudDownloadSubType.CLOUD_ID.getType();
        this.isSupportRange = CloudUrlRangeType.NOT.getType();
    }

    public static CloudIOFile createDownloadFile(String str, String str2, String str3, String str4, String str5, String str6) {
        return new CloudIOFile(str, str2, str3, CloudIOType.DOWNLOAD, str4, str5, str6);
    }

    public static CloudIOFile createDownloadShareFile(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        CloudIOFile cloudIOFile = new CloudIOFile(str, str2, str3, CloudIOType.DOWNLOAD, str4, str5, str6);
        cloudIOFile.setShareInfo(str7);
        return cloudIOFile;
    }

    public static CloudIOFile createDownloadShareThumbFile(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        CloudIOFile cloudIOFile = new CloudIOFile(str, str2, str3, CloudIOType.DOWNLOAD, str4, str5, str6);
        cloudIOFile.setShareInfo(str7);
        cloudIOFile.setCloudThumbInfo(str8);
        return cloudIOFile;
    }

    public static CloudIOFile createDownloadThumbFile(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        CloudIOFile cloudIOFile = new CloudIOFile(str, str2, str3, CloudIOType.DOWNLOAD, str4, str5, str6);
        cloudIOFile.setCloudThumbInfo(str7);
        return cloudIOFile;
    }

    public static CloudIOFile createUploadFile(String str, String str2, String str3, String str4) {
        return new CloudIOFile(str, str2, CloudIOType.UPLOAD, str3, str4);
    }

    public static CloudIOFile createUploadShareFile(String str, String str2, String str3, String str4, String str5) {
        CloudIOFile cloudIOFile = new CloudIOFile(str, str2, CloudIOType.UPLOAD, str3, str4);
        cloudIOFile.setShareInfo(str5);
        return cloudIOFile;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCacheUri() {
        return this.cacheUri;
    }

    public String getCheckPayload() {
        return this.checkPayload;
    }

    public String getCloudId() {
        return this.cloudId;
    }

    public String getCloudThumbInfo() {
        return this.cloudThumbInfo;
    }

    public String getCompleteUrl() {
        return this.completeUrl;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public String getExtra() {
        return this.extra;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public long getFileSize() {
        return this.fileSize;
    }

    public String getFileUri() {
        return this.fileUri;
    }

    public long getId() {
        return this.id;
    }

    public int getIgnoreSpaceLogic() {
        return this.ignoreSpaceLogic;
    }

    public String getIoUrl() {
        return this.ioUrl;
    }

    public int getIsSupportRange() {
        return this.isSupportRange;
    }

    public String getKey(CloudDataType cloudDataType) {
        String str = this.module + " | " + getZone() + " | " + getType() + " | " + cloudDataType.getType();
        if (getType() == CloudIOType.UPLOAD.getType()) {
            StringBuilder b = zm7.b(str, " | ");
            b.append(this.fileUri);
            b.append(" | ");
            b.append(this.md5);
            b.append(" | ");
            b.append(this.shareInfo);
            return b.toString();
        }
        StringBuilder b2 = zm7.b(str, " | ");
        b2.append(this.filePath);
        b2.append(" | ");
        b2.append(this.md5);
        b2.append(" | ");
        b2.append(this.cloudId);
        b2.append(" | ");
        b2.append(this.cloudThumbInfo);
        b2.append(" | ");
        b2.append(this.shareInfo);
        return b2.toString();
    }

    public int getLimitType() {
        return this.limitType;
    }

    public String getMd5() {
        return this.md5;
    }

    public String getModule() {
        return this.module;
    }

    public int getPriority() {
        return this.priority;
    }

    public String getRecordId() {
        return this.recordId;
    }

    public String getServerExtra() {
        return this.serverExtra;
    }

    public String getServerMd5() {
        return this.serverMd5;
    }

    public String getShareInfo() {
        return this.shareInfo;
    }

    public String getSliceRuleId() {
        return this.sliceRuleId;
    }

    public String getSpaceId() {
        return this.spaceId;
    }

    public int getStatus() {
        return this.status;
    }

    public int getSubDownloadType() {
        return this.subDownloadType;
    }

    public int getSubErrorCode() {
        return this.subErrorCode;
    }

    public int getType() {
        return this.type;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public String getZone() {
        return this.zone;
    }

    public void readFromParcel(Parcel parcel) {
        this.recordId = parcel.readString();
        this.module = parcel.readString();
        this.zone = parcel.readString();
        this.type = parcel.readInt();
        this.fileUri = parcel.readString();
        this.md5 = parcel.readString();
        this.cloudId = parcel.readString();
        this.filePath = parcel.readString();
        this.shareInfo = parcel.readString();
        this.cacheUri = parcel.readString();
        this.priority = parcel.readInt();
        this.extra = parcel.readString();
        this.serverExtra = parcel.readString();
        this.errorCode = parcel.readInt();
        this.subErrorCode = parcel.readInt();
        this.errorMsg = parcel.readString();
        this.checkPayload = parcel.readString();
        this.limitType = parcel.readInt();
        this.id = parcel.readLong();
        this.fileSize = parcel.readLong();
        this.status = parcel.readInt();
        this.sliceRuleId = parcel.readString();
        this.spaceId = parcel.readString();
        this.ioUrl = parcel.readString();
        this.completeUrl = parcel.readString();
        this.cloudThumbInfo = parcel.readString();
        this.ignoreSpaceLogic = parcel.readInt();
        this.serverMd5 = parcel.readString();
        this.subDownloadType = parcel.readInt();
        this.isSupportRange = parcel.readInt();
    }

    public void set(CloudIOFile cloudIOFile) {
        setRecordId(cloudIOFile.getRecordId());
        setModule(cloudIOFile.getModule());
        setZone(cloudIOFile.getZone());
        setType(cloudIOFile.getType());
        setFileUri(cloudIOFile.getFileUri());
        setMd5(cloudIOFile.getMd5());
        setCloudId(cloudIOFile.getCloudId());
        setFilePath(cloudIOFile.getFilePath());
        setShareInfo(cloudIOFile.getShareInfo());
        setCacheUri(cloudIOFile.getCacheUri());
        setPriority(cloudIOFile.getPriority());
        setExtra(cloudIOFile.getExtra());
        setServerExtra(cloudIOFile.getServerExtra());
        setErrorCode(cloudIOFile.getErrorCode());
        setSubErrorCode(cloudIOFile.getSubErrorCode());
        setErrorMsg(cloudIOFile.getErrorMsg());
        setCheckPayload(cloudIOFile.getCheckPayload());
        setLimitType(cloudIOFile.getLimitType());
        setId(cloudIOFile.getId());
        setFileSize(cloudIOFile.getFileSize());
        setStatus(cloudIOFile.getStatus());
        setSliceRuleId(cloudIOFile.getSliceRuleId());
        setSpaceId(cloudIOFile.getSpaceId());
        setIoUrl(cloudIOFile.getIoUrl());
        setCompleteUrl(cloudIOFile.getCompleteUrl());
        setCloudThumbInfo(cloudIOFile.getCloudThumbInfo());
        setUpdateTime(cloudIOFile.getUpdateTime());
        setIgnoreSpaceLogic(cloudIOFile.getIgnoreSpaceLogic());
        setServerMd5(cloudIOFile.getServerMd5());
        setSubDownloadType(cloudIOFile.getSubDownloadType());
        setIsSupportRange(cloudIOFile.getIsSupportRange());
    }

    public final void setCacheUri(String str) {
        if (str == null) {
            this.cacheUri = "";
        } else {
            this.cacheUri = str;
        }
    }

    public void setCheckPayload(String str) {
        this.checkPayload = str;
    }

    public final void setCloudId(String str) {
        if (str == null) {
            this.cloudId = "";
        } else {
            this.cloudId = str;
        }
    }

    public void setCloudThumbInfo(String str) {
        this.cloudThumbInfo = str;
    }

    public void setCompleteUrl(String str) {
        if (str == null) {
            this.completeUrl = "";
        } else {
            this.completeUrl = str;
        }
    }

    public void setErrorCode(int i) {
        this.errorCode = i;
    }

    public void setErrorMsg(String str) {
        if (str == null) {
            this.errorMsg = "";
        } else {
            this.errorMsg = str;
        }
    }

    public void setExtra(String str) {
        this.extra = str;
    }

    public final void setFilePath(String str) {
        if (str == null) {
            this.filePath = "";
        } else {
            this.filePath = str;
        }
    }

    public void setFileSize(long j) {
        this.fileSize = j;
    }

    public final void setFileUri(String str) {
        if (str == null) {
            this.fileUri = "";
        } else {
            this.fileUri = str;
        }
    }

    public void setId(long j) {
        this.id = j;
    }

    public void setIgnoreSpaceLogic(int i) {
        this.ignoreSpaceLogic = i;
    }

    public void setIoUrl(String str) {
        if (str == null) {
            this.ioUrl = "";
        } else {
            this.ioUrl = str;
        }
    }

    public void setIsSupportRange(int i) {
        this.isSupportRange = i;
    }

    public void setLimitType(int i) {
        this.limitType = i;
    }

    public final void setMd5(String str) {
        if (TextUtils.isEmpty(str)) {
            this.md5 = "";
        } else {
            this.md5 = str;
        }
    }

    public final void setModule(String str) {
        if (str == null) {
            this.module = "";
        } else {
            this.module = str;
        }
    }

    public void setPriority(int i) {
        this.priority = i;
    }

    public void setRecordId(String str) {
        if (str == null) {
            this.recordId = "";
        } else {
            this.recordId = str;
        }
    }

    public void setServerExtra(String str) {
        this.serverExtra = str;
    }

    public void setServerMd5(String str) {
        this.serverMd5 = str;
    }

    public final void setShareInfo(String str) {
        if (str == null) {
            this.shareInfo = "";
        } else {
            this.shareInfo = str;
        }
    }

    public void setSliceRuleId(String str) {
        if (str == null) {
            this.sliceRuleId = "";
        } else {
            this.sliceRuleId = str;
        }
    }

    public void setSpaceId(String str) {
        if (str == null) {
            this.spaceId = "";
        } else {
            this.spaceId = str;
        }
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setSubDownloadType(int i) {
        this.subDownloadType = i;
    }

    public void setSubErrorCode(int i) {
        this.subErrorCode = i;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public void setUpdateTime(long j) {
        this.updateTime = j;
    }

    public final void setZone(String str) {
        this.zone = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.recordId);
        parcel.writeString(this.module);
        parcel.writeString(this.zone);
        parcel.writeInt(this.type);
        parcel.writeString(this.fileUri);
        parcel.writeString(this.md5);
        parcel.writeString(this.cloudId);
        parcel.writeString(this.filePath);
        parcel.writeString(this.shareInfo);
        parcel.writeString(this.cacheUri);
        parcel.writeInt(this.priority);
        parcel.writeString(this.extra);
        parcel.writeString(this.serverExtra);
        parcel.writeInt(this.errorCode);
        parcel.writeInt(this.subErrorCode);
        parcel.writeString(this.errorMsg);
        parcel.writeString(this.checkPayload);
        parcel.writeInt(this.limitType);
        parcel.writeLong(this.id);
        parcel.writeLong(this.fileSize);
        parcel.writeInt(this.status);
        parcel.writeString(this.sliceRuleId);
        parcel.writeString(this.spaceId);
        parcel.writeString(this.ioUrl);
        parcel.writeString(this.completeUrl);
        parcel.writeString(this.cloudThumbInfo);
        parcel.writeInt(this.ignoreSpaceLogic);
        parcel.writeString(this.serverMd5);
        parcel.writeInt(this.subDownloadType);
        parcel.writeInt(this.isSupportRange);
    }

    public CloudIOFile(String str, String str2, CloudIOType cloudIOType, String str3, String str4) {
        this.recordId = "";
        this.module = "";
        this.zone = "";
        this.type = CloudIOType.UPLOAD.getType();
        this.fileUri = "";
        this.cloudId = "";
        this.filePath = "";
        this.shareInfo = "";
        this.cacheUri = "";
        this.cloudThumbInfo = "";
        this.priority = 0;
        this.extra = "";
        this.serverExtra = "";
        this.checkPayload = "";
        this.limitType = 0;
        this.id = 0;
        this.fileSize = 0;
        this.status = CloudIOStatus.INIT.getStatus();
        this.sliceRuleId = "";
        this.spaceId = "";
        this.ioUrl = "";
        this.completeUrl = "";
        this.errorCode = 0;
        this.subErrorCode = 0;
        this.errorMsg = "";
        this.ignoreSpaceLogic = 0;
        this.subDownloadType = CloudDownloadSubType.CLOUD_ID.getType();
        this.isSupportRange = CloudUrlRangeType.NOT.getType();
        setRecordId("");
        setModule(str);
        setZone(str2);
        setType(cloudIOType.getType());
        setFileUri(str3);
        setMd5(str4);
        setCloudId("");
        setFilePath("");
    }

    public CloudIOFile(String str, String str2, String str3, CloudIOType cloudIOType, String str4, String str5, String str6) {
        this.recordId = "";
        this.module = "";
        this.zone = "";
        this.type = CloudIOType.UPLOAD.getType();
        this.fileUri = "";
        this.cloudId = "";
        this.filePath = "";
        this.shareInfo = "";
        this.cacheUri = "";
        this.cloudThumbInfo = "";
        this.priority = 0;
        this.extra = "";
        this.serverExtra = "";
        this.checkPayload = "";
        this.limitType = 0;
        this.id = 0;
        this.fileSize = 0;
        this.status = CloudIOStatus.INIT.getStatus();
        this.sliceRuleId = "";
        this.spaceId = "";
        this.ioUrl = "";
        this.completeUrl = "";
        this.errorCode = 0;
        this.subErrorCode = 0;
        this.errorMsg = "";
        this.ignoreSpaceLogic = 0;
        this.subDownloadType = CloudDownloadSubType.CLOUD_ID.getType();
        this.isSupportRange = CloudUrlRangeType.NOT.getType();
        setRecordId(str);
        setModule(str2);
        setZone(str3);
        setType(cloudIOType.getType());
        setFileUri("");
        setMd5(str4);
        setCloudId(str5);
        setFilePath(str6);
        setShareInfo("");
    }

    public CloudIOFile(Parcel parcel) {
        this.recordId = "";
        this.module = "";
        this.zone = "";
        this.type = CloudIOType.UPLOAD.getType();
        this.fileUri = "";
        this.cloudId = "";
        this.filePath = "";
        this.shareInfo = "";
        this.cacheUri = "";
        this.cloudThumbInfo = "";
        this.priority = 0;
        this.extra = "";
        this.serverExtra = "";
        this.checkPayload = "";
        this.limitType = 0;
        this.id = 0;
        this.fileSize = 0;
        this.status = CloudIOStatus.INIT.getStatus();
        this.sliceRuleId = "";
        this.spaceId = "";
        this.ioUrl = "";
        this.completeUrl = "";
        this.errorCode = 0;
        this.subErrorCode = 0;
        this.errorMsg = "";
        this.ignoreSpaceLogic = 0;
        this.subDownloadType = CloudDownloadSubType.CLOUD_ID.getType();
        this.isSupportRange = CloudUrlRangeType.NOT.getType();
        this.recordId = parcel.readString();
        this.module = parcel.readString();
        this.zone = parcel.readString();
        this.type = parcel.readInt();
        this.fileUri = parcel.readString();
        this.md5 = parcel.readString();
        this.cloudId = parcel.readString();
        this.filePath = parcel.readString();
        this.shareInfo = parcel.readString();
        this.cacheUri = parcel.readString();
        this.priority = parcel.readInt();
        this.extra = parcel.readString();
        this.serverExtra = parcel.readString();
        this.errorCode = parcel.readInt();
        this.subErrorCode = parcel.readInt();
        this.errorMsg = parcel.readString();
        this.checkPayload = parcel.readString();
        this.limitType = parcel.readInt();
        this.id = parcel.readLong();
        this.fileSize = parcel.readLong();
        this.status = parcel.readInt();
        this.sliceRuleId = parcel.readString();
        this.spaceId = parcel.readString();
        this.ioUrl = parcel.readString();
        this.completeUrl = parcel.readString();
        this.cloudThumbInfo = parcel.readString();
        this.ignoreSpaceLogic = parcel.readInt();
        this.serverMd5 = parcel.readString();
        this.subDownloadType = parcel.readInt();
        this.isSupportRange = parcel.readInt();
    }
}
