package com.oplus.gallery.videoeditorpage.resource.room;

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
import com.oplus.aiunit.vision.aed;
import com.oplus.aiunit.vision.avm;
import com.oplus.aiunit.vision.byl;
import com.oplus.aiunit.vision.c0m;
import com.oplus.aiunit.vision.de3;
import com.oplus.aiunit.vision.ee3;
import com.oplus.aiunit.vision.fe3;
import com.oplus.aiunit.vision.ge3;
import com.oplus.aiunit.vision.ged;
import com.oplus.aiunit.vision.l43;
import com.oplus.aiunit.vision.n0l;
import com.oplus.aiunit.vision.p43;
import com.oplus.aiunit.vision.rbn;
import com.oplus.aiunit.vision.t0l;
import com.oplus.aiunit.vision.u03;
import com.oplus.aiunit.vision.uum;
import com.oplus.aiunit.vision.wzl;
import com.oplus.aiunit.vision.xbn;
import com.oplus.aiunit.vision.y03;
import com.oplus.aiunit.vision.yxl;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppIds;
import com.oplus.tblplayer.misc.MediaInfo;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes11.dex */
public final class VideoEditorSourceDatabase_Impl extends VideoEditorSourceDatabase {

    /* renamed from: a  reason: collision with root package name */
    public volatile c0m f15694a;
    public volatile ged b;
    public volatile xbn c;
    public volatile t0l d;
    public volatile p43 e;
    public volatile y03 f;
    public volatile byl g;
    public volatile avm h;

    @Override // com.oplus.gallery.videoeditorpage.resource.room.VideoEditorSourceDatabase
    public final u03 c() {
        y03 y03;
        if (this.f != null) {
            return this.f;
        }
        synchronized (this) {
            if (this.f == null) {
                this.f = new y03(this);
            }
            y03 = this.f;
        }
        return y03;
    }

