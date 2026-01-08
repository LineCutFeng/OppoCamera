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
import com.heytap.cloudkit.libcommon.db.track.CloudTrackEntity;
import com.oplus.aiunit.vision.br3;
import com.oplus.aiunit.vision.de3;
import com.oplus.aiunit.vision.dg3;
import com.oplus.aiunit.vision.ee3;
import com.oplus.aiunit.vision.er3;
import com.oplus.aiunit.vision.fe3;
import com.oplus.aiunit.vision.ge3;
import com.oplus.aiunit.vision.gk3;
import com.oplus.aiunit.vision.gv3;
import com.oplus.aiunit.vision.hw3;
import com.oplus.aiunit.vision.jv3;
import com.oplus.aiunit.vision.oi3;
import com.oplus.aiunit.vision.sv3;
import com.oplus.aiunit.vision.vk3;
import com.oplus.aiunit.vision.wq3;
import com.oplus.aiunit.vision.zq3;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppIds;
import com.oplus.tblplayer.misc.IMediaFormat;
import com.oplus.tblplayer.misc.MediaInfo;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public final class CloudPublicBase_Impl extends CloudPublicBase {
    public volatile er3 h;
    public volatile jv3 i;
    public volatile vk3 j;
    public volatile oi3 k;
    public volatile zq3 l;
    public volatile hw3 m;

    @Override // androidx.room.RoomDatabase
    public final void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `CloudIOFile`");
            writableDatabase.execSQL("DELETE FROM `CloudSliceRule`");
            writableDatabase.execSQL("DELETE FROM `CloudKeyValue`");
            writableDatabase.execSQL("DELETE FROM `CloudSliceFile`");
            writableDatabase.execSQL("DELETE FROM `CloudTransferRecordEntity`");
            writableDatabase.execSQL("DELETE FROM `CloudTrackEntity`");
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
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "CloudIOFile", "CloudSliceRule", "CloudKeyValue", "CloudSliceFile", "CloudTransferRecordEntity", CloudTrackEntity.TABLE_NAME);
    }

    @Override // androidx.room.RoomDatabase
    public final SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration databaseConfiguration) {
        return databaseConfiguration.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(databaseConfiguration.context).name(databaseConfiguration.name).callback(new RoomOpenHelper(databaseConfiguration, new a(), "01a376fee93ecadeb763f2eb165bfe06", "d56ee790c4f12f20b8ab6a26e6c9f45b")).build());
    }

    @Override // com.heytap.cloudkit.libcommon.db.CloudDataBase
    public final dg3 g() {
        oi3 oi3;
        if (this.k != null) {
            return this.k;
        }
        synchronized (this) {
            if (this.k == null) {
                this.k = new oi3(this);
            }
            oi3 = this.k;
        }
        return oi3;
    }

    @Override // androidx.room.RoomDatabase
    public final Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap hashMap = new HashMap();
        hashMap.put(br3.class, Collections.emptyList());
        hashMap.put(gv3.class, Collections.emptyList());
        hashMap.put(gk3.class, Collections.emptyList());
        hashMap.put(dg3.class, Collections.emptyList());
        hashMap.put(wq3.class, Collections.emptyList());
        hashMap.put(sv3.class, Collections.emptyList());
        return hashMap;
    }

    @Override // com.heytap.cloudkit.libcommon.db.CloudDataBase
    public final gk3 h() {
        vk3 vk3;
        if (this.j != null) {
            return this.j;
        }
        synchronized (this) {
            if (this.j == null) {
                this.j = new vk3(this);
            }
            vk3 = this.j;
        }
        return vk3;
    }

    @Override // com.heytap.cloudkit.libcommon.db.CloudDataBase
    public final wq3 i() {
        zq3 zq3;
        if (this.l != null) {
            return this.l;
        }
        synchronized (this) {
            if (this.l == null) {
                this.l = new zq3(this);
            }
            zq3 = this.l;
        }
        return zq3;
    }

    @Override // com.heytap.cloudkit.libcommon.db.CloudDataBase
    public final sv3 l() {
        hw3 hw3;
        if (this.m != null) {
            return this.m;
        }
        synchronized (this) {
            if (this.m == null) {
                this.m = new hw3(this);
            }
            hw3 = this.m;
        }
        return hw3;
    }

    @Override // com.heytap.cloudkit.libcommon.db.CloudPublicBase
    public final br3 m() {
        er3 er3;
        if (this.h != null) {
            return this.h;
        }
        synchronized (this) {
            if (this.h == null) {
                this.h = new er3(this);
            }
            er3 = this.h;
        }
        return er3;
    }

    @Override // com.heytap.cloudkit.libcommon.db.CloudPublicBase
    public final gv3 n() {
        jv3 jv3;
        if (this.i != null) {
            return this.i;
        }
        synchronized (this) {
            if (this.i == null) {
                this.i = new jv3(this);
            }
            jv3 = this.i;
        }
        return jv3;
    }

    /* loaded from: classes6.dex */
    public class a extends RoomOpenHelper.Delegate {
        public a() {
            super(3);
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final void createAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
            ee3.a(supportSQLiteDatabase, "CREATE TABLE IF NOT EXISTS `CloudIOFile` (`record_id` TEXT DEFAULT '', `module` TEXT DEFAULT '', `zone` TEXT DEFAULT '', `type` INTEGER NOT NULL, `file_uri` TEXT DEFAULT '', `md5` TEXT DEFAULT '', `cloud_id` TEXT DEFAULT '', `file_path` TEXT DEFAULT '', `share_info` TEXT DEFAULT '', `cache_uri` TEXT DEFAULT '', `thumb_info` TEXT DEFAULT '', `priority` INTEGER NOT NULL DEFAULT 0, `extra` TEXT DEFAULT '', `server_extra` TEXT DEFAULT '', `check_payload` TEXT DEFAULT '', `limit_type` INTEGER NOT NULL DEFAULT 0, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `file_size` INTEGER NOT NULL, `status` INTEGER NOT NULL, `slice_rule_id` TEXT DEFAULT '', `space_id` TEXT DEFAULT '', `io_url` TEXT DEFAULT '', `complete_url` TEXT DEFAULT '', `error_code` INTEGER NOT NULL, `sub_error_code` INTEGER NOT NULL, `error_msg` TEXT DEFAULT '', `update_time` INTEGER NOT NULL DEFAULT 0, `ignore_space_logic` INTEGER NOT NULL DEFAULT 0, `server_md5` TEXT DEFAULT '', `sub_download_type` INTEGER NOT NULL DEFAULT 0, `download_support_range` INTEGER NOT NULL DEFAULT 0)", "CREATE TABLE IF NOT EXISTS `CloudSliceRule` (`rule_id` TEXT NOT NULL DEFAULT '', `small_file_threshold` INTEGER NOT NULL, `enable_encryption` INTEGER NOT NULL DEFAULT false, `large_file_rules` TEXT DEFAULT '', `time` INTEGER NOT NULL DEFAULT 0, PRIMARY KEY(`rule_id`))", "CREATE TABLE IF NOT EXISTS `CloudKeyValue` (`cloudkey` TEXT NOT NULL DEFAULT '', `cloudvalue` TEXT DEFAULT '', PRIMARY KEY(`cloudkey`))", "CREATE TABLE IF NOT EXISTS `CloudSliceFile` (`file_task_id` INTEGER NOT NULL, `size` INTEGER NOT NULL, `number` INTEGER NOT NULL, `chunk_size` INTEGER NOT NULL, `status` INTEGER NOT NULL DEFAULT 0, `error_code` INTEGER NOT NULL DEFAULT 0, `error_msg` TEXT DEFAULT '', PRIMARY KEY(`file_task_id`, `number`))");
            ee3.a(supportSQLiteDatabase, "CREATE TABLE IF NOT EXISTS `CloudTransferRecordEntity` (`_key` TEXT NOT NULL, `transfer_type` INTEGER NOT NULL, `file_size` INTEGER NOT NULL DEFAULT 0, `data` INTEGER NOT NULL, `success_count` INTEGER NOT NULL, `fail_count` INTEGER NOT NULL, PRIMARY KEY(`_key`))", "CREATE TABLE IF NOT EXISTS `CloudTrackEntity` (`track_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `track_content` TEXT, `track_type` INTEGER NOT NULL)", RoomMasterTable.CREATE_QUERY, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '01a376fee93ecadeb763f2eb165bfe06')");
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final void dropAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
            ee3.a(supportSQLiteDatabase, "DROP TABLE IF EXISTS `CloudIOFile`", "DROP TABLE IF EXISTS `CloudSliceRule`", "DROP TABLE IF EXISTS `CloudKeyValue`", "DROP TABLE IF EXISTS `CloudSliceFile`");
            supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `CloudTransferRecordEntity`");
            supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `CloudTrackEntity`");
            CloudPublicBase_Impl cloudPublicBase_Impl = CloudPublicBase_Impl.this;
            if (((RoomDatabase) cloudPublicBase_Impl).mCallbacks != null) {
                int size = ((RoomDatabase) cloudPublicBase_Impl).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.Callback) ((RoomDatabase) cloudPublicBase_Impl).mCallbacks.get(i)).onDestructiveMigration(supportSQLiteDatabase);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final void onCreate(SupportSQLiteDatabase supportSQLiteDatabase) {
            CloudPublicBase_Impl cloudPublicBase_Impl = CloudPublicBase_Impl.this;
            if (((RoomDatabase) cloudPublicBase_Impl).mCallbacks != null) {
                int size = ((RoomDatabase) cloudPublicBase_Impl).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.Callback) ((RoomDatabase) cloudPublicBase_Impl).mCallbacks.get(i)).onCreate(supportSQLiteDatabase);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final void onOpen(SupportSQLiteDatabase supportSQLiteDatabase) {
            CloudPublicBase_Impl cloudPublicBase_Impl = CloudPublicBase_Impl.this;
            ((RoomDatabase) cloudPublicBase_Impl).mDatabase = supportSQLiteDatabase;
            cloudPublicBase_Impl.internalInitInvalidationTracker(supportSQLiteDatabase);
            if (((RoomDatabase) cloudPublicBase_Impl).mCallbacks != null) {
                int size = ((RoomDatabase) cloudPublicBase_Impl).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.Callback) ((RoomDatabase) cloudPublicBase_Impl).mCallbacks.get(i)).onOpen(supportSQLiteDatabase);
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
            HashMap hashMap2 = new HashMap(5);
            hashMap2.put("rule_id", new TableInfo.Column("rule_id", MediaInfo.RENDERER_TYPE_TEXT, true, 1, "''", 1));
            hashMap2.put("small_file_threshold", new TableInfo.Column("small_file_threshold", "INTEGER", true, 0, null, 1));
            hashMap2.put("enable_encryption", new TableInfo.Column("enable_encryption", "INTEGER", true, 0, GalleryOpenProvider.STRING_FALSE, 1));
            hashMap2.put("large_file_rules", new TableInfo.Column("large_file_rules", MediaInfo.RENDERER_TYPE_TEXT, false, 0, "''", 1));
            TableInfo tableInfo2 = new TableInfo("CloudSliceRule", hashMap2, ge3.a(hashMap2, "time", new TableInfo.Column("time", "INTEGER", true, 0, "0", 1), 0), new HashSet(0));
            TableInfo read2 = TableInfo.read(supportSQLiteDatabase, "CloudSliceRule");
            if (!tableInfo2.equals(read2)) {
                return new RoomOpenHelper.ValidationResult(false, fe3.b("CloudSliceRule(com.heytap.cloudkit.libcommon.db.io.CloudSliceRule).\n Expected:\n", tableInfo2, "\n Found:\n", read2));
            }
            HashMap hashMap3 = new HashMap(2);
            hashMap3.put("cloudkey", new TableInfo.Column("cloudkey", MediaInfo.RENDERER_TYPE_TEXT, true, 1, "''", 1));
            TableInfo tableInfo3 = new TableInfo("CloudKeyValue", hashMap3, ge3.a(hashMap3, "cloudvalue", new TableInfo.Column("cloudvalue", MediaInfo.RENDERER_TYPE_TEXT, false, 0, "''", 1), 0), new HashSet(0));
            TableInfo read3 = TableInfo.read(supportSQLiteDatabase, "CloudKeyValue");
            if (!tableInfo3.equals(read3)) {
                return new RoomOpenHelper.ValidationResult(false, fe3.b("CloudKeyValue(com.heytap.cloudkit.libcommon.db.kv.CloudKeyValue).\n Expected:\n", tableInfo3, "\n Found:\n", read3));
            }
            HashMap hashMap4 = new HashMap(7);
            hashMap4.put("file_task_id", new TableInfo.Column("file_task_id", "INTEGER", true, 1, null, 1));
            hashMap4.put("size", new TableInfo.Column("size", "INTEGER", true, 0, null, 1));
            hashMap4.put("number", new TableInfo.Column("number", "INTEGER", true, 2, null, 1));
            hashMap4.put("chunk_size", new TableInfo.Column("chunk_size", "INTEGER", true, 0, null, 1));
            hashMap4.put("status", new TableInfo.Column("status", "INTEGER", true, 0, "0", 1));
            hashMap4.put(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, new TableInfo.Column(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, "INTEGER", true, 0, "0", 1));
            TableInfo tableInfo4 = new TableInfo("CloudSliceFile", hashMap4, ge3.a(hashMap4, "error_msg", new TableInfo.Column("error_msg", MediaInfo.RENDERER_TYPE_TEXT, false, 0, "''", 1), 0), new HashSet(0));
            TableInfo read4 = TableInfo.read(supportSQLiteDatabase, "CloudSliceFile");
            if (!tableInfo4.equals(read4)) {
                return new RoomOpenHelper.ValidationResult(false, fe3.b("CloudSliceFile(com.heytap.cloudkit.libcommon.db.io.CloudSliceFile).\n Expected:\n", tableInfo4, "\n Found:\n", read4));
            }
            HashMap hashMap5 = new HashMap(6);
            hashMap5.put("_key", new TableInfo.Column("_key", MediaInfo.RENDERER_TYPE_TEXT, true, 1, null, 1));
            hashMap5.put("transfer_type", new TableInfo.Column("transfer_type", "INTEGER", true, 0, null, 1));
            hashMap5.put("file_size", new TableInfo.Column("file_size", "INTEGER", true, 0, "0", 1));
            hashMap5.put("data", new TableInfo.Column("data", "INTEGER", true, 0, null, 1));
            hashMap5.put("success_count", new TableInfo.Column("success_count", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo5 = new TableInfo("CloudTransferRecordEntity", hashMap5, ge3.a(hashMap5, "fail_count", new TableInfo.Column("fail_count", "INTEGER", true, 0, null, 1), 0), new HashSet(0));
            TableInfo read5 = TableInfo.read(supportSQLiteDatabase, "CloudTransferRecordEntity");
            if (!tableInfo5.equals(read5)) {
                return new RoomOpenHelper.ValidationResult(false, fe3.b("CloudTransferRecordEntity(com.heytap.cloudkit.libcommon.db.io.CloudTransferRecordEntity).\n Expected:\n", tableInfo5, "\n Found:\n", read5));
            }
            HashMap hashMap6 = new HashMap(3);
            hashMap6.put("track_id", new TableInfo.Column("track_id", "INTEGER", true, 1, null, 1));
            hashMap6.put("track_content", new TableInfo.Column("track_content", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            TableInfo tableInfo6 = new TableInfo(CloudTrackEntity.TABLE_NAME, hashMap6, ge3.a(hashMap6, "track_type", new TableInfo.Column("track_type", "INTEGER", true, 0, null, 1), 0), new HashSet(0));
            TableInfo read6 = TableInfo.read(supportSQLiteDatabase, CloudTrackEntity.TABLE_NAME);
            if (!tableInfo6.equals(read6)) {
                return new RoomOpenHelper.ValidationResult(false, fe3.b("CloudTrackEntity(com.heytap.cloudkit.libcommon.db.track.CloudTrackEntity).\n Expected:\n", tableInfo6, "\n Found:\n", read6));
            }
            return new RoomOpenHelper.ValidationResult(true, null);
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final void onPostMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
        }
    }
}
