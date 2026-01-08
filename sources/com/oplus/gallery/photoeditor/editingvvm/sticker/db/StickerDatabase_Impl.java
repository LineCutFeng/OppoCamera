package com.oplus.gallery.photoeditor.editingvvm.sticker.db;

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
import com.oplus.aiunit.vision.de3;
import com.oplus.aiunit.vision.eal;
import com.oplus.aiunit.vision.ee3;
import com.oplus.aiunit.vision.fe3;
import com.oplus.aiunit.vision.ge3;
import com.oplus.aiunit.vision.q9l;
import com.oplus.aiunit.vision.u9l;
import com.oplus.aiunit.vision.y9l;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.tblplayer.misc.MediaInfo;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes10.dex */
public final class StickerDatabase_Impl extends StickerDatabase {
    public volatile eal d;
    public volatile u9l e;

    @Override // com.oplus.gallery.photoeditor.editingvvm.sticker.db.StickerDatabase
    public final q9l c() {
        u9l u9l;
        if (this.e != null) {
            return this.e;
        }
        synchronized (this) {
            if (this.e == null) {
                this.e = new u9l(this);
            }
            u9l = this.e;
        }
        return u9l;
    }

    @Override // androidx.room.RoomDatabase
    public final void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `sticker_item`");
            writableDatabase.execSQL("DELETE FROM `sticker_category`");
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
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "sticker_item", "sticker_category");
    }

    @Override // androidx.room.RoomDatabase
    public final SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration databaseConfiguration) {
        return databaseConfiguration.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(databaseConfiguration.context).name(databaseConfiguration.name).callback(new RoomOpenHelper(databaseConfiguration, new a(), "231b6d70356f1cd1150d41087d0643a4", "c38346d510c9ccab69ce95d118dbef14")).build());
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.sticker.db.StickerDatabase
    public final y9l d() {
        eal eal;
        if (this.d != null) {
            return this.d;
        }
        synchronized (this) {
            if (this.d == null) {
                this.d = new eal(this);
            }
            eal = this.d;
        }
        return eal;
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
        hashMap.put(y9l.class, Collections.emptyList());
        hashMap.put(q9l.class, Collections.emptyList());
        return hashMap;
    }

    /* loaded from: classes10.dex */
    public class a extends RoomOpenHelper.Delegate {
        public a() {
            super(4);
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final void createAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
            ee3.a(supportSQLiteDatabase, "CREATE TABLE IF NOT EXISTS `sticker_item` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT, `position` INTEGER NOT NULL, `category_id` TEXT NOT NULL, `request_time` INTEGER, `file_path` TEXT, `file_url` TEXT, `file_md5` TEXT, `thumbnail_path` TEXT, `thumbnail_url` TEXT, `thumbnail_md5` TEXT, `version` INTEGER NOT NULL DEFAULT 0, `is_valid` INTEGER NOT NULL DEFAULT 1, `is_new` INTEGER NOT NULL DEFAULT 0, `is_build_in` INTEGER NOT NULL DEFAULT 0, `download_state` INTEGER NOT NULL DEFAULT 0, `display_name` TEXT)", "CREATE TABLE IF NOT EXISTS `sticker_category` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `category_id` TEXT, `name` TEXT, `position` INTEGER NOT NULL, `file_url` TEXT, `file_md5` TEXT, `file_path` TEXT, `file_highlight_url` TEXT, `file_highlight_md5` TEXT, `file_highlight_path` TEXT, `is_valid` INTEGER NOT NULL DEFAULT 1, `is_new` INTEGER NOT NULL DEFAULT 0, `request_time` INTEGER)", RoomMasterTable.CREATE_QUERY, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '231b6d70356f1cd1150d41087d0643a4')");
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final void dropAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
            supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `sticker_item`");
            supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `sticker_category`");
            StickerDatabase_Impl stickerDatabase_Impl = StickerDatabase_Impl.this;
            if (((RoomDatabase) stickerDatabase_Impl).mCallbacks != null) {
                int size = ((RoomDatabase) stickerDatabase_Impl).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.Callback) ((RoomDatabase) stickerDatabase_Impl).mCallbacks.get(i)).onDestructiveMigration(supportSQLiteDatabase);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final void onCreate(SupportSQLiteDatabase supportSQLiteDatabase) {
            StickerDatabase_Impl stickerDatabase_Impl = StickerDatabase_Impl.this;
            if (((RoomDatabase) stickerDatabase_Impl).mCallbacks != null) {
                int size = ((RoomDatabase) stickerDatabase_Impl).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.Callback) ((RoomDatabase) stickerDatabase_Impl).mCallbacks.get(i)).onCreate(supportSQLiteDatabase);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final void onOpen(SupportSQLiteDatabase supportSQLiteDatabase) {
            StickerDatabase_Impl stickerDatabase_Impl = StickerDatabase_Impl.this;
            ((RoomDatabase) stickerDatabase_Impl).mDatabase = supportSQLiteDatabase;
            stickerDatabase_Impl.internalInitInvalidationTracker(supportSQLiteDatabase);
            if (((RoomDatabase) stickerDatabase_Impl).mCallbacks != null) {
                int size = ((RoomDatabase) stickerDatabase_Impl).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.Callback) ((RoomDatabase) stickerDatabase_Impl).mCallbacks.get(i)).onOpen(supportSQLiteDatabase);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final void onPreMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
            DBUtil.dropFtsSyncTriggers(supportSQLiteDatabase);
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final RoomOpenHelper.ValidationResult onValidateSchema(SupportSQLiteDatabase supportSQLiteDatabase) {
            HashMap hashMap = new HashMap(17);
            hashMap.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
            hashMap.put("name", new TableInfo.Column("name", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap.put("position", new TableInfo.Column("position", "INTEGER", true, 0, null, 1));
            hashMap.put("category_id", new TableInfo.Column("category_id", MediaInfo.RENDERER_TYPE_TEXT, true, 0, null, 1));
            hashMap.put("request_time", new TableInfo.Column("request_time", "INTEGER", false, 0, null, 1));
            hashMap.put(Constants.MessagerConstants.INTENT_GET_FD_FILE_PATH, new TableInfo.Column(Constants.MessagerConstants.INTENT_GET_FD_FILE_PATH, MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap.put("file_url", new TableInfo.Column("file_url", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap.put("file_md5", new TableInfo.Column("file_md5", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap.put("thumbnail_path", new TableInfo.Column("thumbnail_path", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap.put("thumbnail_url", new TableInfo.Column("thumbnail_url", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap.put("thumbnail_md5", new TableInfo.Column("thumbnail_md5", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap.put("version", new TableInfo.Column("version", "INTEGER", true, 0, "0", 1));
            hashMap.put("is_valid", new TableInfo.Column("is_valid", "INTEGER", true, 0, "1", 1));
            hashMap.put("is_new", new TableInfo.Column("is_new", "INTEGER", true, 0, "0", 1));
            hashMap.put("is_build_in", new TableInfo.Column("is_build_in", "INTEGER", true, 0, "0", 1));
            hashMap.put("download_state", new TableInfo.Column("download_state", "INTEGER", true, 0, "0", 1));
            TableInfo tableInfo = new TableInfo("sticker_item", hashMap, ge3.a(hashMap, GalleryOpenProvider.COLUMN_DISPLAY_NAME, new TableInfo.Column(GalleryOpenProvider.COLUMN_DISPLAY_NAME, MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1), 0), new HashSet(0));
            TableInfo read = TableInfo.read(supportSQLiteDatabase, "sticker_item");
            if (!tableInfo.equals(read)) {
                return new RoomOpenHelper.ValidationResult(false, fe3.b("sticker_item(com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem).\n Expected:\n", tableInfo, "\n Found:\n", read));
            }
            HashMap hashMap2 = new HashMap(13);
            hashMap2.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
            hashMap2.put("category_id", new TableInfo.Column("category_id", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap2.put("name", new TableInfo.Column("name", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap2.put("position", new TableInfo.Column("position", "INTEGER", true, 0, null, 1));
            hashMap2.put("file_url", new TableInfo.Column("file_url", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap2.put("file_md5", new TableInfo.Column("file_md5", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap2.put(Constants.MessagerConstants.INTENT_GET_FD_FILE_PATH, new TableInfo.Column(Constants.MessagerConstants.INTENT_GET_FD_FILE_PATH, MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap2.put("file_highlight_url", new TableInfo.Column("file_highlight_url", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap2.put("file_highlight_md5", new TableInfo.Column("file_highlight_md5", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap2.put("file_highlight_path", new TableInfo.Column("file_highlight_path", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap2.put("is_valid", new TableInfo.Column("is_valid", "INTEGER", true, 0, "1", 1));
            hashMap2.put("is_new", new TableInfo.Column("is_new", "INTEGER", true, 0, "0", 1));
            TableInfo tableInfo2 = new TableInfo("sticker_category", hashMap2, ge3.a(hashMap2, "request_time", new TableInfo.Column("request_time", "INTEGER", false, 0, null, 1), 0), new HashSet(0));
            TableInfo read2 = TableInfo.read(supportSQLiteDatabase, "sticker_category");
            if (!tableInfo2.equals(read2)) {
                return new RoomOpenHelper.ValidationResult(false, fe3.b("sticker_category(com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerCategory).\n Expected:\n", tableInfo2, "\n Found:\n", read2));
            }
            return new RoomOpenHelper.ValidationResult(true, null);
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final void onPostMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
        }
    }
}
