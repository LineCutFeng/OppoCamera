package com.oplus.aiunit.vision;

import androidx.room.Room;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.oplus.gallery.videoeditorpage.resource.room.VideoEditorSourceDatabase;

/* compiled from: ResourceDatabaseHelper.java */
/* loaded from: classes11.dex */
public final class gxi {
    public static final a b = new a();
    public static final b c = new b();
    public static volatile gxi d;

    /* renamed from: a  reason: collision with root package name */
    public VideoEditorSourceDatabase f4832a = (VideoEditorSourceDatabase) Room.databaseBuilder(zt4.f13129a, VideoEditorSourceDatabase.class, "video_editor_source_database.db").allowMainThreadQueries().addMigrations(b, c).build();

    /* compiled from: ResourceDatabaseHelper.java */
    /* loaded from: classes11.dex */
    public class a extends Migration {
        public a() {
            super(1, 2);
        }

        @Override // androidx.room.migration.Migration
        public final void migrate(SupportSQLiteDatabase supportSQLiteDatabase) {
            ee3.a(supportSQLiteDatabase, "CREATE TABLE IF NOT EXISTS `resource_song` (`song_id` TEXT NOT NULL, `zh_name` TEXT,`ch_name` TEXT, `en_name` TEXT, `thumbnail_url` TEXT, `thumbnail_path` TEXT, `resource_url` TEXT,`resource_path` TEXT, `resource_hash` TEXT, `resource_size` INTEGER NOT NULL,`download_state` INTEGER NOT NULL,`position` INTEGER NOT NULL,`builtin` INTEGER NOT NULL,`tag` TEXT,`category` TEXT,`source` TEXT,`update_time` TEXT,`version` INTEGER NOT NULL, `duration` INTEGER NOT NULL,`new_resource` INTEGER NOT NULL, PRIMARY KEY(`song_id`))", "CREATE UNIQUE INDEX IF NOT EXISTS `index_resource_song_position` ON `resource_song` (`position`)", "CREATE TABLE IF NOT EXISTS `resource_template` (`template_id` TEXT NOT NULL,`zh_name` TEXT,`ch_name` TEXT, `en_name` TEXT,`thumbnail_url` TEXT,`thumbnail_path` TEXT,`resource_url` TEXT,`resource_path` TEXT,`resource_hash` TEXT, `resource_size` INTEGER NOT NULL,`download_state` INTEGER NOT NULL, `position` INTEGER NOT NULL, `builtin` INTEGER NOT NULL, `tag` TEXT, `category` TEXT, `song_id` TEXT, `update_time` TEXT,  `version` INTEGER NOT NULL, `new_resource` INTEGER NOT NULL, PRIMARY KEY(`template_id`))", "CREATE UNIQUE INDEX IF NOT EXISTS `index_resource_template_position` ON `resource_template` (`position`)");
            ee3.a(supportSQLiteDatabase, "CREATE TABLE IF NOT EXISTS `resource_filter` (`filter_id` TEXT NOT NULL, `zh_name` TEXT,`ch_name` TEXT, `en_name` TEXT, `package_id` TEXT, `thumbnail_url` TEXT,`thumbnail_path` TEXT,`default_strength` REAL NOT NULL,`resource_url` TEXT, `resource_path` TEXT,`resource_hash` TEXT,`resource_size` INTEGER NOT NULL,`download_state` INTEGER NOT NULL,`position` INTEGER NOT NULL,`builtin` INTEGER NOT NULL,`tag` TEXT, `category` TEXT,`update_time` TEXT,`version` INTEGER NOT NULL, `new_resource` INTEGER NOT NULL, PRIMARY KEY(`filter_id`))", "CREATE UNIQUE INDEX IF NOT EXISTS `index_resource_filter_position` ON `resource_filter` (`position`)", "CREATE TABLE IF NOT EXISTS `resource_fx` (`fx_id` TEXT NOT NULL, `zh_name` TEXT,`ch_name` TEXT,`en_name` TEXT, `thumbnail_url` TEXT, `thumbnail_path` TEXT, `resource_url` TEXT,`resource_path` TEXT, `resource_hash` TEXT,`duration` INTEGER NOT NULL,`resource_size` INTEGER NOT NULL,`download_state` INTEGER NOT NULL,`position` INTEGER NOT NULL,`builtin` INTEGER NOT NULL, `fx_type` INTEGER NOT NULL,`category` TEXT,`update_time` TEXT, `version` INTEGER NOT NULL, `new_resource` INTEGER NOT NULL, PRIMARY KEY(`fx_id`))", "CREATE UNIQUE INDEX IF NOT EXISTS `index_resource_fx_position` ON `resource_fx` (`position`)");
        }
    }

