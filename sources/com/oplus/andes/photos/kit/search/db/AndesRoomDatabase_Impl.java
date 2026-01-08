package com.oplus.andes.photos.kit.search.db;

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
import com.oplus.aiunit.vision.ajc;
import com.oplus.aiunit.vision.de3;
import com.oplus.aiunit.vision.ee3;
import com.oplus.aiunit.vision.fe3;
import com.oplus.aiunit.vision.fjc;
import com.oplus.aiunit.vision.ge3;
import com.oplus.aiunit.vision.ou0;
import com.oplus.aiunit.vision.uu0;
import com.oplus.deepthinker.sdk.app.awareness.capability.impl.NearFieldEvent;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.tblplayer.misc.MediaInfo;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes7.dex */
public final class AndesRoomDatabase_Impl extends AndesRoomDatabase {
    public volatile fjc d;
    public volatile uu0 e;

    @Override // com.oplus.andes.photos.kit.search.db.AndesRoomDatabase
    public final ou0 c() {
        uu0 uu0;
        if (this.e != null) {
            return this.e;
        }
        synchronized (this) {
            if (this.e == null) {
                this.e = new uu0(this);
            }
            uu0 = this.e;
        }
        return uu0;
    }

    @Override // androidx.room.RoomDatabase
    public final void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `andes_index_status`");
            writableDatabase.execSQL("DELETE FROM `andes_private_entry`");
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
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "andes_index_status", "andes_private_entry");
    }

    @Override // androidx.room.RoomDatabase
    public final SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration databaseConfiguration) {
        return databaseConfiguration.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(databaseConfiguration.context).name(databaseConfiguration.name).callback(new RoomOpenHelper(databaseConfiguration, new a(), "987ce7738983b8f309f6af9a4a620b41", "06bd0e37b31ed4524389d79b3f941774")).build());
    }

    @Override // com.oplus.andes.photos.kit.search.db.AndesRoomDatabase
    public final ajc d() {
        fjc fjc;
        if (this.d != null) {
            return this.d;
        }
        synchronized (this) {
            if (this.d == null) {
                this.d = new fjc(this);
            }
            fjc = this.d;
        }
        return fjc;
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
        hashMap.put(ajc.class, Collections.emptyList());
        hashMap.put(ou0.class, Collections.emptyList());
        return hashMap;
    }

    /* loaded from: classes7.dex */
    public class a extends RoomOpenHelper.Delegate {
        public a() {
            super(1);
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final void createAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
            ee3.a(supportSQLiteDatabase, "CREATE TABLE IF NOT EXISTS `andes_index_status` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT, `gallery_id` INTEGER NOT NULL, `media_id` INTEGER NOT NULL, `media_type` INTEGER NOT NULL, `mime_type` TEXT, `_data` TEXT NOT NULL, `_display_name` TEXT, `year` TEXT, `month` TEXT, `day` TEXT, `date_taken` INTEGER, `festival` TEXT, `bucket_id` TEXT, `bucket_display_name` TEXT, `person_id` TEXT, `person` TEXT, `gps_key` INTEGER, `country` TEXT, `province` TEXT, `city` TEXT, `district` TEXT, `street` TEXT, `address` TEXT, `ocr` TEXT, `memories_name` TEXT, `memory_id` TEXT, `label_id` TEXT, `label` TEXT, `cshot_id` INTEGER NOT NULL, `is_trashed` INTEGER NOT NULL, `invalid` INTEGER NOT NULL, `is_favorite` INTEGER NOT NULL, `card_case_type` INTEGER NOT NULL, `_md5` TEXT, `_original_data` TEXT, `sync_status` INTEGER NOT NULL, `checksum` INTEGER NOT NULL)", "CREATE UNIQUE INDEX IF NOT EXISTS `index_andes_index_status_media_id` ON `andes_index_status` (`media_id`)", "CREATE TABLE IF NOT EXISTS `andes_private_entry` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT, `type` TEXT, `value` TEXT, `literal` TEXT)", RoomMasterTable.CREATE_QUERY);
            supportSQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '987ce7738983b8f309f6af9a4a620b41')");
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final void dropAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
            supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `andes_index_status`");
            supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `andes_private_entry`");
            AndesRoomDatabase_Impl andesRoomDatabase_Impl = AndesRoomDatabase_Impl.this;
            if (((RoomDatabase) andesRoomDatabase_Impl).mCallbacks != null) {
                int size = ((RoomDatabase) andesRoomDatabase_Impl).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.Callback) ((RoomDatabase) andesRoomDatabase_Impl).mCallbacks.get(i)).onDestructiveMigration(supportSQLiteDatabase);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final void onCreate(SupportSQLiteDatabase supportSQLiteDatabase) {
            AndesRoomDatabase_Impl andesRoomDatabase_Impl = AndesRoomDatabase_Impl.this;
            if (((RoomDatabase) andesRoomDatabase_Impl).mCallbacks != null) {
                int size = ((RoomDatabase) andesRoomDatabase_Impl).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.Callback) ((RoomDatabase) andesRoomDatabase_Impl).mCallbacks.get(i)).onCreate(supportSQLiteDatabase);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final void onOpen(SupportSQLiteDatabase supportSQLiteDatabase) {
            AndesRoomDatabase_Impl andesRoomDatabase_Impl = AndesRoomDatabase_Impl.this;
            ((RoomDatabase) andesRoomDatabase_Impl).mDatabase = supportSQLiteDatabase;
            andesRoomDatabase_Impl.internalInitInvalidationTracker(supportSQLiteDatabase);
            if (((RoomDatabase) andesRoomDatabase_Impl).mCallbacks != null) {
                int size = ((RoomDatabase) andesRoomDatabase_Impl).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.Callback) ((RoomDatabase) andesRoomDatabase_Impl).mCallbacks.get(i)).onOpen(supportSQLiteDatabase);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final void onPreMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
            DBUtil.dropFtsSyncTriggers(supportSQLiteDatabase);
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final RoomOpenHelper.ValidationResult onValidateSchema(SupportSQLiteDatabase supportSQLiteDatabase) {
            HashMap hashMap = new HashMap(37);
            hashMap.put("_id", new TableInfo.Column("_id", "INTEGER", false, 1, null, 1));
            hashMap.put("gallery_id", new TableInfo.Column("gallery_id", "INTEGER", true, 0, null, 1));
            hashMap.put(GalleryOpenProvider.COLUMN_MEDIA_ID, new TableInfo.Column(GalleryOpenProvider.COLUMN_MEDIA_ID, "INTEGER", true, 0, null, 1));
            hashMap.put("media_type", new TableInfo.Column("media_type", "INTEGER", true, 0, null, 1));
            hashMap.put("mime_type", new TableInfo.Column("mime_type", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap.put("_data", new TableInfo.Column("_data", MediaInfo.RENDERER_TYPE_TEXT, true, 0, null, 1));
            hashMap.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, new TableInfo.Column(GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap.put("year", new TableInfo.Column("year", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap.put("month", new TableInfo.Column("month", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap.put("day", new TableInfo.Column("day", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap.put("date_taken", new TableInfo.Column("date_taken", "INTEGER", false, 0, null, 1));
            hashMap.put("festival", new TableInfo.Column("festival", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap.put("bucket_id", new TableInfo.Column("bucket_id", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap.put(GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME, new TableInfo.Column(GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME, MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap.put("person_id", new TableInfo.Column("person_id", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap.put("person", new TableInfo.Column("person", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap.put("gps_key", new TableInfo.Column("gps_key", "INTEGER", false, 0, null, 1));
            hashMap.put("country", new TableInfo.Column("country", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap.put(NearFieldEvent.BUNDLE_KEY_PROVINCE, new TableInfo.Column(NearFieldEvent.BUNDLE_KEY_PROVINCE, MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap.put(NearFieldEvent.BUNDLE_KEY_CITY, new TableInfo.Column(NearFieldEvent.BUNDLE_KEY_CITY, MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap.put("district", new TableInfo.Column("district", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap.put("street", new TableInfo.Column("street", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap.put(GalleryOpenProvider.COLUMN_ADDRESS, new TableInfo.Column(GalleryOpenProvider.COLUMN_ADDRESS, MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap.put("ocr", new TableInfo.Column("ocr", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap.put("memories_name", new TableInfo.Column("memories_name", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap.put(GalleryOpenProvider.COLUMN_MEMORIES_ID, new TableInfo.Column(GalleryOpenProvider.COLUMN_MEMORIES_ID, MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap.put("label_id", new TableInfo.Column("label_id", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap.put("label", new TableInfo.Column("label", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap.put("cshot_id", new TableInfo.Column("cshot_id", "INTEGER", true, 0, null, 1));
            hashMap.put("is_trashed", new TableInfo.Column("is_trashed", "INTEGER", true, 0, null, 1));
            hashMap.put("invalid", new TableInfo.Column("invalid", "INTEGER", true, 0, null, 1));
            hashMap.put("is_favorite", new TableInfo.Column("is_favorite", "INTEGER", true, 0, null, 1));
            hashMap.put("card_case_type", new TableInfo.Column("card_case_type", "INTEGER", true, 0, null, 1));
            hashMap.put("_md5", new TableInfo.Column("_md5", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap.put("_original_data", new TableInfo.Column("_original_data", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap.put("sync_status", new TableInfo.Column("sync_status", "INTEGER", true, 0, null, 1));
            HashSet a2 = ge3.a(hashMap, "checksum", new TableInfo.Column("checksum", "INTEGER", true, 0, null, 1), 0);
            HashSet hashSet = new HashSet(1);
            hashSet.add(new TableInfo.Index("index_andes_index_status_media_id", true, Arrays.asList(GalleryOpenProvider.COLUMN_MEDIA_ID), Arrays.asList("ASC")));
            TableInfo tableInfo = new TableInfo("andes_index_status", hashMap, a2, hashSet);
            TableInfo read = TableInfo.read(supportSQLiteDatabase, "andes_index_status");
            if (!tableInfo.equals(read)) {
                return new RoomOpenHelper.ValidationResult(false, fe3.b("andes_index_status(com.oplus.andes.photos.kit.search.db.model.MediaDataEntry).\n Expected:\n", tableInfo, "\n Found:\n", read));
            }
            HashMap hashMap2 = new HashMap(4);
            hashMap2.put("_id", new TableInfo.Column("_id", "INTEGER", false, 1, null, 1));
            hashMap2.put("type", new TableInfo.Column("type", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap2.put("value", new TableInfo.Column("value", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            TableInfo tableInfo2 = new TableInfo("andes_private_entry", hashMap2, ge3.a(hashMap2, "literal", new TableInfo.Column("literal", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1), 0), new HashSet(0));
            TableInfo read2 = TableInfo.read(supportSQLiteDatabase, "andes_private_entry");
            if (!tableInfo2.equals(read2)) {
                return new RoomOpenHelper.ValidationResult(false, fe3.b("andes_private_entry(com.oplus.andes.photos.kit.search.db.model.PrivateEntry).\n Expected:\n", tableInfo2, "\n Found:\n", read2));
            }
            return new RoomOpenHelper.ValidationResult(true, null);
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final void onPostMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
        }
    }
}
