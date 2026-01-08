package com.oplus.aiunit.vision;

import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.oplus.gallery.videoeditorpage.resource.room.VideoEditorSourceDatabase;
import com.oplus.gallery.videoeditorpage.resource.room.bean.ThemeItem;

/* compiled from: ThemeDao_Impl.java */
/* loaded from: classes11.dex */
public final class zzl extends EntityDeletionOrUpdateAdapter<ThemeItem> {
    public zzl(VideoEditorSourceDatabase videoEditorSourceDatabase) {
        super(videoEditorSourceDatabase);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.sqlite.db.SupportSQLiteStatement, java.lang.Object] */
    @Override // androidx.room.EntityDeletionOrUpdateAdapter
    public final void bind(SupportSQLiteStatement supportSQLiteStatement, ThemeItem themeItem) {
        ThemeItem themeItem2 = themeItem;
        supportSQLiteStatement.bindLong(1, (long) themeItem2.getPosition());
        supportSQLiteStatement.bindLong(2, (long) themeItem2.getThemeId());
        if (themeItem2.getZhName() == null) {
            supportSQLiteStatement.bindNull(3);
        } else {
            supportSQLiteStatement.bindString(3, themeItem2.getZhName());
        }
        if (themeItem2.getChName() == null) {
            supportSQLiteStatement.bindNull(4);
        } else {
            supportSQLiteStatement.bindString(4, themeItem2.getChName());
        }
        if (themeItem2.getEnName() == null) {
            supportSQLiteStatement.bindNull(5);
        } else {
            supportSQLiteStatement.bindString(5, themeItem2.getEnName());
        }
        if (themeItem2.getZipUrl() == null) {
            supportSQLiteStatement.bindNull(6);
        } else {
            supportSQLiteStatement.bindString(6, themeItem2.getZipUrl());
        }
        if (themeItem2.getSourcePath() == null) {
            supportSQLiteStatement.bindNull(7);
        } else {
            supportSQLiteStatement.bindString(7, themeItem2.getSourcePath());
        }
        supportSQLiteStatement.bindLong(8, (long) themeItem2.getDownloadState());
        if (themeItem2.getThumbnailUrl() == null) {
            supportSQLiteStatement.bindNull(9);
        } else {
            supportSQLiteStatement.bindString(9, themeItem2.getThumbnailUrl());
        }
        if (themeItem2.getThumbnailPath() == null) {
            supportSQLiteStatement.bindNull(10);
        } else {
            supportSQLiteStatement.bindString(10, themeItem2.getThumbnailPath());
        }
        supportSQLiteStatement.bindLong(11, (long) themeItem2.getSongId());
        supportSQLiteStatement.bindLong(12, themeItem2.getVersion());
        supportSQLiteStatement.bindLong(13, themeItem2.isBuiltin() ? 1 : 0);
        supportSQLiteStatement.bindLong(14, themeItem2.isMemoryTheme() ? 1 : 0);
        if (themeItem2.getUpdateTime() == null) {
            supportSQLiteStatement.bindNull(15);
        } else {
            supportSQLiteStatement.bindString(15, themeItem2.getUpdateTime());
        }
        supportSQLiteStatement.bindLong(16, (long) themeItem2.getPosition());
    }

    @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "UPDATE OR ABORT `source_theme` SET `position` = ?,`theme_id` = ?,`zh_name` = ?,`ch_name` = ?,`en_name` = ?,`zip_url` = ?,`source_path` = ?,`download_state` = ?,`thumbnail_url` = ?,`thumbnail_path` = ?,`song_id` = ?,`version` = ?,`builtin` = ?,`memory_theme` = ?,`update_time` = ? WHERE `position` = ?";
    }
}
