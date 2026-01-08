package com.heytap.cloudkit.libcommon.db;

import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomMasterTable;
import androidx.room.RoomOpenHelper;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.baidu.mapapi.SDKInitializer;
import com.oplus.aiunit.vision.de3;
import com.oplus.aiunit.vision.dg3;
import com.oplus.aiunit.vision.ee3;
import com.oplus.aiunit.vision.fe3;
import com.oplus.aiunit.vision.ge3;
import com.oplus.aiunit.vision.gk3;
import com.oplus.aiunit.vision.lk3;
import com.oplus.aiunit.vision.sv3;
import com.oplus.aiunit.vision.wq3;
import com.oplus.aiunit.vision.xq3;
import com.oplus.aiunit.vision.xv3;
import com.oplus.aiunit.vision.yg3;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppIds;
import com.oplus.tblplayer.misc.IMediaFormat;
import com.oplus.tblplayer.misc.MediaInfo;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public final class CloudCkSpecialBase_Impl extends CloudCkSpecialBase {
    public volatile lk3 h;
    public volatile yg3 i;
    public volatile xq3 j;
    public volatile xv3 k;

    @Override // androidx.room.RoomDatabase
    public final void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `CloudIOFile`");
            writableDatabase.execSQL("DELETE FROM `CloudKeyValue`");
            writableDatabase.execSQL("DELETE FROM `CloudSliceFile`");
            writableDatabase.execSQL("DELETE FROM `CloudTransferRecordEntity`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            if (!de3.b(writableDatabase, "PRAGMA wal_checkpoint(FULL)")) {
                writableDatabase.execSQL("VACUUM");
            }
        }
    }

    @Override // androidx.room.RoomDatabase
    public final InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "CloudIOFile", "CloudKeyValue", "CloudSliceFile", "CloudTransferRecordEntity");
    }

    @Override // androidx.room.RoomDatabase
    public final SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration databaseConfiguration) {
        return databaseConfiguration.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(databaseConfiguration.context).name(databaseConfiguration.name).callback(new RoomOpenHelper(databaseConfiguration, new a(), "5aeb5cc2c97320f0fe4f95d62ba679d5", "6ba3301eba1958cd65d7b9e232c324cf")).build());
    }

    @Override // com.heytap.cloudkit.libcommon.db.CloudDataBase
    public final dg3 g() {
        yg3 yg3;
        if (this.i != null) {
            return this.i;
        }
        synchronized (this) {
            if (this.i == null) {
                this.i = new yg3(this);
            }
            yg3 = this.i;
        }
        return yg3;
    }

    @Override // androidx.room.RoomDatabase
    public final Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap hashMap = new HashMap();
        hashMap.put(gk3.class, Collections.emptyList());
        hashMap.put(dg3.class, Collections.emptyList());
        hashMap.put(wq3.class, Collections.emptyList());
        hashMap.put(sv3.class, Collections.emptyList());
        return hashMap;
    }

    @Override // com.heytap.cloudkit.libcommon.db.CloudDataBase
    public final gk3 h() {
        lk3 lk3;
        if (this.h != null) {
            return this.h;
        }
        synchronized (this) {
            if (this.h == null) {
                this.h = new lk3(this);
            }
            lk3 = this.h;
        }
        return lk3;
    }

    @Override // com.heytap.cloudkit.libcommon.db.CloudDataBase
    public final wq3 i() {
        xq3 xq3;
        if (this.j != null) {
            return this.j;
        }
        synchronized (this) {
            if (this.j == null) {
                this.j = new xq3(this);
            }
            xq3 = this.j;
        }
        return xq3;
    }

    @Override // com.heytap.cloudkit.libcommon.db.CloudDataBase
    public final sv3 l() {
        xv3 xv3;
        if (this.k != null) {
            return this.k;
        }
        synchronized (this) {
            if (this.k == null) {
                this.k = new xv3(this);
            }
            xv3 = this.k;
        }
        return xv3;
    }

    /* loaded from: classes6.dex */
    public class a extends RoomOpenHelper.Delegate {
        public a() {
            super(2);
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final void createAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
            ee3.a(supportSQLiteDatabase, "CREATE TABLE IF NOT EXISTS `CloudIOFile` (`record_id` TEXT DEFAULT '', `module` TEXT DEFAULT '', `zone` TEXT DEFAULT '', `type` INTEGER NOT NULL, `file_uri` TEXT DEFAULT '', `md5` TEXT DEFAULT '', `cloud_id` TEXT DEFAULT '', `file_path` TEXT DEFAULT '', `share_info` TEXT DEFAULT '', `cache_uri` TEXT DEFAULT '', `thumb_info` TEXT DEFAULT '', `priority` INTEGER NOT NULL DEFAULT 0, `extra` TEXT DEFAULT '', `server_extra` TEXT DEFAULT '', `check_payload` TEXT DEFAULT '', `limit_type` INTEGER NOT NULL DEFAULT 0, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `file_size` INTEGER NOT NULL, `status` INTEGER NOT NULL, `slice_rule_id` TEXT DEFAULT '', `space_id` TEXT DEFAULT '', `io_url` TEXT DEFAULT '', `complete_url` TEXT DEFAULT '', `error_code` INTEGER NOT NULL, `sub_error_code` INTEGER NOT NULL, `error_msg` TEXT DEFAULT '', `update_time` INTEGER NOT NULL DEFAULT 0, `ignore_space_logic` INTEGER NOT NULL DEFAULT 0, `server_md5` TEXT DEFAULT '', `sub_download_type` INTEGER NOT NULL DEFAULT 0, `download_support_range` INTEGER NOT NULL DEFAULT 0)", "CREATE TABLE IF NOT EXISTS `CloudKeyValue` (`cloudkey` TEXT NOT NULL DEFAULT '', `cloudvalue` TEXT DEFAULT '', PRIMARY KEY(`cloudkey`))", "CREATE TABLE IF NOT EXISTS `CloudSliceFile` (`file_task_id` INTEGER NOT NULL, `size` INTEGER NOT NULL, `number` INTEGER NOT NULL, `chunk_size` INTEGER NOT NULL, `status` INTEGER NOT NULL DEFAULT 0, `error_code` INTEGER NOT NULL DEFAULT 0, `error_msg` TEXT DEFAULT '', PRIMARY KEY(`file_task_id`, `number`))", "CREATE TABLE IF NOT EXISTS `CloudTransferRecordEntity` (`_key` TEXT NOT NULL, `transfer_type` INTEGER NOT NULL, `file_size` INTEGER NOT NULL DEFAULT 0, `data` INTEGER NOT NULL, `success_count` INTEGER NOT NULL, `fail_count` INTEGER NOT NULL, PRIMARY KEY(`_key`))");
            supportSQLiteDatabase.execSQL(RoomMasterTable.CREATE_QUERY);
            supportSQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '5aeb5cc2c97320f0fe4f95d62ba679d5')");
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final void dropAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
            ee3.a(supportSQLiteDatabase, "DROP TABLE IF EXISTS `CloudIOFile`", "DROP TABLE IF EXISTS `CloudKeyValue`", "DROP TABLE IF EXISTS `CloudSliceFile`", "DROP TABLE IF EXISTS `CloudTransferRecordEntity`");
            CloudCkSpecialBase_Impl cloudCkSpecialBase_Impl = CloudCkSpecialBase_Impl.this;
            if (((RoomDatabase) cloudCkSpecialBase_Impl).mCallbacks != null) {
                int size = ((RoomDatabase) cloudCkSpecialBase_Impl).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.Callback) ((RoomDatabase) cloudCkSpecialBase_Impl).mCallbacks.get(i)).onDestructiveMigration(supportSQLiteDatabase);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final void onCreate(SupportSQLiteDatabase supportSQLiteDatabase) {
            CloudCkSpecialBase_Impl cloudCkSpecialBase_Impl = CloudCkSpecialBase_Impl.this;
            if (((RoomDatabase) cloudCkSpecialBase_Impl).mCallbacks != null) {
                int size = ((RoomDatabase) cloudCkSpecialBase_Impl).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.Callback) ((RoomDatabase) cloudCkSpecialBase_Impl).mCallbacks.get(i)).onCreate(supportSQLiteDatabase);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final void onOpen(SupportSQLiteDatabase supportSQLiteDatabase) {
            CloudCkSpecialBase_Impl cloudCkSpecialBase_Impl = CloudCkSpecialBase_Impl.this;
            ((RoomDatabase) cloudCkSpecialBase_Impl).mDatabase = supportSQLiteDatabase;
            cloudCkSpecialBase_Impl.internalInitInvalidationTracker(supportSQLiteDatabase);
            if (((RoomDatabase) cloudCkSpecialBase_Impl).mCallbacks != null) {
                int size = ((RoomDatabase) cloudCkSpecialBase_Impl).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.Callback) ((RoomDatabase) cloudCkSpecialBase_Impl).mCallbacks.get(i)).onOpen(supportSQLiteDatabase);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final void onPreMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
            DBUtil.dropFtsSyncTriggers(supportSQLiteDatabase);
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final RoomOpenHelper.ValidationResult onValidateSchema(SupportSQLiteDatabase supportSQLiteDatabase) {
            HashMap hashMap = new HashMap(31);
            hashMap.put("record_id", new TableInfo.Column("record_id", MediaInfo.RENDERER_TYPE_TEXT, false, 0, "''", 1));
            hashMap.put("module", new TableInfo.Column("module", MediaInfo.RENDERER_TYPE_TEXT, false, 0, "''", 1));
            hashMap.put("zone", new TableInfo.Column("zone", MediaInfo.RENDERER_TYPE_TEXT, false, 0, "''", 1));
            hashMap.put("type", new TableInfo.Column("type", "INTEGER", true, 0, null, 1));
            hashMap.put("file_uri", new TableInfo.Column("file_uri", MediaInfo.RENDERER_TYPE_TEXT, false, 0, "''", 1));
            hashMap.put("md5", new TableInfo.Column("md5", MediaInfo.RENDERER_TYPE_TEXT, false, 0, "''", 1));
            hashMap.put("cloud_id", new TableInfo.Column("cloud_id", MediaInfo.RENDERER_TYPE_TEXT, false, 0, "''", 1));
            hashMap.put(Constants.MessagerConstants.INTENT_GET_FD_FILE_PATH, new TableInfo.Column(Constants.MessagerConstants.INTENT_GET_FD_FILE_PATH, MediaInfo.RENDERER_TYPE_TEXT, false, 0, "''", 1));
            hashMap.put("share_info", new TableInfo.Column("share_info", MediaInfo.RENDERER_TYPE_TEXT, false, 0, "''", 1));
            hashMap.put("cache_uri", new TableInfo.Column("cache_uri", MediaInfo.RENDERER_TYPE_TEXT, false, 0, "''", 1));
            hashMap.put("thumb_info", new TableInfo.Column("thumb_info", MediaInfo.RENDERER_TYPE_TEXT, false, 0, "''", 1));
            hashMap.put(IMediaFormat.KEY_PRIORITY, new TableInfo.Column(IMediaFormat.KEY_PRIORITY, "INTEGER", true, 0, "0", 1));
            hashMap.put("extra", new TableInfo.Column("extra", MediaInfo.RENDERER_TYPE_TEXT, false, 0, "''", 1));
            hashMap.put("server_extra", new TableInfo.Column("server_extra", MediaInfo.RENDERER_TYPE_TEXT, false, 0, "''", 1));
            hashMap.put("check_payload", new TableInfo.Column("check_payload", MediaInfo.RENDERER_TYPE_TEXT, false, 0, "''", 1));
            hashMap.put("limit_type", new TableInfo.Column("limit_type", "INTEGER", true, 0, "0", 1));
            hashMap.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1, null, 1));
            hashMap.put("file_size", new TableInfo.Column("file_size", "INTEGER", true, 0, null, 1));
            hashMap.put("status", new TableInfo.Column("status", "INTEGER", true, 0, null, 1));
            hashMap.put("slice_rule_id", new TableInfo.Column("slice_rule_id", MediaInfo.RENDERER_TYPE_TEXT, false, 0, "''", 1));
            hashMap.put("space_id", new TableInfo.Column("space_id", MediaInfo.RENDERER_TYPE_TEXT, false, 0, "''", 1));
            hashMap.put("io_url", new TableInfo.Column("io_url", MediaInfo.RENDERER_TYPE_TEXT, false, 0, "''", 1));
            hashMap.put("complete_url", new TableInfo.Column("complete_url", MediaInfo.RENDERER_TYPE_TEXT, false, 0, "''", 1));
            hashMap.put(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, new TableInfo.Column(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, "INTEGER", true, 0, null, 1));
            hashMap.put("sub_error_code", new TableInfo.Column("sub_error_code", "INTEGER", true, 0, null, 1));
            hashMap.put("error_msg", new TableInfo.Column("error_msg", MediaInfo.RENDERER_TYPE_TEXT, false, 0, "''", 1));
            hashMap.put(AppIds.UPDATE_TIME, new TableInfo.Column(AppIds.UPDATE_TIME, "INTEGER", true, 0, "0", 1));
            hashMap.put("ignore_space_logic", new TableInfo.Column("ignore_space_logic", "INTEGER", true, 0, "0", 1));
            hashMap.put("server_md5", new TableInfo.Column("server_md5", MediaInfo.RENDERER_TYPE_TEXT, false, 0, "''", 1));
            hashMap.put("sub_download_type", new TableInfo.Column("sub_download_type", "INTEGER", true, 0, "0", 1));
            TableInfo tableInfo = new TableInfo("CloudIOFile", hashMap, ge3.a(hashMap, "download_support_range", new TableInfo.Column("download_support_range", "INTEGER", true, 0, "0", 1), 0), new HashSet(0));
            TableInfo read = TableInfo.read(supportSQLiteDatabase, "CloudIOFile");
            if (!tableInfo.equals(read)) {
                return new RoomOpenHelper.ValidationResult(false, fe3.b("CloudIOFile(com.heytap.cloudkit.libsync.service.CloudIOFile).\n Expected:\n", tableInfo, "\n Found:\n", read));
            }
            HashMap hashMap2 = new HashMap(2);
            hashMap2.put("cloudkey", new TableInfo.Column("cloudkey", MediaInfo.RENDERER_TYPE_TEXT, true, 1, "''", 1));
            TableInfo tableInfo2 = new TableInfo("CloudKeyValue", hashMap2, ge3.a(hashMap2, "cloudvalue", new TableInfo.Column("cloudvalue", MediaInfo.RENDERER_TYPE_TEXT, false, 0, "''", 1), 0), new HashSet(0));
            TableInfo read2 = TableInfo.read(supportSQLiteDatabase, "CloudKeyValue");
            if (!tableInfo2.equals(read2)) {
                return new RoomOpenHelper.ValidationResult(false, fe3.b("CloudKeyValue(com.heytap.cloudkit.libcommon.db.kv.CloudKeyValue).\n Expected:\n", tableInfo2, "\n Found:\n", read2));
            }
            HashMap hashMap3 = new HashMap(7);
            hashMap3.put("file_task_id", new TableInfo.Column("file_task_id", "INTEGER", true, 1, null, 1));
            hashMap3.put("size", new TableInfo.Column("size", "INTEGER", true, 0, null, 1));
            hashMap3.put("number", new TableInfo.Column("number", "INTEGER", true, 2, null, 1));
            hashMap3.put("chunk_size", new TableInfo.Column("chunk_size", "INTEGER", true, 0, null, 1));
            hashMap3.put("status", new TableInfo.Column("status", "INTEGER", true, 0, "0", 1));
            hashMap3.put(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, new TableInfo.Column(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, "INTEGER", true, 0, "0", 1));
            TableInfo tableInfo3 = new TableInfo("CloudSliceFile", hashMap3, ge3.a(hashMap3, "error_msg", new TableInfo.Column("error_msg", MediaInfo.RENDERER_TYPE_TEXT, false, 0, "''", 1), 0), new HashSet(0));
            TableInfo read3 = TableInfo.read(supportSQLiteDatabase, "CloudSliceFile");
            if (!tableInfo3.equals(read3)) {
                return new RoomOpenHelper.ValidationResult(false, fe3.b("CloudSliceFile(com.heytap.cloudkit.libcommon.db.io.CloudSliceFile).\n Expected:\n", tableInfo3, "\n Found:\n", read3));
            }
            HashMap hashMap4 = new HashMap(6);
            hashMap4.put("_key", new TableInfo.Column("_key", MediaInfo.RENDERER_TYPE_TEXT, true, 1, null, 1));
            hashMap4.put("transfer_type", new TableInfo.Column("transfer_type", "INTEGER", true, 0, null, 1));
            hashMap4.put("file_size", new TableInfo.Column("file_size", "INTEGER", true, 0, "0", 1));
            hashMap4.put("data", new TableInfo.Column("data", "INTEGER", true, 0, null, 1));
            hashMap4.put("success_count", new TableInfo.Column("success_count", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo4 = new TableInfo("CloudTransferRecordEntity", hashMap4, ge3.a(hashMap4, "fail_count", new TableInfo.Column("fail_count", "INTEGER", true, 0, null, 1), 0), new HashSet(0));
            TableInfo read4 = TableInfo.read(supportSQLiteDatabase, "CloudTransferRecordEntity");
            if (!tableInfo4.equals(read4)) {
                return new RoomOpenHelper.ValidationResult(false, fe3.b("CloudTransferRecordEntity(com.heytap.cloudkit.libcommon.db.io.CloudTransferRecordEntity).\n Expected:\n", tableInfo4, "\n Found:\n", read4));
            }
            return new RoomOpenHelper.ValidationResult(true, null);
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final void onPostMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
        }
    }
}
