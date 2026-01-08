package com.oplus.aiunit.vision;

import androidx.room.EntityInsertionAdapter;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.heytap.cloudkit.libcommon.db.CloudDataBase;
import com.heytap.cloudkit.libsync.service.CloudIOFile;

/* compiled from: CloudIOFileRoomDao_CloudCkSpecialBase_Impl.java */
/* loaded from: classes6.dex */
public final class og3 extends EntityInsertionAdapter<CloudIOFile> {
    public og3(CloudDataBase cloudDataBase) {
        super(cloudDataBase);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.sqlite.db.SupportSQLiteStatement, java.lang.Object] */
    @Override // androidx.room.EntityInsertionAdapter
    public final void bind(SupportSQLiteStatement supportSQLiteStatement, CloudIOFile cloudIOFile) {
        CloudIOFile cloudIOFile2 = cloudIOFile;
        if (cloudIOFile2.getRecordId() == null) {
            supportSQLiteStatement.bindNull(1);
        } else {
            supportSQLiteStatement.bindString(1, cloudIOFile2.getRecordId());
        }
        if (cloudIOFile2.getModule() == null) {
            supportSQLiteStatement.bindNull(2);
        } else {
            supportSQLiteStatement.bindString(2, cloudIOFile2.getModule());
        }
        if (cloudIOFile2.getZone() == null) {
            supportSQLiteStatement.bindNull(3);
        } else {
            supportSQLiteStatement.bindString(3, cloudIOFile2.getZone());
        }
        supportSQLiteStatement.bindLong(4, (long) cloudIOFile2.getType());
        if (cloudIOFile2.getFileUri() == null) {
            supportSQLiteStatement.bindNull(5);
        } else {
            supportSQLiteStatement.bindString(5, cloudIOFile2.getFileUri());
        }
        if (cloudIOFile2.getMd5() == null) {
            supportSQLiteStatement.bindNull(6);
        } else {
            supportSQLiteStatement.bindString(6, cloudIOFile2.getMd5());
        }
        if (cloudIOFile2.getCloudId() == null) {
            supportSQLiteStatement.bindNull(7);
        } else {
            supportSQLiteStatement.bindString(7, cloudIOFile2.getCloudId());
        }
        if (cloudIOFile2.getFilePath() == null) {
            supportSQLiteStatement.bindNull(8);
        } else {
            supportSQLiteStatement.bindString(8, cloudIOFile2.getFilePath());
        }
        if (cloudIOFile2.getShareInfo() == null) {
            supportSQLiteStatement.bindNull(9);
        } else {
            supportSQLiteStatement.bindString(9, cloudIOFile2.getShareInfo());
        }
        if (cloudIOFile2.getCacheUri() == null) {
            supportSQLiteStatement.bindNull(10);
        } else {
            supportSQLiteStatement.bindString(10, cloudIOFile2.getCacheUri());
        }
        if (cloudIOFile2.getCloudThumbInfo() == null) {
            supportSQLiteStatement.bindNull(11);
        } else {
            supportSQLiteStatement.bindString(11, cloudIOFile2.getCloudThumbInfo());
        }
        supportSQLiteStatement.bindLong(12, (long) cloudIOFile2.getPriority());
        if (cloudIOFile2.getExtra() == null) {
            supportSQLiteStatement.bindNull(13);
        } else {
            supportSQLiteStatement.bindString(13, cloudIOFile2.getExtra());
        }
        if (cloudIOFile2.getServerExtra() == null) {
            supportSQLiteStatement.bindNull(14);
        } else {
            supportSQLiteStatement.bindString(14, cloudIOFile2.getServerExtra());
        }
        if (cloudIOFile2.getCheckPayload() == null) {
            supportSQLiteStatement.bindNull(15);
        } else {
            supportSQLiteStatement.bindString(15, cloudIOFile2.getCheckPayload());
        }
        supportSQLiteStatement.bindLong(16, (long) cloudIOFile2.getLimitType());
        supportSQLiteStatement.bindLong(17, cloudIOFile2.getId());
        supportSQLiteStatement.bindLong(18, cloudIOFile2.getFileSize());
        supportSQLiteStatement.bindLong(19, (long) cloudIOFile2.getStatus());
        if (cloudIOFile2.getSliceRuleId() == null) {
            supportSQLiteStatement.bindNull(20);
        } else {
            supportSQLiteStatement.bindString(20, cloudIOFile2.getSliceRuleId());
        }
        if (cloudIOFile2.getSpaceId() == null) {
            supportSQLiteStatement.bindNull(21);
        } else {
            supportSQLiteStatement.bindString(21, cloudIOFile2.getSpaceId());
        }
        if (cloudIOFile2.getIoUrl() == null) {
            supportSQLiteStatement.bindNull(22);
        } else {
            supportSQLiteStatement.bindString(22, cloudIOFile2.getIoUrl());
        }
        if (cloudIOFile2.getCompleteUrl() == null) {
            supportSQLiteStatement.bindNull(23);
        } else {
            supportSQLiteStatement.bindString(23, cloudIOFile2.getCompleteUrl());
        }
        supportSQLiteStatement.bindLong(24, (long) cloudIOFile2.getErrorCode());
        supportSQLiteStatement.bindLong(25, (long) cloudIOFile2.getSubErrorCode());
        if (cloudIOFile2.getErrorMsg() == null) {
            supportSQLiteStatement.bindNull(26);
        } else {
            supportSQLiteStatement.bindString(26, cloudIOFile2.getErrorMsg());
        }
        supportSQLiteStatement.bindLong(27, cloudIOFile2.getUpdateTime());
        supportSQLiteStatement.bindLong(28, (long) cloudIOFile2.getIgnoreSpaceLogic());
        if (cloudIOFile2.getServerMd5() == null) {
            supportSQLiteStatement.bindNull(29);
        } else {
            supportSQLiteStatement.bindString(29, cloudIOFile2.getServerMd5());
        }
        supportSQLiteStatement.bindLong(30, (long) cloudIOFile2.getSubDownloadType());
        supportSQLiteStatement.bindLong(31, (long) cloudIOFile2.getIsSupportRange());
    }

    @Override // androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "INSERT OR REPLACE INTO `CloudIOFile` (`record_id`,`module`,`zone`,`type`,`file_uri`,`md5`,`cloud_id`,`file_path`,`share_info`,`cache_uri`,`thumb_info`,`priority`,`extra`,`server_extra`,`check_payload`,`limit_type`,`_id`,`file_size`,`status`,`slice_rule_id`,`space_id`,`io_url`,`complete_url`,`error_code`,`sub_error_code`,`error_msg`,`update_time`,`ignore_space_logic`,`server_md5`,`sub_download_type`,`download_support_range`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
    }
}
