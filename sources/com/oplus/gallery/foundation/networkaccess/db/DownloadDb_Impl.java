package com.oplus.gallery.foundation.networkaccess.db;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomMasterTable;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.aiunit.vision.at5;
import com.oplus.aiunit.vision.bt5;
import com.oplus.aiunit.vision.de3;
import com.oplus.aiunit.vision.ee3;
import com.oplus.aiunit.vision.f8n;
import com.oplus.aiunit.vision.fe3;
import com.oplus.aiunit.vision.g8n;
import com.oplus.aiunit.vision.ge3;
import com.oplus.tblplayer.misc.MediaInfo;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes9.dex */
public final class DownloadDb_Impl extends DownloadDb {

    /* renamed from: a  reason: collision with root package name */
    public volatile g8n f13981a;
    public volatile bt5 b;

    @Override // com.oplus.gallery.foundation.networkaccess.db.DownloadDb
    public final at5 c() {
        bt5 bt5;
        if (this.b != null) {
            return this.b;
        }
        synchronized (this) {
            if (this.b == null) {
                this.b = new bt5(this);
            }
            bt5 = this.b;
        }
        return bt5;
    }

    @Override // androidx.room.RoomDatabase
    public final void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `tb_url_file_map`");
            writableDatabase.execSQL("DELETE FROM `tb_download_info`");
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
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "tb_url_file_map", "tb_download_info");
    }

    @Override // androidx.room.RoomDatabase
    public final SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration databaseConfiguration) {
        return databaseConfiguration.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(databaseConfiguration.context).name(databaseConfiguration.name).callback(new RoomOpenHelper(databaseConfiguration, new a(), "0e8d9961911727e91916d5e1f4bf66ec", "51ce7b7fab7ec876ba8dbd817617bf59")).build());
    }

    @Override // com.oplus.gallery.foundation.networkaccess.db.DownloadDb
    public final f8n d() {
        g8n g8n;
        if (this.f13981a != null) {
            return this.f13981a;
        }
        synchronized (this) {
            if (this.f13981a == null) {
                this.f13981a = new g8n(this);
            }
            g8n = this.f13981a;
        }
        return g8n;
    }

    @Override // androidx.room.RoomDatabase
    public final List<Migration> getAutoMigrations(@NonNull Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> map) {
        return Arrays.asList(new Migration[0]);
    }

    @Override // androidx.room.RoomDatabase
    public final Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    public final Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap hashMap = new HashMap();
        hashMap.put(f8n.class, Collections.emptyList());
        hashMap.put(at5.class, Collections.emptyList());
        return hashMap;
    }

    /* loaded from: classes9.dex */
    public class a extends RoomOpenHelper.Delegate {
        public a() {
            super(2);
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final void createAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
            ee3.a(supportSQLiteDatabase, "CREATE TABLE IF NOT EXISTS `tb_url_file_map` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `url` TEXT NOT NULL, `filePath` TEXT NOT NULL, `mContentLength` INTEGER NOT NULL)", "CREATE TABLE IF NOT EXISTS `tb_download_info` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `filePath` TEXT NOT NULL, `partIndex` INTEGER NOT NULL, `startPos` INTEGER NOT NULL, `endPos` INTEGER NOT NULL, `downloadSize` INTEGER NOT NULL, `mFinish` INTEGER NOT NULL)", RoomMasterTable.CREATE_QUERY, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '0e8d9961911727e91916d5e1f4bf66ec')");
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final void dropAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
            supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `tb_url_file_map`");
            supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `tb_download_info`");
            DownloadDb_Impl downloadDb_Impl = DownloadDb_Impl.this;
            if (((RoomDatabase) downloadDb_Impl).mCallbacks != null) {
                int size = ((RoomDatabase) downloadDb_Impl).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.Callback) ((RoomDatabase) downloadDb_Impl).mCallbacks.get(i)).onDestructiveMigration(supportSQLiteDatabase);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final void onCreate(SupportSQLiteDatabase supportSQLiteDatabase) {
            DownloadDb_Impl downloadDb_Impl = DownloadDb_Impl.this;
            if (((RoomDatabase) downloadDb_Impl).mCallbacks != null) {
                int size = ((RoomDatabase) downloadDb_Impl).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.Callback) ((RoomDatabase) downloadDb_Impl).mCallbacks.get(i)).onCreate(supportSQLiteDatabase);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final void onOpen(SupportSQLiteDatabase supportSQLiteDatabase) {
            DownloadDb_Impl downloadDb_Impl = DownloadDb_Impl.this;
            ((RoomDatabase) downloadDb_Impl).mDatabase = supportSQLiteDatabase;
            downloadDb_Impl.internalInitInvalidationTracker(supportSQLiteDatabase);
            if (((RoomDatabase) downloadDb_Impl).mCallbacks != null) {
                int size = ((RoomDatabase) downloadDb_Impl).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.Callback) ((RoomDatabase) downloadDb_Impl).mCallbacks.get(i)).onOpen(supportSQLiteDatabase);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final void onPreMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
            DBUtil.dropFtsSyncTriggers(supportSQLiteDatabase);
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final RoomOpenHelper.ValidationResult onValidateSchema(SupportSQLiteDatabase supportSQLiteDatabase) {
            HashMap hashMap = new HashMap(4);
            hashMap.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1, null, 1));
            hashMap.put(MapBundleKey.MapObjKey.OBJ_URL, new TableInfo.Column(MapBundleKey.MapObjKey.OBJ_URL, MediaInfo.RENDERER_TYPE_TEXT, true, 0, null, 1));
            hashMap.put("filePath", new TableInfo.Column("filePath", MediaInfo.RENDERER_TYPE_TEXT, true, 0, null, 1));
            TableInfo tableInfo = new TableInfo("tb_url_file_map", hashMap, ge3.a(hashMap, "mContentLength", new TableInfo.Column("mContentLength", "INTEGER", true, 0, null, 1), 0), new HashSet(0));
            TableInfo read = TableInfo.read(supportSQLiteDatabase, "tb_url_file_map");
            if (!tableInfo.equals(read)) {
                return new RoomOpenHelper.ValidationResult(false, fe3.b("tb_url_file_map(com.oplus.gallery.foundation.networkaccess.db.beans.UrlFileMapEntity).\n Expected:\n", tableInfo, "\n Found:\n", read));
            }
            HashMap hashMap2 = new HashMap(7);
            hashMap2.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1, null, 1));
            hashMap2.put("filePath", new TableInfo.Column("filePath", MediaInfo.RENDERER_TYPE_TEXT, true, 0, null, 1));
            hashMap2.put("partIndex", new TableInfo.Column("partIndex", "INTEGER", true, 0, null, 1));
            hashMap2.put("startPos", new TableInfo.Column("startPos", "INTEGER", true, 0, null, 1));
            hashMap2.put("endPos", new TableInfo.Column("endPos", "INTEGER", true, 0, null, 1));
            hashMap2.put("downloadSize", new TableInfo.Column("downloadSize", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo2 = new TableInfo("tb_download_info", hashMap2, ge3.a(hashMap2, "mFinish", new TableInfo.Column("mFinish", "INTEGER", true, 0, null, 1), 0), new HashSet(0));
            TableInfo read2 = TableInfo.read(supportSQLiteDatabase, "tb_download_info");
            if (!tableInfo2.equals(read2)) {
                return new RoomOpenHelper.ValidationResult(false, fe3.b("tb_download_info(com.oplus.gallery.foundation.networkaccess.db.beans.DownloadInfoEntity).\n Expected:\n", tableInfo2, "\n Found:\n", read2));
            }
            return new RoomOpenHelper.ValidationResult(true, null);
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final void onPostMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
        }
    }
}