    @Override // androidx.room.RoomDatabase
    public final void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `source_theme`");
            writableDatabase.execSQL("DELETE FROM `source_music`");
            writableDatabase.execSQL("DELETE FROM `resource_video_audio`");
            writableDatabase.execSQL("DELETE FROM `resource_song`");
            writableDatabase.execSQL("DELETE FROM `caption_styles`");
            writableDatabase.execSQL("DELETE FROM `caption_fonts`");
            writableDatabase.execSQL("DELETE FROM `text_translate`");
            writableDatabase.execSQL("DELETE FROM `transition`");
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
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "source_theme", "source_music", "resource_video_audio", "resource_song", "caption_styles", "caption_fonts", "text_translate", "transition");
    }

    @Override // androidx.room.RoomDatabase
    public final SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration databaseConfiguration) {
        return databaseConfiguration.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(databaseConfiguration.context).name(databaseConfiguration.name).callback(new RoomOpenHelper(databaseConfiguration, new a(), "f7c7c9b853f488de0cf043a326848ab3", "693b2190f5b2de9cb09f61c360497df7")).build());
    }

    @Override // com.oplus.gallery.videoeditorpage.resource.room.VideoEditorSourceDatabase
    public final l43 d() {
        p43 p43;
        if (this.e != null) {
            return this.e;
        }
        synchronized (this) {
            if (this.e == null) {
                this.e = new p43(this);
            }
            p43 = this.e;
        }
        return p43;
    }

    @Override // com.oplus.gallery.videoeditorpage.resource.room.VideoEditorSourceDatabase
    public final aed e() {
        ged ged;
        if (this.b != null) {
            return this.b;
        }
        synchronized (this) {
            if (this.b == null) {
                this.b = new ged(this);
            }
            ged = this.b;
        }
        return ged;
    }

    @Override // com.oplus.gallery.videoeditorpage.resource.room.VideoEditorSourceDatabase
    public final n0l f() {
        t0l t0l;
        if (this.d != null) {
            return this.d;
        }
        synchronized (this) {
            if (this.d == null) {
                this.d = new t0l(this);
            }
            t0l = this.d;
        }
        return t0l;
    }

    @Override // com.oplus.gallery.videoeditorpage.resource.room.VideoEditorSourceDatabase
    public final yxl g() {
        byl byl;
        if (this.g != null) {
            return this.g;
        }
        synchronized (this) {
            if (this.g == null) {
                this.g = new byl(this);
            }
            byl = this.g;
        }
        return byl;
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
        hashMap.put(wzl.class, Collections.emptyList());
        hashMap.put(aed.class, Collections.emptyList());
        hashMap.put(rbn.class, Collections.emptyList());
        hashMap.put(n0l.class, Collections.emptyList());
        hashMap.put(l43.class, Collections.emptyList());
        hashMap.put(u03.class, Collections.emptyList());
        hashMap.put(yxl.class, Collections.emptyList());
        hashMap.put(uum.class, Collections.emptyList());
        return hashMap;
    }

    @Override // com.oplus.gallery.videoeditorpage.resource.room.VideoEditorSourceDatabase
    public final wzl h() {
        c0m c0m;
        if (this.f15694a != null) {
            return this.f15694a;
        }
        synchronized (this) {
            if (this.f15694a == null) {
                this.f15694a = new c0m(this);
            }
            c0m = this.f15694a;
        }
        return c0m;
    }

    @Override // com.oplus.gallery.videoeditorpage.resource.room.VideoEditorSourceDatabase
    public final uum i() {
        avm avm;
        if (this.h != null) {
            return this.h;
        }
        synchronized (this) {
            if (this.h == null) {
                this.h = new avm(this);
            }
            avm = this.h;
        }
        return avm;
    }

    @Override // com.oplus.gallery.videoeditorpage.resource.room.VideoEditorSourceDatabase
    public final rbn j() {
        xbn xbn;
        if (this.c != null) {
            return this.c;
        }
        synchronized (this) {
            if (this.c == null) {
                this.c = new xbn(this);
            }
            xbn = this.c;
        }
        return xbn;
    }

    /* loaded from: classes11.dex */
    public class a extends RoomOpenHelper.Delegate {
        public a() {
            super(3);
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final void createAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
            ee3.a(supportSQLiteDatabase, "CREATE TABLE IF NOT EXISTS `source_theme` (`position` INTEGER NOT NULL, `theme_id` INTEGER NOT NULL, `zh_name` TEXT, `ch_name` TEXT, `en_name` TEXT, `zip_url` TEXT, `source_path` TEXT, `download_state` INTEGER NOT NULL, `thumbnail_url` TEXT, `thumbnail_path` TEXT, `song_id` INTEGER NOT NULL, `version` INTEGER NOT NULL, `builtin` INTEGER NOT NULL, `memory_theme` INTEGER NOT NULL, `update_time` TEXT, PRIMARY KEY(`position`))", "CREATE UNIQUE INDEX IF NOT EXISTS `index_source_theme_theme_id_song_id` ON `source_theme` (`theme_id`, `song_id`)", "CREATE TABLE IF NOT EXISTS `source_music` (`position` INTEGER NOT NULL, `music_id` INTEGER NOT NULL, `zh_name` TEXT, `ch_name` TEXT, `en_name` TEXT, `file_url` TEXT, `source_path` TEXT, `download_state` INTEGER NOT NULL, `thumbnail_url` TEXT, `thumbnail_path` TEXT, `version` INTEGER NOT NULL, `builtin` INTEGER NOT NULL, `update_time` TEXT, PRIMARY KEY(`position`))", "CREATE UNIQUE INDEX IF NOT EXISTS `index_source_music_music_id` ON `source_music` (`music_id`)");
            ee3.a(supportSQLiteDatabase, "CREATE TABLE IF NOT EXISTS `resource_video_audio` (`original_video_path` TEXT, `date_taken` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `zh_name` TEXT, `ch_name` TEXT, `en_name` TEXT, `icon_url` TEXT, `file_path` TEXT, `song_type` INTEGER NOT NULL, `version` TEXT, `update_time` TEXT, `is_builtin` INTEGER NOT NULL, `time_length` INTEGER NOT NULL, `download_state` INTEGER NOT NULL, `song_id` INTEGER NOT NULL)", "CREATE TABLE IF NOT EXISTS `resource_song` (`song_id` TEXT NOT NULL, `position` INTEGER NOT NULL, `tag` TEXT, `source` TEXT, `duration` INTEGER NOT NULL, `zh_name` TEXT, `ch_name` TEXT, `en_name` TEXT, `builtin` INTEGER NOT NULL, `resource_url` TEXT, `resource_path` TEXT, `update_time` TEXT, `thumbnail_path` TEXT, `resource_size` INTEGER NOT NULL, `new_resource` INTEGER NOT NULL, `resource_hash` TEXT, `thumbnail_url` TEXT, `category` TEXT, `download_state` INTEGER NOT NULL, `version` TEXT NOT NULL, PRIMARY KEY(`song_id`))", "CREATE UNIQUE INDEX IF NOT EXISTS `index_resource_song_position` ON `resource_song` (`position`)", "CREATE TABLE IF NOT EXISTS `caption_styles` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `style_id` TEXT NOT NULL, `style_url` TEXT NOT NULL, `zh_icon_url` TEXT NOT NULL, `en_icon_url` TEXT NOT NULL, `download_state` INTEGER NOT NULL, `builtin` INTEGER NOT NULL, `local_path` TEXT NOT NULL, `updated_date` INTEGER NOT NULL, `order_num` INTEGER NOT NULL, `resource_md5` TEXT NOT NULL, `font_id` TEXT NOT NULL, `version` TEXT NOT NULL)");
            ee3.a(supportSQLiteDatabase, "CREATE UNIQUE INDEX IF NOT EXISTS `index_caption_styles_style_id` ON `caption_styles` (`style_id`)", "CREATE TABLE IF NOT EXISTS `caption_fonts` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `font_id` TEXT NOT NULL, `font_name_id` TEXT NOT NULL, `font_name_resource_url` TEXT NOT NULL, `font_name_resource_local_path` TEXT NOT NULL, `font_url` TEXT NOT NULL, `zh_icon_url` TEXT NOT NULL, `en_icon_url` TEXT NOT NULL, `download_state` INTEGER NOT NULL, `builtin` INTEGER NOT NULL, `local_path` TEXT NOT NULL, `updated_date` INTEGER NOT NULL, `order_num` INTEGER NOT NULL, `resource_md5` TEXT NOT NULL, `version` TEXT NOT NULL)", "CREATE UNIQUE INDEX IF NOT EXISTS `index_caption_fonts_font_id` ON `caption_fonts` (`font_id`)", "CREATE TABLE IF NOT EXISTS `text_translate` (`text_id` TEXT NOT NULL, `language_code` TEXT NOT NULL, `language_text` TEXT NOT NULL, PRIMARY KEY(`text_id`, `language_code`))");
            supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `transition` (`_id` TEXT NOT NULL, `name_id` TEXT NOT NULL, `name_url` TEXT, `icon_url` TEXT, `icon_path` TEXT, `resource_url` TEXT, `resource_path` TEXT, `resource_md5` TEXT, `download_state` INTEGER NOT NULL, `builtin` INTEGER NOT NULL, `order_num` INTEGER NOT NULL, `version` TEXT NOT NULL, PRIMARY KEY(`_id`))");
            supportSQLiteDatabase.execSQL(RoomMasterTable.CREATE_QUERY);
            supportSQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'f7c7c9b853f488de0cf043a326848ab3')");
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final void dropAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
            ee3.a(supportSQLiteDatabase, "DROP TABLE IF EXISTS `source_theme`", "DROP TABLE IF EXISTS `source_music`", "DROP TABLE IF EXISTS `resource_video_audio`", "DROP TABLE IF EXISTS `resource_song`");
            ee3.a(supportSQLiteDatabase, "DROP TABLE IF EXISTS `caption_styles`", "DROP TABLE IF EXISTS `caption_fonts`", "DROP TABLE IF EXISTS `text_translate`", "DROP TABLE IF EXISTS `transition`");
            VideoEditorSourceDatabase_Impl videoEditorSourceDatabase_Impl = VideoEditorSourceDatabase_Impl.this;
            if (((RoomDatabase) videoEditorSourceDatabase_Impl).mCallbacks != null) {
                int size = ((RoomDatabase) videoEditorSourceDatabase_Impl).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.Callback) ((RoomDatabase) videoEditorSourceDatabase_Impl).mCallbacks.get(i)).onDestructiveMigration(supportSQLiteDatabase);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final void onCreate(SupportSQLiteDatabase supportSQLiteDatabase) {
            VideoEditorSourceDatabase_Impl videoEditorSourceDatabase_Impl = VideoEditorSourceDatabase_Impl.this;
            if (((RoomDatabase) videoEditorSourceDatabase_Impl).mCallbacks != null) {
                int size = ((RoomDatabase) videoEditorSourceDatabase_Impl).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.Callback) ((RoomDatabase) videoEditorSourceDatabase_Impl).mCallbacks.get(i)).onCreate(supportSQLiteDatabase);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final void onOpen(SupportSQLiteDatabase supportSQLiteDatabase) {
            VideoEditorSourceDatabase_Impl videoEditorSourceDatabase_Impl = VideoEditorSourceDatabase_Impl.this;
            ((RoomDatabase) videoEditorSourceDatabase_Impl).mDatabase = supportSQLiteDatabase;
            videoEditorSourceDatabase_Impl.internalInitInvalidationTracker(supportSQLiteDatabase);
            if (((RoomDatabase) videoEditorSourceDatabase_Impl).mCallbacks != null) {
                int size = ((RoomDatabase) videoEditorSourceDatabase_Impl).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.Callback) ((RoomDatabase) videoEditorSourceDatabase_Impl).mCallbacks.get(i)).onOpen(supportSQLiteDatabase);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final void onPreMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
            DBUtil.dropFtsSyncTriggers(supportSQLiteDatabase);
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final RoomOpenHelper.ValidationResult onValidateSchema(SupportSQLiteDatabase supportSQLiteDatabase) {
            HashMap hashMap = new HashMap(15);
            hashMap.put("position", new TableInfo.Column("position", "INTEGER", true, 1, null, 1));
            hashMap.put("theme_id", new TableInfo.Column("theme_id", "INTEGER", true, 0, null, 1));
            hashMap.put("zh_name", new TableInfo.Column("zh_name", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap.put("ch_name", new TableInfo.Column("ch_name", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap.put("en_name", new TableInfo.Column("en_name", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap.put("zip_url", new TableInfo.Column("zip_url", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap.put("source_path", new TableInfo.Column("source_path", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap.put("download_state", new TableInfo.Column("download_state", "INTEGER", true, 0, null, 1));
            hashMap.put("thumbnail_url", new TableInfo.Column("thumbnail_url", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap.put("thumbnail_path", new TableInfo.Column("thumbnail_path", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap.put("song_id", new TableInfo.Column("song_id", "INTEGER", true, 0, null, 1));
            hashMap.put("version", new TableInfo.Column("version", "INTEGER", true, 0, null, 1));
            hashMap.put("builtin", new TableInfo.Column("builtin", "INTEGER", true, 0, null, 1));
            hashMap.put("memory_theme", new TableInfo.Column("memory_theme", "INTEGER", true, 0, null, 1));
            HashSet a2 = ge3.a(hashMap, AppIds.UPDATE_TIME, new TableInfo.Column(AppIds.UPDATE_TIME, MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1), 0);
            HashSet hashSet = new HashSet(1);
            hashSet.add(new TableInfo.Index("index_source_theme_theme_id_song_id", true, Arrays.asList("theme_id", "song_id"), Arrays.asList("ASC", "ASC")));
            TableInfo tableInfo = new TableInfo("source_theme", hashMap, a2, hashSet);
            TableInfo read = TableInfo.read(supportSQLiteDatabase, "source_theme");
            if (!tableInfo.equals(read)) {
                return new RoomOpenHelper.ValidationResult(false, fe3.b("source_theme(com.oplus.gallery.videoeditorpage.resource.room.bean.ThemeItem).\n Expected:\n", tableInfo, "\n Found:\n", read));
            }
            HashMap hashMap2 = new HashMap(13);
            hashMap2.put("position", new TableInfo.Column("position", "INTEGER", true, 1, null, 1));
            hashMap2.put("music_id", new TableInfo.Column("music_id", "INTEGER", true, 0, null, 1));
            hashMap2.put("zh_name", new TableInfo.Column("zh_name", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap2.put("ch_name", new TableInfo.Column("ch_name", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap2.put("en_name", new TableInfo.Column("en_name", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap2.put("file_url", new TableInfo.Column("file_url", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap2.put("source_path", new TableInfo.Column("source_path", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap2.put("download_state", new TableInfo.Column("download_state", "INTEGER", true, 0, null, 1));
            hashMap2.put("thumbnail_url", new TableInfo.Column("thumbnail_url", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap2.put("thumbnail_path", new TableInfo.Column("thumbnail_path", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap2.put("version", new TableInfo.Column("version", "INTEGER", true, 0, null, 1));
            hashMap2.put("builtin", new TableInfo.Column("builtin", "INTEGER", true, 0, null, 1));
            HashSet a3 = ge3.a(hashMap2, AppIds.UPDATE_TIME, new TableInfo.Column(AppIds.UPDATE_TIME, MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1), 0);
            HashSet hashSet2 = new HashSet(1);
            hashSet2.add(new TableInfo.Index("index_source_music_music_id", true, Arrays.asList("music_id"), Arrays.asList("ASC")));
            TableInfo tableInfo2 = new TableInfo("source_music", hashMap2, a3, hashSet2);
            TableInfo read2 = TableInfo.read(supportSQLiteDatabase, "source_music");
            if (!tableInfo2.equals(read2)) {
                return new RoomOpenHelper.ValidationResult(false, fe3.b("source_music(com.oplus.gallery.videoeditorpage.resource.room.bean.MusicItem).\n Expected:\n", tableInfo2, "\n Found:\n", read2));
            }
            HashMap hashMap3 = new HashMap(15);
            hashMap3.put("original_video_path", new TableInfo.Column("original_video_path", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap3.put("date_taken", new TableInfo.Column("date_taken", "INTEGER", true, 0, null, 1));
            hashMap3.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1, null, 1));
            hashMap3.put("zh_name", new TableInfo.Column("zh_name", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap3.put("ch_name", new TableInfo.Column("ch_name", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap3.put("en_name", new TableInfo.Column("en_name", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap3.put("icon_url", new TableInfo.Column("icon_url", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap3.put(Constants.MessagerConstants.INTENT_GET_FD_FILE_PATH, new TableInfo.Column(Constants.MessagerConstants.INTENT_GET_FD_FILE_PATH, MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap3.put("song_type", new TableInfo.Column("song_type", "INTEGER", true, 0, null, 1));
            hashMap3.put("version", new TableInfo.Column("version", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap3.put(AppIds.UPDATE_TIME, new TableInfo.Column(AppIds.UPDATE_TIME, MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap3.put("is_builtin", new TableInfo.Column("is_builtin", "INTEGER", true, 0, null, 1));
            hashMap3.put("time_length", new TableInfo.Column("time_length", "INTEGER", true, 0, null, 1));
            hashMap3.put("download_state", new TableInfo.Column("download_state", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo3 = new TableInfo("resource_video_audio", hashMap3, ge3.a(hashMap3, "song_id", new TableInfo.Column("song_id", "INTEGER", true, 0, null, 1), 0), new HashSet(0));
            TableInfo read3 = TableInfo.read(supportSQLiteDatabase, "resource_video_audio");
            if (!tableInfo3.equals(read3)) {
                return new RoomOpenHelper.ValidationResult(false, fe3.b("resource_video_audio(com.oplus.gallery.videoeditorpage.resource.room.entity.VideoAudioItem).\n Expected:\n", tableInfo3, "\n Found:\n", read3));
            }
            HashMap hashMap4 = new HashMap(20);
            hashMap4.put("song_id", new TableInfo.Column("song_id", MediaInfo.RENDERER_TYPE_TEXT, true, 1, null, 1));
            hashMap4.put("position", new TableInfo.Column("position", "INTEGER", true, 0, null, 1));
            hashMap4.put(TriggerEvent.NOTIFICATION_TAG, new TableInfo.Column(TriggerEvent.NOTIFICATION_TAG, MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap4.put("source", new TableInfo.Column("source", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap4.put("duration", new TableInfo.Column("duration", "INTEGER", true, 0, null, 1));
            hashMap4.put("zh_name", new TableInfo.Column("zh_name", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap4.put("ch_name", new TableInfo.Column("ch_name", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap4.put("en_name", new TableInfo.Column("en_name", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap4.put("builtin", new TableInfo.Column("builtin", "INTEGER", true, 0, null, 1));
            hashMap4.put("resource_url", new TableInfo.Column("resource_url", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap4.put("resource_path", new TableInfo.Column("resource_path", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap4.put(AppIds.UPDATE_TIME, new TableInfo.Column(AppIds.UPDATE_TIME, MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap4.put("thumbnail_path", new TableInfo.Column("thumbnail_path", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap4.put("resource_size", new TableInfo.Column("resource_size", "INTEGER", true, 0, null, 1));
            hashMap4.put("new_resource", new TableInfo.Column("new_resource", "INTEGER", true, 0, null, 1));
            hashMap4.put("resource_hash", new TableInfo.Column("resource_hash", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap4.put("thumbnail_url", new TableInfo.Column("thumbnail_url", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap4.put("category", new TableInfo.Column("category", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap4.put("download_state", new TableInfo.Column("download_state", "INTEGER", true, 0, null, 1));
            HashSet a4 = ge3.a(hashMap4, "version", new TableInfo.Column("version", MediaInfo.RENDERER_TYPE_TEXT, true, 0, null, 1), 0);
            HashSet hashSet3 = new HashSet(1);
            hashSet3.add(new TableInfo.Index("index_resource_song_position", true, Arrays.asList("position"), Arrays.asList("ASC")));
            TableInfo tableInfo4 = new TableInfo("resource_song", hashMap4, a4, hashSet3);
            TableInfo read4 = TableInfo.read(supportSQLiteDatabase, "resource_song");
            if (!tableInfo4.equals(read4)) {
                return new RoomOpenHelper.ValidationResult(false, fe3.b("resource_song(com.oplus.gallery.videoeditorpage.resource.room.bean.SongItem).\n Expected:\n", tableInfo4, "\n Found:\n", read4));
            }
            HashMap hashMap5 = new HashMap(13);
            hashMap5.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
            hashMap5.put(MapBundleKey.MapObjKey.OBJ_STYLE_ID, new TableInfo.Column(MapBundleKey.MapObjKey.OBJ_STYLE_ID, MediaInfo.RENDERER_TYPE_TEXT, true, 0, null, 1));
            hashMap5.put("style_url", new TableInfo.Column("style_url", MediaInfo.RENDERER_TYPE_TEXT, true, 0, null, 1));
            hashMap5.put("zh_icon_url", new TableInfo.Column("zh_icon_url", MediaInfo.RENDERER_TYPE_TEXT, true, 0, null, 1));
            hashMap5.put("en_icon_url", new TableInfo.Column("en_icon_url", MediaInfo.RENDERER_TYPE_TEXT, true, 0, null, 1));
            hashMap5.put("download_state", new TableInfo.Column("download_state", "INTEGER", true, 0, null, 1));
            hashMap5.put("builtin", new TableInfo.Column("builtin", "INTEGER", true, 0, null, 1));
            hashMap5.put("local_path", new TableInfo.Column("local_path", MediaInfo.RENDERER_TYPE_TEXT, true, 0, null, 1));
            hashMap5.put("updated_date", new TableInfo.Column("updated_date", "INTEGER", true, 0, null, 1));
            hashMap5.put("order_num", new TableInfo.Column("order_num", "INTEGER", true, 0, null, 1));
            hashMap5.put("resource_md5", new TableInfo.Column("resource_md5", MediaInfo.RENDERER_TYPE_TEXT, true, 0, null, 1));
            hashMap5.put("font_id", new TableInfo.Column("font_id", MediaInfo.RENDERER_TYPE_TEXT, true, 0, null, 1));
            HashSet a5 = ge3.a(hashMap5, "version", new TableInfo.Column("version", MediaInfo.RENDERER_TYPE_TEXT, true, 0, null, 1), 0);
            HashSet hashSet4 = new HashSet(1);
            hashSet4.add(new TableInfo.Index("index_caption_styles_style_id", true, Arrays.asList(MapBundleKey.MapObjKey.OBJ_STYLE_ID), Arrays.asList("ASC")));
            TableInfo tableInfo5 = new TableInfo("caption_styles", hashMap5, a5, hashSet4);
            TableInfo read5 = TableInfo.read(supportSQLiteDatabase, "caption_styles");
            if (!tableInfo5.equals(read5)) {
                return new RoomOpenHelper.ValidationResult(false, fe3.b("caption_styles(com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem).\n Expected:\n", tableInfo5, "\n Found:\n", read5));
            }
            HashMap hashMap6 = new HashMap(15);
            hashMap6.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
            hashMap6.put("font_id", new TableInfo.Column("font_id", MediaInfo.RENDERER_TYPE_TEXT, true, 0, null, 1));
            hashMap6.put("font_name_id", new TableInfo.Column("font_name_id", MediaInfo.RENDERER_TYPE_TEXT, true, 0, null, 1));
            hashMap6.put("font_name_resource_url", new TableInfo.Column("font_name_resource_url", MediaInfo.RENDERER_TYPE_TEXT, true, 0, null, 1));
            hashMap6.put("font_name_resource_local_path", new TableInfo.Column("font_name_resource_local_path", MediaInfo.RENDERER_TYPE_TEXT, true, 0, null, 1));
            hashMap6.put("font_url", new TableInfo.Column("font_url", MediaInfo.RENDERER_TYPE_TEXT, true, 0, null, 1));
            hashMap6.put("zh_icon_url", new TableInfo.Column("zh_icon_url", MediaInfo.RENDERER_TYPE_TEXT, true, 0, null, 1));
            hashMap6.put("en_icon_url", new TableInfo.Column("en_icon_url", MediaInfo.RENDERER_TYPE_TEXT, true, 0, null, 1));
            hashMap6.put("download_state", new TableInfo.Column("download_state", "INTEGER", true, 0, null, 1));
            hashMap6.put("builtin", new TableInfo.Column("builtin", "INTEGER", true, 0, null, 1));
            hashMap6.put("local_path", new TableInfo.Column("local_path", MediaInfo.RENDERER_TYPE_TEXT, true, 0, null, 1));
            hashMap6.put("updated_date", new TableInfo.Column("updated_date", "INTEGER", true, 0, null, 1));
            hashMap6.put("order_num", new TableInfo.Column("order_num", "INTEGER", true, 0, null, 1));
            hashMap6.put("resource_md5", new TableInfo.Column("resource_md5", MediaInfo.RENDERER_TYPE_TEXT, true, 0, null, 1));
            HashSet a6 = ge3.a(hashMap6, "version", new TableInfo.Column("version", MediaInfo.RENDERER_TYPE_TEXT, true, 0, null, 1), 0);
            HashSet hashSet5 = new HashSet(1);
            hashSet5.add(new TableInfo.Index("index_caption_fonts_font_id", true, Arrays.asList("font_id"), Arrays.asList("ASC")));
            TableInfo tableInfo6 = new TableInfo("caption_fonts", hashMap6, a6, hashSet5);
            TableInfo read6 = TableInfo.read(supportSQLiteDatabase, "caption_fonts");
            if (!tableInfo6.equals(read6)) {
                return new RoomOpenHelper.ValidationResult(false, fe3.b("caption_fonts(com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem).\n Expected:\n", tableInfo6, "\n Found:\n", read6));
            }
            HashMap hashMap7 = new HashMap(3);
            hashMap7.put("text_id", new TableInfo.Column("text_id", MediaInfo.RENDERER_TYPE_TEXT, true, 1, null, 1));
            hashMap7.put("language_code", new TableInfo.Column("language_code", MediaInfo.RENDERER_TYPE_TEXT, true, 2, null, 1));
            TableInfo tableInfo7 = new TableInfo("text_translate", hashMap7, ge3.a(hashMap7, "language_text", new TableInfo.Column("language_text", MediaInfo.RENDERER_TYPE_TEXT, true, 0, null, 1), 0), new HashSet(0));
            TableInfo read7 = TableInfo.read(supportSQLiteDatabase, "text_translate");
            if (!tableInfo7.equals(read7)) {
                return new RoomOpenHelper.ValidationResult(false, fe3.b("text_translate(com.oplus.gallery.videoeditorpage.resource.room.bean.TextTranslateItem).\n Expected:\n", tableInfo7, "\n Found:\n", read7));
            }
            HashMap hashMap8 = new HashMap(12);
            hashMap8.put("_id", new TableInfo.Column("_id", MediaInfo.RENDERER_TYPE_TEXT, true, 1, null, 1));
            hashMap8.put("name_id", new TableInfo.Column("name_id", MediaInfo.RENDERER_TYPE_TEXT, true, 0, null, 1));
            hashMap8.put("name_url", new TableInfo.Column("name_url", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap8.put("icon_url", new TableInfo.Column("icon_url", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap8.put("icon_path", new TableInfo.Column("icon_path", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap8.put("resource_url", new TableInfo.Column("resource_url", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap8.put("resource_path", new TableInfo.Column("resource_path", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap8.put("resource_md5", new TableInfo.Column("resource_md5", MediaInfo.RENDERER_TYPE_TEXT, false, 0, null, 1));
            hashMap8.put("download_state", new TableInfo.Column("download_state", "INTEGER", true, 0, null, 1));
            hashMap8.put("builtin", new TableInfo.Column("builtin", "INTEGER", true, 0, null, 1));
            hashMap8.put("order_num", new TableInfo.Column("order_num", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo8 = new TableInfo("transition", hashMap8, ge3.a(hashMap8, "version", new TableInfo.Column("version", MediaInfo.RENDERER_TYPE_TEXT, true, 0, null, 1), 0), new HashSet(0));
            TableInfo read8 = TableInfo.read(supportSQLiteDatabase, "transition");
            if (!tableInfo8.equals(read8)) {
                return new RoomOpenHelper.ValidationResult(false, fe3.b("transition(com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem).\n Expected:\n", tableInfo8, "\n Found:\n", read8));
            }
            return new RoomOpenHelper.ValidationResult(true, null);
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final void onPostMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
        }
    }
}