    /* compiled from: ResourceDatabaseHelper.java */
    /* loaded from: classes11.dex */
    public class b extends Migration {
        public b() {
            super(2, 3);
        }

        @Override // androidx.room.migration.Migration
        public final void migrate(SupportSQLiteDatabase supportSQLiteDatabase) {
            ee3.a(supportSQLiteDatabase, "DROP TABLE IF EXISTS `resource_template`", "DROP TABLE IF EXISTS `resource_fx`", "DROP TABLE IF EXISTS `resource_filter`", "DROP TABLE IF EXISTS `resource_song`");
            ee3.a(supportSQLiteDatabase, "CREATE TABLE IF NOT EXISTS `resource_video_audio` (`song_id` INTEGER NOT NULL, `original_video_path` TEXT, `date_taken` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `zh_name` TEXT, `ch_name` TEXT, `en_name` TEXT, `icon_url` TEXT, `file_path` TEXT, `song_type` INTEGER NOT NULL, `version` TEXT UNIQUE, `update_time` TEXT, `is_builtin` INTEGER NOT NULL, `time_length` INTEGER NOT NULL, `download_state` INTEGER NOT NULL)", "CREATE TABLE IF NOT EXISTS `caption_fonts` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `font_id` TEXT UNIQUE NOT NULL, `font_name_id` TEXT NOT NULL, `font_name_resource_url` TEXT NOT NULL, `font_name_resource_local_path` TEXT NOT NULL, `font_url` TEXT NOT NULL, `zh_icon_url` TEXT NOT NULL, `en_icon_url` TEXT NOT NULL, `download_state` INTEGER NOT NULL, `builtin` INTEGER NOT NULL, `local_path` TEXT NOT NULL, `updated_date` INTEGER NOT NULL, `order_num` INTEGER NOT NULL, `resource_md5` TEXT NOT NULL, `version` TEXT NOT NULL);", "CREATE UNIQUE INDEX IF NOT EXISTS `index_caption_fonts_font_id` ON `caption_fonts` (`font_id`)", "CREATE TABLE IF NOT EXISTS `caption_styles` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `style_id` TEXT UNIQUE NOT NULL, `style_url` TEXT NOT NULL, `zh_icon_url` TEXT NOT NULL, `en_icon_url` TEXT NOT NULL, `download_state` INTEGER NOT NULL, `local_path` TEXT NOT NULL, `updated_date` INTEGER NOT NULL, `builtin` INTEGER NOT NULL, `order_num` INTEGER NOT NULL, `resource_md5` TEXT NOT NULL, `font_id` TEXT NOT NULL, `version` TEXT NOT NULL);");
            ee3.a(supportSQLiteDatabase, "CREATE UNIQUE INDEX IF NOT EXISTS `index_caption_styles_style_id` ON `caption_styles` (`style_id`)", "CREATE TABLE IF NOT EXISTS `text_translate` (`text_id` TEXT NOT NULL, `language_code` TEXT NOT NULL, `language_text` TEXT NOT NULL, PRIMARY KEY(`text_id`, `language_code`));", "CREATE TABLE IF NOT EXISTS `transition` (`_id` TEXT PRIMARY KEY NOT NULL, `name_id` TEXT NOT NULL,`name_url` TEXT,`icon_url` TEXT, `icon_path` TEXT, `resource_url` TEXT, `resource_path` TEXT,`resource_md5` TEXT, `download_state` INTEGER NOT NULL, `builtin` INTEGER NOT NULL, `order_num` INTEGER NOT NULL, `version` TEXT NOT NULL)", "CREATE TABLE IF NOT EXISTS `resource_song` (`song_id` TEXT NOT NULL, `zh_name` TEXT,`ch_name` TEXT, `en_name` TEXT, `thumbnail_url` TEXT, `thumbnail_path` TEXT, `resource_url` TEXT,`resource_path` TEXT, `resource_hash` TEXT, `resource_size` INTEGER NOT NULL,`download_state` INTEGER NOT NULL,`position` INTEGER NOT NULL,`builtin` INTEGER NOT NULL,`tag` TEXT,`category` TEXT,`source` TEXT,`update_time` TEXT,`version` TEXT NOT NULL, `duration` INTEGER NOT NULL,`new_resource` INTEGER NOT NULL, PRIMARY KEY(`song_id`))");
            supportSQLiteDatabase.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_resource_song_position` ON `resource_song` (`position`)");
        }
    }

    public static gxi a() {
        if (d == null) {
            synchronized (gxi.class) {
                if (d == null) {
                    d = new gxi();
                }
            }
        }
        return d;
    }
}
